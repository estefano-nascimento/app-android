package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\r\u001a\u00020\u0002*\u0004\u0018\u00010\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000fR \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0019\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0019\u0010\u000b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\u00020\u00028\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material/FloatingActionButtonElevationAnimatable;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/Interaction;", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroidx/compose/foundation/interaction/Interaction;)F", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "ColorUtils", "Landroidx/compose/animation/core/Animatable;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "Messages_gKt", "Landroidx/compose/foundation/interaction/Interaction;", "WakelockPlusApiCompanion", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class FloatingActionButtonElevationAnimatable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Animatable<Dp, AnimationVector1D> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    float IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Interaction ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Interaction Messages_gKt;

    private FloatingActionButtonElevationAnimatable(float f, float f2, float f3, float f4) {
        this.IsEnabledMessage = f;
        this.WakelockPlusApiCompanion = f2;
        this.FlutterError = f3;
        this.ColorUtilsCompanion = f4;
        Dp dpIsEnabledMessageCompanion = Dp.IsEnabledMessageCompanion(f);
        Dp.Companion companion = Dp.INSTANCE;
        this.IsEnabledMessageCompanion = new Animatable<>(dpIsEnabledMessageCompanion, VectorConvertersKt.ColorUtils(), null, null, 12, null);
    }

    private final float IsEnabledMessage(Interaction interaction) {
        return interaction instanceof PressInteraction.Press ? this.WakelockPlusApiCompanion : interaction instanceof HoverInteraction.Enter ? this.FlutterError : interaction instanceof FocusInteraction.Focus ? this.ColorUtilsCompanion : this.IsEnabledMessage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.material.FloatingActionButtonElevationAnimatable$snapElevation$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.material.FloatingActionButtonElevationAnimatable$snapElevation$1 r0 = (androidx.compose.material.FloatingActionButtonElevationAnimatable$snapElevation$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.ColorUtilsCompanion
            int r5 = r5 + r2
            r0.ColorUtilsCompanion = r5
            goto L19
        L14:
            androidx.compose.material.FloatingActionButtonElevationAnimatable$snapElevation$1 r0 = new androidx.compose.material.FloatingActionButtonElevationAnimatable$snapElevation$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.IsEnabledMessageCompanion
            androidx.compose.material.FloatingActionButtonElevationAnimatable r0 = (androidx.compose.material.FloatingActionButtonElevationAnimatable) r0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L2e
            goto L63
        L2e:
            r5 = move-exception
            goto L6a
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.foundation.interaction.Interaction r5 = r4.Messages_gKt
            float r5 = r4.IsEnabledMessage(r5)
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r4.IsEnabledMessageCompanion
            java.lang.Object r2 = r2.ColorUtils()
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r2 = r2.FlutterError
            boolean r2 = androidx.compose.ui.unit.Dp.ColorUtils(r2, r5)
            if (r2 != 0) goto L6f
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L68
            androidx.compose.ui.unit.Dp r5 = androidx.compose.ui.unit.Dp.IsEnabledMessageCompanion(r5)     // Catch: java.lang.Throwable -> L68
            r0.IsEnabledMessageCompanion = r4     // Catch: java.lang.Throwable -> L68
            r0.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L68
            java.lang.Object r5 = r2.ColorUtils(r5, r0)     // Catch: java.lang.Throwable -> L68
            if (r5 != r1) goto L62
            return r1
        L62:
            r0 = r4
        L63:
            androidx.compose.foundation.interaction.Interaction r5 = r0.Messages_gKt
            r0.ColorUtils = r5
            goto L6f
        L68:
            r5 = move-exception
            r0 = r4
        L6a:
            androidx.compose.foundation.interaction.Interaction r1 = r0.Messages_gKt
            r0.ColorUtils = r1
            throw r5
        L6f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.FloatingActionButtonElevationAnimatable.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(androidx.compose.foundation.interaction.Interaction r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.material.FloatingActionButtonElevationAnimatable$animateElevation$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.material.FloatingActionButtonElevationAnimatable$animateElevation$1 r0 = (androidx.compose.material.FloatingActionButtonElevationAnimatable$animateElevation$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.ColorUtils
            int r7 = r7 + r2
            r0.ColorUtils = r7
            goto L19
        L14:
            androidx.compose.material.FloatingActionButtonElevationAnimatable$animateElevation$1 r0 = new androidx.compose.material.FloatingActionButtonElevationAnimatable$animateElevation$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.FlutterError
            androidx.compose.foundation.interaction.Interaction r6 = (androidx.compose.foundation.interaction.Interaction) r6
            java.lang.Object r0 = r0.IsEnabledMessage
            androidx.compose.material.FloatingActionButtonElevationAnimatable r0 = (androidx.compose.material.FloatingActionButtonElevationAnimatable) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L32
            goto L67
        L32:
            r7 = move-exception
            goto L6e
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            float r7 = r5.IsEnabledMessage(r6)
            r5.Messages_gKt = r6
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r2 = r2.ColorUtils()     // Catch: java.lang.Throwable -> L6c
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2     // Catch: java.lang.Throwable -> L6c
            float r2 = r2.FlutterError     // Catch: java.lang.Throwable -> L6c
            boolean r2 = androidx.compose.ui.unit.Dp.ColorUtils(r2, r7)     // Catch: java.lang.Throwable -> L6c
            if (r2 != 0) goto L66
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, androidx.compose.animation.core.AnimationVector1D> r2 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L6c
            androidx.compose.foundation.interaction.Interaction r4 = r5.ColorUtils     // Catch: java.lang.Throwable -> L6c
            r0.IsEnabledMessage = r5     // Catch: java.lang.Throwable -> L6c
            r0.FlutterError = r6     // Catch: java.lang.Throwable -> L6c
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r7 = androidx.compose.material.ElevationKt.FlutterError(r2, r7, r4, r6, r0)     // Catch: java.lang.Throwable -> L6c
            if (r7 != r1) goto L66
            return r1
        L66:
            r0 = r5
        L67:
            r0.ColorUtils = r6
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6c:
            r7 = move-exception
            r0 = r5
        L6e:
            r0.ColorUtils = r6
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.FloatingActionButtonElevationAnimatable.ColorUtilsCompanion(androidx.compose.foundation.interaction.Interaction, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ FloatingActionButtonElevationAnimatable(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4);
    }
}
