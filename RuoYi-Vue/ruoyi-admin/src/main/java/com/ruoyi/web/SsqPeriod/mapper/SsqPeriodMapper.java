package com.ruoyi.web.SsqPeriod.mapper;

import java.util.List;
import com.ruoyi.web.SsqPeriod.domain.SsqPeriod;
import com.ruoyi.web.SsqPeriod.domain.SsqWinRecord;

/**
 * SsqPeriodMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface SsqPeriodMapper 
{
    /**
     * 查询SsqPeriod
     * 
     * @param id SsqPeriod主键
     * @return SsqPeriod
     */
    public SsqPeriod selectSsqPeriodById(Long id);

    /**
     * 查询SsqPeriod列表
     * 
     * @param ssqPeriod SsqPeriod
     * @return SsqPeriod集合
     */
    public List<SsqPeriod> selectSsqPeriodList(SsqPeriod ssqPeriod);

    /**
     * 新增SsqPeriod
     * 
     * @param ssqPeriod SsqPeriod
     * @return 结果
     */
    public int insertSsqPeriod(SsqPeriod ssqPeriod);

    /**
     * 修改SsqPeriod
     * 
     * @param ssqPeriod SsqPeriod
     * @return 结果
     */
    public int updateSsqPeriod(SsqPeriod ssqPeriod);

    /**
     * 删除SsqPeriod
     * 
     * @param id SsqPeriod主键
     * @return 结果
     */
    public int deleteSsqPeriodById(Long id);

    /**
     * 批量删除SsqPeriod
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSsqPeriodByIds(Long[] ids);

    /**
     * 批量删除${subTable.functionName}
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSsqWinRecordByPeriodIds(Long[] ids);
    
    /**
     * 批量新增${subTable.functionName}
     * 
     * @param ssqWinRecordList ${subTable.functionName}列表
     * @return 结果
     */
    public int batchSsqWinRecord(List<SsqWinRecord> ssqWinRecordList);
    

    /**
     * 通过SsqPeriod主键删除${subTable.functionName}信息
     * 
     * @param id SsqPeriodID
     * @return 结果
     */
    public int deleteSsqWinRecordByPeriodId(Long id);
}
