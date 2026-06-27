package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.ResearchPaper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ResearchPaperMapper {

    /** 按条件分页查询（标题/作者模糊，级别精确） */
    List<ResearchPaper> findByConditions(
            @Param("title") String title,
            @Param("author") String author,
            @Param("level") String level,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    /** 查询全部（业绩点统计用，不分页） */
    List<ResearchPaper> selectAll();

    /** 根据主键查询单条（编辑回显用） */
    ResearchPaper selectPaperById(@Param("id") Integer id);

    /** 新增 */
    int insertPaper(ResearchPaper paper);

    /** 修改 */
    int updatePaper(ResearchPaper paper);

    /** 根据主键数组批量删除 */
    int deletePaperByIds(@Param("ids") Long[] ids);

    /** 统计指定论文编号的数量（excludeId 不为空时排除自身，用于修改场景的唯一校验） */
    int countByCode(@Param("code") String code, @Param("excludeId") Integer excludeId);

}
