package com.ruoyi.web.order.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * order对象 lottery_3d_order
 * 
 * @author YY
 * @date 2025-09-13
 */
public class Lottery3dOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 订单号（主键，如"3D20250912123456"） */
    private String id;

    /** 用户ID（关联user表） */
    @Excel(name = "用户ID", readConverterExp = "关=联user表")
    private Long userId;

    /** 投注站ID（关联lottery_station表） */
    @Excel(name = "投注站ID", readConverterExp = "关=联lottery_station表")
    private Long stationId;

    /** 期数ID（关联lottery_3d_period表） */
    @Excel(name = "期数ID", readConverterExp = "关=联lottery_3d_period表")
    private Long periodId;

    /** 总注数 */
    @Excel(name = "总注数")
    private Long totalBetCount;

    /** 总倍数（各注倍数之和） */
    @Excel(name = "总倍数", readConverterExp = "各=注倍数之和")
    private Long totalMultiple;

    /** 订单总金额 */
    @Excel(name = "订单总金额")
    private BigDecimal totalAmount;

    /** 订单状态（0-待支付，1-已支付，2-已出票，3-已开奖未中奖，4-已开奖已中奖） */
    @Excel(name = "订单状态", readConverterExp = "0=-待支付，1-已支付，2-已出票，3-已开奖未中奖，4-已开奖已中奖")
    private Long status;

    /** 中奖总金额（未中奖为0） */
    @Excel(name = "中奖总金额", readConverterExp = "未=中奖为0")
    private BigDecimal winAmount;

    /** 支付时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "支付时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date payTime;

    /** 出票时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出票时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ticketTime;

    /** 开奖结果同步时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开奖结果同步时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date drawTime;

    /** 用户ID（主键） */
    @Excel(name = "用户ID", readConverterExp = "主=键")
    private Long userId;

    /** 福彩3D订单与选号关联信息 */
    private List<Lottery3dOrderSelection> lottery3dOrderSelectionList;

    public void setId(String id) 
    {
        this.id = id;
    }

    public String getId() 
    {
        return id;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setStationId(Long stationId) 
    {
        this.stationId = stationId;
    }

    public Long getStationId() 
    {
        return stationId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setTotalBetCount(Long totalBetCount) 
    {
        this.totalBetCount = totalBetCount;
    }

    public Long getTotalBetCount() 
    {
        return totalBetCount;
    }
    public void setTotalMultiple(Long totalMultiple) 
    {
        this.totalMultiple = totalMultiple;
    }

    public Long getTotalMultiple() 
    {
        return totalMultiple;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }
    public void setWinAmount(BigDecimal winAmount) 
    {
        this.winAmount = winAmount;
    }

    public BigDecimal getWinAmount() 
    {
        return winAmount;
    }
    public void setPayTime(Date payTime) 
    {
        this.payTime = payTime;
    }

    public Date getPayTime() 
    {
        return payTime;
    }
    public void setTicketTime(Date ticketTime) 
    {
        this.ticketTime = ticketTime;
    }

    public Date getTicketTime() 
    {
        return ticketTime;
    }
    public void setDrawTime(Date drawTime) 
    {
        this.drawTime = drawTime;
    }

    public Date getDrawTime() 
    {
        return drawTime;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public List<Lottery3dOrderSelection> getLottery3dOrderSelectionList()
    {
        return lottery3dOrderSelectionList;
    }

    public void setLottery3dOrderSelectionList(List<Lottery3dOrderSelection> lottery3dOrderSelectionList)
    {
        this.lottery3dOrderSelectionList = lottery3dOrderSelectionList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("stationId", getStationId())
            .append("periodId", getPeriodId())
            .append("totalBetCount", getTotalBetCount())
            .append("totalMultiple", getTotalMultiple())
            .append("totalAmount", getTotalAmount())
            .append("status", getStatus())
            .append("winAmount", getWinAmount())
            .append("payTime", getPayTime())
            .append("ticketTime", getTicketTime())
            .append("drawTime", getDrawTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("userId", getUserId())
            .append("lottery3dOrderSelectionList", getLottery3dOrderSelectionList())
            .toString();
    }
}
