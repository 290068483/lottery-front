package com.ruoyi.web.station.mapper;

import java.util.List;
import com.ruoyi.web.station.domain.LotteryStation;
import com.ruoyi.web.station.domain.StationLotteryRelation;

/**
 * 彩票投注站信息Mapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface LotteryStationMapper 
{
    /**
     * 查询彩票投注站信息
     * 
     * @param id 彩票投注站信息主键
     * @return 彩票投注站信息
     */
    public LotteryStation selectLotteryStationById(Long id);

    /**
     * 查询彩票投注站信息列表
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 彩票投注站信息集合
     */
    public List<LotteryStation> selectLotteryStationList(LotteryStation lotteryStation);

    /**
     * 新增彩票投注站信息
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 结果
     */
    public int insertLotteryStation(LotteryStation lotteryStation);

    /**
     * 修改彩票投注站信息
     * 
     * @param lotteryStation 彩票投注站信息
     * @return 结果
     */
    public int updateLotteryStation(LotteryStation lotteryStation);

    /**
     * 删除彩票投注站信息
     * 
     * @param id 彩票投注站信息主键
     * @return 结果
     */
    public int deleteLotteryStationById(Long id);

    /**
     * 批量删除彩票投注站信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLotteryStationByIds(Long[] ids);

    /**
     * 批量删除站点彩票关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStationLotteryRelationByStationIds(Long[] ids);
    
    /**
     * 批量新增站点彩票关联
     * 
     * @param stationLotteryRelationList 站点彩票关联列表
     * @return 结果
     */
    public int batchStationLotteryRelation(List<StationLotteryRelation> stationLotteryRelationList);
    

    /**
     * 通过彩票投注站信息主键删除站点彩票关联信息
     * 
     * @param id 彩票投注站信息ID
     * @return 结果
     */
    public int deleteStationLotteryRelationByStationId(Long id);
}
