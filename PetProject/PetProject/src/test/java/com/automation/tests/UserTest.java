package com.automation.tests;

import clients.UserApi;
import dto.userDto.User;
import dto.userDto.UserResponse;
import org.apache.commons.lang3.RandomStringUtils;
import org.assertj.core.api.Assertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserTest extends BaseTest {
    private final UserApi userApi = new UserApi();
    private String sessionId;

    @BeforeMethod
    public void loginInSystem() {
        sessionId = userApi.loginUser(RandomStringUtils.secure().nextAlphabetic(5), RandomStringUtils.secure().nextAlphabetic(10)).jsonPath().getString("message");
    }

    @Test
    public void createNewUserTest() {

        User newUser = new User();

        newUser
                .setId(987654321L) // Какой-нибудь рандомный ID
                .setUsername("qa_automation_ninja")
                .setFirstName("John")
                .setLastName("Wick")
                .setEmail("john.wick@continental.com")
                .setPassword("supersecret")
                .setPhone("+1234567890")
                .setUserStatus(1);
        UserResponse response = userApi.createUser(newUser, sessionId);
        Assertions.assertThat(response.getCode()).isEqualTo(200);
        Assertions.assertThat(response.getType()).isEqualTo("unknown");
        Assertions.assertThat(response.getMessage()).containsOnlyDigits();
    }
}
