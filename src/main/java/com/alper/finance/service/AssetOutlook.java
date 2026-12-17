package com.alper.finance.service;

import com.alper.finance.entity.Asset;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Past-year change and a one-year projection from the average yearly gain.
 * Money ready matches the summary row: total minus retirement and college savings.
 */
public class AssetOutlook {

    private static final DateTimeFormatter FORECAST_DATE = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.US);

    private final long pastYearTotalChange;
    private final long pastYearReadyChange;
    private final long nextYearTotal;
    private final long nextYearReady;
    private final long nextYearTotalChange;
    private final long nextYearReadyChange;
    private final String forecastExplanation;

    public AssetOutlook(long pastYearTotalChange, long pastYearReadyChange, long nextYearTotal, long nextYearReady,
                        long nextYearTotalChange, long nextYearReadyChange, String forecastExplanation) {
        this.pastYearTotalChange = pastYearTotalChange;
        this.pastYearReadyChange = pastYearReadyChange;
        this.nextYearTotal = nextYearTotal;
        this.nextYearReady = nextYearReady;
        this.nextYearTotalChange = nextYearTotalChange;
        this.nextYearReadyChange = nextYearReadyChange;
        this.forecastExplanation = forecastExplanation;
    }

    public static long moneyReady(Asset asset) {
        return (long) asset.getTotal() - asset.getRet401k() - asset.getRetSerda() - asset.getAlp529();
    }

    public static AssetOutlook from(List<Asset> assets) {
        if (assets == null || assets.isEmpty()) {
            return new AssetOutlook(0, 0, 0, 0, 0, 0, forecastExplanation(null, null, 0));
        }
        List<Asset> newestFirst = new ArrayList<Asset>(assets);
        Collections.sort(newestFirst, new Comparator<Asset>() {
            @Override
            public int compare(Asset left, Asset right) {
                return right.getDate().compareTo(left.getDate());
            }
        });
        Asset latest = newestFirst.get(0);
        Asset oldest = newestFirst.get(newestFirst.size() - 1);
        long latestTotal = latest.getTotal();
        long latestReady = moneyReady(latest);

        Asset yearAgo = closestTo(newestFirst, toLocalDate(latest.getDate()).minusYears(1));
        long pastTotal = 0;
        long pastReady = 0;
        if (!yearAgo.getDate().equals(latest.getDate())) {
            pastTotal = latestTotal - yearAgo.getTotal();
            pastReady = latestReady - moneyReady(yearAgo);
        }

        long nextTotal = latestTotal;
        long nextReady = latestReady;
        long annualTotal = 0;
        long annualReady = 0;
        LocalDate oldestDate = toLocalDate(oldest.getDate());
        LocalDate latestDate = toLocalDate(latest.getDate());
        long days = ChronoUnit.DAYS.between(oldestDate, latestDate);
        if (days > 0) {
            double years = days / 365.25d;
            annualTotal = Math.round((latestTotal - (long) oldest.getTotal()) / years);
            annualReady = Math.round((latestReady - moneyReady(oldest)) / years);
            nextTotal = latestTotal + annualTotal;
            nextReady = latestReady + annualReady;
        }
        return new AssetOutlook(pastTotal, pastReady, nextTotal, nextReady, annualTotal, annualReady,
                forecastExplanation(oldestDate, latestDate, days));
    }

    private static String forecastExplanation(LocalDate oldest, LocalDate latest, long days) {
        if (oldest == null || latest == null) {
            return "Forecast. There is no asset history yet.";
        }
        if (days <= 0) {
            return "Forecast. Only one snapshot is available, so this repeats the latest amount.";
        }
        return "Forecast. Adds the average yearly change from " + FORECAST_DATE.format(oldest)
                + " to " + FORECAST_DATE.format(latest)
                + " onto the latest amount. Average yearly change is (latest minus oldest) divided by the years between those dates. "
                + "The number in parentheses is that average yearly change. Total and Money Ready are calculated separately. "
                + "Money Ready is total minus 401(k), Serda retirement, and 529 savings.";
    }

    private static Asset closestTo(List<Asset> assets, LocalDate target) {
        Asset best = assets.get(0);
        long bestDistance = Long.MAX_VALUE;
        for (Asset asset : assets) {
            long distance = Math.abs(ChronoUnit.DAYS.between(toLocalDate(asset.getDate()), target));
            if (distance < bestDistance) {
                best = asset;
                bestDistance = distance;
            }
        }
        return best;
    }

    static LocalDate toLocalDate(Date date) {
        if (date instanceof java.sql.Date && !(date instanceof java.sql.Timestamp)) {
            return ((java.sql.Date) date).toLocalDate();
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    public long getPastYearTotalChange() {
        return pastYearTotalChange;
    }

    public long getPastYearReadyChange() {
        return pastYearReadyChange;
    }

    public long getNextYearTotal() {
        return nextYearTotal;
    }

    public long getNextYearReady() {
        return nextYearReady;
    }

    public long getNextYearTotalChange() {
        return nextYearTotalChange;
    }

    public long getNextYearReadyChange() {
        return nextYearReadyChange;
    }

    public String getForecastExplanation() {
        return forecastExplanation;
    }

    public String formatChange(long value) {
        if (value >= 0) {
            return "+$" + value;
        }
        return "-$" + (-value);
    }

    public String formatMoney(long value) {
        return "$" + value;
    }
}
