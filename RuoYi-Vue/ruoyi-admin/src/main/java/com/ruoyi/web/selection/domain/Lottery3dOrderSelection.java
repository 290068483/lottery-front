package com.ruoyi.web.selection.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 福彩3D订单与选号关联对象 lottery_3d_order_selection
 * 
 * @author YY
 * @date 2025-09-13
 */
public class Lottery3dOrderSelection extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联记录ID（主键） */
    private Long id;

    /** 订单号（关联lottery_3d_order表） */
    @Excel(name = "订单号", readConverterExp = "关=联lottery_3d_order表")
    private String orderId;

    /** 选号ID（关联lottery_3d_selection表） */
    @Excel(name = "选号ID", readConverterExp = "关=联lottery_3d_selection表")
    private Long selectionId;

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
    public void setSelectionId(Long selectionId) 
    {
        this.selectionId = selectionId;
    }

    public Long getSelectionId() 
    {
        return selectionId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderId", getOrderId())
            .append("selectionId", getSelectionId())
            .append("createTime", getCreateTime())
            .toString();
    }
}
