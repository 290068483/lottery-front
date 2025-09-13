package com.ruoyi.web.station.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.station.domain.StationLotteryRelation;
import com.ruoyi.web.station.mapper.LotteryStationMapper;
import com.ruoyi.web.station.domain.LotteryStation;
import com.ruoyi.web.station.service.ILotteryStationService;

/**
 * 彩票投注站信息Service业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class LotteryStationServiceImpl implements ILotteryStationService 
{
    @Autowired
    private LotteryStationMapper lotteryStationMapper;

    /**
     * 查询彩票投注站信息
     * 
     * @param id 彩票投注站信息主键
     * @return 彩票投注站信息
     */
    @Override
    public LotteryStation selectLotteryStationById(Long id)
    {
        return lotteryStationMapper.selectLotteryStationById(id);
    }

    /**
     * 查询彩票投注站信息列表
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 彩票投注站信息
     */
    @Override
    public List<LotteryStation> selectLotteryStationList(LotteryStation lotteryStation)
    {
        return lotteryStationMapper.selectLotteryStationList(lotteryStation);
    }

    /**
     * 新增彩票投注站信息
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 结果
     */
    @Transactional
    @Override
    public int insertLotteryStation(LotteryStation lotteryStation)
    {
        lotteryStation.setCreateTime(DateUtils.getNowDate());
        int rows = lotteryStationMapper.insertLotteryStation(lotteryStation);
        insertStationLotteryRelation(lotteryStation);
        return rows;
    }

    /**
     * 修改彩票投注站信息
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 结果
     */
    @Transactional
    @Override
    public int updateLotteryStation(LotteryStation lotteryStation)
    {
        lotteryStation.setUpdateTime(DateUtils.getNowDate());
        lotteryStationMapper.deleteStationLotteryRelationByStationId(lotteryStation.getId());
        insertStationLotteryRelation(lotteryStation);
        return lotteryStationMapper.updateLotteryStation(lotteryStation);
    }

    /**
     * 批量删除彩票投注站信息
     * 
     * @param ids 需要删除的彩票投注站信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLotteryStationByIds(Long[] ids)
    {
        lotteryStationMapper.deleteStationLotteryRelationByStationIds(ids);
        return lotteryStationMapper.deleteLotteryStationByIds(ids);
    }

    /**
     * 删除彩票投注站信息信息
     * 
     * @param id 彩票投注站信息主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLotteryStationById(Long id)
    {
        lotteryStationMapper.deleteStationLotteryRelationByStationId(id);
        return lotteryStationMapper.deleteLotteryStationById(id);
    }

    /**
     * 新增站点彩票关联信息
     * 
     * @param lotteryStation 彩票投注站信息对象
     */
    public void insertStationLotteryRelation(LotteryStation lotteryStation)
    {
        List<StationLotteryRelation> stationLotteryRelationList = lotteryStation.getStationLotteryRelationList();
        Long id = lotteryStation.getId();
        if (StringUtils.isNotNull(stationLotteryRelationList))
        {
            List<StationLotteryRelation> list = new ArrayList<StationLotteryRelation>();
            for (StationLotteryRelation stationLotteryRelation : stationLotteryRelationList)
            {
                stationLotteryRelation.setStationId(id);
                list.add(stationLotteryRelation);
            }
            if (list.size() > 0)
            {
                lotteryStationMapper.batchStationLotteryRelation(list);
            }
        }
    }
}
