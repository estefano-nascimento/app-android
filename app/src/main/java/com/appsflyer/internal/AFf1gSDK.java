package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u001b\u0010\t\u001a\u00020\u000b8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0011\u001a\u00020\u000b8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lcom/appsflyer/internal/AFf1gSDK;", "", "Lcom/appsflyer/internal/AFd1pSDK;", "p0", "Lcom/appsflyer/internal/AFf1cSDK;", "p1", "<init>", "(Lcom/appsflyer/internal/AFd1pSDK;Lcom/appsflyer/internal/AFf1cSDK;)V", "", "AFInAppEventType", "()J", "", "AFInAppEventParameterName", "()Z", "Lcom/appsflyer/internal/AFd1pSDK;", "valueOf", "Lkotlin/Lazy;", "values", "AFKeystoreWrapper", "Lcom/appsflyer/internal/AFf1cSDK;", "AFa1vSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFf1gSDK {
    private static final long valueOf = TimeUnit.HOURS.toSeconds(24);

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    private final Lazy AFInAppEventType;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    private final AFd1pSDK valueOf;

    /* JADX INFO: renamed from: AFKeystoreWrapper, reason: from kotlin metadata */
    private final AFf1cSDK AFInAppEventParameterName;
    private final Lazy values;

    public AFf1gSDK(AFd1pSDK aFd1pSDK, AFf1cSDK aFf1cSDK) {
        Intrinsics.checkNotNullParameter(aFd1pSDK, "");
        Intrinsics.checkNotNullParameter(aFf1cSDK, "");
        this.valueOf = aFd1pSDK;
        this.AFInAppEventParameterName = aFf1cSDK;
        this.AFInAppEventType = LazyKt.lazy(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFf1gSDK.3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: AFKeystoreWrapper, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(Boolean.parseBoolean(AFf1gSDK.this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.sandbox")));
            }

            {
                super(0);
            }
        });
        this.values = LazyKt.lazy(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFf1gSDK.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: valueOf, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(Boolean.parseBoolean(AFf1gSDK.this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.staging")));
            }

            {
                super(0);
            }
        });
    }

    public final boolean values() {
        return ((Boolean) this.AFInAppEventType.getValue()).booleanValue();
    }

    public final boolean AFKeystoreWrapper() {
        return ((Boolean) this.values.getValue()).booleanValue();
    }

    public final long AFInAppEventType() {
        Object objM1872constructorimpl;
        String strAFInAppEventParameterName = this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.cache.max-age-fallback");
        if (strAFInAppEventParameterName == null) {
            return valueOf;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AFf1gSDK aFf1gSDK = this;
            objM1872constructorimpl = Result.m1872constructorimpl(Long.valueOf(Long.parseLong(strAFInAppEventParameterName)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
        if (thM1875exceptionOrNullimpl != null) {
            StringBuilder sb = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
            sb.append(thM1875exceptionOrNullimpl.getMessage());
            AFLogger.afErrorLog(sb.toString(), thM1875exceptionOrNullimpl);
            objM1872constructorimpl = Long.valueOf(valueOf);
        }
        return ((Number) objM1872constructorimpl).longValue();
    }

    public final boolean AFInAppEventParameterName() {
        AFh1sSDK aFh1sSDK;
        AFh1oSDK aFh1oSDK = this.AFInAppEventParameterName.valueOf;
        if (aFh1oSDK == null) {
            AFg1pSDK.i$default(AFLogger.INSTANCE, AFg1jSDK.REMOTE_CONTROL, "active config is missing - fetching from CDN", false, 4, null);
            return true;
        }
        AFh1qSDK aFh1qSDK = aFh1oSDK.AFInAppEventParameterName;
        return ((aFh1qSDK == null || (aFh1sSDK = aFh1qSDK.values) == null) ? false : aFh1sSDK.valueOf()) || System.currentTimeMillis() - this.AFInAppEventParameterName.AFInAppEventType > TimeUnit.SECONDS.toMillis(this.AFInAppEventParameterName.values);
    }
}
