package com.ruoyi.web.selection.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * selection对象 lottery_3d_selection
 * 
 * @author YY
 * @date 2025-09-13
 */
public class Lottery3dSelection extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 选号记录ID（主键） */
    private Long id;

    /** 用户ID（关联user表） */
    @Excel(name = "用户ID", readConverterExp = "关=联user表")
    private Long userId;

    /** 期数ID（关联lottery_3d_period表） */
    @Excel(name = "期数ID", readConverterExp = "关=联lottery_3d_period表")
    private Long periodId;

    /** 百位号码（多个号码逗号分隔，如"0,5,8"） */
    @Excel(name = "百位号码", readConverterExp = "多=个号码逗号分隔，如"0,5,8"")
    private String hundredDigit;

    /** 十位号码（多个号码逗号分隔，如"3,6"） */
    @Excel(name = "十位号码", readConverterExp = "多=个号码逗号分隔，如"3,6"")
    private String tenDigit;

    /** 个位号码（多个号码逗号分隔，如"1,9"） */
    @Excel(name = "个位号码", readConverterExp = "多=个号码逗号分隔，如"1,9"")
    private String unitDigit;

    /** 投注类型（直选/组选三/组选六） */
    @Excel(name = "投注类型", readConverterExp = "直=选/组选三/组选六")
    private String betType;

    /** 投注倍数（1-99倍） */
    @Excel(name = "投注倍数", readConverterExp = "1=-99倍")
    private Long multiple;

    /** 单注金额（固定2元） */
    @Excel(name = "单注金额", readConverterExp = "固=定2元")
    private BigDecimal singleAmount;

    /** 单条选号总金额（自动计算） */
    @Excel(name = "单条选号总金额", readConverterExp = "自=动计算")
    private BigDecimal totalAmount;

    /** 用户ID（主键） */
    @Excel(name = "用户ID", readConverterExp = "主=键")
    private Long userId;

    /** 期数记录ID（主键） */
    @Excel(name = "期数记录ID", readConverterExp = "主=键")
    private Long periodId;

    /** 福彩3D订单与选号关联信息 */
    private List<Lottery3dOrderSelection> lottery3dOrderSelectionList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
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
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
    }
    public void setHundredDigit(String hundredDigit) 
    {
        this.hundredDigit = hundredDigit;
    }

    public String getHundredDigit() 
    {
        return hundredDigit;
    }
    public void setTenDigit(String tenDigit) 
    {
        this.tenDigit = tenDigit;
    }

    public String getTenDigit() 
    {
        return tenDigit;
    }
    public void setUnitDigit(String unitDigit) 
    {
        this.unitDigit = unitDigit;
    }

    public String getUnitDigit() 
    {
        return unitDigit;
    }
    public void setBetType(String betType) 
    {
        this.betType = betType;
    }

    public String getBetType() 
    {
        return betType;
    }
    public void setMultiple(Long multiple) 
    {
        this.multiple = multiple;
    }

    public Long getMultiple() 
    {
        return multiple;
    }
    public void setSingleAmount(BigDecimal singleAmount) 
    {
        this.singleAmount = singleAmount;
    }

    public BigDecimal getSingleAmount() 
    {
        return singleAmount;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }
    public void setPeriodId(Long periodId) 
    {
        this.periodId = periodId;
    }

    public Long getPeriodId() 
    {
        return periodId;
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
            .append("periodId", getPeriodId())
            .append("hundredDigit", getHundredDigit())
            .append("tenDigit", getTenDigit())
            .append("unitDigit", getUnitDigit())
            .append("betType", getBetType())
            .append("multiple", getMultiple())
            .append("singleAmount", getSingleAmount())
            .append("totalAmount", getTotalAmount())
            .append("createTime", getCreateTime())
            .append("userId", getUserId())
            .append("periodId", getPeriodId())
            .append("lottery3dOrderSelectionList", getLottery3dOrderSelectionList())
            .toString();
    }
}
