package com.ruoyi.web.station.service;

import java.util.List;
import com.ruoyi.web.station.domain.LotteryStation;

/**
 * 彩票投注站信息Service接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ILotteryStationService 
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
     * 批量删除彩票投注站信息
     * 
     * @param ids 需要删除的彩票投注站信息主键集合
     * @return 结果
     */
    public int deleteLotteryStationByIds(Long[] ids);

    /**
     * 删除彩票投注站信息信息
     * 
     * @param id 彩票投注站信息主键
     * @return 结果
     */
    public int deleteLotteryStationById(Long id);
}
