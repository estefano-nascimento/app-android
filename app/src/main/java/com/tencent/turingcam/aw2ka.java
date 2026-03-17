package com.tencent.turingcam;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes10.dex */
public class aw2ka {
    public static boolean a(AccessibilityServiceInfo accessibilityServiceInfo) {
        ServiceInfo serviceInfo;
        ApplicationInfo applicationInfo;
        ResolveInfo resolveInfo = accessibilityServiceInfo.getResolveInfo();
        if (resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null || (applicationInfo = serviceInfo.applicationInfo) == null) {
            return false;
        }
        if (applicationInfo.uid < 10000) {
            return true;
        }
        if (!TextUtils.isEmpty(applicationInfo.sourceDir) && !applicationInfo.sourceDir.startsWith("/data/")) {
            return true;
        }
        Object objA = pZo7n.a(ApplicationInfo.class, "seInfo", applicationInfo);
        if (!(objA instanceof String)) {
            return false;
        }
        String str = (String) objA;
        return str.contains("partition=product") || str.contains("partition=system_ext");
    }

    public static void a(StringBuilder sb, AccessibilityServiceInfo accessibilityServiceInfo) {
        sb.append(Integer.toHexString(accessibilityServiceInfo.eventTypes));
        sb.append(Global.COLON);
        sb.append(Integer.toHexString(accessibilityServiceInfo.feedbackType));
        sb.append(Global.COLON);
        sb.append(Integer.toHexString(accessibilityServiceInfo.flags));
        sb.append(Global.COLON);
        sb.append(Integer.toHexString(accessibilityServiceInfo.getCapabilities()));
        sb.append(Global.COLON);
        sb.append(accessibilityServiceInfo.getId());
    }
}
