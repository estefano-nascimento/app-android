package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0012H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u001bJ*\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\u000e\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010 J\"\u0010\u000e\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u000fJ\"\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010%R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010&R\u0018\u0010\u0016\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u0014\u0010\u001e\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010*R \u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0011\u0010,\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0016\u00101\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0011\u00106\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b4\u00105R\u0011\u0010/\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b6\u00107R\u0011\u00102\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b1\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroid/view/WindowInsetsAnimationControlListener;", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "p0", "Landroid/view/View;", "p1", "Landroidx/compose/foundation/layout/SideCalculator;", "p2", "Landroidx/compose/ui/unit/Density;", "p3", "<init>", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;Landroid/view/View;Landroidx/compose/foundation/layout/SideCalculator;Landroidx/compose/ui/unit/Density;)V", "", "ColorUtils", "()V", "Landroidx/compose/ui/unit/Velocity;", "", "", "IsEnabledMessageCompanion", "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/WindowInsetsAnimationController;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCancelled", "(Landroid/view/WindowInsetsAnimationController;)V", "onFinished", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "ColorUtilsCompanion", "(JJI)J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JI)J", "", "onReady", "(Landroid/view/WindowInsetsAnimationController;I)V", "(JF)J", "Landroid/view/WindowInsetsAnimationController;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "Landroid/os/CancellationSignal;", "Landroid/os/CancellationSignal;", "Lkotlinx/coroutines/CancellableContinuation;", "FlutterError", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/ui/unit/Density;", "Messages_gKt", "Z", "WakelockPlusApiCompanion", "WakelockPlusApi", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "Landroidx/compose/foundation/layout/SideCalculator;", "ToggleMessage", "Landroid/view/View;", "Landroidx/compose/foundation/layout/AndroidWindowInsets;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WindowInsetsNestedScrollConnection implements NestedScrollConnection, WindowInsetsAnimationControlListener {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CancellationSignal ColorUtilsCompanion = new CancellationSignal();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Job IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    CancellableContinuation<? super WindowInsetsAnimationController> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Density FlutterError;
    WindowInsetsAnimationController IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final View Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SideCalculator ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private float ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final AndroidWindowInsets WakelockPlusApi;

    public WindowInsetsNestedScrollConnection(AndroidWindowInsets androidWindowInsets, View view, SideCalculator sideCalculator, Density density) {
        this.WakelockPlusApi = androidWindowInsets;
        this.Messages_gKt = view;
        this.ToggleMessage = sideCalculator;
        this.FlutterError = density;
    }

    public static final /* synthetic */ void ColorUtils(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, float f) {
        WindowInsetsAnimationController windowInsetsAnimationController = windowInsetsNestedScrollConnection.IsEnabledMessageCompanion;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.setInsetsAndAlpha(windowInsetsNestedScrollConnection.ToggleMessage.cV_(windowInsetsAnimationController.getCurrentInsets(), MathKt.roundToInt(f)), 1.0f, 0.0f);
        }
    }

    private final void ColorUtilsCompanion() {
        if (this.WakelockPlusApiCompanion) {
            return;
        }
        this.WakelockPlusApiCompanion = true;
        WindowInsetsController windowInsetsController = this.Messages_gKt.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.controlWindowInsetsAnimation(this.WakelockPlusApi.getFlutterError(), -1L, null, this.ColorUtilsCompanion, ComponentDialog$$ExternalSyntheticApiModelOutline0.aw_(this));
        }
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtils(long p0, int p1) {
        return ColorUtilsCompanion(p0, this.ToggleMessage.ColorUtilsCompanion(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0)));
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long ColorUtilsCompanion(long p0, long p1, int p2) {
        return ColorUtilsCompanion(p1, this.ToggleMessage.IsEnabledMessageCompanion(Offset.ToggleMessage(p1), Offset.Messages_gKt(p1)));
    }

    private final long ColorUtilsCompanion(long p0, float p1) {
        Job job = this.IsEnabledMessage;
        if (job != null) {
            job.cancel((CancellationException) new WindowInsetsAnimationCancelledException());
            this.IsEnabledMessage = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.IsEnabledMessageCompanion;
        if (p1 != 0.0f) {
            if (this.WakelockPlusApi.FlutterError() != (p1 > 0.0f) || windowInsetsAnimationController != null) {
                if (windowInsetsAnimationController == null) {
                    this.ToggleMessageCompanion = 0.0f;
                    ColorUtilsCompanion();
                    return this.ToggleMessage.ColorUtilsCompanion(p0);
                }
                int iCW_ = this.ToggleMessage.cW_(windowInsetsAnimationController.getHiddenStateInsets());
                int iCW_2 = this.ToggleMessage.cW_(windowInsetsAnimationController.getShownStateInsets());
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iCW_3 = this.ToggleMessage.cW_(currentInsets);
                if (iCW_3 == (p1 > 0.0f ? iCW_2 : iCW_)) {
                    this.ToggleMessageCompanion = 0.0f;
                    Offset.Companion companion = Offset.ColorUtilsCompanion;
                    return Offset.Companion.IsEnabledMessageCompanion();
                }
                float f = iCW_3 + p1 + this.ToggleMessageCompanion;
                int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(f), iCW_, iCW_2);
                this.ToggleMessageCompanion = f - MathKt.roundToInt(f);
                if (iCoerceIn != iCW_3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(this.ToggleMessage.cV_(currentInsets, iCoerceIn), 1.0f, 0.0f);
                }
                return this.ToggleMessage.ColorUtilsCompanion(p0);
            }
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object ColorUtils(long j, Continuation<? super Velocity> continuation) {
        return IsEnabledMessageCompanion(j, this.ToggleMessage.ColorUtilsCompanion(Velocity.IsEnabledMessageCompanion(j), Velocity.IsEnabledMessage(j)), false, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object ColorUtils(long j, long j2, Continuation<? super Velocity> continuation) {
        return IsEnabledMessageCompanion(j2, this.ToggleMessage.IsEnabledMessageCompanion(Velocity.IsEnabledMessageCompanion(j2), Velocity.IsEnabledMessage(j2)), true, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(long r26, float r28, boolean r29, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r30) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.IsEnabledMessageCompanion(long, float, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onReady(WindowInsetsAnimationController p0, int p1) {
        this.IsEnabledMessageCompanion = p0;
        this.WakelockPlusApiCompanion = false;
        CancellableContinuation<? super WindowInsetsAnimationController> cancellableContinuation = this.ColorUtils;
        if (cancellableContinuation != null) {
            cancellableContinuation.FlutterError(p0, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.onReady.1
                public final void IsEnabledMessage(Throwable th) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    IsEnabledMessage(th);
                    return Unit.INSTANCE;
                }
            });
        }
        this.ColorUtils = null;
    }

    public final void onFinished(WindowInsetsAnimationController p0) {
        ColorUtils();
    }

    public final void onCancelled(WindowInsetsAnimationController p0) {
        ColorUtils();
    }

    private final void ColorUtils() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.IsEnabledMessageCompanion;
        if (windowInsetsAnimationController2 != null && windowInsetsAnimationController2.isReady() && (windowInsetsAnimationController = this.IsEnabledMessageCompanion) != null) {
            windowInsetsAnimationController.finish(this.WakelockPlusApi.FlutterError());
        }
        this.IsEnabledMessageCompanion = null;
        CancellableContinuation<? super WindowInsetsAnimationController> cancellableContinuation = this.ColorUtils;
        if (cancellableContinuation != null) {
            cancellableContinuation.FlutterError(null, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$animationEnded$1
                public final void ColorUtilsCompanion(Throwable th) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    ColorUtilsCompanion(th);
                    return Unit.INSTANCE;
                }
            });
        }
        this.ColorUtils = null;
        Job job = this.IsEnabledMessage;
        if (job != null) {
            job.cancel((CancellationException) new WindowInsetsAnimationCancelledException());
        }
        this.IsEnabledMessage = null;
        this.ToggleMessageCompanion = 0.0f;
        this.WakelockPlusApiCompanion = false;
    }

    private final Object IsEnabledMessage(Continuation<? super WindowInsetsAnimationController> continuation) {
        Object objToggleMessageCompanion = this.IsEnabledMessageCompanion;
        if (objToggleMessageCompanion == null) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.WakelockPlusApi();
            this.ColorUtils = cancellableContinuationImpl;
            ColorUtilsCompanion();
            objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
        }
        return objToggleMessageCompanion;
    }
}
