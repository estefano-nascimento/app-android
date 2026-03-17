package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.TextUnit;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-Y_r0B1c$$inlined$debugInspectorInfo$1, reason: invalid class name */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "FlutterError", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AlignmentLineKt$paddingFromY_r0B1c$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ AlignmentLine $ColorUtils;
    final /* synthetic */ long $ColorUtilsCompanion;
    final /* synthetic */ long $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        FlutterError(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void FlutterError(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "paddingFrom";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("alignmentLine", this.$ColorUtils));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.ANNOTATION_POSITION_BEFORE, TextUnit.IsEnabledMessageCompanion(this.$IsEnabledMessage)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.ANNOTATION_POSITION_AFTER, TextUnit.IsEnabledMessageCompanion(this.$ColorUtilsCompanion)));
    }
}
