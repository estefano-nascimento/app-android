package com.microsoft.appcenter.ingestion.models;

import com.microsoft.appcenter.ingestion.models.json.JSONUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes10.dex */
public class Device extends WrapperSdk {
    private static final String APP_BUILD = "appBuild";
    private static final String APP_NAMESPACE = "appNamespace";
    private static final String APP_VERSION = "appVersion";
    private static final String CARRIER_COUNTRY = "carrierCountry";
    private static final String CARRIER_NAME = "carrierName";
    private static final String LOCALE = "locale";
    private static final String MODEL = "model";
    private static final String OEM_NAME = "oemName";
    private static final String OS_API_LEVEL = "osApiLevel";
    private static final String OS_BUILD = "osBuild";
    private static final String OS_NAME = "osName";
    private static final String OS_VERSION = "osVersion";
    private static final String SCREEN_SIZE = "screenSize";
    private static final String SDK_NAME = "sdkName";
    private static final String SDK_VERSION = "sdkVersion";
    private static final String TIME_ZONE_OFFSET = "timeZoneOffset";
    private String appBuild;
    private String appNamespace;
    private String appVersion;
    private String carrierCountry;
    private String carrierName;
    private String locale;
    private String model;
    private String oemName;
    private Integer osApiLevel;
    private String osBuild;
    private String osName;
    private String osVersion;
    private String screenSize;
    private String sdkName;
    private String sdkVersion;
    private Integer timeZoneOffset;

    @Override // com.microsoft.appcenter.ingestion.models.WrapperSdk, com.microsoft.appcenter.ingestion.models.Model
    public void read(JSONObject jSONObject) throws JSONException {
        super.read(jSONObject);
        setSdkName(jSONObject.getString(SDK_NAME));
        setSdkVersion(jSONObject.getString("sdkVersion"));
        setModel(jSONObject.getString(MODEL));
        setOemName(jSONObject.getString(OEM_NAME));
        setOsName(jSONObject.getString(OS_NAME));
        setOsVersion(jSONObject.getString(OS_VERSION));
        setOsBuild(jSONObject.optString(OS_BUILD, null));
        setOsApiLevel(JSONUtils.IsEnabledMessage(jSONObject, OS_API_LEVEL));
        setLocale(jSONObject.getString(LOCALE));
        setTimeZoneOffset(Integer.valueOf(jSONObject.getInt(TIME_ZONE_OFFSET)));
        setScreenSize(jSONObject.getString(SCREEN_SIZE));
        setAppVersion(jSONObject.getString("appVersion"));
        setCarrierName(jSONObject.optString(CARRIER_NAME, null));
        setCarrierCountry(jSONObject.optString(CARRIER_COUNTRY, null));
        setAppBuild(jSONObject.getString("appBuild"));
        setAppNamespace(jSONObject.optString(APP_NAMESPACE, null));
    }

    @Override // com.microsoft.appcenter.ingestion.models.WrapperSdk, com.microsoft.appcenter.ingestion.models.Model
    public void write(JSONStringer jSONStringer) throws JSONException {
        super.write(jSONStringer);
        jSONStringer.key(SDK_NAME).value(getSdkName());
        jSONStringer.key("sdkVersion").value(getSdkVersion());
        jSONStringer.key(MODEL).value(getModel());
        jSONStringer.key(OEM_NAME).value(getOemName());
        jSONStringer.key(OS_NAME).value(getOsName());
        jSONStringer.key(OS_VERSION).value(getOsVersion());
        JSONUtils.ColorUtilsCompanion(jSONStringer, OS_BUILD, getOsBuild());
        JSONUtils.ColorUtilsCompanion(jSONStringer, OS_API_LEVEL, getOsApiLevel());
        jSONStringer.key(LOCALE).value(getLocale());
        jSONStringer.key(TIME_ZONE_OFFSET).value(getTimeZoneOffset());
        jSONStringer.key(SCREEN_SIZE).value(getScreenSize());
        jSONStringer.key("appVersion").value(getAppVersion());
        JSONUtils.ColorUtilsCompanion(jSONStringer, CARRIER_NAME, getCarrierName());
        JSONUtils.ColorUtilsCompanion(jSONStringer, CARRIER_COUNTRY, getCarrierCountry());
        jSONStringer.key("appBuild").value(getAppBuild());
        JSONUtils.ColorUtilsCompanion(jSONStringer, APP_NAMESPACE, getAppNamespace());
    }

