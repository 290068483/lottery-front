package com.ruoyi.web.selection.service;

import java.util.List;
import com.ruoyi.web.selection.domain.Lottery3dSelection;

/**
 * selectionService接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ILottery3dSelectionService 
{
    /**
     * 查询selection
     * 
     * @param id selection主键
     * @return selection
     */
    public Lottery3dSelection selectLottery3dSelectionById(Long id);

    /**
     * 查询selection列表
     * 
     * @param lottery3dSelection selection
     * @return selection集合
     */
    public List<Lottery3dSelection> selectLottery3dSelectionList(Lottery3dSelection lottery3dSelection);

    /**
     * 新增selection
     * 
     * @param lottery3dSelection selection
     * @return 结果
     */
    public int insertLottery3dSelection(Lottery3dSelection lottery3dSelection);

    /**
     * 修改selection
     * 
     * @param lottery3dSelection selection
     * @return 结果
     */
    public int updateLottery3dSelection(Lottery3dSelection lottery3dSelection);

    /**
     * 批量删除selection
     * 
     * @param ids 需要删除的selection主键集合
     * @return 结果
     */
    public int deleteLottery3dSelectionByIds(Long[] ids);

    /**
     * 删除selection信息
     * 
     * @param id selection主键
     * @return 结果
     */
    public int deleteLottery3dSelectionById(Long id);
}
