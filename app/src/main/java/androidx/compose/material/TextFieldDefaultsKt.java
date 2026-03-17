package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"animateBorderStrokeAsState", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material/TextFieldColors;", "focusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "unfocusedBorderThickness", "animateBorderStrokeAsState-NuRrP5Q", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material_release", "focused"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaultsKt {
    public static final /* synthetic */ State IsEnabledMessageCompanion(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, Composer composer, int i) {
        State<Dp> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(1097899920);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        State<Color> stateIsEnabledMessageCompanion2 = textFieldColors.IsEnabledMessageCompanion(z, z2, interactionSource, composer, (i & 14) | (i & 112) | (i & 896) | (i & 7168));
        float f3 = !stateColorUtils.getIsEnabledMessage().booleanValue() ? f2 : f;
        if (z) {
            composer.IsEnabledMessage(1685713622);
            stateIsEnabledMessageCompanion = AnimateAsStateKt.ColorUtilsCompanion(f3, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(1685713720);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Dp.IsEnabledMessageCompanion(f2), composer, (i >> 15) & 14);
            composer.Messages_gKt();
        }
        State stateIsEnabledMessageCompanion3 = SnapshotStateKt.IsEnabledMessageCompanion(new BorderStroke(stateIsEnabledMessageCompanion.getIsEnabledMessage().FlutterError, new SolidColor(stateIsEnabledMessageCompanion2.getIsEnabledMessage().Messages_gKt, null), null), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion3;
    }
}
