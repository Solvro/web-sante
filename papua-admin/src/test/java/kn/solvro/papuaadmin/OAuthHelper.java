package kn.solvro.papuaadmin;

import kn.solvro.papuaadmin.services.CustomUserDetailsService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.common.OAuth2AccessToken;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.oauth2.provider.OAuth2Request;
import org.springframework.security.oauth2.provider.token.AuthorizationServerTokenServices;
import org.springframework.stereotype.Component;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

@Component
@AllArgsConstructor
public class OAuthHelper {

    private ClientDetailsService clientDetailsService;
    private CustomUserDetailsService userDetailsService;
    private AuthorizationServerTokenServices tokenServices;

    public RequestPostProcessor bearerToken(final String clientid, final String username){
        return mockRequest -> {
            OAuth2Authentication auth = oAuth2Authentication(clientid, username);
            OAuth2AccessToken token = tokenServices.createAccessToken(auth);
            mockRequest.addHeader("Authorization", "Bearer "+ token.getValue());
            return mockRequest;
        };
    }

    private OAuth2Authentication oAuth2Authentication(final String clientid, final String username) {
        ClientDetails clientDetails = clientDetailsService.loadClientByClientId(clientid);
        Collection<GrantedAuthority> authorities = clientDetails.getAuthorities();
        Set<String> resourcesIds = clientDetails.getResourceIds();
        Set<String> scopes = clientDetails.getScope();

        Map<String, String> requestParameters = Collections.emptyMap();
        boolean approved = true;
        String redirectUrl = null;
        Set<String> responseTypes = Collections.emptySet();
        Map<String, Serializable> extensionProperties = Collections.emptyMap();

        OAuth2Request oAuth2Request = new OAuth2Request(requestParameters, clientid, authorities, approved, scopes, resourcesIds, redirectUrl, responseTypes, extensionProperties);

        UserDetails user = userDetailsService.loadUserByUsername(username);
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user, null, authorities);
        return new OAuth2Authentication(oAuth2Request, authenticationToken);
    }
}
