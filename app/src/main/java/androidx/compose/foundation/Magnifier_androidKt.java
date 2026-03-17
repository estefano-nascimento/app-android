package androidx.compose.foundation;

import android.os.Build;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"&\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessage", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "FlutterError", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Magnifier_androidKt {
    private static final SemanticsPropertyKey<Function0<Offset>> IsEnabledMessage = new SemanticsPropertyKey<>("MagnifierPositionInRoot", null, 2, null);

    public static /* synthetic */ boolean IsEnabledMessageCompanion() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, final Function1 function1, Function1 function12, PlatformMagnifierFactory platformMagnifierFactory) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        PlatformMagnifierFactory platformMagnifierFactoryFlutterError;
        DpSize.Companion companion = DpSize.INSTANCE;
        final long jIsEnabledMessage = DpSize.Companion.IsEnabledMessage();
        Dp.Companion companion2 = Dp.INSTANCE;
        final float fColorUtils = Dp.Companion.ColorUtils();
        Dp.Companion companion3 = Dp.INSTANCE;
        final float fColorUtils2 = Dp.Companion.ColorUtils();
        if (Build.VERSION.SDK_INT >= 28) {
            if (platformMagnifierFactory == null) {
                PlatformMagnifierFactory.Companion companion4 = PlatformMagnifierFactory.INSTANCE;
                platformMagnifierFactoryFlutterError = PlatformMagnifierFactory.Companion.FlutterError();
            } else {
                platformMagnifierFactoryFlutterError = platformMagnifierFactory;
            }
            return modifier.FlutterError(new MagnifierElement(function1, null, function12, Float.NaN, true, jIsEnabledMessage, fColorUtils, fColorUtils2, true, platformMagnifierFactoryFlutterError, null));
        }
        if (InspectableValueKt.ColorUtils()) {
            final Function1 function13 = null;
            final float f = Float.NaN;
            final boolean z = true;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>(function13, f, jIsEnabledMessage, fColorUtils, fColorUtils2, z) { // from class: androidx.compose.foundation.Magnifier_androidKt$magnifier-jPUL71Q$$inlined$debugInspectorInfo$1
                final /* synthetic */ float $ColorUtils;
                final /* synthetic */ float $ColorUtilsCompanion;
                final /* synthetic */ long $FlutterError;
                final /* synthetic */ Function1 $IsEnabledMessageCompanion = null;
                final /* synthetic */ float $ToggleMessageCompanion = Float.NaN;
                final /* synthetic */ boolean $IsEnabledMessage = true;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    ColorUtilsCompanion(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "magnifier (not supported)";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("sourceCenter", this.$ToggleMessage));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("magnifierCenter", this.$IsEnabledMessageCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("zoom", Float.valueOf(this.$ToggleMessageCompanion)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(ContentDisposition.Parameters.Size, DpSize.IsEnabledMessageCompanion(this.$FlutterError)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("cornerRadius", Dp.IsEnabledMessageCompanion(this.$ColorUtilsCompanion)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("elevation", Dp.IsEnabledMessageCompanion(this.$ColorUtils)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("clippingEnabled", Boolean.valueOf(this.$IsEnabledMessage)));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.$FlutterError = jIsEnabledMessage;
                    this.$ColorUtilsCompanion = fColorUtils;
                    this.$ColorUtils = fColorUtils2;
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, Modifier.INSTANCE);
    }

    public static final SemanticsPropertyKey<Function0<Offset>> FlutterError() {
        return IsEnabledMessage;
    }
}
