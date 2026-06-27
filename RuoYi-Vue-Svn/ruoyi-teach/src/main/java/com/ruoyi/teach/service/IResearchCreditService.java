package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.dto.vo.ResearchCreditVo;

import java.util.List;

public interface IResearchCreditService {

    /**
     * 计算科研业绩点排行：从论文（按作者）和项目（按负责人）汇总每个人的业绩点，
     * 可选按姓名模糊过滤，结果按总业绩点降序并填充名次。
     */
    List<ResearchCreditVo> rank(String person);

}
