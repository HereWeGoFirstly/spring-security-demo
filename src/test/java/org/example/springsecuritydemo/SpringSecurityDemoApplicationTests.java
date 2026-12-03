package org.example.springsecuritydemo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class SpringSecurityDemoApplicationTests {

    @Autowired
    MockMvc mvc;

    @Test
    void contextLoads() {
    }

    @Test
    void healthIsPublicAndSuccessfulAdminRequestsAreLogged(CapturedOutput output) throws Exception {
        mvc.perform(get("/v1/health")).andExpect(status().isOk());

        for (String path : List.of("/v1/roles", "/v1/users")) {
            mvc.perform(get(path)).andExpect(status().isUnauthorized());
            mvc.perform(get(path).with(user("demo-user"))).andExpect(status().isForbidden());
            mvc.perform(get(path).with(user("demo-admin").roles("administrator"))).andExpect(status().isOk());
        }

        assertThat(output.getOut()).contains("Spring Security Debugger", "GET /v1/roles", "GET /v1/users");
    }

    @Test
    void nestedV1PathsRequireAdministrator() throws Exception {
        mvc.perform(get("/v1/users/details").with(user("demo-user"))).andExpect(status().isForbidden());
    }

}
