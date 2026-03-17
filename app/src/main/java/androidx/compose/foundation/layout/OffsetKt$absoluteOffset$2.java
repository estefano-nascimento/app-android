package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class OffsetKt$absoluteOffset$2 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ Function1<Density, IntOffset> $ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        IsEnabledMessageCompanion(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "absoluteOffset";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("offset", this.$ColorUtils));
    }
}
