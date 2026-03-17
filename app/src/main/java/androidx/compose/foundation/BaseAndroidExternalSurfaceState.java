package androidx.compose.foundation;

import android.view.Surface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013RZ\u0010\u000e\u001aF\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0015¢\u0006\u0002\b\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001bR?\u0010\u000f\u001a+\u0012\u0004\u0012\u00020\u0007\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\b¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001c¢\u0006\u0002\b\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR)\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001e¢\u0006\u0002\b\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0011\u0010\f\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010 "}, d2 = {"Landroidx/compose/foundation/BaseAndroidExternalSurfaceState;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "Landroidx/compose/foundation/SurfaceScope;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroid/view/Surface;", "", "p1", "p2", "", "IsEnabledMessage", "(Landroid/view/Surface;II)V", "FlutterError", "IsEnabledMessageCompanion", "(Landroid/view/Surface;)V", "Lkotlinx/coroutines/Job;", "ColorUtilsCompanion", "Lkotlinx/coroutines/Job;", "ColorUtils", "Lkotlin/Function5;", "Landroidx/compose/foundation/SurfaceCoroutineScope;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function5;", "Lkotlin/Function3;", "Lkotlin/jvm/functions/Function3;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 8, 0}, xi = 48)
abstract class BaseAndroidExternalSurfaceState implements AndroidExternalSurfaceScope, SurfaceScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CoroutineScope IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Job ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Function3<? super Surface, ? super Integer, ? super Integer, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function5<? super SurfaceCoroutineScope, ? super Surface, ? super Integer, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super Surface, Unit> ColorUtilsCompanion;

    public BaseAndroidExternalSurfaceState(CoroutineScope coroutineScope) {
        this.IsEnabledMessage = coroutineScope;
    }

    public final void FlutterError(Surface p0, int p1, int p2) {
        if (this.FlutterError != null) {
            this.ColorUtils = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessage, null, CoroutineStart.UNDISPATCHED, new BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1(this, p0, p1, p2, null), 1, null);
        }
    }

    public final void IsEnabledMessage(Surface p0, int p1, int p2) {
        Function3<? super Surface, ? super Integer, ? super Integer, Unit> function3 = this.IsEnabledMessageCompanion;
        if (function3 != null) {
            function3.invoke(p0, Integer.valueOf(p1), Integer.valueOf(p2));
        }
    }

    public final void IsEnabledMessageCompanion(Surface p0) {
        Function1<? super Surface, Unit> function1 = this.ColorUtilsCompanion;
        if (function1 != null) {
            function1.invoke(p0);
        }
        Job job = this.ColorUtils;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.ColorUtils = null;
    }
}
