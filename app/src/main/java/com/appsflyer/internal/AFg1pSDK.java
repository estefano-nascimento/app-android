package com.appsflyer.internal;

import com.google.maps.android.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0014\b&\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJO\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\fJ)\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\fJ)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\fJ\u001d\u0010\u0019\u001a\u00020\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u0006*\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001aR\u001a\u0010 \u001a\u00020\b8\u0017X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f"}, d2 = {"Lcom/appsflyer/internal/AFg1pSDK;", "", "<init>", "()V", "Lcom/appsflyer/internal/AFg1jSDK;", "p0", "", "p1", "", "p2", "", "d", "(Lcom/appsflyer/internal/AFg1jSDK;Ljava/lang/String;Z)V", "", "p3", "p4", "p5", "p6", "e", "(Lcom/appsflyer/internal/AFg1jSDK;Ljava/lang/String;Ljava/lang/Throwable;ZZZZ)V", "force", "(Lcom/appsflyer/internal/AFg1jSDK;Ljava/lang/String;)V", "i", "v", "w", "AFKeystoreWrapper", "(Ljava/lang/String;Lcom/appsflyer/internal/AFg1jSDK;)Ljava/lang/String;", "withTag$SDK_prodRelease", "values", "Z", "getShouldExtendMsg", "()Z", "shouldExtendMsg", "AFa1uSDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AFg1pSDK {
    public static long valueOf = System.currentTimeMillis();

    /* JADX INFO: renamed from: values, reason: from kotlin metadata */
    private final boolean shouldExtendMsg;

    public static /* synthetic */ void d$default(AFg1pSDK aFg1pSDK, AFg1jSDK aFg1jSDK, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        aFg1pSDK.d(aFg1jSDK, str, z);
    }

    public static /* synthetic */ void e$default(AFg1pSDK aFg1pSDK, AFg1jSDK aFg1jSDK, String str, Throwable th, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException();
        }
        aFg1pSDK.e(aFg1jSDK, str, th, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? true : z3, (i & 64) != 0 ? true : z4);
    }

    public static /* synthetic */ void i$default(AFg1pSDK aFg1pSDK, AFg1jSDK aFg1jSDK, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        aFg1pSDK.i(aFg1jSDK, str, z);
    }

    public static /* synthetic */ void w$default(AFg1pSDK aFg1pSDK, AFg1jSDK aFg1jSDK, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        aFg1pSDK.w(aFg1jSDK, str, z);
    }

    public static /* synthetic */ void v$default(AFg1pSDK aFg1pSDK, AFg1jSDK aFg1jSDK, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException();
        }
        if ((i & 4) != 0) {
            z = true;
        }
        aFg1pSDK.v(aFg1jSDK, str, z);
    }

    public final String withTag$SDK_prodRelease(String str, AFg1jSDK aFg1jSDK) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        StringBuilder sb = new StringBuilder("[");
        sb.append(aFg1jSDK.AFInAppEventParameterName);
        sb.append("] ");
        sb.append(str);
        return sb.toString();
    }

    protected final String AFKeystoreWrapper(String str, AFg1jSDK aFg1jSDK) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            str = BuildConfig.TRAVIS;
        }
        String strWithTag$SDK_prodRelease = withTag$SDK_prodRelease(str, aFg1jSDK);
        if (!getShouldExtendMsg()) {
            return strWithTag$SDK_prodRelease;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(System.currentTimeMillis() - valueOf);
        sb.append(") [");
        sb.append(Thread.currentThread().getName());
        sb.append("] ");
        sb.append(strWithTag$SDK_prodRelease);
        return sb.toString();
    }

    public void w(AFg1jSDK p0, String p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public final void w(AFg1jSDK aFg1jSDK, String str) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        w$default(this, aFg1jSDK, str, false, 4, null);
    }

    public void v(AFg1jSDK p0, String p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public final void v(AFg1jSDK aFg1jSDK, String str) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        v$default(this, aFg1jSDK, str, false, 4, null);
    }

    public void i(AFg1jSDK p0, String p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public final void i(AFg1jSDK aFg1jSDK, String str) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        i$default(this, aFg1jSDK, str, false, 4, null);
    }

    public boolean getShouldExtendMsg() {
        return this.shouldExtendMsg;
    }

    public void force(AFg1jSDK p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public void e(AFg1jSDK p0, String p1, Throwable p2, boolean p3, boolean p4, boolean p5, boolean p6) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
    }

    public final void e(AFg1jSDK aFg1jSDK, String str, Throwable th, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1jSDK, str, th, z, z2, z3, false, 64, null);
    }

    public final void e(AFg1jSDK aFg1jSDK, String str, Throwable th, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1jSDK, str, th, z, z2, false, false, 96, null);
    }

    public final void e(AFg1jSDK aFg1jSDK, String str, Throwable th, boolean z) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1jSDK, str, th, z, false, false, false, 112, null);
    }

    public final void e(AFg1jSDK aFg1jSDK, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(th, "");
        e$default(this, aFg1jSDK, str, th, false, false, false, false, 120, null);
    }

    public void d(AFg1jSDK p0, String p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public final void d(AFg1jSDK aFg1jSDK, String str) {
        Intrinsics.checkNotNullParameter(aFg1jSDK, "");
        Intrinsics.checkNotNullParameter(str, "");
        d$default(this, aFg1jSDK, str, false, 4, null);
    }
}
