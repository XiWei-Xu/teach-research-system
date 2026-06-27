package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.service.IFalldownLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 报警器定位：给「报警器地图」「地图模式」提供点位数据（falldown_location）。
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/device/location")
public class LocationController extends TeachBaseController {

    private final IFalldownLocationService falldownLocationService;

    /** 全部点位（地图标点 / 热力图用） */
    @GetMapping("/list")
    public AjaxResult list() {
        return success(falldownLocationService.listAll());
    }

}
