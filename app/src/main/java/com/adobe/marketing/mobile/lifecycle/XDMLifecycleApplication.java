package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class XDMLifecycleApplication {
    private final String LOG_SOURCE = "XDMLifecycleApplication";
    private XDMLifecycleCloseTypeEnum closeType;
    private String id;
    private boolean isClose;
    private boolean isInstall;
    private boolean isLaunch;
    private boolean isUpgrade;
    private XDMLanguage language;
    private String name;
    private int sessionLength;
    private String version;

    XDMLifecycleApplication() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.id;
        if (str != null) {
            map.put("id", str);
        }
        String str2 = this.name;
        if (str2 != null) {
            map.put("name", str2);
        }
        String str3 = this.version;
        if (str3 != null) {
            map.put(EventHubConstants.EventDataKeys.VERSION, str3);
        }
        boolean z = this.isClose;
        if (z) {
            map.put("isClose", Boolean.valueOf(z));
        }
        boolean z2 = this.isInstall;
        if (z2) {
            map.put("isInstall", Boolean.valueOf(z2));
        }
        boolean z3 = this.isLaunch;
        if (z3) {
            map.put("isLaunch", Boolean.valueOf(z3));
        }
        boolean z4 = this.isUpgrade;
        if (z4) {
            map.put("isUpgrade", Boolean.valueOf(z4));
        }
        XDMLifecycleCloseTypeEnum xDMLifecycleCloseTypeEnum = this.closeType;
        if (xDMLifecycleCloseTypeEnum != null) {
            map.put("closeType", xDMLifecycleCloseTypeEnum.toString());
        }
        int i = this.sessionLength;
        if (i > 0) {
            map.put("sessionLength", Integer.valueOf(i));
        }
        XDMLanguage xDMLanguage = this.language;
        if (xDMLanguage != null) {
            map.put("_dc", xDMLanguage.serializeToXdm());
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
            Log.warning("Lifecycle", "XDMLifecycleApplication", "Language tag '%s' failed validation and will be dropped. Values for XDM field 'application._dc.language' must conform to BCP 47.", str);
        }
    }

    void setVersion(String str) {
        this.version = str;
    }

    void setSessionLength(int i) {
        this.sessionLength = i;
    }

    void setName(String str) {
        this.name = str;
    }

    void setIsUpgrade(boolean z) {
        this.isUpgrade = z;
    }

    void setIsLaunch(boolean z) {
        this.isLaunch = z;
    }

    void setIsInstall(boolean z) {
        this.isInstall = z;
    }

    void setIsClose(boolean z) {
        this.isClose = z;
    }

    void setId(String str) {
        this.id = str;
    }

    void setCloseType(XDMLifecycleCloseTypeEnum xDMLifecycleCloseTypeEnum) {
        this.closeType = xDMLifecycleCloseTypeEnum;
    }

    String getVersion() {
        return this.version;
    }

    int getSessionLength() {
        return this.sessionLength;
    }

    String getName() {
        return this.name;
    }

    boolean getIsUpgrade() {
        return this.isUpgrade;
    }

    boolean getIsLaunch() {
        return this.isLaunch;
    }

    boolean getIsInstall() {
        return this.isInstall;
    }

    boolean getIsClose() {
        return this.isClose;
    }

    String getId() {
        return this.id;
    }

    XDMLifecycleCloseTypeEnum getCloseType() {
        return this.closeType;
    }
}
