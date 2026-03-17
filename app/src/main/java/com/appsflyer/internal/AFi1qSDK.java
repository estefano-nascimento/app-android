package com.appsflyer.internal;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class AFi1qSDK extends AFi1pSDK {
    private final AFd1mSDK AFKeystoreWrapper;
    final ProviderInfo valueOf;

    public AFi1qSDK(ProviderInfo providerInfo, Runnable runnable, AFd1mSDK aFd1mSDK) {
        super("af_referrer", providerInfo.authority, runnable);
        this.AFKeystoreWrapper = aFd1mSDK;
        this.valueOf = providerInfo;
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final void AFInAppEventType(final Context context) {
        this.AFKeystoreWrapper.AFInAppEventParameterName().execute(new Runnable() { // from class: com.appsflyer.internal.AFi1qSDK.5
            /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00f1  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instruction units count: 311
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFi1qSDK.AnonymousClass5.run():void");
            }
        });
    }

    public static ContentProviderClient AFInAppEventParameterName(Context context, Uri uri) {
        try {
            return context.getContentResolver().acquireUnstableContentProviderClient(uri);
        } catch (SecurityException e) {
            AFLogger.INSTANCE.e(AFg1jSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to SecurityException", e, false);
            return null;
        } catch (Throwable th) {
            AFLogger.INSTANCE.e(AFg1jSDK.PREINSTALL, "Failed to acquire unstable content providerClient due to unexpected throwable", th, false);
            return null;
        }
    }
}
