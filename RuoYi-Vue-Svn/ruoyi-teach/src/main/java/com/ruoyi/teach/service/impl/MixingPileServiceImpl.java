package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.MixingPile;
import com.ruoyi.teach.mapper.MixingPileMapper;
import com.ruoyi.teach.service.IMixingPileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MixingPileServiceImpl implements IMixingPileService {

    private final MixingPileMapper mixingPileMapper;

    @Override
    public List<MixingPile> findByConditions(String pileNo, String location, String status, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return mixingPileMapper.findByConditions(pileNo, location, status, pageNum, pageSize);
    }

    @Override
    public MixingPile getById(Integer id) {
        return mixingPileMapper.selectPileById(id);
    }

    @Override
    public int add(MixingPile pile) {
        pile.setCreateTime(new Date());
        return mixingPileMapper.insertPile(pile);
    }

    @Override
    public int update(MixingPile pile) {
        pile.setUpdateTime(new Date());
        return mixingPileMapper.updatePile(pile);
    }

    @Override
    public int deleteByIds(Long[] ids) {
        return mixingPileMapper.deletePileByIds(ids);
    }

    @Override
    public boolean checkPileNoUnique(String pileNo, Integer excludeId) {
        if (pileNo == null || pileNo.trim().isEmpty()) {
            return true;
        }
        return mixingPileMapper.countByPileNo(pileNo, excludeId) == 0;
    }
}
