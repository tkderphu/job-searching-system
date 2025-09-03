package site.viosmash.service.user;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.dal.dataobject.User;
import site.viosmash.dal.repository.UserRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Override
    public User createUser(UserCreateReqVO req) {

        boolean isPresent = userRepository
                .findByUsername(req.getUsername())
                .isPresent();

        if(isPresent) {
            throw new ServiceException("Username has existed", 500);
        }

        isPresent = userRepository
                .findByEmail(req.getEmail())
                .isPresent();

        if(isPresent) {
            throw new ServiceException("Email has existed", 500);
        }

        User user = new User().setEmail(req.getEmail().toLowerCase())
                .setUsername(req.getUsername().toLowerCase())
                .setPassword(passwordEncoder.encode(req.getPassword()))
                .setLastName(req.getLastName())
                .setFirstName(req.getFirstName());

        this.userRepository.save(user);

        return user;
    }

    @Override
    public PageResult<User> getPageUser(String keyword, int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<User> userPage;
        if(keyword == null || keyword.isEmpty()) {
            userPage = userRepository.findAll(pageable);
        } else {
            userPage = userRepository.findByKeyword(keyword, PageRequest.of(page - 1, limit));
        }

        return new PageResult<>(
                page, limit, userPage.getTotalPages(),
                userPage.getContent()
        );
    }
}
