package com.ruoyi.web.ssq_order.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * ${subTable.functionName}对象 ssq_win_record
 * 
 * @author YY
 * @date 2025-09-13
 */
public class SsqWinRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 中奖记录ID（主键） */
    private Long id;

    /** 订单号（关联ssq_order表） */
    @Excel(name = "订单号", readConverterExp = "关=联ssq_order表")
    private String orderId;

    /** 投注ID（关联ssq_bet表） */
    @Excel(name = "投注ID", readConverterExp = "关=联ssq_bet表")
    private Long betId;

    /** 期数ID（关联ssq_period表） */
    @Excel(name = "期数ID", readConverterExp = "关=联ssq_period表")
    private Long periodId;

    /** 中奖等级（关联ssq_win_rule表的level） */
    @Excel(name = "中奖等级", readConverterExp = "关=联ssq_win_rule表的level")
    private Long winLevel;

    /** 红球命中数量 */
    @Excel(name = "红球命中数量")
    private Long redHitCount;

    /** 蓝球命中数量 */
    @Excel(name = "蓝球命中数量")
    private Long blueHitCount;

    /** 单注中奖金额 */
    @Excel(name = "单注中奖金额")
    private BigDecimal singleWinAmount;

    /** 总中奖金额（单注金额×倍数） */
    @Excel(name = "总中奖金额", readConverterExp = "单=注金额×倍数")
    private BigDecimal totalWinAmount;

    /** 订单号（主键，如"SSQ20250912123456"） */
    @Excel(name = "订单号", readConverterExp = "主=键，如"SSQ20250912123456"")
    private String orderId;

    /** 投注记录ID（主键） */
    @Excel(name = "投注记录ID", readConverterExp = "主=键")
    private Long betId;

    /** 期数记录ID（主键） */
    @Excel(name = "期数记录ID", readConverterExp = "主=键")
    private Long periodId;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setBetId(Long betId) 
    {
        this.betId = betId;
    }

    public Long getBetId() 
    {
        return betId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setWinLevel(Long winLevel) 
    {
        this.winLevel = winLevel;
    }

    public Long getWinLevel() 
    {
        return winLevel;
    }
    public void setRedHitCount(Long redHitCount) 
    {
        this.redHitCount = redHitCount;
    }

    public Long getRedHitCount() 
    {
        return redHitCount;
    }
    public void setBlueHitCount(Long blueHitCount) 
    {
        this.blueHitCount = blueHitCount;
    }

    public Long getBlueHitCount() 
    {
        return blueHitCount;
    }
    public void setSingleWinAmount(BigDecimal singleWinAmount) 
    {
        this.singleWinAmount = singleWinAmount;
    }

    public BigDecimal getSingleWinAmount() 
    {
        return singleWinAmount;
    }
    public void setTotalWinAmount(BigDecimal totalWinAmount) 
    {
        this.totalWinAmount = totalWinAmount;
    }

    public BigDecimal getTotalWinAmount() 
    {
        return totalWinAmount;
    }
    public void setOrderId(String orderId) 
    {
        this.orderId = orderId;
    }

    public String getOrderId() 
    {
        return orderId;
    }
    public void setBetId(Long betId) 
    {
        this.betId = betId;
    }

    public Long getBetId() 
    {
        return betId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("betId", getBetId())
            .append("periodId", getPeriodId())
            .append("winLevel", getWinLevel())
            .append("redHitCount", getRedHitCount())
            .append("blueHitCount", getBlueHitCount())
            .append("singleWinAmount", getSingleWinAmount())
            .append("totalWinAmount", getTotalWinAmount())
            .append("createTime", getCreateTime())
            .append("orderId", getOrderId())
            .append("betId", getBetId())
            .append("periodId", getPeriodId())
            .toString();
    }
}
