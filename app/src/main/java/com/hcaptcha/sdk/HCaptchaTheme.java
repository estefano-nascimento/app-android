package com.hcaptcha.sdk;

import com.fasterxml.jackson.annotation.JsonValue;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public enum HCaptchaTheme implements Serializable {
    DARK("dark"),
    LIGHT("light"),
    CONTRAST("contrast");

    private final String FlutterError;

    @Override // java.lang.Enum
    @JsonValue
    public final String toString() {
        return this.FlutterError;
    }

    HCaptchaTheme(String str) {
        this.FlutterError = str;
    }
}
