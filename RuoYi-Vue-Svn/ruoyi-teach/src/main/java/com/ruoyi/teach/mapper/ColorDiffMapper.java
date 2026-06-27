package com.ruoyi.teach.mapper;


import com.ruoyi.teach.domain.entity.ColorDiff;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ColorDiffMapper {

    /** 按条件分页查询（名称模糊） */
    List<ColorDiff> findByConditions(
            @Param("name") String name,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    /** 根据主键查询单条 */
    ColorDiff selectColorDiffById(@Param("id") Long id);

    /** 新增 */
    int insertColorDiff(ColorDiff colorDiff);

    /** 修改 */
    int updateColorDiff(ColorDiff colorDiff);

    /** 根据主键数组批量删除 */
    int deleteColorDiffByIds(@Param("ids") Long[] ids);

}
