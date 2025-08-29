package site.viosmash.service.company;

import site.viosmash.controller.company.vo.CompanyReqVO;
import site.viosmash.dal.dataobject.Company;
import site.viosmash.pojo.PageResult;

public interface CompanyService {
    Company createCompany(CompanyReqVO req);
    Company updateCompany(Long id, CompanyReqVO req);
    PageResult<Company> getPage(String name, int page, int limit);
    void delete(Long id);

}
