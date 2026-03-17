package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f"}, d2 = {"Landroidx/compose/ui/layout/MeasureScope$layout$1;", "Landroidx/compose/ui/layout/MeasureResult;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "FlutterError", "Ljava/util/Map;", "Messages_gKt", "()Ljava/util/Map;", "IsEnabledMessage", "I", "ArtificialStackFrames", "()I", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeasureScope$layout$1 implements MeasureResult {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ MeasureScope ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<AlignmentLine, Integer> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    final /* synthetic */ Function1<Placeable.PlacementScope, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        MeasureScope measureScope = this.ColorUtilsCompanion;
        if (measureScope instanceof LookaheadCapablePlaceable) {
            this.IsEnabledMessageCompanion.invoke(((LookaheadCapablePlaceable) measureScope).getMessages_gKt());
        } else {
            this.IsEnabledMessageCompanion.invoke(new SimplePlacementScope(this.ColorUtils, measureScope.getColorUtilsCompanion()));
        }
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.IsEnabledMessage;
    }
}
