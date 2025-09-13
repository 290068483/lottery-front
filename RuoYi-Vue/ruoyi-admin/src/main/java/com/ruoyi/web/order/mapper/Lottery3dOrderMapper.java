package com.ruoyi.web.order.mapper;

import java.util.List;
import com.ruoyi.web.order.domain.Lottery3dOrder;
import com.ruoyi.web.order.domain.Lottery3dOrderSelection;

/**
 * orderMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface Lottery3dOrderMapper 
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
     * 删除order
     * 
     * @param id order主键
     * @return 结果
     */
    public int deleteLottery3dOrderById(String id);

    /**
     * 批量删除order
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dOrderByIds(String[] ids);

    /**
     * 批量删除福彩3D订单与选号关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dOrderSelectionByOrderIds(String[] ids);
    
    /**
     * 批量新增福彩3D订单与选号关联
     * 
     * @param lottery3dOrderSelectionList 福彩3D订单与选号关联列表
     * @return 结果
     */
    public int batchLottery3dOrderSelection(List<Lottery3dOrderSelection> lottery3dOrderSelectionList);
    

    /**
     * 通过order主键删除福彩3D订单与选号关联信息
     * 
     * @param id orderID
     * @return 结果
     */
    public int deleteLottery3dOrderSelectionByOrderId(String id);
}
