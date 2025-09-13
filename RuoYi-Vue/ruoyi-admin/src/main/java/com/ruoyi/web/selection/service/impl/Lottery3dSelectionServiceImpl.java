package com.ruoyi.web.selection.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.web.selection.domain.Lottery3dOrderSelection;
import com.ruoyi.web.selection.mapper.Lottery3dSelectionMapper;
import com.ruoyi.web.selection.domain.Lottery3dSelection;
import com.ruoyi.web.selection.service.ILottery3dSelectionService;

/**
 * selectionService业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class Lottery3dSelectionServiceImpl implements ILottery3dSelectionService 
{
    @Autowired
    private Lottery3dSelectionMapper lottery3dSelectionMapper;

    /**
     * 查询selection
     * 
     * @param id selection主键
     * @return selection
     */
    @Override
    public Lottery3dSelection selectLottery3dSelectionById(Long id)
    {
        return lottery3dSelectionMapper.selectLottery3dSelectionById(id);
    }

    /**
     * 查询selection列表
     * 
     * @param lottery3dSelection selection
     * @return selection
     */
    @Override
    public List<Lottery3dSelection> selectLottery3dSelectionList(Lottery3dSelection lottery3dSelection)
    {
        return lottery3dSelectionMapper.selectLottery3dSelectionList(lottery3dSelection);
    }

    /**
     * 新增selection
     * 
     * @param lottery3dSelection selection
     * @return 结果
     */
    @Transactional
    @Override
    public int insertLottery3dSelection(Lottery3dSelection lottery3dSelection)
    {
        lottery3dSelection.setCreateTime(DateUtils.getNowDate());
        int rows = lottery3dSelectionMapper.insertLottery3dSelection(lottery3dSelection);
        insertLottery3dOrderSelection(lottery3dSelection);
        return rows;
    }

    /**
     * 修改selection
     * 
     * @param lottery3dSelection selection
     * @return 结果
     */
    @Transactional
    @Override
    public int updateLottery3dSelection(Lottery3dSelection lottery3dSelection)
    {
        lottery3dSelectionMapper.deleteLottery3dOrderSelectionBySelectionId(lottery3dSelection.getId());
        insertLottery3dOrderSelection(lottery3dSelection);
        return lottery3dSelectionMapper.updateLottery3dSelection(lottery3dSelection);
    }

    /**
     * 批量删除selection
     * 
     * @param ids 需要删除的selection主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dSelectionByIds(Long[] ids)
    {
        lottery3dSelectionMapper.deleteLottery3dOrderSelectionBySelectionIds(ids);
        return lottery3dSelectionMapper.deleteLottery3dSelectionByIds(ids);
    }

    /**
     * 删除selection信息
     * 
     * @param id selection主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteLottery3dSelectionById(Long id)
    {
        lottery3dSelectionMapper.deleteLottery3dOrderSelectionBySelectionId(id);
        return lottery3dSelectionMapper.deleteLottery3dSelectionById(id);
    }

    /**
     * 新增福彩3D订单与选号关联信息
     * 
     * @param lottery3dSelection selection对象
     */
    public void insertLottery3dOrderSelection(Lottery3dSelection lottery3dSelection)
    {
        List<Lottery3dOrderSelection> lottery3dOrderSelectionList = lottery3dSelection.getLottery3dOrderSelectionList();
        Long id = lottery3dSelection.getId();
        if (StringUtils.isNotNull(lottery3dOrderSelectionList))
        {
            List<Lottery3dOrderSelection> list = new ArrayList<Lottery3dOrderSelection>();
            for (Lottery3dOrderSelection lottery3dOrderSelection : lottery3dOrderSelectionList)
            {
                lottery3dOrderSelection.setSelectionId(id);
                list.add(lottery3dOrderSelection);
            }
            if (list.size() > 0)
            {
                lottery3dSelectionMapper.batchLottery3dOrderSelection(list);
            }
        }
    }
}
