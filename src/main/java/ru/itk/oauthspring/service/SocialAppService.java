package ru.itk.oauthspring.service;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itk.oauthspring.entity.GitHubUserInfo;
import ru.itk.oauthspring.entity.User;
import ru.itk.oauthspring.exception.UserException;

@Service
@RequiredArgsConstructor
public class SocialAppService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private static final Logger logger = LoggerFactory.getLogger(SocialAppService.class);

    private final UserService userService;
    private final GitHubAttributeExtractor attributeExtractor;
    private final OAuth2UserBuilder oAuth2UserBuilder;

    @Override
    @Transactional
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        GitHubUserInfo gitHubUserInfo = attributeExtractor.extract(oAuth2User);

        logger.info("Попытка входа пользователя GitHub: login={}, id={}",
                gitHubUserInfo.login(), gitHubUserInfo.githubId());

        try {

            User user = userService.findByGitHubId(String.valueOf(gitHubUserInfo.githubId()));
            userService.updateUserInfo(user, gitHubUserInfo);

            return oAuth2UserBuilder.build(user, gitHubUserInfo);

        } catch (UserException e) {

            logger.error("Пользователь не найден: {}", e.getMessage());

            throw new OAuth2AuthenticationException("Пользователь не зарегистрирован в системе");

        }

    }

}