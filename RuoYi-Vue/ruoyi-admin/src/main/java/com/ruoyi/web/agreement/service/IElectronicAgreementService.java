package com.ruoyi.web.agreement.service;

import java.util.List;
import com.ruoyi.web.agreement.domain.ElectronicAgreement;

/**
 * 电子协议Service接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface IElectronicAgreementService 
{
    /**
     * 查询电子协议
     * 
     * @param id 电子协议主键
     * @return 电子协议
     */
    public ElectronicAgreement selectElectronicAgreementById(Long id);

    /**
     * 查询电子协议列表
     * 
     * @param electronicAgreement 电子协议
     * @return 电子协议集合
     */
    public List<ElectronicAgreement> selectElectronicAgreementList(ElectronicAgreement electronicAgreement);

    /**
     * 新增电子协议
     * 
     * @param electronicAgreement 电子协议
     * @return 结果
     */
    public int insertElectronicAgreement(ElectronicAgreement electronicAgreement);

    /**
     * 修改电子协议
     * 
     * @param electronicAgreement 电子协议
     * @return 结果
     */
    public int updateElectronicAgreement(ElectronicAgreement electronicAgreement);

    /**
     * 批量删除电子协议
     * 
     * @param ids 需要删除的电子协议主键集合
     * @return 结果
     */
    public int deleteElectronicAgreementByIds(Long[] ids);

    /**
     * 删除电子协议信息
     * 
     * @param id 电子协议主键
     * @return 结果
     */
    public int deleteElectronicAgreementById(Long id);
}
