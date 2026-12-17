package com.alper.finance.service;

import com.alper.finance.entity.Asset;
import org.junit.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AssetOutlookTest {

    @Test
    public void pastYearUsesClosestSnapshotAndNextYearAddsAverageYearlyGain() {
        Asset oldest = asset(LocalDate.of(2020, 9, 1), 100000, 0, 0, 0);
        Asset yearAgo = asset(LocalDate.of(2025, 12, 15), 200000, 0, 0, 0);
        Asset latest = asset(LocalDate.of(2026, 12, 15), 260000, 0, 0, 0);

        AssetOutlook outlook = AssetOutlook.from(Arrays.asList(latest, oldest, yearAgo));

        assertEquals(60000, outlook.getPastYearTotalChange());
        assertEquals(60000, outlook.getPastYearReadyChange());
        assertEquals(285453, outlook.getNextYearTotal());
        assertEquals(285453, outlook.getNextYearReady());
        assertEquals(25453, outlook.getNextYearTotalChange());
        assertEquals(25453, outlook.getNextYearReadyChange());
        assertTrue(outlook.getForecastExplanation().contains("Sep 1, 2020"));
        assertTrue(outlook.getForecastExplanation().contains("Dec 15, 2026"));
        assertTrue(outlook.getForecastExplanation().startsWith("Forecast."));
    }

    @Test
    public void moneyReadyExcludesRetirementAndCollegeSavings() {
        Asset latest = asset(LocalDate.of(2026, 12, 15), 244276, 110744, 20850, 3987);
        Asset yearAgo = asset(LocalDate.of(2025, 12, 15), 200000, 100000, 15000, 2000);

        AssetOutlook outlook = AssetOutlook.from(Arrays.asList(latest, yearAgo));

        assertEquals(108695, AssetOutlook.moneyReady(latest));
        assertEquals(44276, outlook.getPastYearTotalChange());
        assertEquals(25695, outlook.getPastYearReadyChange());
    }

    private static Asset asset(LocalDate date, int total, int ret401k, int retSerda, int alp529) {
        Asset asset = new Asset();
        asset.setDate(Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        asset.setTotal(total);
        asset.setRet401k(ret401k);
        asset.setRetSerda(retSerda);
        asset.setAlp529(alp529);
        return asset;
    }
}
