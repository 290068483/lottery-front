package com.ruoyi.web.Lottery3dWinRule.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.Lottery3dWinRule.mapper.Lottery3dWinRuleMapper;
import com.ruoyi.web.Lottery3dWinRule.domain.Lottery3dWinRule;
import com.ruoyi.web.Lottery3dWinRule.service.ILottery3dWinRuleService;

/**
 * 福彩3D中奖规则Service业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class Lottery3dWinRuleServiceImpl implements ILottery3dWinRuleService 
{
    @Autowired
    private Lottery3dWinRuleMapper lottery3dWinRuleMapper;

    /**
     * 查询福彩3D中奖规则
     * 
     * @param id 福彩3D中奖规则主键
     * @return 福彩3D中奖规则
     */
    @Override
    public Lottery3dWinRule selectLottery3dWinRuleById(Long id)
    {
        return lottery3dWinRuleMapper.selectLottery3dWinRuleById(id);
    }

    /**
     * 查询福彩3D中奖规则列表
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 福彩3D中奖规则
     */
    @Override
    public List<Lottery3dWinRule> selectLottery3dWinRuleList(Lottery3dWinRule lottery3dWinRule)
    {
        return lottery3dWinRuleMapper.selectLottery3dWinRuleList(lottery3dWinRule);
    }

    /**
     * 新增福彩3D中奖规则
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 结果
     */
    @Override
    public int insertLottery3dWinRule(Lottery3dWinRule lottery3dWinRule)
    {
        lottery3dWinRule.setCreateTime(DateUtils.getNowDate());
        return lottery3dWinRuleMapper.insertLottery3dWinRule(lottery3dWinRule);
    }

    /**
     * 修改福彩3D中奖规则
     * 
     * @param lottery3dWinRule 福彩3D中奖规则
     * @return 结果
     */
    @Override
    public int updateLottery3dWinRule(Lottery3dWinRule lottery3dWinRule)
    {
        lottery3dWinRule.setUpdateTime(DateUtils.getNowDate());
        return lottery3dWinRuleMapper.updateLottery3dWinRule(lottery3dWinRule);
    }

    /**
     * 批量删除福彩3D中奖规则
     * 
     * @param ids 需要删除的福彩3D中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteLottery3dWinRuleByIds(Long[] ids)
    {
        return lottery3dWinRuleMapper.deleteLottery3dWinRuleByIds(ids);
    }

    /**
     * 删除福彩3D中奖规则信息
     * 
     * @param id 福彩3D中奖规则主键
     * @return 结果
     */
    @Override
    public int deleteLottery3dWinRuleById(Long id)
    {
        return lottery3dWinRuleMapper.deleteLottery3dWinRuleById(id);
    }
}
