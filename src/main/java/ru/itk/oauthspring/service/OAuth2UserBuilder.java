package ru.itk.oauthspring.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;
import ru.itk.oauthspring.entity.GitHubUserInfo;
import ru.itk.oauthspring.entity.User;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Component
public class OAuth2UserBuilder {

    public OAuth2User build(User user, GitHubUserInfo gitHubUserInfo) {

        Map<String, Object> originalAttributes = gitHubUserInfo.attributes();

        Map<String, Object> enhancedAttributes = new HashMap<>(originalAttributes);

        if (enhancedAttributes.get("email") == null && user.getEmail() != null) {
            enhancedAttributes.put("email", user.getEmail());
        }

        Set<SimpleGrantedAuthority> authorities = Collections.singleton(
                new SimpleGrantedAuthority("ROLE_" + user.getRole())
        );

        return new DefaultOAuth2User(authorities, enhancedAttributes, "id");

    }

}
