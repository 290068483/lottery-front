package com.ruoyi.web.ssq_order.mapper;

import java.util.List;
import com.ruoyi.web.ssq_order.domain.SsqOrder;
import com.ruoyi.web.ssq_order.domain.SsqWinRecord;

/**
 * ssq_orderMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface SsqOrderMapper 
{
    /**
     * 查询ssq_order
     * 
     * @param id ssq_order主键
     * @return ssq_order
     */
    public SsqOrder selectSsqOrderById(String id);

    /**
     * 查询ssq_order列表
     * 
     * @param ssqOrder ssq_order
     * @return ssq_order集合
     */
    public List<SsqOrder> selectSsqOrderList(SsqOrder ssqOrder);

    /**
     * 新增ssq_order
     * 
     * @param ssqOrder ssq_order
     * @return 结果
     */
    public int insertSsqOrder(SsqOrder ssqOrder);

    /**
     * 修改ssq_order
     * 
     * @param ssqOrder ssq_order
     * @return 结果
     */
    public int updateSsqOrder(SsqOrder ssqOrder);

    /**
     * 删除ssq_order
     * 
     * @param id ssq_order主键
     * @return 结果
     */
    public int deleteSsqOrderById(String id);

    /**
     * 批量删除ssq_order
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSsqOrderByIds(String[] ids);

    /**
     * 批量删除${subTable.functionName}
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSsqWinRecordByOrderIds(String[] ids);
    
    /**
     * 批量新增${subTable.functionName}
     * 
     * @param ssqWinRecordList ${subTable.functionName}列表
     * @return 结果
     */
    public int batchSsqWinRecord(List<SsqWinRecord> ssqWinRecordList);
    

    /**
     * 通过ssq_order主键删除${subTable.functionName}信息
     * 
     * @param id ssq_orderID
     * @return 结果
     */
    public int deleteSsqWinRecordByOrderId(String id);
}
