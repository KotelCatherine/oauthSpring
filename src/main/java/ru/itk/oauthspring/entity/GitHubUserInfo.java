package ru.itk.oauthspring.entity;

import java.util.Map;

public record GitHubUserInfo(
        String githubId,
        String login,
        String name,
        String email,
        Map<String, Object> attributes) {
}
