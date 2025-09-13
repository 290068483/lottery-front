package com.ruoyi.web.agreement.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.web.agreement.mapper.ElectronicAgreementMapper;
import com.ruoyi.web.agreement.domain.ElectronicAgreement;
import com.ruoyi.web.agreement.service.IElectronicAgreementService;

/**
 * 电子协议Service业务层处理
 * 
 * @author YY
 * @date 2025-09-13
 */
@Service
public class ElectronicAgreementServiceImpl implements IElectronicAgreementService 
{
    @Autowired
    private ElectronicAgreementMapper electronicAgreementMapper;

    /**
     * 查询电子协议
     * 
     * @param id 电子协议主键
     * @return 电子协议
     */
    @Override
    public ElectronicAgreement selectElectronicAgreementById(Long id)
    {
        return electronicAgreementMapper.selectElectronicAgreementById(id);
    }

    /**
     * 查询电子协议列表
     * 
     * @param electronicAgreement 电子协议
     * @return 电子协议
     */
    @Override
    public List<ElectronicAgreement> selectElectronicAgreementList(ElectronicAgreement electronicAgreement)
    {
        return electronicAgreementMapper.selectElectronicAgreementList(electronicAgreement);
    }

    /**
     * 新增电子协议
     * 
     * @param electronicAgreement 电子协议
     * @return 结果
     */
    @Override
    public int insertElectronicAgreement(ElectronicAgreement electronicAgreement)
    {
        electronicAgreement.setCreateTime(DateUtils.getNowDate());
        return electronicAgreementMapper.insertElectronicAgreement(electronicAgreement);
    }

    /**
     * 修改电子协议
     * 
     * @param electronicAgreement 电子协议
     * @return 结果
     */
    @Override
    public int updateElectronicAgreement(ElectronicAgreement electronicAgreement)
    {
        electronicAgreement.setUpdateTime(DateUtils.getNowDate());
        return electronicAgreementMapper.updateElectronicAgreement(electronicAgreement);
    }

    /**
     * 批量删除电子协议
     * 
     * @param ids 需要删除的电子协议主键
     * @return 结果
     */
    @Override
    public int deleteElectronicAgreementByIds(Long[] ids)
    {
        return electronicAgreementMapper.deleteElectronicAgreementByIds(ids);
    }

    /**
     * 删除电子协议信息
     * 
     * @param id 电子协议主键
     * @return 结果
     */
    @Override
    public int deleteElectronicAgreementById(Long id)
    {
        return electronicAgreementMapper.deleteElectronicAgreementById(id);
    }
}
