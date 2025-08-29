package site.viosmash.service.company;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.company.vo.RecruiterReqVO;
import site.viosmash.dal.dataobject.Company;
import site.viosmash.dal.dataobject.Recruiter;
import site.viosmash.dal.dataobject.User;
import site.viosmash.dal.repository.CompanyRepository;
import site.viosmash.dal.repository.RecruiterRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.user.UserService;

@Service
@RequiredArgsConstructor
public class RecruiterServiceImpl implements RecruiterService {
    private final RecruiterRepository recruiterRepository;
    private final UserService userService;
    private final CompanyRepository companyRepository;

    @Override
    public Recruiter createRecruiter(RecruiterReqVO req) {
        User user = userService.createUser(req);
        Recruiter recruiter = new Recruiter();
        recruiter.setId(user.getId());
        recruiter.setPosition(recruiter.getPosition());

        Company company = companyRepository.findById(req.getCompanyId())
                .orElseThrow(() -> new ServiceException("not found company", 404));

        recruiter.setCompany(company);

        this.recruiterRepository.save(recruiter);

        return recruiter;
    }

    @Override
    public PageResult<Recruiter> getPage(Long companyId, int page, int limit) {
        Page<Recruiter> recruiterPage = this.recruiterRepository.findAllByCompanyId(
                companyId,
                PageRequest.of(page - 1, limit)
        );

        return new PageResult<>(
                page, limit, recruiterPage.getTotalPages(),
                recruiterPage.getContent()
        );
    }
}
