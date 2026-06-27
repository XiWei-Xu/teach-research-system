package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ColorDiff;

import java.util.List;

public interface IColorDiffService {

    List<ColorDiff> findByConditions(
            String name,
            Integer pageNum,
            Integer pageSize
    );

    /** 根据主键查询单条 */
    ColorDiff getById(Long id);

    /** 新增 */
    int add(ColorDiff colorDiff);

    /** 修改 */
    int update(ColorDiff colorDiff);

    /** 根据主键数组批量删除 */
    int deleteByIds(Long[] ids);

}
