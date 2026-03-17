package androidx.work;

import androidx.work.impl.utils.futures.SettableFuture;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J(\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006*\u00020\u00030\u00032\n\u0010\u0006\u001a\u0006*\u00020\u00050\u0005H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u0006*\u00028\u00008\u0000H\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\r\u001a\u0006*\u00028\u00008\u00002\u0006\u0010\u0004\u001a\u00020\u000f2\n\u0010\u0006\u001a\u0006*\u00020\u00100\u0010H\u0096\u0003¢\u0006\u0004\b\r\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/work/JobListenableFuture;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lcom/google/common/util/concurrent/ListenableFuture;", "Ljava/lang/Runnable;", "p0", "Ljava/util/concurrent/Executor;", "p1", "", "addListener", "(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V", "", "cancel", "(Z)Z", "get", "()Ljava/lang/Object;", "", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "isCancelled", "()Z", "isDone", "Landroidx/work/impl/utils/futures/SettableFuture;", "ColorUtilsCompanion", "Landroidx/work/impl/utils/futures/SettableFuture;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class JobListenableFuture<R> implements ListenableFuture<R> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final SettableFuture<R> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.work.JobListenableFuture$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", "p0", "", "FlutterError", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 5, 1})
    static final class AnonymousClass1 extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ JobListenableFuture<R> FlutterError;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            FlutterError(th);
            return Unit.INSTANCE;
        }

        public final void FlutterError(Throwable th) {
            if (th == null) {
                if (!this.FlutterError.IsEnabledMessageCompanion.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            } else {
                if (th instanceof CancellationException) {
                    this.FlutterError.IsEnabledMessageCompanion.cancel(true);
                    return;
                }
                SettableFuture settableFuture = this.FlutterError.IsEnabledMessageCompanion;
                Throwable cause = th.getCause();
                if (cause != null) {
                    th = cause;
                }
                settableFuture.IsEnabledMessage(th);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.IsEnabledMessageCompanion.isDone();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.IsEnabledMessageCompanion.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final R get(long p0, TimeUnit p1) {
        return this.IsEnabledMessageCompanion.get(p0, p1);
    }

    @Override // java.util.concurrent.Future
    public final R get() {
        return this.IsEnabledMessageCompanion.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean p0) {
        return this.IsEnabledMessageCompanion.cancel(p0);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable p0, Executor p1) {
        this.IsEnabledMessageCompanion.addListener(p0, p1);
    }
}
