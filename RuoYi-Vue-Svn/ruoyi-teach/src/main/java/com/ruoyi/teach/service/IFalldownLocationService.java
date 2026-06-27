package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.FalldownLocation;

import java.util.List;

public interface IFalldownLocationService {

    /** 查询全部报警器点位（地图用） */
    List<FalldownLocation> listAll();

}
