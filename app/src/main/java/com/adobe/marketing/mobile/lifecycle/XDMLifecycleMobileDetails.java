package com.adobe.marketing.mobile.lifecycle;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class XDMLifecycleMobileDetails {
    private XDMLifecycleApplication application;
    private XDMLifecycleDevice device;
    private XDMLifecycleEnvironment environment;
    private String eventType;
    private Date timestamp;

    XDMLifecycleMobileDetails() {
    }

    Map<String, Object> serializeToXdm() {
        Map<String, Object> mapSerializeToXdm;
        Map<String, Object> mapSerializeToXdm2;
        Map<String, Object> mapSerializeToXdm3;
        HashMap map = new HashMap();
        XDMLifecycleApplication xDMLifecycleApplication = this.application;
        if (xDMLifecycleApplication != null && (mapSerializeToXdm3 = xDMLifecycleApplication.serializeToXdm()) != null && !mapSerializeToXdm3.isEmpty()) {
            map.put(MimeTypes.BASE_TYPE_APPLICATION, mapSerializeToXdm3);
        }
        XDMLifecycleDevice xDMLifecycleDevice = this.device;
        if (xDMLifecycleDevice != null && (mapSerializeToXdm2 = xDMLifecycleDevice.serializeToXdm()) != null && !mapSerializeToXdm2.isEmpty()) {
            map.put("device", mapSerializeToXdm2);
        }
        XDMLifecycleEnvironment xDMLifecycleEnvironment = this.environment;
        if (xDMLifecycleEnvironment != null && (mapSerializeToXdm = xDMLifecycleEnvironment.serializeToXdm()) != null && !mapSerializeToXdm.isEmpty()) {
            map.put("environment", mapSerializeToXdm);
        }
        String str = this.eventType;
        if (str != null) {
            map.put(FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, str);
        }
        Date date = this.timestamp;
        if (date != null) {
            map.put(Constants.TIMESTAMP, LifecycleUtil.dateTimeISO8601String(date));
        }
        return map;
    }

    void setTimestamp(Date date) {
        this.timestamp = date;
    }

    void setEventType(String str) {
        this.eventType = str;
    }

    void setEnvironment(XDMLifecycleEnvironment xDMLifecycleEnvironment) {
        this.environment = xDMLifecycleEnvironment;
    }

    void setDevice(XDMLifecycleDevice xDMLifecycleDevice) {
        this.device = xDMLifecycleDevice;
    }

    void setApplication(XDMLifecycleApplication xDMLifecycleApplication) {
        this.application = xDMLifecycleApplication;
    }

    Date getTimestamp() {
        return this.timestamp;
    }

    String getEventType() {
        return this.eventType;
    }

    XDMLifecycleEnvironment getEnvironment() {
        return this.environment;
    }

    XDMLifecycleDevice getDevice() {
        return this.device;
    }

    XDMLifecycleApplication getApplication() {
        return this.application;
    }
}
