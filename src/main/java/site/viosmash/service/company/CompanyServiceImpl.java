package site.viosmash.service.company;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import site.viosmash.controller.company.vo.CompanyReqVO;
import site.viosmash.dal.dataobject.Company;
import site.viosmash.dal.repository.CompanyRepository;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService{

    private CompanyRepository companyRepository;

    @Override
    public Company createCompany(CompanyReqVO req) {
        Company company = new Company();
        BeanUtils.copyProperties(req, company);
        this.companyRepository.save(company);
        return company;
    }

    @Override
    public Company updateCompany(Long id, CompanyReqVO req) {
        throw new UnsupportedOperationException("not implemented yet");
    }

    @Override
    public PageResult<Company> getPage(String name, int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<Company> companyPage;
        if(name == null || name.isEmpty()) {
            companyPage = this.companyRepository.findAll(pageable);
        } else {
            companyPage = this.companyRepository.findAllByName(name, pageable);
        }

        return new PageResult<>(
                page, limit, companyPage.getTotalPages(),
                companyPage.getContent()
        );
    }

    @Override
    public void delete(Long id) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
