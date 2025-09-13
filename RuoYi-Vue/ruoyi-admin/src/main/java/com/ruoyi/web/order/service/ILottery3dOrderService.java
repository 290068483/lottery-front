package com.ruoyi.web.order.service;

import java.util.List;
import com.ruoyi.web.order.domain.Lottery3dOrder;

/**
 * orderService接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ILottery3dOrderService 
{
    /**
     * 查询order
     * 
     * @param id order主键
     * @return order
     */
    public Lottery3dOrder selectLottery3dOrderById(String id);

    /**
     * 查询order列表
     * 
     * @param lottery3dOrder order
     * @return order集合
     */
    public List<Lottery3dOrder> selectLottery3dOrderList(Lottery3dOrder lottery3dOrder);

    /**
     * 新增order
     * 
     * @param lottery3dOrder order
     * @return 结果
     */
    public int insertLottery3dOrder(Lottery3dOrder lottery3dOrder);

    /**
     * 修改order
     * 
     * @param lottery3dOrder order
     * @return 结果
     */
    public int updateLottery3dOrder(Lottery3dOrder lottery3dOrder);

    /**
     * 批量删除order
     * 
     * @param ids 需要删除的order主键集合
     * @return 结果
     */
    public int deleteLottery3dOrderByIds(String[] ids);

    /**
     * 删除order信息
     * 
     * @param id order主键
     * @return 结果
     */
    public int deleteLottery3dOrderById(String id);
}
