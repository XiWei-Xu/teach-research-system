package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.MixingPile;

import java.util.List;

public interface IMixingPileService {

    List<MixingPile> findByConditions(
            String pileNo,
            String location,
            String status,
            Integer pageNum,
            Integer pageSize
    );

    /** 根据主键查询单条 */
    MixingPile getById(Integer id);

    /** 新增 */
    int add(MixingPile pile);

    /** 修改 */
    int update(MixingPile pile);

    /** 根据主键数组批量删除 */
    int deleteByIds(Long[] ids);

    /** 校验桩号是否唯一（true=唯一可用，false=已存在重复） */
    boolean checkPileNoUnique(String pileNo, Integer excludeId);

}
