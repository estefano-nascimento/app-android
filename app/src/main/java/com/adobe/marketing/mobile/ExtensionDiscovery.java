package com.adobe.marketing.mobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "getExtensions", "(Landroid/content/Context;)Ljava/util/List;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtensionDiscovery {
    private static final String LOG_TAG = "ExtensionDiscovery";
    private static final String SERVICE_NAME = "com.adobe.marketing.mobile.ExtensionDiscoveryService";

    public final List<Class<? extends Extension>> getExtensions(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            try {
                ServiceInfo serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, SERVICE_NAME), 128);
                Intrinsics.checkNotNullExpressionValue(serviceInfo, "");
                Bundle bundle = serviceInfo.metaData;
                Unit unit = null;
                if (bundle != null) {
                    Set<String> setKeySet = bundle.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "");
                    for (String str : setKeySet) {
                        try {
                            Class<?> cls = Class.forName(str);
                            if (!(cls instanceof Class)) {
                                cls = null;
                            }
                            if (cls != null) {
                                linkedHashSet.add(cls);
                                StringBuilder sb = new StringBuilder();
                                sb.append("Discovered extension: ");
                                sb.append(str);
                                sb.append(" bundled with the app.");
                                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, sb.toString(), new Object[0]);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Class ");
                                sb2.append(str);
                                sb2.append(" is not a valid Extension.");
                                Log.debug(CoreConstants.LOG_TAG, LOG_TAG, sb2.toString(), new Object[0]);
                            }
                        } catch (Exception e) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Failed to load extension class ");
                            sb3.append(str);
                            sb3.append(" - ");
                            sb3.append(e.getCause());
                            Log.warning(CoreConstants.LOG_TAG, LOG_TAG, sb3.toString(), new Object[0]);
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "No metadata found for service com.adobe.marketing.mobile.ExtensionDiscoveryService.", new Object[0]);
                }
            } catch (Exception e2) {
                StringBuilder sb4 = new StringBuilder("Error ");
                sb4.append(e2);
                sb4.append(" during extension discovery.");
                Log.warning(CoreConstants.LOG_TAG, LOG_TAG, sb4.toString(), new Object[0]);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.warning(CoreConstants.LOG_TAG, LOG_TAG, "Service com.adobe.marketing.mobile.ExtensionDiscoveryService not found.", new Object[0]);
        }
        StringBuilder sb5 = new StringBuilder("Found ");
        sb5.append(linkedHashSet.size());
        sb5.append(" extensions.");
        Log.debug(CoreConstants.LOG_TAG, LOG_TAG, sb5.toString(), new Object[0]);
        return CollectionsKt.toList(linkedHashSet);
    }
}
