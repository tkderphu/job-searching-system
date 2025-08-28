package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.permission.vo.ResourceCreateReqVO;
import site.viosmash.dal.dataobject.Resource;
import site.viosmash.dal.repository.ResourceRepository;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class ResourceServiceImpl implements ResourceService{

    private final ResourceRepository resourceRepository;

    @Override
    public Resource createResource(ResourceCreateReqVO req) {
        Resource resource = new Resource();
        BeanUtils.copyProperties(req, resource);
        this.resourceRepository.save(resource);
        return resource;
    }

    @Override
    public PageResult<Resource> getPageResource(int page, int limit) {
        Page<Resource> resourcePage = this.resourceRepository.findAll(PageRequest.of(page - 1, limit));
        return new PageResult<>(page, limit, resourcePage.getTotalPages(), resourcePage.getContent());
    }

    @Override
    public void delete(Long resourceId) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
