package androidx.compose.foundation.layout;

import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/InspectorInfo;", "", "ColorUtils", "(Landroidx/compose/ui/platform/InspectorInfo;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PaddingKt$absolutePadding$1 extends Lambda implements Function1<InspectorInfo, Unit> {
    final /* synthetic */ float $ColorUtils;
    final /* synthetic */ float $ColorUtilsCompanion;
    final /* synthetic */ float $FlutterError;
    final /* synthetic */ float $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
        ColorUtils(inspectorInfo);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(InspectorInfo inspectorInfo) {
        inspectorInfo.ColorUtilsCompanion = "absolutePadding";
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.LEFT, Dp.IsEnabledMessageCompanion(this.$ColorUtils)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("top", Dp.IsEnabledMessageCompanion(this.$FlutterError)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement(TtmlNode.RIGHT, Dp.IsEnabledMessageCompanion(this.$ColorUtilsCompanion)));
        inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("bottom", Dp.IsEnabledMessageCompanion(this.$IsEnabledMessage)));
    }
}
