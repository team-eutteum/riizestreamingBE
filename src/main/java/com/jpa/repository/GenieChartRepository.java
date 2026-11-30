package com.jpa.repository;

import com.jpa.entity.GenieChart;
import com.jpa.entity.chartType.GenieChartType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenieChartRepository extends JpaRepository<GenieChart, Integer>, GenieChartRepositoryCustom {


}
