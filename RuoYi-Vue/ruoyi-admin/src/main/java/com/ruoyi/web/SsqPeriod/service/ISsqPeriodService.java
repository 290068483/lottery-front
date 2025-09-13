package com.ruoyi.web.SsqPeriod.service;

import java.util.List;
import com.ruoyi.web.SsqPeriod.domain.SsqPeriod;

/**
 * SsqPeriodService接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ISsqPeriodService 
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
     * 批量删除SsqPeriod
     * 
     * @param ids 需要删除的SsqPeriod主键集合
     * @return 结果
     */
    public int deleteSsqPeriodByIds(Long[] ids);

    /**
     * 删除SsqPeriod信息
     * 
     * @param id SsqPeriod主键
     * @return 结果
     */
    public int deleteSsqPeriodById(Long id);
}
