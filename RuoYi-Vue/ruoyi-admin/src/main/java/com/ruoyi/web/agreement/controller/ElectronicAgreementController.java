package com.ruoyi.web.agreement.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.agreement.domain.ElectronicAgreement;
import com.ruoyi.web.agreement.service.IElectronicAgreementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 电子协议Controller
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/agreement/agreement")
public class ElectronicAgreementController extends BaseController
{
    @Autowired
    private IElectronicAgreementService electronicAgreementService;

    /**
     * 查询电子协议列表
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(ElectronicAgreement electronicAgreement)
    {
        startPage();
        List<ElectronicAgreement> list = electronicAgreementService.selectElectronicAgreementList(electronicAgreement);
        return getDataTable(list);
    }

    /**
     * 导出电子协议列表
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:export')")
    @Log(title = "电子协议", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ElectronicAgreement electronicAgreement)
    {
        List<ElectronicAgreement> list = electronicAgreementService.selectElectronicAgreementList(electronicAgreement);
        ExcelUtil<ElectronicAgreement> util = new ExcelUtil<ElectronicAgreement>(ElectronicAgreement.class);
        util.exportExcel(response, list, "电子协议数据");
    }

    /**
     * 获取电子协议详细信息
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(electronicAgreementService.selectElectronicAgreementById(id));
    }

    /**
     * 新增电子协议
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:add')")
    @Log(title = "电子协议", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ElectronicAgreement electronicAgreement)
    {
        return toAjax(electronicAgreementService.insertElectronicAgreement(electronicAgreement));
    }

    /**
     * 修改电子协议
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:edit')")
    @Log(title = "电子协议", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ElectronicAgreement electronicAgreement)
    {
        return toAjax(electronicAgreementService.updateElectronicAgreement(electronicAgreement));
    }

    /**
     * 删除电子协议
     */
    @PreAuthorize("@ss.hasPermi('agreement:agreement:remove')")
    @Log(title = "电子协议", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(electronicAgreementService.deleteElectronicAgreementByIds(ids));
    }
}
