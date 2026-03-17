package com.auth0.android.provider;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AuthProvider {
    private final PermissionHandler ColorUtils;
    private Map<String, Object> FlutterError;

    public AuthProvider() {
        this(new PermissionHandler());
    }

    private AuthProvider(PermissionHandler permissionHandler) {
        this.ColorUtils = permissionHandler;
        this.FlutterError = new HashMap();
    }
}
