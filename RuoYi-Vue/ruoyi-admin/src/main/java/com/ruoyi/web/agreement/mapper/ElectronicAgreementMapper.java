package com.ruoyi.web.agreement.mapper;

import java.util.List;
import com.ruoyi.web.agreement.domain.ElectronicAgreement;

/**
 * 电子协议Mapper接口
 * 
 * @author YY
 * @date 2025-09-13
 */
public interface ElectronicAgreementMapper 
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
     * 删除电子协议
     * 
     * @param id 电子协议主键
     * @return 结果
     */
    public int deleteElectronicAgreementById(Long id);

    /**
     * 批量删除电子协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteElectronicAgreementByIds(Long[] ids);
}
