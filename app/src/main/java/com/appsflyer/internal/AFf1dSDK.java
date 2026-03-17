package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1dSDK {
    private static /* synthetic */ boolean values(AFf1dSDK aFf1dSDK, String str) {
        return AFInAppEventParameterName(str, TimeUnit.HOURS, 1L);
    }

    private static boolean AFInAppEventParameterName(String str, TimeUnit timeUnit, long j) {
        Long longOrNull;
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(timeUnit, "");
        if (str != null && (longOrNull = StringsKt.toLongOrNull(str)) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(Boolean.valueOf(Math.abs(longOrNull.longValue() - TimeUnit.MILLISECONDS.toSeconds(AFb1tSDK.AFInAppEventType().values().unregisterClient().AFKeystoreWrapper())) < timeUnit.toSeconds(1L)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
            if (thM1875exceptionOrNullimpl != null) {
                StringBuilder sb = new StringBuilder("Could not convert ");
                sb.append(str);
                sb.append(" to TS");
                AFLogger.afErrorLog(sb.toString(), thM1875exceptionOrNullimpl);
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = null;
            }
            Boolean bool = (Boolean) objM1872constructorimpl;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    public final boolean AFInAppEventParameterName(String str) {
        return values(this, str);
    }
}
