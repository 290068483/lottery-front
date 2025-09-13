package com.ruoyi.web.ssq_win_rule.mapper;

import java.util.List;
import com.ruoyi.web.ssq_win_rule.domain.SsqWinRule;

/**
 * 双色球中奖规则Mapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface SsqWinRuleMapper 
{
    /**
     * 查询双色球中奖规则
     * 
     * @param id 双色球中奖规则主键
     * @return 双色球中奖规则
     */
    public SsqWinRule selectSsqWinRuleById(Long id);

    /**
     * 查询双色球中奖规则列表
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 双色球中奖规则集合
     */
    public List<SsqWinRule> selectSsqWinRuleList(SsqWinRule ssqWinRule);

    /**
     * 新增双色球中奖规则
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 结果
     */
    public int insertSsqWinRule(SsqWinRule ssqWinRule);

    /**
     * 修改双色球中奖规则
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 结果
     */
    public int updateSsqWinRule(SsqWinRule ssqWinRule);

    /**
     * 删除双色球中奖规则
     * 
     * @param id 双色球中奖规则主键
     * @return 结果
     */
    public int deleteSsqWinRuleById(Long id);

    /**
     * 批量删除双色球中奖规则
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSsqWinRuleByIds(Long[] ids);
}
