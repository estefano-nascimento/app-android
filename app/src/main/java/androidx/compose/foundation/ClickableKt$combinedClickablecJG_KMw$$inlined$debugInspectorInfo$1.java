package androidx.compose.foundation;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.ClickableKt$combinedClickable-cJG_KMw$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "ColorUtils", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class ClickableKt$combinedClickablecJG_KMw$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ boolean $ColorUtils;
    final /* synthetic */ String $ColorUtilsCompanion;
    final /* synthetic */ Function0 $FlutterError;
    final /* synthetic */ Function0 $IsEnabledMessage;
    final /* synthetic */ Function0 $IsEnabledMessageCompanion;
    final /* synthetic */ Role $WakelockPlusApi;
    final /* synthetic */ String $WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        ColorUtils(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "combinedClickable";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(this.$ColorUtils)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClickLabel", this.$ColorUtilsCompanion));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", this.$WakelockPlusApi));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClick", this.$FlutterError));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onDoubleClick", this.$IsEnabledMessage));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onLongClick", this.$IsEnabledMessageCompanion));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onLongClickLabel", this.$WakelockPlusApiCompanion));
    }
}
