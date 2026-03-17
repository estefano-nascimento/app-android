package com.appsflyer.internal;

import android.app.Activity;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class AFh1cSDK implements AFh1iSDK {
    private String valueOf;

    @Override // com.appsflyer.internal.AFh1iSDK
    public final void valueOf(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        String str = this.valueOf;
        if (str == null || str.length() == 0) {
            this.valueOf = values(activity);
        }
    }

    @Override // com.appsflyer.internal.AFh1iSDK
    public final String AFInAppEventParameterName(Activity activity) {
        String str = this.valueOf;
        this.valueOf = null;
        String str2 = str;
        return (str2 == null || str2.length() == 0) ? values(activity) : str;
    }

    private static String values(Activity activity) {
        Uri uriAFKeystoreWrapper = AFc1cSDK.AFKeystoreWrapper(activity != null ? activity.getIntent() : null);
        String string = uriAFKeystoreWrapper != null ? uriAFKeystoreWrapper.toString() : null;
        if (string == null) {
            string = "";
        }
        if (valueOf(string)) {
            return null;
        }
        return string;
    }

    private static boolean valueOf(String str) {
        return StringsKt.startsWith$default(str, "android-app://", false, 2, (Object) null);
    }

    @Override // com.appsflyer.internal.AFh1iSDK
    public final String AFInAppEventType(Activity activity) {
        Uri referrer = (activity == null || activity.getIntent() == null) ? null : activity.getReferrer();
        String string = referrer != null ? referrer.toString() : null;
        return string == null ? "" : string;
    }
}
