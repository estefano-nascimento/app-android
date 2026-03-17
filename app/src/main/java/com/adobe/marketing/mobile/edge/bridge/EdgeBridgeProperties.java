package com.adobe.marketing.mobile.edge.bridge;

import com.adobe.marketing.mobile.services.AppState;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import com.appsamurai.storyly.exoplayer2.core.offline.DownloadService;

/* JADX INFO: loaded from: classes9.dex */
class EdgeBridgeProperties {
    private static final String LOG_SOURCE = "EdgeBridgeProperties";

    EdgeBridgeProperties() {
    }

    static String getCustomerPerspective() {
        if (ServiceProvider.getInstance().getAppContextService() != null) {
            return ServiceProvider.getInstance().getAppContextService().getAppState() == AppState.BACKGROUND ? "background" : DownloadService.KEY_FOREGROUND;
        }
        Log.trace("EdgeBridge", LOG_SOURCE, "getCustomerPerspective - Unable to access platform services to retrieve foreground/background state. Defaulting customer perspective to foreground.", new Object[0]);
        return DownloadService.KEY_FOREGROUND;
    }

    static String getApplicationIdentifier() {
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null) {
            return null;
        }
        String applicationName = deviceInfoService.getApplicationName();
        String applicationVersion = deviceInfoService.getApplicationVersion();
        String applicationVersionCode = deviceInfoService.getApplicationVersionCode();
        Object[] objArr = new Object[3];
        objArr[0] = applicationName;
        objArr[1] = !StringUtils.isNullOrEmpty(applicationVersion) ? String.format(" %s", applicationVersion) : "";
        objArr[2] = StringUtils.isNullOrEmpty(applicationVersionCode) ? "" : String.format(" (%s)", applicationVersionCode);
        return String.format("%s%s%s", objArr);
    }
}
