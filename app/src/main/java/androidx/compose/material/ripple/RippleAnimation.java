package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068C@CX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u0013\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR+\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b\u0010\u0010\u0019R\u001b\u0010 \u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0017\u0010#\u001a\u00020\u00048\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010!\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0018\u0010%\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010$\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ripple/RippleAnimation;", "", "Landroidx/compose/ui/geometry/Offset;", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "", "p2", "<init>", "(Landroidx/compose/ui/geometry/Offset;FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "FlutterError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/Animatable;", "IsEnabledMessageCompanion", "ColorUtils", "IsEnabledMessage", "Z", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/runtime/MutableState;", "()Z", "(Z)V", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/CompletableDeferred;", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessageCompanion", "Landroidx/compose/ui/geometry/Offset;", "WakelockPlusApi", "Messages_gKt", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanion", "Ljava/lang/Float;", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RippleAnimation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Animatable<Float, AnimationVector1D> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final Animatable<Float, AnimationVector1D> IsEnabledMessageCompanion;
    final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final CompletableDeferred<Unit> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Animatable<Float, AnimationVector1D> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Offset WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    Float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Float ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    Offset WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableState ToggleMessageCompanion;

    private RippleAnimation(Offset offset, float f, boolean z) {
        this.WakelockPlusApi = offset;
        this.WakelockPlusApiCompanion = f;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = AnimatableKt.FlutterError(0.0f);
        this.IsEnabledMessage = AnimatableKt.FlutterError(0.0f);
        this.ColorUtilsCompanion = AnimatableKt.FlutterError(0.0f);
        this.ToggleMessage = CompletableDeferredKt.FlutterError(null);
        Boolean bool = Boolean.FALSE;
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean IsEnabledMessage() {
        return ((Boolean) this.ToggleMessageCompanion.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final boolean ColorUtils() {
        return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.compose.material.ripple.RippleAnimation$animate$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = (androidx.compose.material.ripple.RippleAnimation$animate$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtils
            int r8 = r8 + r2
            r0.ColorUtils = r8
            goto L19
        L14:
            androidx.compose.material.ripple.RippleAnimation$animate$1 r0 = new androidx.compose.material.ripple.RippleAnimation$animate$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L49
            if (r2 == r6) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r8)
            goto L93
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            java.lang.Object r2 = r0.IsEnabledMessage
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L78
        L41:
            java.lang.Object r2 = r0.IsEnabledMessage
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L68
        L49:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.IsEnabledMessage = r7
            r0.ColorUtils = r6
            androidx.compose.material.ripple.RippleAnimation$fadeIn$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeIn$2
            r8.<init>(r7, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r8, r0)
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r2) goto L62
            goto L64
        L62:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L64:
            if (r8 != r1) goto L67
            return r1
        L67:
            r2 = r7
        L68:
            r2.ColorUtilsCompanion(r6)
            kotlinx.coroutines.CompletableDeferred<kotlin.Unit> r8 = r2.ToggleMessage
            r0.IsEnabledMessage = r2
            r0.ColorUtils = r4
            java.lang.Object r8 = r8.IsEnabledMessageCompanion(r0)
            if (r8 != r1) goto L78
            return r1
        L78:
            r0.IsEnabledMessage = r5
            r0.ColorUtils = r3
            androidx.compose.material.ripple.RippleAnimation$fadeOut$2 r8 = new androidx.compose.material.ripple.RippleAnimation$fadeOut$2
            r8.<init>(r2, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = kotlinx.coroutines.CoroutineScopeKt.IsEnabledMessageCompanion(r8, r0)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L8e
            goto L90
        L8e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
        L90:
            if (r8 != r1) goto L93
            return r1
        L93:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.RippleAnimation.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void ColorUtilsCompanion(boolean z) {
        this.ToggleMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    final void ColorUtils(boolean z) {
        this.ColorUtils.IsEnabledMessage(Boolean.valueOf(z));
    }

    public /* synthetic */ RippleAnimation(Offset offset, float f, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(offset, f, z);
    }
}
