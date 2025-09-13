package com.ruoyi.web.order.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.order.domain.Lottery3dOrderSelection;
import com.ruoyi.web.order.mapper.Lottery3dOrderMapper;
import com.ruoyi.web.order.domain.Lottery3dOrder;
import com.ruoyi.web.order.service.ILottery3dOrderService;

/**
 * orderService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class Lottery3dOrderServiceImpl implements ILottery3dOrderService 
{
    @Autowired
    private Lottery3dOrderMapper lottery3dOrderMapper;

    /**
     * 查询order
     * 
     * @param id order主键
     * @return order
     */
    @Override
    public Lottery3dOrder selectLottery3dOrderById(String id)
    {
        return lottery3dOrderMapper.selectLottery3dOrderById(id);
    }

    /**
     * 查询order列表
     * 
     * @param lottery3dOrder order
     * @return order
     */
    @Override
    public List<Lottery3dOrder> selectLottery3dOrderList(Lottery3dOrder lottery3dOrder)
    {
        return lottery3dOrderMapper.selectLottery3dOrderList(lottery3dOrder);
    }

    /**
     * 新增order
     * 
     * @param lottery3dOrder order
     * @return 结果
     */
    @Transactional
    @Override
    public int insertLottery3dOrder(Lottery3dOrder lottery3dOrder)
    {
        lottery3dOrder.setCreateTime(DateUtils.getNowDate());
        int rows = lottery3dOrderMapper.insertLottery3dOrder(lottery3dOrder);
        insertLottery3dOrderSelection(lottery3dOrder);
        return rows;
    }

    /**
     * 修改order
     * 
     * @param lottery3dOrder order
     * @return 结果
     */
    @Transactional
    @Override
    public int updateLottery3dOrder(Lottery3dOrder lottery3dOrder)
    {
        lottery3dOrder.setUpdateTime(DateUtils.getNowDate());
        lottery3dOrderMapper.deleteLottery3dOrderSelectionByOrderId(lottery3dOrder.getId());
        insertLottery3dOrderSelection(lottery3dOrder);
        return lottery3dOrderMapper.updateLottery3dOrder(lottery3dOrder);
    }

    /**
     * 批量删除order
     * 
     * @param ids 需要删除的order主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dOrderByIds(String[] ids)
    {
        lottery3dOrderMapper.deleteLottery3dOrderSelectionByOrderIds(ids);
        return lottery3dOrderMapper.deleteLottery3dOrderByIds(ids);
    }

    /**
     * 删除order信息
     * 
     * @param id order主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dOrderById(String id)
    {
        lottery3dOrderMapper.deleteLottery3dOrderSelectionByOrderId(id);
        return lottery3dOrderMapper.deleteLottery3dOrderById(id);
    }

    /**
     * 新增福彩3D订单与选号关联信息
     * 
     * @param lottery3dOrder order对象
     */
    public void insertLottery3dOrderSelection(Lottery3dOrder lottery3dOrder)
    {
        List<Lottery3dOrderSelection> lottery3dOrderSelectionList = lottery3dOrder.getLottery3dOrderSelectionList();
        String id = lottery3dOrder.getId();
        if (StringUtils.isNotNull(lottery3dOrderSelectionList))
        {
            List<Lottery3dOrderSelection> list = new ArrayList<Lottery3dOrderSelection>();
            for (Lottery3dOrderSelection lottery3dOrderSelection : lottery3dOrderSelectionList)
            {
                lottery3dOrderSelection.setOrderId(id);
                list.add(lottery3dOrderSelection);
            }
            if (list.size() > 0)
            {
                lottery3dOrderMapper.batchLottery3dOrderSelection(list);
            }
        }
    }
}
