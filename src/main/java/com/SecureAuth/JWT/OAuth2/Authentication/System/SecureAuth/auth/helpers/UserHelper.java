package com.SecureAuth.JWT.OAuth2.Authentication.System.SecureAuth.auth.helpers;

import java.util.UUID;

public class UserHelper {
    public static UUID parseUUID(String uuid) {
        return UUID.fromString(uuid);
    }
}
