package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\"\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\r"}, d2 = {"Landroidx/compose/runtime/Latch;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Z", "FlutterError", "", "Lkotlin/coroutines/Continuation;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtilsCompanion", "()Z", "ColorUtils", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Latch {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Object IsEnabledMessageCompanion = new Object();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<Continuation<Unit>> ColorUtilsCompanion = new ArrayList();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<Continuation<Unit>> IsEnabledMessage = new ArrayList();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean FlutterError = true;

    public final Object IsEnabledMessageCompanion(Continuation<? super Unit> continuation) {
        if (ColorUtilsCompanion()) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        synchronized (this.IsEnabledMessageCompanion) {
            this.ColorUtilsCompanion.add(cancellableContinuationImpl2);
        }
        cancellableContinuationImpl2.FlutterError((Function1<? super Throwable, Unit>) new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Latch$await$2$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Throwable th) {
                FlutterError(th);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Throwable th) {
                Object obj = this.FlutterError.IsEnabledMessageCompanion;
                Latch latch = this.FlutterError;
                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl2;
                synchronized (obj) {
                    latch.ColorUtilsCompanion.remove(cancellableContinuation);
                    Unit unit = Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    public final boolean ColorUtilsCompanion() {
        boolean z;
        synchronized (this.IsEnabledMessageCompanion) {
            z = this.FlutterError;
        }
        return z;
    }
}
