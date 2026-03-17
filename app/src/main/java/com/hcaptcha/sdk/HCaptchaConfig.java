package com.hcaptcha.sdk;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaConfig implements Serializable {
    private String apiEndpoint;
    private String assethost;
    private String customTheme;
    private String endpoint;
    private String host;
    private String imghost;
    private Boolean loading;
    private String locale;
    private String reportapi;
    private String rqdata;
    private Boolean sentry;
    private String siteKey;
    private HCaptchaSize size;
    private HCaptchaTheme theme;

    /* JADX INFO: Access modifiers changed from: private */
    public static String $default$customTheme() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String $default$host() {
        return null;
    }

    public HCaptchaConfigBuilder toBuilder() {
        HCaptchaConfigBuilder hCaptchaConfigBuilder = new HCaptchaConfigBuilder();
        String str = this.siteKey;
        if (str == null) {
            throw new NullPointerException("siteKey is marked non-null but is null");
        }
        hCaptchaConfigBuilder._CREATION = str;
        hCaptchaConfigBuilder.ICustomTabsCallback = this.sentry;
        hCaptchaConfigBuilder._BOUNDARY = true;
        hCaptchaConfigBuilder.WakelockPlusApiCodec = this.loading;
        hCaptchaConfigBuilder.ToggleMessageCompanion = true;
        hCaptchaConfigBuilder.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.rqdata;
        hCaptchaConfigBuilder.IsEnabledMessageCompanion = this.apiEndpoint;
        hCaptchaConfigBuilder.IsEnabledMessage = true;
        hCaptchaConfigBuilder.Messages_gKt = this.endpoint;
        hCaptchaConfigBuilder.ArtificialStackFrames = this.reportapi;
        hCaptchaConfigBuilder.ColorUtils = this.assethost;
        hCaptchaConfigBuilder.ToggleMessage = this.imghost;
        hCaptchaConfigBuilder.WakelockPlusApiCompanioncodec2 = this.locale;
        hCaptchaConfigBuilder.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        hCaptchaConfigBuilder.CoroutineDebuggingKt = this.size;
        hCaptchaConfigBuilder.ICustomTabsCallbackDefault = true;
        hCaptchaConfigBuilder.ICustomTabsCallbackStubProxy = this.theme;
        hCaptchaConfigBuilder.ICustomTabsCallback_Parcel = true;
        hCaptchaConfigBuilder.WakelockPlusApiCompanion = this.host;
        hCaptchaConfigBuilder.WakelockPlusApi = true;
        hCaptchaConfigBuilder.ColorUtilsCompanion = this.customTheme;
        hCaptchaConfigBuilder.FlutterError = true;
        return hCaptchaConfigBuilder;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HCaptchaConfig(siteKey=");
        sb.append(getSiteKey());
        sb.append(", sentry=");
        sb.append(getSentry());
        sb.append(", loading=");
        sb.append(getLoading());
        sb.append(", rqdata=");
        sb.append(getRqdata());
        sb.append(", apiEndpoint=");
        sb.append(getApiEndpoint());
        sb.append(", endpoint=");
        sb.append(getEndpoint());
        sb.append(", reportapi=");
        sb.append(getReportapi());
        sb.append(", assethost=");
        sb.append(getAssethost());
        sb.append(", imghost=");
        sb.append(getImghost());
        sb.append(", locale=");
        sb.append(getLocale());
        sb.append(", size=");
        sb.append(getSize());
        sb.append(", theme=");
        sb.append(getTheme());
        sb.append(", host=");
        sb.append(getHost());
        sb.append(", customTheme=");
        sb.append(getCustomTheme());
        sb.append(")");
        return sb.toString();
    }

    public void setTheme(HCaptchaTheme hCaptchaTheme) {
        this.theme = hCaptchaTheme;
    }

    public void setSize(HCaptchaSize hCaptchaSize) {
        this.size = hCaptchaSize;
    }

    public void setSiteKey(String str) {
        if (str == null) {
            throw new NullPointerException("siteKey is marked non-null but is null");
        }
        this.siteKey = str;
    }

    public void setSentry(Boolean bool) {
        this.sentry = bool;
    }

    public void setRqdata(String str) {
        this.rqdata = str;
    }

    public void setReportapi(String str) {
        this.reportapi = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setLoading(Boolean bool) {
        this.loading = bool;
    }

    public void setImghost(String str) {
        this.imghost = str;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public void setCustomTheme(String str) {
        this.customTheme = str;
    }

    public void setAssethost(String str) {
        this.assethost = str;
    }

    public void setApiEndpoint(String str) {
        this.apiEndpoint = str;
    }

    public int hashCode() {
        Boolean sentry = getSentry();
        int iHashCode = sentry == null ? 43 : sentry.hashCode();
        Boolean loading = getLoading();
        int iHashCode2 = loading == null ? 43 : loading.hashCode();
        String siteKey = getSiteKey();
        int iHashCode3 = siteKey == null ? 43 : siteKey.hashCode();
        String rqdata = getRqdata();
        int iHashCode4 = rqdata == null ? 43 : rqdata.hashCode();
        String apiEndpoint = getApiEndpoint();
        int iHashCode5 = apiEndpoint == null ? 43 : apiEndpoint.hashCode();
        String endpoint = getEndpoint();
        int iHashCode6 = endpoint == null ? 43 : endpoint.hashCode();
        String reportapi = getReportapi();
        int iHashCode7 = reportapi == null ? 43 : reportapi.hashCode();
        String assethost = getAssethost();
        int iHashCode8 = assethost == null ? 43 : assethost.hashCode();
        String imghost = getImghost();
        int iHashCode9 = imghost == null ? 43 : imghost.hashCode();
        String locale = getLocale();
        int iHashCode10 = locale == null ? 43 : locale.hashCode();
        HCaptchaSize size = getSize();
        int iHashCode11 = size == null ? 43 : size.hashCode();
        HCaptchaTheme theme = getTheme();
        int iHashCode12 = theme == null ? 43 : theme.hashCode();
        String host = getHost();
        int iHashCode13 = host == null ? 43 : host.hashCode();
        String customTheme = getCustomTheme();
        return ((((((((((((((((((((((((((iHashCode + 59) * 59) + iHashCode2) * 59) + iHashCode3) * 59) + iHashCode4) * 59) + iHashCode5) * 59) + iHashCode6) * 59) + iHashCode7) * 59) + iHashCode8) * 59) + iHashCode9) * 59) + iHashCode10) * 59) + iHashCode11) * 59) + iHashCode12) * 59) + iHashCode13) * 59) + (customTheme != null ? customTheme.hashCode() : 43);
    }

    public HCaptchaTheme getTheme() {
        return this.theme;
    }

    public HCaptchaSize getSize() {
        return this.size;
    }

    public String getSiteKey() {
        return this.siteKey;
    }

    public Boolean getSentry() {
        return this.sentry;
    }

    public String getRqdata() {
        return this.rqdata;
    }

    public String getReportapi() {
        return this.reportapi;
    }

    public String getLocale() {
        return this.locale;
    }

    public Boolean getLoading() {
        return this.loading;
    }

    public String getImghost() {
        return this.imghost;
    }

    public String getHost() {
        return this.host;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public String getCustomTheme() {
        return this.customTheme;
    }

    public String getAssethost() {
        return this.assethost;
    }

    public String getApiEndpoint() {
        return this.apiEndpoint;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HCaptchaConfig)) {
            return false;
        }
        HCaptchaConfig hCaptchaConfig = (HCaptchaConfig) obj;
        if (!hCaptchaConfig.canEqual(this)) {
            return false;
        }
        Boolean sentry = getSentry();
        Boolean sentry2 = hCaptchaConfig.getSentry();
        if (sentry != null ? !sentry.equals(sentry2) : sentry2 != null) {
            return false;
        }
        Boolean loading = getLoading();
        Boolean loading2 = hCaptchaConfig.getLoading();
        if (loading != null ? !loading.equals(loading2) : loading2 != null) {
            return false;
        }
        String siteKey = getSiteKey();
        String siteKey2 = hCaptchaConfig.getSiteKey();
        if (siteKey != null ? !siteKey.equals(siteKey2) : siteKey2 != null) {
            return false;
        }
        String rqdata = getRqdata();
        String rqdata2 = hCaptchaConfig.getRqdata();
        if (rqdata != null ? !rqdata.equals(rqdata2) : rqdata2 != null) {
            return false;
        }
        String apiEndpoint = getApiEndpoint();
        String apiEndpoint2 = hCaptchaConfig.getApiEndpoint();
        if (apiEndpoint != null ? !apiEndpoint.equals(apiEndpoint2) : apiEndpoint2 != null) {
            return false;
        }
        String endpoint = getEndpoint();
        String endpoint2 = hCaptchaConfig.getEndpoint();
        if (endpoint != null ? !endpoint.equals(endpoint2) : endpoint2 != null) {
            return false;
        }
        String reportapi = getReportapi();
        String reportapi2 = hCaptchaConfig.getReportapi();
        if (reportapi != null ? !reportapi.equals(reportapi2) : reportapi2 != null) {
            return false;
        }
        String assethost = getAssethost();
        String assethost2 = hCaptchaConfig.getAssethost();
        if (assethost != null ? !assethost.equals(assethost2) : assethost2 != null) {
            return false;
        }
        String imghost = getImghost();
        String imghost2 = hCaptchaConfig.getImghost();
        if (imghost != null ? !imghost.equals(imghost2) : imghost2 != null) {
            return false;
        }
        String locale = getLocale();
        String locale2 = hCaptchaConfig.getLocale();
        if (locale != null ? !locale.equals(locale2) : locale2 != null) {
            return false;
        }
        HCaptchaSize size = getSize();
        HCaptchaSize size2 = hCaptchaConfig.getSize();
        if (size != null ? !size.equals(size2) : size2 != null) {
            return false;
        }
        HCaptchaTheme theme = getTheme();
        HCaptchaTheme theme2 = hCaptchaConfig.getTheme();
        if (theme != null ? !theme.equals(theme2) : theme2 != null) {
            return false;
        }
        String host = getHost();
        String host2 = hCaptchaConfig.getHost();
        if (host != null ? !host.equals(host2) : host2 != null) {
            return false;
        }
        String customTheme = getCustomTheme();
        String customTheme2 = hCaptchaConfig.getCustomTheme();
        return customTheme != null ? customTheme.equals(customTheme2) : customTheme2 == null;
    }

    public boolean canEqual(Object obj) {
        return obj instanceof HCaptchaConfig;
    }

    public static HCaptchaConfigBuilder builder() {
        return new HCaptchaConfigBuilder();
    }

    public HCaptchaConfig(String str, Boolean bool, Boolean bool2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, HCaptchaSize hCaptchaSize, HCaptchaTheme hCaptchaTheme, String str9, String str10) {
        if (str == null) {
            throw new NullPointerException("siteKey is marked non-null but is null");
        }
        this.siteKey = str;
        this.sentry = bool;
        this.loading = bool2;
        this.rqdata = str2;
        this.apiEndpoint = str3;
        this.endpoint = str4;
        this.reportapi = str5;
        this.assethost = str6;
        this.imghost = str7;
        this.locale = str8;
        this.size = hCaptchaSize;
        this.theme = hCaptchaTheme;
        this.host = str9;
        this.customTheme = str10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String $default$locale() {
        return Locale.getDefault().getLanguage();
    }

    public static class HCaptchaConfigBuilder {
        String ArtificialStackFrames;
        String ColorUtils;
        String ColorUtilsCompanion;
        HCaptchaSize CoroutineDebuggingKt;
        boolean FlutterError;
        Boolean ICustomTabsCallback;
        boolean ICustomTabsCallbackDefault;
        HCaptchaTheme ICustomTabsCallbackStubProxy;
        boolean ICustomTabsCallback_Parcel;
        boolean IsEnabledMessage;
        String IsEnabledMessageCompanion;
        String Messages_gKt;
        String ToggleMessage;
        boolean ToggleMessageCompanion;
        boolean WakelockPlusApi;
        Boolean WakelockPlusApiCodec;
        String WakelockPlusApiCompanion;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        String WakelockPlusApiCompanionExternalSyntheticLambda1;
        String WakelockPlusApiCompanioncodec2;
        boolean _BOUNDARY;
        String _CREATION;

        public String toString() {
            StringBuilder sb = new StringBuilder("HCaptchaConfig.HCaptchaConfigBuilder(siteKey=");
            sb.append(this._CREATION);
            sb.append(", sentry$value=");
            sb.append(this.ICustomTabsCallback);
            sb.append(", loading$value=");
            sb.append(this.WakelockPlusApiCodec);
            sb.append(", rqdata=");
            sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            sb.append(", apiEndpoint$value=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", endpoint=");
            sb.append(this.Messages_gKt);
            sb.append(", reportapi=");
            sb.append(this.ArtificialStackFrames);
            sb.append(", assethost=");
            sb.append(this.ColorUtils);
            sb.append(", imghost=");
            sb.append(this.ToggleMessage);
            sb.append(", locale$value=");
            sb.append(this.WakelockPlusApiCompanioncodec2);
            sb.append(", size$value=");
            sb.append(this.CoroutineDebuggingKt);
            sb.append(", theme$value=");
            sb.append(this.ICustomTabsCallbackStubProxy);
            sb.append(", host$value=");
            sb.append(this.WakelockPlusApiCompanion);
            sb.append(", customTheme$value=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String $default$apiEndpoint() {
        return "https://js.hcaptcha.com/1/api.js";
    }
}
