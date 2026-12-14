package com.substring.auth.app.auth.helpers;

import java.util.UUID;

public class UserHelper {
    public static UUID parseUUID(String uuid) {
        return UUID.fromString(uuid);
    } // for parsing uuid from string , jab client hame json me dega..
}
