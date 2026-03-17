package com.appsflyer.internal;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1dSDK {
    public static boolean AFInAppEventType(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int iAFInAppEventParameterName = AFc1tSDK.AFInAppEventParameterName(str);
        int iAFInAppEventParameterName2 = AFc1tSDK.AFInAppEventParameterName(str2);
        Pair<Integer, Integer> pairAFKeystoreWrapper = AFe1zSDK.AFKeystoreWrapper(str2);
        Pair<Integer, Integer> pairAFInAppEventType = AFe1zSDK.AFInAppEventType(str2);
        return (iAFInAppEventParameterName2 == -1 || pairAFKeystoreWrapper != null) ? pairAFInAppEventType != null ? pairAFInAppEventType.getFirst().intValue() <= iAFInAppEventParameterName && iAFInAppEventParameterName <= pairAFInAppEventType.getSecond().intValue() : pairAFKeystoreWrapper != null && pairAFKeystoreWrapper.getFirst().intValue() <= iAFInAppEventParameterName && iAFInAppEventParameterName <= pairAFKeystoreWrapper.getSecond().intValue() : iAFInAppEventParameterName2 == iAFInAppEventParameterName;
    }
}
