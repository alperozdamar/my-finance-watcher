package com.alper.finance.dao;

import com.alper.finance.entity.HouseholdSetting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HouseholdSettingRepository extends JpaRepository<HouseholdSetting, Integer> {
}
