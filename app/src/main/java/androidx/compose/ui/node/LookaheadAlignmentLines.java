package androidx.compose.ui.node;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0007H\u0014ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rR$\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u000e*\u00020\u00068UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/LookaheadAlignmentLines;", "Landroidx/compose/ui/node/AlignmentLines;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "p0", "<init>", "(Landroidx/compose/ui/node/AlignmentLinesOwner;)V", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/geometry/Offset;", "FlutterError", "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/layout/AlignmentLine;)I", "", "(Landroidx/compose/ui/node/NodeCoordinator;)Ljava/util/Map;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LookaheadAlignmentLines extends AlignmentLines {
    public LookaheadAlignmentLines(AlignmentLinesOwner alignmentLinesOwner) {
        super(alignmentLinesOwner, null);
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    protected final Map<AlignmentLine, Integer> FlutterError(NodeCoordinator nodeCoordinator) {
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        MeasureResult measureResult = flutterError.IsEnabledMessageCompanion;
        if (measureResult != null) {
            return measureResult.Messages_gKt();
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    protected final int IsEnabledMessageCompanion(NodeCoordinator nodeCoordinator, AlignmentLine alignmentLine) {
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        return flutterError.IsEnabledMessageCompanion(alignmentLine);
    }

    @Override // androidx.compose.ui.node.AlignmentLines
    protected final long FlutterError(NodeCoordinator nodeCoordinator, long j) {
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        long j2 = flutterError.WakelockPlusApiCodec;
        return Offset.ColorUtils(OffsetKt.ColorUtils(IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(j2)), j);
    }
}
