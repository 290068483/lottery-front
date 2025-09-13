package com.ruoyi.web.lottery3d.service;

import java.util.List;
import com.ruoyi.web.lottery3d.domain.Lottery3dPeriod;

/**
 * 福彩3DService接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ILottery3dPeriodService 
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
     * 批量删除福彩3D
     * 
     * @param ids 需要删除的福彩3D主键集合
     * @return 结果
     */
    public int deleteLottery3dPeriodByIds(Long[] ids);

    /**
     * 删除福彩3D信息
     * 
     * @param id 福彩3D主键
     * @return 结果
     */
    public int deleteLottery3dPeriodById(Long id);
}
