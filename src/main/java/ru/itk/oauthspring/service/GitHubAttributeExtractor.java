package ru.itk.oauthspring.service;

import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;
import ru.itk.oauthspring.entity.GitHubUserInfo;

import java.util.Map;

@Component
public class GitHubAttributeExtractor {

    public GitHubUserInfo extract(OAuth2User oAuth2User) {

        Map<String, Object> attributes = oAuth2User.getAttributes();
        String githubId = String.valueOf(attributes.get("id"));

        return new GitHubUserInfo(
                githubId,
                (String) attributes.get("login"),
                (String) attributes.get("name"),
                (String) attributes.get("email"),
                attributes
        );

    }

}
