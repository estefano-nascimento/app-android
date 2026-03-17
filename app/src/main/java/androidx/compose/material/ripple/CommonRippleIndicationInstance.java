package androidx.compose.material.ripple;

import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.util.MathHelpersKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0016J\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0017H\u0016¢\u0006\u0004\b\u0011\u0010\u0018R\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u0017\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ripple/CommonRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "p2", "Landroidx/compose/material/ripple/RippleAlpha;", "p3", "<init>", "(ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Lkotlinx/coroutines/CoroutineScope;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;Lkotlinx/coroutines/CoroutineScope;)V", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Z", "Landroidx/compose/runtime/State;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Landroidx/compose/material/ripple/RippleAnimation;", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CommonRippleIndicationInstance extends RippleIndicationInstance implements RememberObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final State<RippleAlpha> FlutterError;
    private final State<Color> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final SnapshotStateMap<PressInteraction.Press, RippleAnimation> ColorUtils;

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
    }

    private CommonRippleIndicationInstance(boolean z, float f, State<Color> state, State<RippleAlpha> state2) {
        super(z, state2);
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = f;
        this.ColorUtilsCompanion = state;
        this.FlutterError = state2;
        this.ColorUtils = SnapshotStateKt.IsEnabledMessage();
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
        long j = this.ColorUtilsCompanion.getIsEnabledMessage().Messages_gKt;
        contentDrawScope.FlutterError();
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        ColorUtilsCompanion(contentDrawScope2, this.IsEnabledMessageCompanion, j);
        Iterator<Map.Entry<PressInteraction.Press, RippleAnimation>> it = this.ColorUtils.entrySet().iterator();
        while (it.hasNext()) {
            RippleAnimation value = it.next().getValue();
            float isEnabledMessage = this.FlutterError.getIsEnabledMessage().getIsEnabledMessage();
            if (isEnabledMessage != 0.0f) {
                long jFlutterError = Color.FlutterError(j, isEnabledMessage);
                if (value.Messages_gKt == null) {
                    value.Messages_gKt = Float.valueOf(RippleAnimationKt.ColorUtils(contentDrawScope2.ToggleMessageCompanion()));
                }
                if (value.ArtificialStackFrames == null) {
                    value.ArtificialStackFrames = Float.isNaN(value.WakelockPlusApiCompanion) ? Float.valueOf(RippleAnimationKt.IsEnabledMessage(contentDrawScope2, value.FlutterError, contentDrawScope2.ToggleMessageCompanion())) : Float.valueOf(contentDrawScope2.IsEnabledMessageCompanion(value.WakelockPlusApiCompanion));
                }
                if (value.WakelockPlusApi == null) {
                    value.WakelockPlusApi = Offset.ColorUtilsCompanion(contentDrawScope2.IsEnabledMessage());
                }
                if (value.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                    value.WakelockPlusApiCompanionExternalSyntheticLambda1 = Offset.ColorUtilsCompanion(OffsetKt.ColorUtils(Size.IsEnabledMessage(contentDrawScope2.ToggleMessageCompanion()) / 2.0f, Size.FlutterError(contentDrawScope2.ToggleMessageCompanion()) / 2.0f));
                }
                float fFloatValue = (!value.ColorUtils() || value.IsEnabledMessage()) ? ((Number) value.IsEnabledMessageCompanion.ColorUtils.getIsEnabledMessage()).floatValue() : 1.0f;
                Float f = value.Messages_gKt;
                Intrinsics.checkNotNull(f);
                float fFloatValue2 = f.floatValue();
                Float f2 = value.ArtificialStackFrames;
                Intrinsics.checkNotNull(f2);
                float fFlutterError = MathHelpersKt.FlutterError(fFloatValue2, f2.floatValue(), ((Number) value.IsEnabledMessage.ColorUtils.getIsEnabledMessage()).floatValue());
                Offset offset = value.WakelockPlusApi;
                Intrinsics.checkNotNull(offset);
                float fToggleMessage = Offset.ToggleMessage(offset.ColorUtils);
                Offset offset2 = value.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Intrinsics.checkNotNull(offset2);
                float fFlutterError2 = MathHelpersKt.FlutterError(fToggleMessage, Offset.ToggleMessage(offset2.ColorUtils), ((Number) value.ColorUtilsCompanion.ColorUtils.getIsEnabledMessage()).floatValue());
                Offset offset3 = value.WakelockPlusApi;
                Intrinsics.checkNotNull(offset3);
                float fMessages_gKt = Offset.Messages_gKt(offset3.ColorUtils);
                Offset offset4 = value.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Intrinsics.checkNotNull(offset4);
                long jColorUtils = OffsetKt.ColorUtils(fFlutterError2, MathHelpersKt.FlutterError(fMessages_gKt, Offset.Messages_gKt(offset4.ColorUtils), ((Number) value.ColorUtilsCompanion.ColorUtils.getIsEnabledMessage()).floatValue()));
                long jFlutterError2 = Color.FlutterError(jFlutterError, Color.ToggleMessage(jFlutterError) * fFloatValue);
                if (value.FlutterError) {
                    float fIsEnabledMessage = Size.IsEnabledMessage(contentDrawScope2.ToggleMessageCompanion());
                    float fFlutterError3 = Size.FlutterError(contentDrawScope2.ToggleMessageCompanion());
                    ClipOp.Companion companion = ClipOp.INSTANCE;
                    int iColorUtilsCompanion = ClipOp.Companion.ColorUtilsCompanion();
                    DrawContext flutterError = contentDrawScope2.getFlutterError();
                    long jColorUtils2 = flutterError.ColorUtils();
                    flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                    flutterError.getColorUtils().IsEnabledMessageCompanion(0.0f, 0.0f, fIsEnabledMessage, fFlutterError3, iColorUtilsCompanion);
                    DrawScope.CC.FlutterError(contentDrawScope2, jFlutterError2, fFlutterError, jColorUtils, 0.0f, null, 0, 120);
                    flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                    flutterError.FlutterError(jColorUtils2);
                } else {
                    DrawScope.CC.FlutterError(contentDrawScope2, jFlutterError2, fFlutterError, jColorUtils, 0.0f, null, 0, 120);
                }
            }
        }
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void IsEnabledMessage(PressInteraction.Press p0, CoroutineScope p1) {
        Iterator<Map.Entry<PressInteraction.Press, RippleAnimation>> it = this.ColorUtils.entrySet().iterator();
        while (it.hasNext()) {
            RippleAnimation value = it.next().getValue();
            value.ColorUtils(true);
            value.ToggleMessage.ColorUtilsCompanion(Unit.INSTANCE);
        }
        RippleAnimation rippleAnimation = new RippleAnimation(this.IsEnabledMessage ? Offset.ColorUtilsCompanion(p0.getColorUtilsCompanion()) : null, this.IsEnabledMessageCompanion, this.IsEnabledMessage, null);
        this.ColorUtils.put(p0, rippleAnimation);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(p1, null, null, new CommonRippleIndicationInstance$addRipple$2(rippleAnimation, this, p0, null), 3, null);
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public final void IsEnabledMessage(PressInteraction.Press p0) {
        RippleAnimation rippleAnimation = this.ColorUtils.get(p0);
        if (rippleAnimation != null) {
            rippleAnimation.ColorUtils(true);
            rippleAnimation.ToggleMessage.ColorUtilsCompanion(Unit.INSTANCE);
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        this.ColorUtils.clear();
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        this.ColorUtils.clear();
    }

    public /* synthetic */ CommonRippleIndicationInstance(boolean z, float f, State state, State state2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state, state2);
    }
}
