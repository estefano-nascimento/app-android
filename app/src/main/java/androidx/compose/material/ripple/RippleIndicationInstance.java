package androidx.compose.material.ripple;

import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000eJ$\u0010\u0012\u001a\u00020\u000b*\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "", "p0", "Landroidx/compose/runtime/State;", "Landroidx/compose/material/ripple/RippleAlpha;", "p1", "<init>", "(ZLandroidx/compose/runtime/State;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Lkotlinx/coroutines/CoroutineScope;", "", "IsEnabledMessage", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;Lkotlinx/coroutines/CoroutineScope;)V", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/graphics/Color;", "ColorUtilsCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "Landroidx/compose/material/ripple/StateLayer;", "Landroidx/compose/material/ripple/StateLayer;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class RippleIndicationInstance implements IndicationInstance {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final StateLayer FlutterError;

    public abstract void IsEnabledMessage(PressInteraction.Press p0);

    public abstract void IsEnabledMessage(PressInteraction.Press p0, CoroutineScope p1);

    public RippleIndicationInstance(boolean z, State<RippleAlpha> state) {
        this.FlutterError = new StateLayer(z, state);
    }

    public final void ColorUtilsCompanion(DrawScope drawScope, float f, long j) {
        float fIsEnabledMessageCompanion;
        StateLayer stateLayer = this.FlutterError;
        if (Float.isNaN(f)) {
            fIsEnabledMessageCompanion = RippleAnimationKt.IsEnabledMessage(drawScope, stateLayer.IsEnabledMessage, drawScope.ToggleMessageCompanion());
        } else {
            fIsEnabledMessageCompanion = drawScope.IsEnabledMessageCompanion(f);
        }
        float f2 = fIsEnabledMessageCompanion;
        float fFloatValue = ((Number) stateLayer.FlutterError.ColorUtils.getIsEnabledMessage()).floatValue();
        if (fFloatValue > 0.0f) {
            long jFlutterError = Color.FlutterError(j, fFloatValue);
            if (!stateLayer.IsEnabledMessage) {
                DrawScope.CC.FlutterError(drawScope, jFlutterError, f2, 0L, 0.0f, null, 0, 124);
                return;
            }
            float fIsEnabledMessage = Size.IsEnabledMessage(drawScope.ToggleMessageCompanion());
            float fFlutterError = Size.FlutterError(drawScope.ToggleMessageCompanion());
            ClipOp.Companion companion = ClipOp.INSTANCE;
            int iColorUtilsCompanion = ClipOp.Companion.ColorUtilsCompanion();
            DrawContext flutterError = drawScope.getFlutterError();
            long jColorUtils = flutterError.ColorUtils();
            flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
            flutterError.getColorUtils().IsEnabledMessageCompanion(0.0f, 0.0f, fIsEnabledMessage, fFlutterError, iColorUtilsCompanion);
            DrawScope.CC.FlutterError(drawScope, jFlutterError, f2, 0L, 0.0f, null, 0, 124);
            flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
            flutterError.FlutterError(jColorUtils);
        }
    }
}
