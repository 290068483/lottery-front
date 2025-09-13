package com.ruoyi.web.agreement.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电子协议对象 electronic_agreement
 * 
 * @author YY
 * @date 2025-09-13
 */
public class ElectronicAgreement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 协议ID（主键） */
    private Long id;

    /** 协议标题 */
    @Excel(name = "协议标题")
    private String title;

    /** 协议内容 */
    @Excel(name = "协议内容")
    private String content;

    /** 协议版本 */
    @Excel(name = "协议版本")
    private String version;

    /** 状态（1-启用，0-停用） */
    @Excel(name = "状态", readConverterExp = "1=-启用，0-停用")
    private Long status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }
    public void setVersion(String version) 
    {
        this.version = version;
    }

    public String getVersion() 
    {
        return version;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("title", getTitle())
            .append("content", getContent())
            .append("version", getVersion())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
