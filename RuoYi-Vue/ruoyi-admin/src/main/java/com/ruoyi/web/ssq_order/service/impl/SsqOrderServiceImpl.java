package com.ruoyi.web.ssq_order.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.ssq_order.domain.SsqWinRecord;
import com.ruoyi.web.ssq_order.mapper.SsqOrderMapper;
import com.ruoyi.web.ssq_order.domain.SsqOrder;
import com.ruoyi.web.ssq_order.service.ISsqOrderService;

/**
 * ssq_orderService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class SsqOrderServiceImpl implements ISsqOrderService 
{
    @Autowired
    private SsqOrderMapper ssqOrderMapper;

    /**
     * 查询ssq_order
     * 
     * @param id ssq_order主键
     * @return ssq_order
     */
    @Override
    public SsqOrder selectSsqOrderById(String id)
    {
        return ssqOrderMapper.selectSsqOrderById(id);
    }

    /**
     * 查询ssq_order列表
     * 
     * @param ssqOrder ssq_order
     * @return ssq_order
     */
    @Override
    public List<SsqOrder> selectSsqOrderList(SsqOrder ssqOrder)
    {
        return ssqOrderMapper.selectSsqOrderList(ssqOrder);
    }

    /**
     * 新增ssq_order
     * 
     * @param ssqOrder ssq_order
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSsqOrder(SsqOrder ssqOrder)
    {
        ssqOrder.setCreateTime(DateUtils.getNowDate());
        int rows = ssqOrderMapper.insertSsqOrder(ssqOrder);
        insertSsqWinRecord(ssqOrder);
        return rows;
    }

    /**
     * 修改ssq_order
     * 
     * @param ssqOrder ssq_order
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSsqOrder(SsqOrder ssqOrder)
    {
        ssqOrder.setUpdateTime(DateUtils.getNowDate());
        ssqOrderMapper.deleteSsqWinRecordByOrderId(ssqOrder.getId());
        insertSsqWinRecord(ssqOrder);
        return ssqOrderMapper.updateSsqOrder(ssqOrder);
    }

    /**
     * 批量删除ssq_order
     * 
     * @param ids 需要删除的ssq_order主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSsqOrderByIds(String[] ids)
    {
        ssqOrderMapper.deleteSsqWinRecordByOrderIds(ids);
        return ssqOrderMapper.deleteSsqOrderByIds(ids);
    }

    /**
     * 删除ssq_order信息
     * 
     * @param id ssq_order主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSsqOrderById(String id)
    {
        ssqOrderMapper.deleteSsqWinRecordByOrderId(id);
        return ssqOrderMapper.deleteSsqOrderById(id);
    }

    /**
     * 新增${subTable.functionName}信息
     * 
     * @param ssqOrder ssq_order对象
     */
    public void insertSsqWinRecord(SsqOrder ssqOrder)
    {
        List<SsqWinRecord> ssqWinRecordList = ssqOrder.getSsqWinRecordList();
        String id = ssqOrder.getId();
        if (StringUtils.isNotNull(ssqWinRecordList))
        {
            List<SsqWinRecord> list = new ArrayList<SsqWinRecord>();
            for (SsqWinRecord ssqWinRecord : ssqWinRecordList)
            {
                ssqWinRecord.setOrderId(id);
                list.add(ssqWinRecord);
            }
            if (list.size() > 0)
            {
                ssqOrderMapper.batchSsqWinRecord(list);
            }
        }
    }
}
