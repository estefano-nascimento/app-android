package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "ColorUtils", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class OffsetKt$absoluteOffset$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ float $ColorUtilsCompanion;
    final /* synthetic */ float $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        ColorUtils(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "absoluteOffset";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("x", Dp.IsEnabledMessageCompanion(this.$IsEnabledMessageCompanion)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("y", Dp.IsEnabledMessageCompanion(this.$ColorUtilsCompanion)));
    }
}
