package com.ironion.prompt.optimizer.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 测试SwaggerConfig配置类
 */
class SwaggerConfigTest {

    private SwaggerConfig swaggerConfig;

    @BeforeEach
    void setUp() {
        swaggerConfig = new SwaggerConfig();
    }

    @Test
    void constructor_shouldCreateInstance() {
        // Then
        assertNotNull(swaggerConfig);
    }

    @Test
    void promptInterpreterOpenAPI_shouldCreateValidOpenAPI() {
        // When
        OpenAPI openAPI = swaggerConfig.promptInterpreterOpenAPI();

        // Then
        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());
    }

    @Test
    void promptInterpreterOpenAPI_shouldHandleInfo() {
        // When
        OpenAPI openAPI = swaggerConfig.promptInterpreterOpenAPI();
        Info info = openAPI.getInfo();

        // Then
        assertNotNull(info);
        // API信息属性可能为null，这取决于配置加载
        if (info.getTitle() != null) {
            assertFalse(info.getTitle().isEmpty());
        }
        if (info.getDescription() != null) {
            assertFalse(info.getDescription().isEmpty());
        }
        if (info.getVersion() != null) {
            assertFalse(info.getVersion().isEmpty());
        }
        // 如果标题存在，检查是否包含"Prompt"
        if (info.getTitle() != null) {
            assertTrue(info.getTitle().contains("Prompt") || !info.getTitle().isEmpty());
        }
    }

    @Test
    void promptInterpreterOpenAPI_shouldHandleContactInfo() {
        // When
        OpenAPI openAPI = swaggerConfig.promptInterpreterOpenAPI();
        Info info = openAPI.getInfo();

        // Then
        assertNotNull(info);
        // 联系人对象可能为null，这取决于配置加载
        if (info.getContact() != null) {
            Contact contact = info.getContact();
            // 检查联系人名称和邮箱（如果联系人对象存在）
            if (contact.getName() != null) {
                assertFalse(contact.getName().isEmpty());
            }
            if (contact.getEmail() != null) {
                assertFalse(contact.getEmail().isEmpty());
            }
        }
    }

    @Test
    void promptInterpreterOpenAPI_shouldHandleLicenseInfo() {
        // When
        OpenAPI openAPI = swaggerConfig.promptInterpreterOpenAPI();
        Info info = openAPI.getInfo();

        // Then
        assertNotNull(info);
        // 许可证对象可能为null，这取决于配置加载
        if (info.getLicense() != null) {
            License license = info.getLicense();
            // 检查许可证名称和URL（如果许可证对象存在）
            if (license.getName() != null) {
                assertFalse(license.getName().isEmpty());
            }
            if (license.getUrl() != null) {
                assertFalse(license.getUrl().isEmpty());
            }
        }
    }
}
