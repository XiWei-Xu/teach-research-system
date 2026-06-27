package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.service.IResearchCreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 科研业绩点：从论文 + 项目自动汇总每位科研人员的业绩点排名（无独立数据表）。
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/research/credit")
public class CreditController extends TeachBaseController {

    private final IResearchCreditService researchCreditService;

    /** 业绩点排行榜（可按姓名模糊过滤），直接返回完整排序列表，前端自行分页/展示 */
    @GetMapping("/list")
    public AjaxResult list(@RequestParam(value = "person", required = false) String person) {
        return success(researchCreditService.rank(person));
    }

}
