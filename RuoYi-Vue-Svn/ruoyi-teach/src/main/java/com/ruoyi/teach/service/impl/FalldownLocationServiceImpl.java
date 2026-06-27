package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.FalldownLocation;
import com.ruoyi.teach.mapper.FalldownLocationMapper;
import com.ruoyi.teach.service.IFalldownLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FalldownLocationServiceImpl implements IFalldownLocationService {

    private final FalldownLocationMapper falldownLocationMapper;

    @Override
    public List<FalldownLocation> listAll() {
        return falldownLocationMapper.selectAll();
    }
}
