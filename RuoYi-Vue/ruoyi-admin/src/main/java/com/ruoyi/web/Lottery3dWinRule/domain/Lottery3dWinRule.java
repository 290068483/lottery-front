package com.ruoyi.web.Lottery3dWinRule.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D中奖规则对象 lottery_3d_win_rule
 * 
 * @author YY
 * @date 2025-09-13
 */
public class Lottery3dWinRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID（主键） */
    private Long id;

    /** 投注类型（直选/组选三/组选六） */
    @Excel(name = "投注类型", readConverterExp = "直=选/组选三/组选六")
    private String betType;

    /** 命中条件描述（如"百位、十位、个位完全匹配"） */
    @Excel(name = "命中条件描述", readConverterExp = "如="百位、十位、个位完全匹配"")
    private String hitCondition;

    /** 百位是否需要命中（1-是，0-否） */
    @Excel(name = "百位是否需要命中", readConverterExp = "1=-是，0-否")
    private Long hundredHit;

    /** 十位是否需要命中（1-是，0-否） */
    @Excel(name = "十位是否需要命中", readConverterExp = "1=-是，0-否")
    private Long tenHit;

    /** 个位是否需要命中（1-是，0-否） */
    @Excel(name = "个位是否需要命中", readConverterExp = "1=-是，0-否")
    private Long unitHit;

    /** 是否组选（1-是，0-否） */
    @Excel(name = "是否组选", readConverterExp = "1=-是，0-否")
    private Long isGroup;

    /** 单注固定奖金金额 */
    @Excel(name = "单注固定奖金金额")
    private BigDecimal fixedAmount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBetType(String betType) 
    {
        this.betType = betType;
    }

    public String getBetType() 
    {
        return betType;
    }
    public void setHitCondition(String hitCondition) 
    {
        this.hitCondition = hitCondition;
    }

    public String getHitCondition() 
    {
        return hitCondition;
    }
    public void setHundredHit(Long hundredHit) 
    {
        this.hundredHit = hundredHit;
    }

    public Long getHundredHit() 
    {
        return hundredHit;
    }
    public void setTenHit(Long tenHit) 
    {
        this.tenHit = tenHit;
    }

    public Long getTenHit() 
    {
        return tenHit;
    }
    public void setUnitHit(Long unitHit) 
    {
        this.unitHit = unitHit;
    }

    public Long getUnitHit() 
    {
        return unitHit;
    }
    public void setIsGroup(Long isGroup) 
    {
        this.isGroup = isGroup;
    }

    public Long getIsGroup() 
    {
        return isGroup;
    }
    public void setFixedAmount(BigDecimal fixedAmount) 
    {
        this.fixedAmount = fixedAmount;
    }

    public BigDecimal getFixedAmount() 
    {
        return fixedAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("betType", getBetType())
            .append("hitCondition", getHitCondition())
            .append("hundredHit", getHundredHit())
            .append("tenHit", getTenHit())
            .append("unitHit", getUnitHit())
            .append("isGroup", getIsGroup())
            .append("fixedAmount", getFixedAmount())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
