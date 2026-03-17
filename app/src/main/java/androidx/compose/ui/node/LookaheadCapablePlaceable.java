package androidx.compose.ui.node;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b\n\u0010\tJL\u0010\b\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\f2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0016¢\u0006\u0004\b\b\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H ¢\u0006\u0004\b\u0015\u0010\u0004J\u0013\u0010\n\u001a\u00020\u0010*\u00020\u0016H\u0004¢\u0006\u0004\b\n\u0010\u0017R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u001a8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001a8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001cR\u0016\u0010 \u001a\u00020\u001a8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001a8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0014\u0010%\u001a\u00020\u00138!X \u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010-\u001a\u00020*8'X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b+\u0010,\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/MeasureScopeWithLayoutNode;", "<init>", "()V", "Landroidx/compose/ui/layout/AlignmentLine;", "p0", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/AlignmentLine;)I", "IsEnabledMessageCompanion", "p1", "", "p2", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "p3", "Landroidx/compose/ui/layout/MeasureResult;", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/MeasureResult;", "ICustomTabsService", "Landroidx/compose/ui/node/NodeCoordinator;", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "_BOUNDARY", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "", "ICustomTabsCallback", "()Z", "q_", "FlutterError", "Z", "ColorUtils", "ToggleMessageCompanion", "ColorUtilsCompanion", "CoroutineDebuggingKt", "()Landroidx/compose/ui/layout/MeasureResult;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "ICustomTabsCallback_Parcel", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Messages_gKt", "Landroidx/compose/ui/unit/IntOffset;", "ICustomTabsCallbackStubProxy", "()J", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LookaheadCapablePlaceable extends Placeable implements MeasureScopeWithLayoutNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Placeable.PlacementScope Messages_gKt = PlaceableKt.ColorUtilsCompanion(this);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    public abstract MeasureResult CoroutineDebuggingKt();

    public abstract boolean ICustomTabsCallback();

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy */
    public abstract long getWakelockPlusApiCompanioncodec2();

    public abstract void ICustomTabsService();

    public abstract int IsEnabledMessage(AlignmentLine p0);

    public abstract LookaheadCapablePlaceable _BOUNDARY();

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean q_() {
        return false;
    }

    @Override // androidx.compose.ui.layout.Measured
    public final int IsEnabledMessageCompanion(AlignmentLine p0) {
        int iIsEnabledMessage;
        int iToggleMessageCompanion;
        if (!ICustomTabsCallback() || (iIsEnabledMessage = IsEnabledMessage(p0)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        if (p0 instanceof VerticalAlignmentLine) {
            iToggleMessageCompanion = IntOffset.ColorUtilsCompanion(getColorUtils());
        } else {
            iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(getColorUtils());
        }
        return iIsEnabledMessage + iToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult IsEnabledMessage(final int p0, final int p1, final Map<AlignmentLine, Integer> p2, final Function1<? super Placeable.PlacementScope, Unit> p3) {
        return new MeasureResult() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1
            @Override // androidx.compose.ui.layout.MeasureResult
            public final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
                p3.invoke(this.getMessages_gKt());
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
            public final int getColorUtilsCompanion() {
                return p0;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
            public final int getIsEnabledMessage() {
                return p1;
            }

            @Override // androidx.compose.ui.layout.MeasureResult
            public final Map<AlignmentLine, Integer> Messages_gKt() {
                return p2;
            }
        };
    }

    protected static void IsEnabledMessageCompanion(NodeCoordinator nodeCoordinator) {
        AlignmentLines colorUtilsCompanion;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!Intrinsics.areEqual(nodeCoordinator2 != null ? nodeCoordinator2.getIEngagementSignalsCallback() : null, nodeCoordinator.getIEngagementSignalsCallback())) {
            nodeCoordinator.getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtilsCompanion().IsEnabledMessage();
            return;
        }
        AlignmentLinesOwner alignmentLinesOwnerColorUtilsCompanion = nodeCoordinator.getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
        if (alignmentLinesOwnerColorUtilsCompanion == null || (colorUtilsCompanion = alignmentLinesOwnerColorUtilsCompanion.getColorUtilsCompanion()) == null) {
            return;
        }
        colorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from getter */
    public final Placeable.PlacementScope getMessages_gKt() {
        return this.Messages_gKt;
    }
}
