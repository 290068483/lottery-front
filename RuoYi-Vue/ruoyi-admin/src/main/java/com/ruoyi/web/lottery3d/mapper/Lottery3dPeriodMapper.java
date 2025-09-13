package com.ruoyi.web.lottery3d.mapper;

import java.util.List;
import com.ruoyi.web.lottery3d.domain.Lottery3dPeriod;
import com.ruoyi.web.lottery3d.domain.Lottery3dSelection;

/**
 * 福彩3DMapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface Lottery3dPeriodMapper 
{
    /**
     * 查询福彩3D
     * 
     * @param id 福彩3D主键
     * @return 福彩3D
     */
    public Lottery3dPeriod selectLottery3dPeriodById(Long id);

    /**
     * 查询福彩3D列表
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 福彩3D集合
     */
    public List<Lottery3dPeriod> selectLottery3dPeriodList(Lottery3dPeriod lottery3dPeriod);

    /**
     * 新增福彩3D
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 结果
     */
    public int insertLottery3dPeriod(Lottery3dPeriod lottery3dPeriod);

    /**
     * 修改福彩3D
     * 
     * @param lottery3dPeriod 福彩3D
     * @return 结果
     */
    public int updateLottery3dPeriod(Lottery3dPeriod lottery3dPeriod);

    /**
     * 删除福彩3D
     * 
     * @param id 福彩3D主键
     * @return 结果
     */
    public int deleteLottery3dPeriodById(Long id);

    /**
     * 批量删除福彩3D
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dPeriodByIds(Long[] ids);

    /**
     * 批量删除${subTable.functionName}
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLottery3dSelectionByPeriodIds(Long[] ids);
    
    /**
     * 批量新增${subTable.functionName}
     * 
     * @param lottery3dSelectionList ${subTable.functionName}列表
     * @return 结果
     */
    public int batchLottery3dSelection(List<Lottery3dSelection> lottery3dSelectionList);
    

    /**
     * 通过福彩3D主键删除${subTable.functionName}信息
     * 
     * @param id 福彩3DID
     * @return 结果
     */
    public int deleteLottery3dSelectionByPeriodId(Long id);
}
