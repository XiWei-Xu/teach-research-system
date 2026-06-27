package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.FalldownLocation;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FalldownLocationMapper {

    /** 查询全部有经纬度的报警器点位（地图用） */
    List<FalldownLocation> selectAll();

}
