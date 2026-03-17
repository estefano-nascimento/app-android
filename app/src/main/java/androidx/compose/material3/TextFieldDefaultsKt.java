package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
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
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"animateBorderStrokeAsState", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material3/TextFieldColors;", "focusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "unfocusedBorderThickness", "animateBorderStrokeAsState-NuRrP5Q", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material3_release", "focused"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaultsKt {
    public static final /* synthetic */ State IsEnabledMessage(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, Composer composer, int i) {
        State<Color> stateIsEnabledMessageCompanion;
        State<Dp> stateIsEnabledMessageCompanion2;
        composer.IsEnabledMessage(-1633063017);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        composer.IsEnabledMessage(-1877482635);
        long j = !z ? textFieldColors.IsEnabledMessageCompanion : z2 ? textFieldColors.WakelockPlusApiCompanion : FocusInteractionKt.ColorUtils(interactionSource, composer, (((((i & 14) | (i & 112)) | (i & 896)) | (i & 7168)) >> 6) & 14).getIsEnabledMessage().booleanValue() ? textFieldColors.ICustomTabsCallback : textFieldColors.IEngagementSignalsCallbackDefault;
        if (z) {
            composer.IsEnabledMessage(715804770);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(715804875);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
            composer.Messages_gKt();
        }
        composer.Messages_gKt();
        float f3 = !stateColorUtils.getIsEnabledMessage().booleanValue() ? f2 : f;
        if (z) {
            composer.IsEnabledMessage(-1927721478);
            stateIsEnabledMessageCompanion2 = AnimateAsStateKt.ColorUtilsCompanion(f3, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-1927721380);
            stateIsEnabledMessageCompanion2 = SnapshotStateKt.IsEnabledMessageCompanion(Dp.IsEnabledMessageCompanion(f2), composer, (i >> 15) & 14);
            composer.Messages_gKt();
        }
        State stateIsEnabledMessageCompanion3 = SnapshotStateKt.IsEnabledMessageCompanion(new BorderStroke(stateIsEnabledMessageCompanion2.getIsEnabledMessage().FlutterError, new SolidColor(stateIsEnabledMessageCompanion.getIsEnabledMessage().Messages_gKt, null), null), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion3;
    }
}
