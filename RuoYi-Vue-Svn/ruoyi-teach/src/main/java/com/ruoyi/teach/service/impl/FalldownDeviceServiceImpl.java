package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.FalldownDevice;
import com.ruoyi.teach.mapper.FalldownDeviceMapper;
import com.ruoyi.teach.service.IFalldownDeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FalldownDeviceServiceImpl implements IFalldownDeviceService {

    private final FalldownDeviceMapper falldownDeviceMapper;

    @Override
    public List<FalldownDevice> findByConditions(String deviceCode, String model, String status, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return falldownDeviceMapper.findByConditions(deviceCode, model, status, pageNum, pageSize);
    }

    @Override
    public FalldownDevice getById(Long id) {
        return falldownDeviceMapper.selectFalldownDeviceById(id);
    }

    @Override
    public int add(FalldownDevice device) {
        device.setCreateTime(new Date());
        return falldownDeviceMapper.insertFalldownDevice(device);
    }

    @Override
    public int update(FalldownDevice device) {
        device.setUpdateTime(new Date());
        return falldownDeviceMapper.updateFalldownDevice(device);
    }

    @Override
    public int deleteByIds(Long[] ids) {
        return falldownDeviceMapper.deleteFalldownDeviceByIds(ids);
    }

    @Override
    public boolean checkDeviceCodeUnique(String deviceCode, Long excludeId) {
        return falldownDeviceMapper.countByDeviceCode(deviceCode, excludeId) == 0;
    }
}
