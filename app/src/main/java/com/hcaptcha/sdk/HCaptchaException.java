package com.hcaptcha.sdk;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaException extends Exception {
    private final HCaptchaError ColorUtils;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HCaptchaException)) {
            return false;
        }
        HCaptchaException hCaptchaException = (HCaptchaException) obj;
        if (!super.equals(obj)) {
            return false;
        }
        HCaptchaError hCaptchaError = this.ColorUtils;
        HCaptchaError hCaptchaError2 = hCaptchaException.ColorUtils;
        return hCaptchaError != null ? hCaptchaError.equals(hCaptchaError2) : hCaptchaError2 == null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.ColorUtils.ToggleMessageCompanion;
    }

    public int hashCode() {
        int iHashCode = super.hashCode();
        HCaptchaError hCaptchaError = this.ColorUtils;
        return (iHashCode * 59) + (hCaptchaError == null ? 43 : hCaptchaError.hashCode());
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder("HCaptchaException(hCaptchaError=");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }

    public HCaptchaException(HCaptchaError hCaptchaError) {
        this.ColorUtils = hCaptchaError;
    }
}
