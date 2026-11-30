package com.jpa.repository;

import com.jpa.entity.BugsChart;
import com.jpa.entity.chartType.BugsChartType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BugsChartRepository extends JpaRepository<BugsChart, Integer>, BugsChartRepositoryCustom {


}
