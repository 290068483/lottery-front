package com.ruoyi.web.lottery3d.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D对象 lottery_3d_period
 * 
 * @author YY
 * @date 2025-09-13
 */
public class Lottery3dPeriod extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 期数记录ID（主键） */
    private Long id;

    /** 期数编码（如"2025289期"，唯一标识一期） */
    @Excel(name = "期数编码", readConverterExp = "如="2025289期"，唯一标识一期")
    private String periodCode;

    /** 销售开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "销售开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startSellTime;

    /** 销售截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "销售截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endSellTime;

    /** 开奖时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开奖时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date drawTime;

    /** 当期奖池金额（单位：元） */
    @Excel(name = "当期奖池金额", readConverterExp = "单=位：元")
    private BigDecimal prizePool;

    /** 状态（0-未开售，1-销售中，2-已截止，3-已开奖） */
    @Excel(name = "状态", readConverterExp = "0=-未开售，1-销售中，2-已截止，3-已开奖")
    private Long status;

    /** $table.subTable.functionName信息 */
    private List<Lottery3dSelection> lottery3dSelectionList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPeriodCode(String periodCode) 
    {
        this.periodCode = periodCode;
    }

    public String getPeriodCode() 
    {
        return periodCode;
    }
    public void setStartSellTime(Date startSellTime) 
    {
        this.startSellTime = startSellTime;
    }

    public Date getStartSellTime() 
    {
        return startSellTime;
    }
    public void setEndSellTime(Date endSellTime) 
    {
        this.endSellTime = endSellTime;
    }

    public Date getEndSellTime() 
    {
        return endSellTime;
    }
    public void setDrawTime(Date drawTime) 
    {
        this.drawTime = drawTime;
    }

    public Date getDrawTime() 
    {
        return drawTime;
    }
    public void setPrizePool(BigDecimal prizePool) 
    {
        this.prizePool = prizePool;
    }

    public BigDecimal getPrizePool() 
    {
        return prizePool;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public List<Lottery3dSelection> getLottery3dSelectionList()
    {
        return lottery3dSelectionList;
    }

    public void setLottery3dSelectionList(List<Lottery3dSelection> lottery3dSelectionList)
    {
        this.lottery3dSelectionList = lottery3dSelectionList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("periodCode", getPeriodCode())
            .append("startSellTime", getStartSellTime())
            .append("endSellTime", getEndSellTime())
            .append("drawTime", getDrawTime())
            .append("prizePool", getPrizePool())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("lottery3dSelectionList", getLottery3dSelectionList())
            .toString();
    }
}
