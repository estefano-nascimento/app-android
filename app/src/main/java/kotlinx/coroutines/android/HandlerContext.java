package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonDisposableHandle;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ#\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\f2\n\u0010\u0006\u001a\u00060\rj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\f2\n\u0010\u0006\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0010\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u00192\n\u0010\u0006\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\n\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00192\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0010\u001a\u00020\u00008\u0017X\u0096\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0016\u0010'\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010)"}, d2 = {"Lkotlinx/coroutines/android/HandlerContext;", "Lkotlinx/coroutines/android/HandlerDispatcher;", "Lkotlinx/coroutines/Delay;", "Landroid/os/Handler;", "p0", "", "p1", "<init>", "(Landroid/os/Handler;Ljava/lang/String;)V", "", "p2", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "dispatch", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Lkotlinx/coroutines/DisposableHandle;", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "isDispatchNeeded", "(Lkotlin/coroutines/CoroutineContext;)Z", "Lkotlinx/coroutines/CancellableContinuation;", "FlutterError", "(JLkotlinx/coroutines/CancellableContinuation;)V", "toString", "()Ljava/lang/String;", "_immediate", "Lkotlinx/coroutines/android/HandlerContext;", "ColorUtilsCompanion", "Landroid/os/Handler;", "ColorUtils", "Z", "Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HandlerContext extends HandlerDispatcher implements Delay {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final HandlerContext IsEnabledMessageCompanion;
    private final Handler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;
    private volatile HandlerContext _immediate;

    private HandlerContext(Handler handler, String str, boolean z) {
        super(null);
        this.ColorUtilsCompanion = handler;
        this.ColorUtils = str;
        this.FlutterError = z;
        this._immediate = z ? this : null;
        HandlerContext handlerContext = this._immediate;
        if (handlerContext == null) {
            handlerContext = new HandlerContext(handler, str, true);
            this._immediate = handlerContext;
        }
        this.IsEnabledMessageCompanion = handlerContext;
    }

    public /* synthetic */ HandlerContext(Handler handler, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public HandlerContext(Handler handler, String str) {
        this(handler, str, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final boolean isDispatchNeeded(CoroutineContext p0) {
        return (this.FlutterError && Intrinsics.areEqual(Looper.myLooper(), this.ColorUtilsCompanion.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext p0, Runnable p1) {
        if (this.ColorUtilsCompanion.post(p1)) {
            return;
        }
        IsEnabledMessageCompanion(p0, p1);
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher, kotlinx.coroutines.Delay
    public final DisposableHandle IsEnabledMessageCompanion(long p0, final Runnable p1, CoroutineContext p2) {
        if (this.ColorUtilsCompanion.postDelayed(p1, RangesKt.coerceAtMost(p0, DurationKt.MAX_MILLIS))) {
            return new DisposableHandle() { // from class: kotlinx.coroutines.android.HandlerContext$$ExternalSyntheticLambda0
                @Override // kotlinx.coroutines.DisposableHandle
                public final void dispose() {
                    this.ColorUtils.ColorUtilsCompanion.removeCallbacks(p1);
                }
            };
        }
        IsEnabledMessageCompanion(p2, p1);
        return NonDisposableHandle.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(CoroutineContext p0, Runnable p1) {
        StringBuilder sb = new StringBuilder("The task was rejected, the handler underlying the dispatcher '");
        sb.append(this);
        sb.append("' was closed");
        JobKt.FlutterError(p0, new CancellationException(sb.toString()));
        Dispatchers.IsEnabledMessageCompanion().dispatch(p0, p1);
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher, kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        String strFlutterError = FlutterError();
        if (strFlutterError != null) {
            return strFlutterError;
        }
        String string = this.ColorUtils;
        if (string == null) {
            string = this.ColorUtilsCompanion.toString();
        }
        if (!this.FlutterError) {
            return string;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append(".immediate");
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        return (p0 instanceof HandlerContext) && ((HandlerContext) p0).ColorUtilsCompanion == this.ColorUtilsCompanion;
    }

    public final int hashCode() {
        return System.identityHashCode(this.ColorUtilsCompanion);
    }

    @Override // kotlinx.coroutines.Delay
    public final void FlutterError(long p0, final CancellableContinuation<? super Unit> p1) {
        final Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                p1.IsEnabledMessage(this, Unit.INSTANCE);
            }
        };
        if (this.ColorUtilsCompanion.postDelayed(runnable, RangesKt.coerceAtMost(p0, DurationKt.MAX_MILLIS))) {
            p1.FlutterError(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.android.HandlerContext$scheduleResumeAfterDelay$1
                public final void IsEnabledMessage(Throwable th) {
                    this.IsEnabledMessageCompanion.ColorUtilsCompanion.removeCallbacks(runnable);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    IsEnabledMessage(th);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        } else {
            IsEnabledMessageCompanion(p1.getColorUtilsCompanion(), runnable);
        }
    }

    @Override // kotlinx.coroutines.MainCoroutineDispatcher
    public final /* bridge */ /* synthetic */ MainCoroutineDispatcher IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.android.HandlerDispatcher
    public final /* bridge */ /* synthetic */ HandlerDispatcher IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
