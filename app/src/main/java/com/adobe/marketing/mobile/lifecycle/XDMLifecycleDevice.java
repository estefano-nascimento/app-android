package com.adobe.marketing.mobile.lifecycle;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class XDMLifecycleDevice {
    private String manufacturer;
    private String model;
    private String modelNumber;
    private int screenHeight;
    private int screenWidth;
    private XDMLifecycleDeviceTypeEnum type;

    XDMLifecycleDevice() {
    }

    Map<String, Object> serializeToXdm() {
        HashMap map = new HashMap();
        String str = this.manufacturer;
        if (str != null) {
            map.put("manufacturer", str);
        }
        String str2 = this.model;
        if (str2 != null) {
            map.put("model", str2);
        }
        String str3 = this.modelNumber;
        if (str3 != null) {
            map.put("modelNumber", str3);
        }
        int i = this.screenHeight;
        if (i > 0) {
            map.put("screenHeight", Integer.valueOf(i));
        }
        int i2 = this.screenWidth;
        if (i2 > 0) {
            map.put("screenWidth", Integer.valueOf(i2));
        }
        XDMLifecycleDeviceTypeEnum xDMLifecycleDeviceTypeEnum = this.type;
        if (xDMLifecycleDeviceTypeEnum != null) {
            map.put("type", xDMLifecycleDeviceTypeEnum.toString());
        }
        return map;
    }

    void setType(XDMLifecycleDeviceTypeEnum xDMLifecycleDeviceTypeEnum) {
        this.type = xDMLifecycleDeviceTypeEnum;
    }

    void setScreenWidth(int i) {
        this.screenWidth = i;
    }

    void setScreenHeight(int i) {
        this.screenHeight = i;
    }

    void setModelNumber(String str) {
        this.modelNumber = str;
    }

    void setModel(String str) {
        this.model = str;
    }

    void setManufacturer(String str) {
        this.manufacturer = str;
    }

    XDMLifecycleDeviceTypeEnum getType() {
        return this.type;
    }

    int getScreenWidth() {
        return this.screenWidth;
    }

    int getScreenHeight() {
        return this.screenHeight;
    }

    String getModelNumber() {
        return this.modelNumber;
    }

    String getModel() {
        return this.model;
    }

    String getManufacturer() {
        return this.manufacturer;
    }
}
