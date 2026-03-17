package com.hcaptcha.sdk;

import com.fasterxml.jackson.annotation.JsonValue;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public enum HCaptchaSize implements Serializable {
    INVISIBLE("invisible"),
    NORMAL("normal"),
    COMPACT("compact");

    private final String IsEnabledMessageCompanion;

    @Override // java.lang.Enum
    @JsonValue
    public final String toString() {
        return this.IsEnabledMessageCompanion;
    }

    HCaptchaSize(String str) {
        this.IsEnabledMessageCompanion = str;
    }
}
