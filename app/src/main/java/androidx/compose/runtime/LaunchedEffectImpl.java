package androidx.compose.runtime;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R5\u0010\u0016\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/runtime/LaunchedEffectImpl;", "Landroidx/compose/runtime/RememberObserver;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LaunchedEffectImpl implements RememberObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function2<CoroutineScope, Continuation<? super Unit>, Object> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Job IsEnabledMessage;
    private final CoroutineScope IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public LaunchedEffectImpl(CoroutineContext coroutineContext, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.FlutterError = function2;
        this.IsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessage(coroutineContext);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
        Job job = this.IsEnabledMessage;
        if (job != null) {
            JobKt__JobKt.IsEnabledMessage$default(job, "Old job was still running!", null, 2, null);
        }
        this.IsEnabledMessage = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, this.FlutterError, 3, null);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        Job job = this.IsEnabledMessage;
        if (job != null) {
            job.cancel((CancellationException) new LeftCompositionCancellationException());
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        Job job = this.IsEnabledMessage;
        if (job != null) {
            job.cancel((CancellationException) new LeftCompositionCancellationException());
        }
        this.IsEnabledMessage = null;
    }
}
