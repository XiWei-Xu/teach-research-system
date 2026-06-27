package com.ruoyi.teach.mapper;


import com.ruoyi.teach.domain.entity.FalldownDevice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FalldownDeviceMapper {

    List<FalldownDevice> findByConditions(
            @Param("deviceCode") String deviceCode,
            @Param("model") String model,
            @Param("status") String status,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    /** 根据主键查询单条 */
    FalldownDevice selectFalldownDeviceById(@Param("id") Long id);

    /** 新增 */
    int insertFalldownDevice(FalldownDevice device);

    /** 修改 */
    int updateFalldownDevice(FalldownDevice device);

    /** 根据主键数组批量删除 */
    int deleteFalldownDeviceByIds(@Param("ids") Long[] ids);

    /** 统计指定设备编号的数量（excludeId 不为空时排除自身，用于修改场景） */
    int countByDeviceCode(@Param("deviceCode") String deviceCode, @Param("excludeId") Long excludeId);

}