    @Override // com.microsoft.appcenter.ingestion.models.WrapperSdk
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Device device = (Device) obj;
        String str = this.sdkName;
        if (str == null ? device.sdkName != null : !str.equals(device.sdkName)) {
            return false;
        }
        String str2 = this.sdkVersion;
        if (str2 == null ? device.sdkVersion != null : !str2.equals(device.sdkVersion)) {
            return false;
        }
        String str3 = this.model;
        if (str3 == null ? device.model != null : !str3.equals(device.model)) {
            return false;
        }
        String str4 = this.oemName;
        if (str4 == null ? device.oemName != null : !str4.equals(device.oemName)) {
            return false;
        }
        String str5 = this.osName;
        if (str5 == null ? device.osName != null : !str5.equals(device.osName)) {
            return false;
        }
        String str6 = this.osVersion;
        if (str6 == null ? device.osVersion != null : !str6.equals(device.osVersion)) {
            return false;
        }
        String str7 = this.osBuild;
        if (str7 == null ? device.osBuild != null : !str7.equals(device.osBuild)) {
            return false;
        }
        Integer num = this.osApiLevel;
        if (num == null ? device.osApiLevel != null : !num.equals(device.osApiLevel)) {
            return false;
        }
        String str8 = this.locale;
        if (str8 == null ? device.locale != null : !str8.equals(device.locale)) {
            return false;
        }
        Integer num2 = this.timeZoneOffset;
        if (num2 == null ? device.timeZoneOffset != null : !num2.equals(device.timeZoneOffset)) {
            return false;
        }
        String str9 = this.screenSize;
        if (str9 == null ? device.screenSize != null : !str9.equals(device.screenSize)) {
            return false;
        }
        String str10 = this.appVersion;
        if (str10 == null ? device.appVersion != null : !str10.equals(device.appVersion)) {
            return false;
        }
        String str11 = this.carrierName;
        if (str11 == null ? device.carrierName != null : !str11.equals(device.carrierName)) {
            return false;
        }
        String str12 = this.carrierCountry;
        if (str12 == null ? device.carrierCountry != null : !str12.equals(device.carrierCountry)) {
            return false;
        }
        String str13 = this.appBuild;
        if (str13 == null ? device.appBuild != null : !str13.equals(device.appBuild)) {
            return false;
        }
        String str14 = this.appNamespace;
        String str15 = device.appNamespace;
        return str14 != null ? str14.equals(str15) : str15 == null;
    }

    @Override // com.microsoft.appcenter.ingestion.models.WrapperSdk
    public int hashCode() {
        int iHashCode = super.hashCode();
        String str = this.sdkName;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        String str2 = this.sdkVersion;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.model;
        int iHashCode4 = str3 != null ? str3.hashCode() : 0;
        String str4 = this.oemName;
        int iHashCode5 = str4 != null ? str4.hashCode() : 0;
        String str5 = this.osName;
        int iHashCode6 = str5 != null ? str5.hashCode() : 0;
        String str6 = this.osVersion;
        int iHashCode7 = str6 != null ? str6.hashCode() : 0;
        String str7 = this.osBuild;
        int iHashCode8 = str7 != null ? str7.hashCode() : 0;
        Integer num = this.osApiLevel;
        int iHashCode9 = num != null ? num.hashCode() : 0;
        String str8 = this.locale;
        int iHashCode10 = str8 != null ? str8.hashCode() : 0;
        Integer num2 = this.timeZoneOffset;
        int iHashCode11 = num2 != null ? num2.hashCode() : 0;
        String str9 = this.screenSize;
        int iHashCode12 = str9 != null ? str9.hashCode() : 0;
        String str10 = this.appVersion;
        int iHashCode13 = str10 != null ? str10.hashCode() : 0;
        String str11 = this.carrierName;
        int iHashCode14 = str11 != null ? str11.hashCode() : 0;
        String str12 = this.carrierCountry;
        int iHashCode15 = str12 != null ? str12.hashCode() : 0;
        String str13 = this.appBuild;
        int iHashCode16 = str13 != null ? str13.hashCode() : 0;
        String str14 = this.appNamespace;
        return (((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + (str14 != null ? str14.hashCode() : 0);
    }

    public void setTimeZoneOffset(Integer num) {
        this.timeZoneOffset = num;
    }

    public void setSdkVersion(String str) {
        this.sdkVersion = str;
    }

    public void setSdkName(String str) {
        this.sdkName = str;
    }

    public void setScreenSize(String str) {
        this.screenSize = str;
    }

    public void setOsVersion(String str) {
        this.osVersion = str;
    }

    public void setOsName(String str) {
        this.osName = str;
    }

    public void setOsBuild(String str) {
        this.osBuild = str;
    }

    public void setOsApiLevel(Integer num) {
        this.osApiLevel = num;
    }

    public void setOemName(String str) {
        this.oemName = str;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setLocale(String str) {
        this.locale = str;
    }

    public void setCarrierName(String str) {
        this.carrierName = str;
    }

    public void setCarrierCountry(String str) {
        this.carrierCountry = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setAppNamespace(String str) {
        this.appNamespace = str;
    }

    public void setAppBuild(String str) {
        this.appBuild = str;
    }

    public Integer getTimeZoneOffset() {
        return this.timeZoneOffset;
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    public String getSdkName() {
        return this.sdkName;
    }

    public String getScreenSize() {
        return this.screenSize;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getOsName() {
        return this.osName;
    }

    public String getOsBuild() {
        return this.osBuild;
    }

    public Integer getOsApiLevel() {
        return this.osApiLevel;
    }

    public String getOemName() {
        return this.oemName;
    }

    public String getModel() {
        return this.model;
    }

    public String getLocale() {
        return this.locale;
    }

    public String getCarrierName() {
        return this.carrierName;
    }

    public String getCarrierCountry() {
        return this.carrierCountry;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getAppNamespace() {
        return this.appNamespace;
    }

    public String getAppBuild() {
        return this.appBuild;
    }
}
