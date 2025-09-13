package com.ruoyi.web.user.domain;

import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * user对象 user
 * 
 * @author YY
 * @date 2025-09-13
 */
public class User extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID（主键） */
    private Long id;

    /** 用户名 */
    @Excel(name = "用户名")
    private String username;

    /** 手机号（登录账号） */
    @Excel(name = "手机号", readConverterExp = "登=录账号")
    private String phone;

    /** 密码（加密存储） */
    @Excel(name = "密码", readConverterExp = "加=密存储")
    private String password;

    /** 账户余额 */
    @Excel(name = "账户余额")
    private BigDecimal balance;

    /** 累计投注金额 */
    @Excel(name = "累计投注金额")
    private BigDecimal totalBetAmount;

    /** 累计中奖金额 */
    @Excel(name = "累计中奖金额")
    private BigDecimal totalWinAmount;

    /** 状态（1-正常，0-禁用） */
    @Excel(name = "状态", readConverterExp = "1=-正常，0-禁用")
    private Long status;

    /** order信息 */
    private List<Lottery3dOrder> lottery3dOrderList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setUsername(String username) 
    {
        this.username = username;
    }

    public String getUsername() 
    {
        return username;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setPassword(String password) 
    {
        this.password = password;
    }

    public String getPassword() 
    {
        return password;
    }
    public void setBalance(BigDecimal balance) 
    {
        this.balance = balance;
    }

    public BigDecimal getBalance() 
    {
        return balance;
    }
    public void setTotalBetAmount(BigDecimal totalBetAmount) 
    {
        this.totalBetAmount = totalBetAmount;
    }

    public BigDecimal getTotalBetAmount() 
    {
        return totalBetAmount;
    }
    public void setTotalWinAmount(BigDecimal totalWinAmount) 
    {
        this.totalWinAmount = totalWinAmount;
    }

    public BigDecimal getTotalWinAmount() 
    {
        return totalWinAmount;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public List<Lottery3dOrder> getLottery3dOrderList()
    {
        return lottery3dOrderList;
    }

    public void setLottery3dOrderList(List<Lottery3dOrder> lottery3dOrderList)
    {
        this.lottery3dOrderList = lottery3dOrderList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("username", getUsername())
            .append("phone", getPhone())
            .append("password", getPassword())
            .append("balance", getBalance())
            .append("totalBetAmount", getTotalBetAmount())
            .append("totalWinAmount", getTotalWinAmount())
            .append("status", getStatus())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("lottery3dOrderList", getLottery3dOrderList())
            .toString();
    }
}
