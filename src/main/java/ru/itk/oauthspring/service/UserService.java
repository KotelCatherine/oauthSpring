package ru.itk.oauthspring.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itk.oauthspring.entity.GitHubUserInfo;
import ru.itk.oauthspring.entity.User;
import ru.itk.oauthspring.exception.UserErrorCodeEnum;
import ru.itk.oauthspring.exception.UserException;
import ru.itk.oauthspring.repository.UserRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public void updateUserInfo(User user, GitHubUserInfo gitHubUserInfo) {
        user.setLastLoginAt(LocalDateTime.now());

        String name = gitHubUserInfo.name();
        String email = gitHubUserInfo.email();

        if (name != null && !name.equals(user.getName())) {
            user.setName(name);
            logger.info("Обновлено имя пользователя: {} -> {}", user.getLogin(), name);
        }

        if (email != null && !email.equals(user.getEmail())) {
            user.setEmail(email);
            logger.info("Обновлен email пользователя: {} -> {}", user.getLogin(), email);
        }

        userRepository.saveAndFlush(user);

    }

    @Transactional(readOnly = true)
    public User findByGitHubId(String githubId) throws UserException {
        return userRepository.findByProviderAndProviderId("github", githubId)
                .orElseThrow(() -> new UserException(UserErrorCodeEnum.USER_NO_FOUND));
    }

}
