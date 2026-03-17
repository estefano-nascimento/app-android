package com.hcaptcha.sdk;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaTokenResponse {
    private final String ColorUtils;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HCaptchaTokenResponse)) {
            return false;
        }
        String str = this.ColorUtils;
        String str2 = ((HCaptchaTokenResponse) obj).ColorUtils;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        String str = this.ColorUtils;
        return (str == null ? 43 : str.hashCode()) + 59;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HCaptchaTokenResponse(tokenResult=");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }

    public HCaptchaTokenResponse(String str) {
        this.ColorUtils = str;
    }
}
