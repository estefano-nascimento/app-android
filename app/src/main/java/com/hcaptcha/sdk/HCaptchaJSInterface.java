package com.hcaptcha.sdk;

import android.webkit.JavascriptInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcaptcha.sdk.tasks.OnFailureListener;
import com.hcaptcha.sdk.tasks.OnLoadedListener;
import com.hcaptcha.sdk.tasks.OnSuccessListener;
import java.io.Serializable;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaJSInterface implements Serializable {
    private final HCaptchaConfig ColorUtils;
    private final OnFailureListener ColorUtilsCompanion;
    private final OnSuccessListener<HCaptchaTokenResponse> IsEnabledMessage;
    private final OnLoadedListener IsEnabledMessageCompanion;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HCaptchaJSInterface)) {
            return false;
        }
        HCaptchaJSInterface hCaptchaJSInterface = (HCaptchaJSInterface) obj;
        HCaptchaConfig hCaptchaConfig = this.ColorUtils;
        HCaptchaConfig hCaptchaConfig2 = hCaptchaJSInterface.ColorUtils;
        if (hCaptchaConfig != null ? !hCaptchaConfig.equals(hCaptchaConfig2) : hCaptchaConfig2 != null) {
            return false;
        }
        OnLoadedListener onLoadedListener = this.IsEnabledMessageCompanion;
        OnLoadedListener onLoadedListener2 = hCaptchaJSInterface.IsEnabledMessageCompanion;
        if (onLoadedListener != null ? !onLoadedListener.equals(onLoadedListener2) : onLoadedListener2 != null) {
            return false;
        }
        OnSuccessListener<HCaptchaTokenResponse> onSuccessListener = this.IsEnabledMessage;
        OnSuccessListener<HCaptchaTokenResponse> onSuccessListener2 = hCaptchaJSInterface.IsEnabledMessage;
        if (onSuccessListener != null ? !onSuccessListener.equals(onSuccessListener2) : onSuccessListener2 != null) {
            return false;
        }
        OnFailureListener onFailureListener = this.ColorUtilsCompanion;
        OnFailureListener onFailureListener2 = hCaptchaJSInterface.ColorUtilsCompanion;
        return onFailureListener != null ? onFailureListener.equals(onFailureListener2) : onFailureListener2 == null;
    }

    public int hashCode() {
        HCaptchaConfig hCaptchaConfig = this.ColorUtils;
        int iHashCode = hCaptchaConfig == null ? 43 : hCaptchaConfig.hashCode();
        OnLoadedListener onLoadedListener = this.IsEnabledMessageCompanion;
        int iHashCode2 = onLoadedListener == null ? 43 : onLoadedListener.hashCode();
        OnSuccessListener<HCaptchaTokenResponse> onSuccessListener = this.IsEnabledMessage;
        int iHashCode3 = onSuccessListener == null ? 43 : onSuccessListener.hashCode();
        OnFailureListener onFailureListener = this.ColorUtilsCompanion;
        return ((((((iHashCode + 59) * 59) + iHashCode2) * 59) + iHashCode3) * 59) + (onFailureListener != null ? onFailureListener.hashCode() : 43);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HCaptchaJSInterface(hCaptchaConfig=");
        sb.append(this.ColorUtils);
        sb.append(", onLoadedListener=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", onSuccessListener=");
        sb.append(this.IsEnabledMessage);
        sb.append(", onFailureListener=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(")");
        return sb.toString();
    }

    @JavascriptInterface
    public void onPass(String str) {
        this.IsEnabledMessage.ColorUtilsCompanion(new HCaptchaTokenResponse(str));
    }

    @JavascriptInterface
    public void onLoaded() {
        this.IsEnabledMessageCompanion.ColorUtils();
    }

    @JavascriptInterface
    public void onError(int i) {
        this.ColorUtilsCompanion.ColorUtils(new HCaptchaException(HCaptchaError.ColorUtilsCompanion(i)));
    }

    @JavascriptInterface
    public String getConfig() {
        return new ObjectMapper().writeValueAsString(this.ColorUtils);
    }

    public HCaptchaJSInterface(HCaptchaConfig hCaptchaConfig, OnLoadedListener onLoadedListener, OnSuccessListener<HCaptchaTokenResponse> onSuccessListener, OnFailureListener onFailureListener) {
        this.ColorUtils = hCaptchaConfig;
        this.IsEnabledMessageCompanion = onLoadedListener;
        this.IsEnabledMessage = onSuccessListener;
        this.ColorUtilsCompanion = onFailureListener;
    }
}
