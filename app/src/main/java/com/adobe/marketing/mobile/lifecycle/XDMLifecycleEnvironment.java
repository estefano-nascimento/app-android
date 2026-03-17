package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class XDMLifecycleEnvironment {
    private final String LOG_SOURCE = "XDMLifecycleEnvironment";
    private String carrier;
    private XDMLanguage language;
    private String operatingSystem;
    private String operatingSystemVersion;
    private XDMLifecycleEnvironmentTypeEnum type;

    XDMLifecycleEnvironment() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.carrier;
        if (str != null) {
            map.put("carrier", str);
        }
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            map.put("_dc", xDMLanguage.serializeToXdm());
        }
        String str2 = this.operatingSystem;
        if (str2 != null) {
            map.put("operatingSystem", str2);
        }
        String str3 = this.operatingSystemVersion;
        if (str3 != null) {
            map.put("operatingSystemVersion", str3);
        }
        XDMLifecycleEnvironmentTypeEnum xDMLifecycleEnvironmentTypeEnum = this.type;
        if (xDMLifecycleEnvironmentTypeEnum != null) {
            map.put("type", xDMLifecycleEnvironmentTypeEnum.toString());
        }
        return map;
    }

    String getLanguage() {
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            return xDMLanguage.getLanguage();
        }
        return null;
    }

    void setLanguage(String str) {
        try {
            this.language = new XDMLanguage(str);
        } catch (IllegalArgumentException unused) {
            Log.warning("Lifecycle", "XDMLifecycleEnvironment", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'environment._dc.language' must conform to BCP 47.", str);
        }
    }

    void setType(XDMLifecycleEnvironmentTypeEnum xDMLifecycleEnvironmentTypeEnum) {
        this.type = xDMLifecycleEnvironmentTypeEnum;
    }

    void setOperatingSystemVersion(String str) {
        this.operatingSystemVersion = str;
    }

    void setOperatingSystem(String str) {
        this.operatingSystem = str;
    }

    void setCarrier(String str) {
        this.carrier = str;
    }

    XDMLifecycleEnvironmentTypeEnum getType() {
        return this.type;
    }

    String getOperatingSystemVersion() {
        return this.operatingSystemVersion;
    }

    String getOperatingSystem() {
        return this.operatingSystem;
    }

    String getCarrier() {
        return this.carrier;
    }
}
