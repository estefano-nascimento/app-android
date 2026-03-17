package com.auth0.android.request.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.HandlerCompat;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000e"}, d2 = {"Lcom/auth0/android/request/internal/DefaultThreadSwitcher;", "Lcom/auth0/android/request/internal/ThreadSwitcher;", "Ljava/util/concurrent/Executor;", "p0", "<init>", "(Ljava/util/concurrent/Executor;)V", "Ljava/lang/Runnable;", "", "IsEnabledMessageCompanion", "(Ljava/lang/Runnable;)V", "FlutterError", "IsEnabledMessage", "Ljava/util/concurrent/Executor;", "Landroid/os/Handler;", "Landroid/os/Handler;", "ColorUtilsCompanion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultThreadSwitcher implements ThreadSwitcher {
    private final Executor IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private volatile Handler ColorUtilsCompanion;

    private DefaultThreadSwitcher(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "");
        this.IsEnabledMessage = executor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DefaultThreadSwitcher(Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
            Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "");
            executor = executorServiceNewFixedThreadPool;
        }
        this(executor);
    }

    @Override // com.auth0.android.request.internal.ThreadSwitcher
    public final void FlutterError(Runnable p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtilsCompanion == null) {
            synchronized (this) {
                if (this.ColorUtilsCompanion == null) {
                    Looper mainLooper = Looper.getMainLooper();
                    Intrinsics.checkNotNullExpressionValue(mainLooper, "");
                    Handler handlerIsEnabledMessageCompanion = HandlerCompat.IsEnabledMessageCompanion(mainLooper);
                    Intrinsics.checkNotNullExpressionValue(handlerIsEnabledMessageCompanion, "");
                    this.ColorUtilsCompanion = handlerIsEnabledMessageCompanion;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        Handler handler = this.ColorUtilsCompanion;
        if (handler != null) {
            handler.post(p0);
        }
    }

    @Override // com.auth0.android.request.internal.ThreadSwitcher
    public final void IsEnabledMessageCompanion(Runnable p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.execute(p0);
    }

    public DefaultThreadSwitcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
