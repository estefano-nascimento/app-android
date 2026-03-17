package com.appsflyer.internal;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFh1dSDK implements AFh1bSDK {
    private PluginInfo AFInAppEventParameterName = new PluginInfo(Plugin.NATIVE, "6.12.6", null, 4, null);

    @Override // com.appsflyer.internal.AFh1bSDK
    public final Map<String, Object> AFKeystoreWrapper() {
        Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("platform", this.AFInAppEventParameterName.getPlugin().getPluginName()), TuplesKt.to(EventHubConstants.EventDataKeys.VERSION, this.AFInAppEventParameterName.getVersion()));
        if (true ^ this.AFInAppEventParameterName.getAdditionalParams().isEmpty()) {
            mapMutableMapOf.put("extras", this.AFInAppEventParameterName.getAdditionalParams());
        }
        return mapMutableMapOf;
    }

    @Override // com.appsflyer.internal.AFh1bSDK
    public final void values(PluginInfo pluginInfo) {
        Intrinsics.checkNotNullParameter(pluginInfo, "");
        this.AFInAppEventParameterName = pluginInfo;
    }
}
