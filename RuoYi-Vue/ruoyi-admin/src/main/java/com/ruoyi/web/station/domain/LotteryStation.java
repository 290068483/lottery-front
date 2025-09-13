package com.ruoyi.web.station.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 彩票投注站信息对象 lottery_station
 * 
 * @author YY
 * @date 2025-09-13
 */
public class LotteryStation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 站点ID（主键） */
    private Long id;

    /** 站点名称 */
    @Excel(name = "站点名称")
    private String name;

    /** 详细地址 */
    @Excel(name = "详细地址")
    private String address;

    /** 站点评分（0-5分） */
    @Excel(name = "站点评分", readConverterExp = "0=-5分")
    private BigDecimal score;

    /** 经度（预留） */
    @Excel(name = "经度", readConverterExp = "预=留")
    private BigDecimal longitude;

    /** 纬度（预留） */
    @Excel(name = "纬度", readConverterExp = "预=留")
    private BigDecimal latitude;

    /** 站点彩票关联信息 */
    private List<StationLotteryRelation> stationLotteryRelationList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }
    public void setAddress(String address) 
    {
        this.address = address;
    }

    public String getAddress() 
    {
        return address;
    }
    public void setScore(BigDecimal score) 
    {
        this.score = score;
    }

    public BigDecimal getScore() 
    {
        return score;
    }
    public void setLongitude(BigDecimal longitude) 
    {
        this.longitude = longitude;
    }

    public BigDecimal getLongitude() 
    {
        return longitude;
    }
    public void setLatitude(BigDecimal latitude) 
    {
        this.latitude = latitude;
    }

    public BigDecimal getLatitude() 
    {
        return latitude;
    }

    public List<StationLotteryRelation> getStationLotteryRelationList()
    {
        return stationLotteryRelationList;
    }

    public void setStationLotteryRelationList(List<StationLotteryRelation> stationLotteryRelationList)
    {
        this.stationLotteryRelationList = stationLotteryRelationList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("address", getAddress())
            .append("score", getScore())
            .append("longitude", getLongitude())
            .append("latitude", getLatitude())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("stationLotteryRelationList", getStationLotteryRelationList())
            .toString();
    }
}
