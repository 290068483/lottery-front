package com.ruoyi.web.ssq_win_rule.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.ssq_win_rule.mapper.SsqWinRuleMapper;
import com.ruoyi.web.ssq_win_rule.domain.SsqWinRule;
import com.ruoyi.web.ssq_win_rule.service.ISsqWinRuleService;

/**
 * 双色球中奖规则Service业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class SsqWinRuleServiceImpl implements ISsqWinRuleService 
{
    @Autowired
    private SsqWinRuleMapper ssqWinRuleMapper;

    /**
     * 查询双色球中奖规则
     * 
     * @param id 双色球中奖规则主键
     * @return 双色球中奖规则
     */
    @Override
    public SsqWinRule selectSsqWinRuleById(Long id)
    {
        return ssqWinRuleMapper.selectSsqWinRuleById(id);
    }

    /**
     * 查询双色球中奖规则列表
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 双色球中奖规则
     */
    @Override
    public List<SsqWinRule> selectSsqWinRuleList(SsqWinRule ssqWinRule)
    {
        return ssqWinRuleMapper.selectSsqWinRuleList(ssqWinRule);
    }

    /**
     * 新增双色球中奖规则
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 结果
     */
    @Override
    public int insertSsqWinRule(SsqWinRule ssqWinRule)
    {
        ssqWinRule.setCreateTime(DateUtils.getNowDate());
        return ssqWinRuleMapper.insertSsqWinRule(ssqWinRule);
    }

    /**
     * 修改双色球中奖规则
     * 
     * @param ssqWinRule 双色球中奖规则
     * @return 结果
     */
    @Override
    public int updateSsqWinRule(SsqWinRule ssqWinRule)
    {
        ssqWinRule.setUpdateTime(DateUtils.getNowDate());
        return ssqWinRuleMapper.updateSsqWinRule(ssqWinRule);
    }

    /**
     * 批量删除双色球中奖规则
     * 
     * @param ids 需要删除的双色球中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteSsqWinRuleByIds(Long[] ids)
    {
        return ssqWinRuleMapper.deleteSsqWinRuleByIds(ids);
    }

    /**
     * 删除双色球中奖规则信息
     * 
     * @param id 双色球中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteSsqWinRuleById(Long id)
    {
        return ssqWinRuleMapper.deleteSsqWinRuleById(id);
    }
}
