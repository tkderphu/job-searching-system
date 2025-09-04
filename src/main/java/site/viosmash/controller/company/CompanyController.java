package site.viosmash.controller.company;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.CompanyReqVO;
import site.viosmash.controller.company.vo.CompanyRespVO;
import site.viosmash.dal.dataobject.Company;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.company.CompanyService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

@RequiredArgsConstructor
@RequestMapping(ApiPath.COMPANY)
@RestController
@Tag(name = "Company", description = "endpoint for managing company")
public class CompanyController {

    private final CompanyService companyService;


    @PostMapping
    @Operation(description = "create company")
    @PreAuthorize("@ss.hasPermission('company', 'save')")
    public CommonResult<CompanyRespVO> saveCompany(
            @Valid @RequestBody CompanyReqVO req) {
        Company company = companyService.createCompany(req);
        CompanyRespVO resp = new CompanyRespVO();
        BeanUtils.copyProperties(company, resp);
        return CommonResult.success(resp);
    }

    @GetMapping("/page")
    @Operation(description = "get page company")
    public CommonResult<PageResult<CompanyRespVO>> getPageCompany(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<Company> pageResult = companyService.getPage(name, page, limit);

        return CommonResult.success(new PageResult<>(
                page, limit, pageResult.getTotalPages(),
                CollUtils.convertList(pageResult.getList(), r -> {
                    return ObjectUtils.copy(r, CompanyRespVO.class);
                })
        ));
    }

    @DeleteMapping("/{id}")
    @Operation(description = "delete company")
    @PreAuthorize("@ss.hasPermission('company','delete')")
    public CommonResult<Boolean> deleteCompany(@PathVariable("id") Long companyId) {
        return null;
    }

}
