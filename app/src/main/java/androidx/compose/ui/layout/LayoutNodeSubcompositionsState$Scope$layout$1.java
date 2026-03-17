package androidx.compose.ui.layout;

import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LookaheadDelegate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f"}, d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope$layout$1;", "Landroidx/compose/ui/layout/MeasureResult;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()V", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "Messages_gKt", "()Ljava/util/Map;", "IsEnabledMessageCompanion", "ArtificialStackFrames", "()I", "IsEnabledMessage", "WakelockPlusApiCompanioncodec2", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutNodeSubcompositionsState$Scope$layout$1 implements MeasureResult {
    final /* synthetic */ Map<AlignmentLine, Integer> ColorUtils;
    final /* synthetic */ LayoutNodeSubcompositionsState.Scope ColorUtilsCompanion;
    final /* synthetic */ Function1<Placeable.PlacementScope, Unit> FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    final /* synthetic */ LayoutNodeSubcompositionsState WakelockPlusApiCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    LayoutNodeSubcompositionsState$Scope$layout$1(int i, int i2, Map<AlignmentLine, Integer> map, LayoutNodeSubcompositionsState.Scope scope, LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Function1<? super Placeable.PlacementScope, Unit> function1) {
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.ColorUtils = map;
        this.ColorUtilsCompanion = scope;
        this.WakelockPlusApiCompanion = layoutNodeSubcompositionsState;
        this.FlutterError = function1;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        LookaheadDelegate flutterError;
        if (this.ColorUtilsCompanion.q_() && (flutterError = this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2.ICustomTabsCallback_Parcel.getIsEnabledMessage().getFlutterError()) != null) {
            this.FlutterError.invoke(flutterError.getMessages_gKt());
        } else {
            this.FlutterError.invoke(this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2.ICustomTabsCallback_Parcel.getIsEnabledMessage().getMessages_gKt());
        }
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.layout.MeasureResult
    public final Map<AlignmentLine, Integer> Messages_gKt() {
        return this.ColorUtils;
    }
}
