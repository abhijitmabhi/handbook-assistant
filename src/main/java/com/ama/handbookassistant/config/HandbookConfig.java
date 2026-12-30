package com.ama.handbookassistant.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.io.Resource;

@ConfigurationProperties("handbook")
public record HandbookConfig(
        Resource dir
) {
}
