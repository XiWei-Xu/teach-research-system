package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TeachProjectInfoMapper {

    /** 按条件分页查询（项目名称/负责人模糊，状态精确） */
    List<TeachProjectInfo> findByConditions(
            @Param("prjName") String prjName,
            @Param("manager") String manager,
            @Param("prjStatus") String prjStatus,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    /** 查询全部（业绩点统计用，不分页） */
    List<TeachProjectInfo> selectAll();

    /** 根据主键查询单条（编辑回显用） */
    TeachProjectInfo selectProjectById(@Param("id") Integer id);

    /** 新增 */
    int insertProject(TeachProjectInfo project);

    /** 修改 */
    int updateProject(TeachProjectInfo project);

    /** 根据主键数组批量删除 */
    int deleteProjectByIds(@Param("ids") Long[] ids);

    /** 统计指定项目编号的数量（excludeId 不为空时排除自身，用于修改场景的唯一校验） */
    int countByPrjCode(@Param("prjCode") String prjCode, @Param("excludeId") Integer excludeId);

}
