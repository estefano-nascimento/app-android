package com.tencent.could.component.common.ai.eventreport.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.dynatrace.android.agent.Global;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.tencent.could.component.common.ai.eventreport.api.EventReportConfig;
import com.tencent.could.component.common.ai.eventreport.api.EventReporter;
import com.tencent.could.component.common.ai.eventreport.entry.DeviceInfoEntry;
import java.util.UUID;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceInfoUtil {
    public static String createDeviceInfo() {
        DeviceInfoEntry deviceInfoEntry = new DeviceInfoEntry();
        deviceInfoEntry.setSdkVersion(EventReporter.getInstance().getEventReportConfig().getSdkVersion());
        deviceInfoEntry.setDeviceModel(Base64.encodeToString(getDeviceModel().getBytes(), 2));
        StringBuilder sb = new StringBuilder("android-");
        sb.append(Base64.encodeToString(String.valueOf(Build.VERSION.SDK_INT).getBytes(), 2));
        deviceInfoEntry.setOsVersion(sb.toString());
        Context context = EventReporter.getInstance().getContext();
        if (context == null) {
            try {
                return deviceInfoEntry.toJsonString();
            } catch (JSONException unused) {
                return "";
            }
        }
        deviceInfoEntry.setPackageName(context.getPackageName());
        deviceInfoEntry.setDeviceToken(getDeviceUuid(context));
        try {
            return deviceInfoEntry.toJsonString();
        } catch (JSONException unused2) {
            return "";
        }
    }

    public static String getDeviceModel() {
        String deviceModel = EventReporter.getInstance().getDeviceModel();
        if (!TextUtils.isEmpty(deviceModel)) {
            return deviceModel;
        }
        Context context = EventReporter.getInstance().getContext();
        String string = context == null ? EventReportConfig.STRING_INIT : context.getSharedPreferences("txy_comoon_share_data", 0).getString("txy_device_model", EventReportConfig.STRING_INIT);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        String str = Build.MODEL;
        EventReporter.getInstance().setDeviceModel(str);
        Context context2 = EventReporter.getInstance().getContext();
        if (context2 != null) {
            context2.getSharedPreferences("txy_comoon_share_data", 0).edit().putString("txy_device_model", str).apply();
        }
        return str;
    }

    public static String getDeviceUuid(Context context) {
        String str;
        String deviceId = EventReporter.getInstance().getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            if (context == null) {
                str = EventReportConfig.STRING_INIT;
            } else {
                String string = context.getSharedPreferences("txy_comoon_share_data", 0).getString(SpaySdk.DEVICE_ID, EventReportConfig.STRING_INIT);
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString().replace(Global.HYPHEN, "");
                    context.getSharedPreferences("txy_comoon_share_data", 0).edit().putString(SpaySdk.DEVICE_ID, string).apply();
                }
                if (TextUtils.isEmpty(string)) {
                    str = EventReportConfig.STRING_INIT;
                } else {
                    deviceId = string;
                    EventReporter.getInstance().setDeviceId(deviceId);
                }
            }
            deviceId = str;
            EventReporter.getInstance().setDeviceId(deviceId);
        }
        return deviceId;
    }
}
