package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.FalldownDevice;

import java.util.List;

public interface IFalldownDeviceService {

    List<FalldownDevice> findByConditions(
            String deviceCode,
            String model,
            String status,
            Integer pageNum,
            Integer pageSize
    );

    /** 根据主键查询单条 */
    FalldownDevice getById(Long id);

    /** 新增 */
    int add(FalldownDevice device);

    /** 修改 */
    int update(FalldownDevice device);

    /** 根据主键数组批量删除 */
    int deleteByIds(Long[] ids);

    /** 校验设备编号是否唯一（true=唯一可用，false=已存在重复） */
    boolean checkDeviceCodeUnique(String deviceCode, Long excludeId);

}
