package androidx.compose.foundation.selection;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.ToggleableKt$toggleable-XHw0xAI$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "ColorUtils", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class ToggleableKt$toggleableXHw0xAI$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ boolean $ColorUtils;
    final /* synthetic */ Function1 $FlutterError;
    final /* synthetic */ boolean $IsEnabledMessage;
    final /* synthetic */ Role $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        ColorUtils(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "toggleable";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("value", Boolean.valueOf(this.$IsEnabledMessage)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(this.$ColorUtils)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", this.$IsEnabledMessageCompanion));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onValueChange", this.$FlutterError));
    }
}
