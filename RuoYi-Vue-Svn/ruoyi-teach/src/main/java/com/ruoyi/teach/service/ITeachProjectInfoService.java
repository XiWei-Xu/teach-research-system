package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;

import java.util.List;

public interface ITeachProjectInfoService {

    List<TeachProjectInfo> findByConditions(
            String prjName,
            String manager,
            String prjStatus,
            Integer pageNum,
            Integer pageSize
    );

    /** 根据主键查询单条 */
    TeachProjectInfo getById(Integer id);

    /** 新增 */
    int add(TeachProjectInfo project);

    /** 修改 */
    int update(TeachProjectInfo project);

    /** 根据主键数组批量删除 */
    int deleteByIds(Long[] ids);

    /** 校验项目编号是否唯一（true=唯一可用，false=已存在重复） */
    boolean checkPrjCodeUnique(String prjCode, Integer excludeId);

}
