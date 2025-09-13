package com.ruoyi.web.DltWinRule.mapper;

import java.util.List;
import com.ruoyi.web.DltWinRule.domain.DltWinRule;

/**
 * 大乐透中奖规则Mapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface DltWinRuleMapper 
{
    /**
     * 查询大乐透中奖规则
     * 
     * @param id 大乐透中奖规则主键
     * @return 大乐透中奖规则
     */
    public DltWinRule selectDltWinRuleById(Long id);

    /**
     * 查询大乐透中奖规则列表
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 大乐透中奖规则集合
     */
    public List<DltWinRule> selectDltWinRuleList(DltWinRule dltWinRule);

    /**
     * 新增大乐透中奖规则
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 结果
     */
    public int insertDltWinRule(DltWinRule dltWinRule);

    /**
     * 修改大乐透中奖规则
     * 
     * @param dltWinRule 大乐透中奖规则
     * @return 结果
     */
    public int updateDltWinRule(DltWinRule dltWinRule);

    /**
     * 删除大乐透中奖规则
     * 
     * @param id 大乐透中奖规则主键
     * @return 结果
     */
    public int deleteDltWinRuleById(Long id);

    /**
     * 批量删除大乐透中奖规则
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDltWinRuleByIds(Long[] ids);
}
