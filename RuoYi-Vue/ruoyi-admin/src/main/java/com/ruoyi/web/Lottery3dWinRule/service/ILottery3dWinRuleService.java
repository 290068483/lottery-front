package com.ruoyi.web.Lottery3dWinRule.service;

import java.util.List;
import com.ruoyi.web.Lottery3dWinRule.domain.Lottery3dWinRule;

/**
 * 福彩3D中奖规则Service接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ILottery3dWinRuleService 
{
    /**
     * 查询福彩3D中奖规则
     * 
     * @param id 福彩3D中奖规则主键
     * @return 福彩3D中奖规则
     */
    public Lottery3dWinRule selectLottery3dWinRuleById(Long id);

    /**
     * 查询福彩3D中奖规则列表
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 福彩3D中奖规则集合
     */
    public List<Lottery3dWinRule> selectLottery3dWinRuleList(Lottery3dWinRule lottery3dWinRule);

    /**
     * 新增福彩3D中奖规则
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 结果
     */
    public int insertLottery3dWinRule(Lottery3dWinRule lottery3dWinRule);

    /**
     * 修改福彩3D中奖规则
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 结果
     */
    public int updateLottery3dWinRule(Lottery3dWinRule lottery3dWinRule);

    /**
     * 批量删除福彩3D中奖规则
     * 
     * @param ids 需要删除的福彩3D中奖规则主键集合
     * @return 结果
     */
    public int deleteLottery3dWinRuleByIds(Long[] ids);

    /**
     * 删除福彩3D中奖规则信息
     * 
     * @param id 福彩3D中奖规则主键
     * @return 结果
     */
    public int deleteLottery3dWinRuleById(Long id);
}
