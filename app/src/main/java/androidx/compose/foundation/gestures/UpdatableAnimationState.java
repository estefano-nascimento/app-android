package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JB\u0010\f\u001a\u00020\t2\u0017\u0010\u0004\u001a\u0013\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\nH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000f\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "", "Landroidx/compose/animation/core/AnimationSpec;", "", "p0", "<init>", "(Landroidx/compose/animation/core/AnimationSpec;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "Lkotlin/Function0;", "p1", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "FlutterError", "Z", "", "ColorUtils", "J", "ColorUtilsCompanion", "Landroidx/compose/animation/core/AnimationVector1D;", "WakelockPlusApiCompanion", "Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "ToggleMessageCompanion", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UpdatableAnimationState {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final VectorizedAnimationSpec<AnimationVector1D> ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private AnimationVector1D IsEnabledMessage;
    private static final Companion Companion = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;
    private static final AnimationVector1D IsEnabledMessage = new AnimationVector1D(0.0f);

    public UpdatableAnimationState(AnimationSpec<Float> animationSpec) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        this.ColorUtils = animationSpec.IsEnabledMessage(VectorConvertersKt.ToggleMessageCompanion());
        this.ColorUtilsCompanion = Long.MIN_VALUE;
        this.IsEnabledMessage = IsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[Catch: all -> 0x0059, PHI: r9 r11 r12 r13
      0x007e: PHI (r9v3 androidx.compose.foundation.gestures.UpdatableAnimationState) = 
      (r9v0 androidx.compose.foundation.gestures.UpdatableAnimationState)
      (r9v4 androidx.compose.foundation.gestures.UpdatableAnimationState)
     binds: [B:30:0x007b, B:38:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r11v8 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>) = 
      (r11v0 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
      (r11v9 kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>)
     binds: [B:30:0x007b, B:38:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r12v6 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r12v0 kotlin.jvm.functions.Function0<kotlin.Unit>), (r12v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:30:0x007b, B:38:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x007e: PHI (r13v15 float) = (r13v8 float), (r13v16 float) binds: [B:30:0x007b, B:38:0x00a3] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0059, blocks: (B:20:0x0053, B:36:0x009e, B:31:0x007e, B:33:0x0086), top: B:59:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:20:0x0053, B:36:0x009e, B:31:0x007e, B:33:0x0086), top: B:59:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0 A[Catch: all -> 0x00d8, TRY_LEAVE, TryCatch #0 {all -> 0x00d8, blocks: (B:39:0x00a5, B:42:0x00b0), top: B:57:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009b -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(final kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.UpdatableAnimationState.IsEnabledMessageCompanion(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState$Companion;", "", "<init>", "()V", "", "", "ColorUtilsCompanion", "(F)Z", "Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessage", "Landroidx/compose/animation/core/AnimationVector1D;", "()Landroidx/compose/animation/core/AnimationVector1D;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public static AnimationVector1D ColorUtilsCompanion() {
            return UpdatableAnimationState.IsEnabledMessage;
        }

        public static boolean ColorUtilsCompanion(float f) {
            return Math.abs(f) < 0.01f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
