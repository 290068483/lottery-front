package com.ruoyi.web.lottery3d.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.lottery3d.domain.Lottery3dSelection;
import com.ruoyi.web.lottery3d.mapper.Lottery3dPeriodMapper;
import com.ruoyi.web.lottery3d.domain.Lottery3dPeriod;
import com.ruoyi.web.lottery3d.service.ILottery3dPeriodService;

/**
 * 福彩3DService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class Lottery3dPeriodServiceImpl implements ILottery3dPeriodService 
{
    @Autowired
    private Lottery3dPeriodMapper lottery3dPeriodMapper;

    /**
     * 查询福彩3D
     * 
     * @param id 福彩3D主键
     * @return 福彩3D
     */
    @Override
    public Lottery3dPeriod selectLottery3dPeriodById(Long id)
    {
        return lottery3dPeriodMapper.selectLottery3dPeriodById(id);
    }

    /**
     * 查询福彩3D列表
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 福彩3D
     */
    @Override
    public List<Lottery3dPeriod> selectLottery3dPeriodList(Lottery3dPeriod lottery3dPeriod)
    {
        return lottery3dPeriodMapper.selectLottery3dPeriodList(lottery3dPeriod);
    }

    /**
     * 新增福彩3D
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 结果
     */
    @Transactional
    @Override
    public int insertLottery3dPeriod(Lottery3dPeriod lottery3dPeriod)
    {
        lottery3dPeriod.setCreateTime(DateUtils.getNowDate());
        int rows = lottery3dPeriodMapper.insertLottery3dPeriod(lottery3dPeriod);
        insertLottery3dSelection(lottery3dPeriod);
        return rows;
    }

    /**
     * 修改福彩3D
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 结果
     */
    @Transactional
    @Override
    public int updateLottery3dPeriod(Lottery3dPeriod lottery3dPeriod)
    {
        lottery3dPeriod.setUpdateTime(DateUtils.getNowDate());
        lottery3dPeriodMapper.deleteLottery3dSelectionByPeriodId(lottery3dPeriod.getId());
        insertLottery3dSelection(lottery3dPeriod);
        return lottery3dPeriodMapper.updateLottery3dPeriod(lottery3dPeriod);
    }

    /**
     * 批量删除福彩3D
     * 
     * @param ids 需要删除的福彩3D主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dPeriodByIds(Long[] ids)
    {
        lottery3dPeriodMapper.deleteLottery3dSelectionByPeriodIds(ids);
        return lottery3dPeriodMapper.deleteLottery3dPeriodByIds(ids);
    }

    /**
     * 删除福彩3D信息
     * 
     * @param id 福彩3D主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dPeriodById(Long id)
    {
        lottery3dPeriodMapper.deleteLottery3dSelectionByPeriodId(id);
        return lottery3dPeriodMapper.deleteLottery3dPeriodById(id);
    }

    /**
     * 新增${subTable.functionName}信息
     * 
     * @param lottery3dPeriod 福彩3D对象
     */
    public void insertLottery3dSelection(Lottery3dPeriod lottery3dPeriod)
    {
        List<Lottery3dSelection> lottery3dSelectionList = lottery3dPeriod.getLottery3dSelectionList();
        Long id = lottery3dPeriod.getId();
        if (StringUtils.isNotNull(lottery3dSelectionList))
        {
            List<Lottery3dSelection> list = new ArrayList<Lottery3dSelection>();
            for (Lottery3dSelection lottery3dSelection : lottery3dSelectionList)
            {
                lottery3dSelection.setPeriodId(id);
                list.add(lottery3dSelection);
            }
            if (list.size() > 0)
            {
                lottery3dPeriodMapper.batchLottery3dSelection(list);
            }
        }
    }
}
