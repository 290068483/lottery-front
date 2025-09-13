package com.ruoyi.web.SsqPeriod.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.SsqPeriod.domain.SsqWinRecord;
import com.ruoyi.web.SsqPeriod.mapper.SsqPeriodMapper;
import com.ruoyi.web.SsqPeriod.domain.SsqPeriod;
import com.ruoyi.web.SsqPeriod.service.ISsqPeriodService;

/**
 * SsqPeriodService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class SsqPeriodServiceImpl implements ISsqPeriodService 
{
    @Autowired
    private SsqPeriodMapper ssqPeriodMapper;

    /**
     * 查询SsqPeriod
     * 
     * @param id SsqPeriod主键
     * @return SsqPeriod
     */
    @Override
    public SsqPeriod selectSsqPeriodById(Long id)
    {
        return ssqPeriodMapper.selectSsqPeriodById(id);
    }

    /**
     * 查询SsqPeriod列表
     * 
     * @param ssqPeriod SsqPeriod
     * @return SsqPeriod
     */
    @Override
    public List<SsqPeriod> selectSsqPeriodList(SsqPeriod ssqPeriod)
    {
        return ssqPeriodMapper.selectSsqPeriodList(ssqPeriod);
    }

    /**
     * 新增SsqPeriod
     * 
     * @param ssqPeriod SsqPeriod
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSsqPeriod(SsqPeriod ssqPeriod)
    {
        ssqPeriod.setCreateTime(DateUtils.getNowDate());
        int rows = ssqPeriodMapper.insertSsqPeriod(ssqPeriod);
        insertSsqWinRecord(ssqPeriod);
        return rows;
    }

    /**
     * 修改SsqPeriod
     * 
     * @param ssqPeriod SsqPeriod
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSsqPeriod(SsqPeriod ssqPeriod)
    {
        ssqPeriod.setUpdateTime(DateUtils.getNowDate());
        ssqPeriodMapper.deleteSsqWinRecordByPeriodId(ssqPeriod.getId());
        insertSsqWinRecord(ssqPeriod);
        return ssqPeriodMapper.updateSsqPeriod(ssqPeriod);
    }

    /**
     * 批量删除SsqPeriod
     * 
     * @param ids 需要删除的SsqPeriod主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSsqPeriodByIds(Long[] ids)
    {
        ssqPeriodMapper.deleteSsqWinRecordByPeriodIds(ids);
        return ssqPeriodMapper.deleteSsqPeriodByIds(ids);
    }

    /**
     * 删除SsqPeriod信息
     * 
     * @param id SsqPeriod主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSsqPeriodById(Long id)
    {
        ssqPeriodMapper.deleteSsqWinRecordByPeriodId(id);
        return ssqPeriodMapper.deleteSsqPeriodById(id);
    }

    /**
     * 新增${subTable.functionName}信息
     * 
     * @param ssqPeriod SsqPeriod对象
     */
    public void insertSsqWinRecord(SsqPeriod ssqPeriod)
    {
        List<SsqWinRecord> ssqWinRecordList = ssqPeriod.getSsqWinRecordList();
        Long id = ssqPeriod.getId();
        if (StringUtils.isNotNull(ssqWinRecordList))
        {
            List<SsqWinRecord> list = new ArrayList<SsqWinRecord>();
            for (SsqWinRecord ssqWinRecord : ssqWinRecordList)
            {
                ssqWinRecord.setPeriodId(id);
                list.add(ssqWinRecord);
            }
            if (list.size() > 0)
            {
                ssqPeriodMapper.batchSsqWinRecord(list);
            }
        }
    }
}
