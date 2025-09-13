package com.ruoyi.web.DltWinRule.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.DltWinRule.mapper.DltWinRuleMapper;
import com.ruoyi.web.DltWinRule.domain.DltWinRule;
import com.ruoyi.web.DltWinRule.service.IDltWinRuleService;

/**
 * 大乐透中奖规则Service业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class DltWinRuleServiceImpl implements IDltWinRuleService 
{
    @Autowired
    private DltWinRuleMapper dltWinRuleMapper;

    /**
     * 查询大乐透中奖规则
     * 
     * @param id 大乐透中奖规则主键
     * @return 大乐透中奖规则
     */
    @Override
    public DltWinRule selectDltWinRuleById(Long id)
    {
        return dltWinRuleMapper.selectDltWinRuleById(id);
    }

    /**
     * 查询大乐透中奖规则列表
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 大乐透中奖规则
     */
    @Override
    public List<DltWinRule> selectDltWinRuleList(DltWinRule dltWinRule)
    {
        return dltWinRuleMapper.selectDltWinRuleList(dltWinRule);
    }

    /**
     * 新增大乐透中奖规则
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 结果
     */
    @Override
    public int insertDltWinRule(DltWinRule dltWinRule)
    {
        dltWinRule.setCreateTime(DateUtils.getNowDate());
        return dltWinRuleMapper.insertDltWinRule(dltWinRule);
    }

    /**
     * 修改大乐透中奖规则
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 结果
     */
    @Override
    public int updateDltWinRule(DltWinRule dltWinRule)
    {
        dltWinRule.setUpdateTime(DateUtils.getNowDate());
        return dltWinRuleMapper.updateDltWinRule(dltWinRule);
    }

    /**
     * 批量删除大乐透中奖规则
     * 
     * @param ids 需要删除的大乐透中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteDltWinRuleByIds(Long[] ids)
    {
        return dltWinRuleMapper.deleteDltWinRuleByIds(ids);
    }

    /**
     * 删除大乐透中奖规则信息
     * 
     * @param id 大乐透中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteDltWinRuleById(Long id)
    {
        return dltWinRuleMapper.deleteDltWinRuleById(id);
    }
}
