package com.ruoyi.web.selection.mapper;

import java.util.List;
import com.ruoyi.web.selection.domain.Lottery3dSelection;
import com.ruoyi.web.selection.domain.Lottery3dOrderSelection;

/**
 * selectionMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface Lottery3dSelectionMapper 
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
     * 删除selection
     * 
     * @param id selection主键
     * @return 结果
     */
    public int deleteLottery3dSelectionById(Long id);

    /**
     * 批量删除selection
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dSelectionByIds(Long[] ids);

    /**
     * 批量删除福彩3D订单与选号关联
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dOrderSelectionBySelectionIds(Long[] ids);
    
    /**
     * 批量新增福彩3D订单与选号关联
     * 
     * @param lottery3dOrderSelectionList 福彩3D订单与选号关联列表
     * @return 结果
     */
    public int batchLottery3dOrderSelection(List<Lottery3dOrderSelection> lottery3dOrderSelectionList);
    

    /**
     * 通过selection主键删除福彩3D订单与选号关联信息
     * 
     * @param id selectionID
     * @return 结果
     */
    public int deleteLottery3dOrderSelectionBySelectionId(Long id);
}
