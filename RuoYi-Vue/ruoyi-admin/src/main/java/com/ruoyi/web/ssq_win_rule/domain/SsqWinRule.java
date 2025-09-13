package com.ruoyi.web.ssq_win_rule.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 双色球中奖规则对象 ssq_win_rule
 * 
 * @author YY
 * @date 2025-09-13
 */
public class SsqWinRule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 规则ID（主键） */
    private Long id;

    /** 中奖等级（1-一等奖，2-二等奖...6-六等奖） */
    @Excel(name = "中奖等级", readConverterExp = "1=-一等奖，2-二等奖...6-六等奖")
    private Long level;

    /** 红球最小命中数 */
    @Excel(name = "红球最小命中数")
    private Long redHitMin;

    /** 红球最大命中数 */
    @Excel(name = "红球最大命中数")
    private Long redHitMax;

    /** 蓝球最小命中数 */
    @Excel(name = "蓝球最小命中数")
    private Long blueHitMin;

    /** 蓝球最大命中数 */
    @Excel(name = "蓝球最大命中数")
    private Long blueHitMax;

    /** 是否固定奖金（1-固定，0-浮动） */
    @Excel(name = "是否固定奖金", readConverterExp = "1=-固定，0-浮动")
    private Long isFixed;

    /** 固定奖金金额（is_fixed=1时有效） */
    @Excel(name = "固定奖金金额", readConverterExp = "i=s_fixed=1时有效")
    private BigDecimal fixedAmount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setLevel(Long level) 
    {
        this.level = level;
    }

    public Long getLevel() 
    {
        return level;
    }
    public void setRedHitMin(Long redHitMin) 
    {
        this.redHitMin = redHitMin;
    }

    public Long getRedHitMin() 
    {
        return redHitMin;
    }
    public void setRedHitMax(Long redHitMax) 
    {
        this.redHitMax = redHitMax;
    }

    public Long getRedHitMax() 
    {
        return redHitMax;
    }
    public void setBlueHitMin(Long blueHitMin) 
    {
        this.blueHitMin = blueHitMin;
    }

    public Long getBlueHitMin() 
    {
        return blueHitMin;
    }
    public void setBlueHitMax(Long blueHitMax) 
    {
        this.blueHitMax = blueHitMax;
    }

    public Long getBlueHitMax() 
    {
        return blueHitMax;
    }
    public void setIsFixed(Long isFixed) 
    {
        this.isFixed = isFixed;
    }

    public Long getIsFixed() 
    {
        return isFixed;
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
            .append("level", getLevel())
            .append("redHitMin", getRedHitMin())
            .append("redHitMax", getRedHitMax())
            .append("blueHitMin", getBlueHitMin())
            .append("blueHitMax", getBlueHitMax())
            .append("isFixed", getIsFixed())
            .append("fixedAmount", getFixedAmount())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
