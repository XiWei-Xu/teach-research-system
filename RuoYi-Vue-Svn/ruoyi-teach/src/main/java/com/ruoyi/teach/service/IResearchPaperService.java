package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ResearchPaper;

import java.util.List;

public interface IResearchPaperService {

    List<ResearchPaper> findByConditions(
            String title,
            String author,
            String level,
            Integer pageNum,
            Integer pageSize
    );

    /** 查询全部（业绩点统计用） */
    List<ResearchPaper> listAll();

    /** 根据主键查询单条 */
    ResearchPaper getById(Integer id);

    /** 新增 */
    int add(ResearchPaper paper);

    /** 修改 */
    int update(ResearchPaper paper);

    /** 根据主键数组批量删除 */
    int deleteByIds(Long[] ids);

    /** 校验论文编号是否唯一（编号为空时视为可用；true=唯一可用，false=已存在重复） */
    boolean checkCodeUnique(String code, Integer excludeId);

}
