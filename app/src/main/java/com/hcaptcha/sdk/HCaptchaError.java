package com.hcaptcha.sdk;

import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public enum HCaptchaError implements Serializable {
    NETWORK_ERROR(7, "No internet connection"),
    SESSION_TIMEOUT(15, "Session Timeout"),
    CHALLENGE_CLOSED(30, "Challenge Closed"),
    RATE_LIMITED(31, "Rate Limited"),
    INVALID_CUSTOM_THEME(32, "Invalid custom theme"),
    ERROR(29, "Unknown error");

    final String ToggleMessageCompanion;
    private final int WakelockPlusApi;

    @Override // java.lang.Enum
    public final String toString() {
        return this.ToggleMessageCompanion;
    }

    public static HCaptchaError ColorUtilsCompanion(int i) {
        HCaptchaError[] hCaptchaErrorArrValues = values();
        for (int i2 = 0; i2 < 6; i2++) {
            HCaptchaError hCaptchaError = hCaptchaErrorArrValues[i2];
            if (hCaptchaError.WakelockPlusApi == i) {
                return hCaptchaError;
            }
        }
        StringBuilder sb = new StringBuilder("Unsupported error id: ");
        sb.append(i);
        throw new RuntimeException(sb.toString());
    }

    HCaptchaError(int i, String str) {
        this.WakelockPlusApi = i;
        this.ToggleMessageCompanion = str;
    }
}
