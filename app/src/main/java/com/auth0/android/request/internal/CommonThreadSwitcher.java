package com.auth0.android.request.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u00020\u00018\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lcom/auth0/android/request/internal/CommonThreadSwitcher;", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "p0", "<init>", "(Lcom/auth0/android/request/internal/ThreadSwitcher;)V", "Ljava/lang/Runnable;", "", "IsEnabledMessageCompanion", "(Ljava/lang/Runnable;)V", "FlutterError", "ColorUtilsCompanion", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "ColorUtils", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CommonThreadSwitcher implements ThreadSwitcher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile CommonThreadSwitcher IsEnabledMessageCompanion;
    private final ThreadSwitcher ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ThreadSwitcher ColorUtils;

    public CommonThreadSwitcher(ThreadSwitcher threadSwitcher) {
        Intrinsics.checkNotNullParameter(threadSwitcher, "");
        this.ColorUtilsCompanion = threadSwitcher;
        this.ColorUtils = threadSwitcher;
    }

    @Override // com.auth0.android.request.internal.ThreadSwitcher
    public final void FlutterError(Runnable p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.FlutterError(p0);
    }

    @Override // com.auth0.android.request.internal.ThreadSwitcher
    public final void IsEnabledMessageCompanion(Runnable p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.IsEnabledMessageCompanion(p0);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/auth0/android/request/internal/CommonThreadSwitcher$Companion;", "", "<init>", "()V", "Lcom/auth0/android/request/internal/CommonThreadSwitcher;", "FlutterError", "()Lcom/auth0/android/request/internal/CommonThreadSwitcher;", "IsEnabledMessageCompanion", "Lcom/auth0/android/request/internal/CommonThreadSwitcher;", "ColorUtilsCompanion"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final CommonThreadSwitcher FlutterError() {
            if (CommonThreadSwitcher.IsEnabledMessageCompanion == null) {
                synchronized (this) {
                    if (CommonThreadSwitcher.IsEnabledMessageCompanion == null) {
                        Companion companion = CommonThreadSwitcher.INSTANCE;
                        CommonThreadSwitcher.IsEnabledMessageCompanion = new CommonThreadSwitcher(new DefaultThreadSwitcher(null, 1, null));
                    }
                    Unit unit = Unit.INSTANCE;
                }
                CommonThreadSwitcher commonThreadSwitcher = CommonThreadSwitcher.IsEnabledMessageCompanion;
                Intrinsics.checkNotNull(commonThreadSwitcher);
                return commonThreadSwitcher;
            }
            CommonThreadSwitcher commonThreadSwitcher2 = CommonThreadSwitcher.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(commonThreadSwitcher2);
            return commonThreadSwitcher2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
