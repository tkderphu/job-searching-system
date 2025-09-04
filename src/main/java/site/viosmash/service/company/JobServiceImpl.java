package site.viosmash.service.company;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import site.viosmash.controller.company.vo.JobReqVO;
import site.viosmash.dal.dataobject.Job;
import site.viosmash.dal.repository.JobRepository;
import site.viosmash.pojo.PageResult;
import site.viosmash.utils.ObjectUtils;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {


    private final JobRepository jobRepository;

    @Override
    public Job saveJob(JobReqVO req) {
        Job job = this.jobRepository.findById(req.getId())
                .orElse(null);
        if(job != null) {
            job = ObjectUtils.copy(req, Job.class);
        } else {

        }
        this.jobRepository.save(job);
        return job;
    }

    @Override
    public PageResult<Job> getPage(Long companyId, String keyword,
                                   String position, String workingForm,
                                   Float startRange, Float endRange,
                                   String address, Float startEx, Float endEx,
                                   int page, int limit, String sort, String sortType) {
        Specification<Job> specification = (root,
                                            query,
                                            criteriaBuilder) -> {
            Predicate predicate = null;
            if(companyId != null) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            if(keyword != null && !keyword.isEmpty()) {
                Predicate newPredicate = criteriaBuilder.like(root.get("name"), "%" + keyword + "%");
                if(predicate == null) {
                    predicate = newPredicate;
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            newPredicate
                    );
                }
            }

            if(position != null && !position.isEmpty()) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            if(workingForm != null && !workingForm.isEmpty()) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            if(startRange != null && endRange != null) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            if(address != null && !address.isEmpty()) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            if(startEx != null && endEx != null) {
                if(predicate == null) {
                    predicate = criteriaBuilder.equal(root.get("company").get("id"), companyId);
                } else {
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("company").get("id"), companyId)
                    );
                }
            }

            return predicate;
        };

        Pageable pageable;
        if(sort != null && !sort.isEmpty()) {
            pageable = PageRequest.of(
                    page - 1,
                    limit,
                    sortType.equals("asc") ? Sort.by(sort).ascending() : Sort.by(sort).descending()
            );
        } else {
            pageable = PageRequest.of(page - 1, limit);
        }

        Page<Job> jobPage = jobRepository.findAll(specification, pageable);

        return new PageResult<>(
                page, limit, jobPage.getTotalPages(),
                jobPage.getContent()
        );
    }
}
