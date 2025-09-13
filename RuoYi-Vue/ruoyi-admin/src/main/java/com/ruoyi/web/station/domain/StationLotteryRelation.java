package com.ruoyi.web.station.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 站点彩票关联对象 station_lottery_relation
 * 
 * @author YY
 * @date 2025-09-13
 */
public class StationLotteryRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID（主键） */
    private Long id;

    /** 站点ID（关联lottery_station表） */
    @Excel(name = "站点ID", readConverterExp = "关=联lottery_station表")
    private Long stationId;

    /** 彩票类型（如：3D、双色球、大乐透等） */
    @Excel(name = "彩票类型", readConverterExp = "如=：3D、双色球、大乐透等")
    private String lotteryType;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setStationId(Long stationId) 
    {
        this.stationId = stationId;
    }

    public Long getStationId() 
    {
        return stationId;
    }
    public void setLotteryType(String lotteryType) 
    {
        this.lotteryType = lotteryType;
    }

    public String getLotteryType() 
    {
        return lotteryType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("stationId", getStationId())
            .append("lotteryType", getLotteryType())
            .append("createTime", getCreateTime())
            .toString();
    }
}
