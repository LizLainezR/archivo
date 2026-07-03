package api.resource.dto.request;

import java.util.List;

public class userProfileDTO {

    private String userId;           // sub del JWT
    private String username;         // preferred_username
    private String email;            // email
    private String firstName;        // given_name
    private String lastName;         // family_name
    private String fullName;         // firstName + lastName
    private String avatarUrl;        // avatar_url del mapper de Keycloak
    private List<String> roles;
}
