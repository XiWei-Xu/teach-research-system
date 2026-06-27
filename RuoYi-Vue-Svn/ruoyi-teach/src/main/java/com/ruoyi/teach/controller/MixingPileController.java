package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.MixingPile;
import com.ruoyi.teach.service.IMixingPileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/device/jiaobanzhuang")
public class MixingPileController extends TeachBaseController {

    private final IMixingPileService mixingPileService;

    /** 分页列表查询 */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "pileNo", required = false) String pileNo,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                mixingPileService.findByConditions(pileNo, location, status, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    /** 查询单条详情（编辑回显 / 查看用） */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Integer id) {
        return success(mixingPileService.getById(id));
    }

    /** 新增 */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody MixingPile pile) {
        if (!mixingPileService.checkPileNoUnique(pile.getPileNo(), null)) {
            return AjaxResult.error(400, "桩号已存在，请勿重复");
        }
        return toAjax(mixingPileService.add(pile));
    }

    /** 修改 */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody MixingPile pile) {
        if (!mixingPileService.checkPileNoUnique(pile.getPileNo(), pile.getId())) {
            return AjaxResult.error(400, "桩号已存在，请勿重复");
        }
        return toAjax(mixingPileService.update(pile));
    }

    /** 删除（前端传主键数组） */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long[] ids) {
        return toAjax(mixingPileService.deleteByIds(ids));
    }

}
