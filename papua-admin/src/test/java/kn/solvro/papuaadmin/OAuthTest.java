package kn.solvro.papuaadmin;

import kn.solvro.papuaadmin.model.Role;
import kn.solvro.papuaadmin.model.User;
import kn.solvro.papuaadmin.services.UserService;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.oauth2.common.util.JacksonJsonParser;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.ArrayList;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class OAuthTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;


    private boolean setupHappened = false;

    @Before
    public void setup(){
        if(!setupHappened){
            userService.saveUser(User.builder()
                    .username("admin_test")
                    .password("admin_test")
                    .deactivated(false)
                    .roles(new ArrayList<>(){
                        {
                            add(new Role("admin"));
                        }
                    })
                    .build());

            userService.saveUser(User.builder()
                    .username("user_test")
                    .password("user_test")
                    .deactivated(false)
                    .roles(new ArrayList<>(){
                        {
                            add(new Role("user"));
                        }
                    })
                    .build());
            setupHappened = true;
        }
    }

    private String obtainAccessToken(String username, String password) throws Exception{

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "password");
        params.add("username", username);
        params.add("password", password);

        ResultActions result
                = mockMvc.perform(post("/oauth/token")
                .params(params)
                .with(httpBasic("test","secret"))
                .accept("application/json;charset=UTF-8"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json;charset=UTF-8"));

        String resultString = result.andReturn().getResponse().getContentAsString();

        JacksonJsonParser jsonParser = new JacksonJsonParser();
        return jsonParser.parseMap(resultString).get("access_token").toString();
    }

    @Test
    public void givenInvalidRole_whenGetSecureRequest_thenForbidden_UserToAdmin() throws Exception {
        String accessToken = obtainAccessToken("user_test", "user_test");
        mockMvc.perform(get("/admin")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isForbidden());
    }

    @Test
    public void givenInvalidRole_whenGetSecureRequest_thenForbidden_AdminToUser() throws Exception {
        String accessToken = obtainAccessToken("admin_test", "admin_test");
        mockMvc.perform(get("/user")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isForbidden());
    }

    @Test
    public void givenRightRole_whenGetSecureRequest_thenIsOk_UserToUser() throws Exception{
       String accessToken = obtainAccessToken("user_test", "user_test");

        mockMvc.perform(get("/user")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk());
    }

    @Test
    public void givenRightRole_whenGetSecureRequest_thenIsOk_AdminToAdmin() throws Exception{
        String accessToken = obtainAccessToken("admin_test", "admin_test");

        mockMvc.perform(get("/admin")
                .header("Authorization", "Bearer " + accessToken))
                .andExpect(status().isOk());
    }
}
