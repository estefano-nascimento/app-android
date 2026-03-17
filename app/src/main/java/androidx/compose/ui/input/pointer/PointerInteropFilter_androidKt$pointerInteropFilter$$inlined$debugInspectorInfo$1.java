package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class PointerInteropFilter_androidKt$pointerInteropFilter$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ Function1 $ColorUtilsCompanion;
    final /* synthetic */ RequestDisallowInterceptTouchEvent $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        ColorUtilsCompanion(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "pointerInteropFilter";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("requestDisallowInterceptTouchEvent", this.$IsEnabledMessage));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onTouchEvent", this.$ColorUtilsCompanion));
    }
}
