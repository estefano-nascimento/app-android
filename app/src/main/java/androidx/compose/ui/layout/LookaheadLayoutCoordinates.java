package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\"\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\"\u0010\f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0017\u0010\t\u001a\u00020\u000b8CX\u0082\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0018R\u0016\u0010\f\u001a\u0004\u0018\u00010\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0019R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u001c\u001a\u00020\u001b8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/node/LookaheadDelegate;", "p0", "<init>", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "", "p1", "Landroidx/compose/ui/geometry/Rect;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;Z)Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/Offset;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "(J)J", "FlutterError", "Landroidx/compose/ui/graphics/Matrix;", "", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "IsEnabledMessageCompanion", "Messages_gKt", "()Z", "Landroidx/compose/ui/node/LookaheadDelegate;", "ColorUtils", "()J", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "p_", "Landroidx/compose/ui/unit/IntSize;", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final LookaheadDelegate ColorUtils;

    public LookaheadLayoutCoordinates(LookaheadDelegate lookaheadDelegate) {
        this.ColorUtils = lookaheadDelegate;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean Messages_gKt() {
        return this.ColorUtils.getColorUtils().getColorUtils().getToggleMessage();
    }

    private final long FlutterError() {
        LookaheadDelegate lookaheadDelegateColorUtils = LookaheadLayoutCoordinatesKt.ColorUtils(this.ColorUtils);
        LookaheadLayoutCoordinates lookaheadLayoutCoordinates = lookaheadDelegateColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        long jIsEnabledMessage = IsEnabledMessage(lookaheadLayoutCoordinates, Offset.Companion.IsEnabledMessageCompanion());
        NodeCoordinator colorUtils = this.ColorUtils.getColorUtils();
        NodeCoordinator colorUtils2 = lookaheadDelegateColorUtils.getColorUtils();
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.ColorUtilsCompanion(jIsEnabledMessage, colorUtils.IsEnabledMessage((LayoutCoordinates) colorUtils2, Offset.Companion.IsEnabledMessageCompanion()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessageCompanion(long p0) {
        return Offset.ColorUtils(this.ColorUtils.getColorUtils().IsEnabledMessageCompanion(p0), FlutterError());
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long FlutterError(long p0) {
        NodeCoordinator colorUtils = this.ColorUtils.getColorUtils();
        return LayoutNodeKt.IsEnabledMessage(colorUtils.getIEngagementSignalsCallback()).IsEnabledMessageCompanion(colorUtils.IsEnabledMessage(Offset.ColorUtils(p0, FlutterError())));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessage(long p0) {
        return this.ColorUtils.getColorUtils().IsEnabledMessage(Offset.ColorUtils(p0, FlutterError()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long IsEnabledMessage(LayoutCoordinates p0, long p1) {
        if (p0 instanceof LookaheadLayoutCoordinates) {
            LookaheadDelegate lookaheadDelegate = ((LookaheadLayoutCoordinates) p0).ColorUtils;
            lookaheadDelegate.getColorUtils().getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
            LookaheadDelegate flutterError = this.ColorUtils.getColorUtils().ColorUtils(lookaheadDelegate.getColorUtils()).getFlutterError();
            if (flutterError != null) {
                long jColorUtils = lookaheadDelegate.ColorUtils(flutterError);
                long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(p1)), MathKt.roundToInt(Offset.Messages_gKt(p1)));
                long jColorUtilsCompanion2 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtils) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(jColorUtils) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
                long jColorUtils2 = this.ColorUtils.ColorUtils(flutterError);
                long jColorUtilsCompanion3 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion2) - IntOffset.ColorUtilsCompanion(jColorUtils2), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion2) - IntOffset.ToggleMessageCompanion(jColorUtils2));
                return OffsetKt.ColorUtils(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion3), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion3));
            }
            LookaheadDelegate lookaheadDelegateColorUtils = LookaheadLayoutCoordinatesKt.ColorUtils(lookaheadDelegate);
            long jColorUtils3 = lookaheadDelegate.ColorUtils(lookaheadDelegateColorUtils);
            long j = lookaheadDelegateColorUtils.WakelockPlusApiCodec;
            long jColorUtilsCompanion4 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtils3) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jColorUtils3) + IntOffset.ToggleMessageCompanion(j));
            long jColorUtilsCompanion5 = IntOffsetKt.ColorUtilsCompanion(MathKt.roundToInt(Offset.ToggleMessage(p1)), MathKt.roundToInt(Offset.Messages_gKt(p1)));
            long jColorUtilsCompanion6 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion4) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion5), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion4) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion5));
            LookaheadDelegate lookaheadDelegate2 = this.ColorUtils;
            long jColorUtils4 = lookaheadDelegate2.ColorUtils(LookaheadLayoutCoordinatesKt.ColorUtils(lookaheadDelegate2));
            long j2 = LookaheadLayoutCoordinatesKt.ColorUtils(lookaheadDelegate2).WakelockPlusApiCodec;
            long jColorUtilsCompanion7 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtils4) + IntOffset.ColorUtilsCompanion(j2), IntOffset.ToggleMessageCompanion(jColorUtils4) + IntOffset.ToggleMessageCompanion(j2));
            long jColorUtilsCompanion8 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion6) - IntOffset.ColorUtilsCompanion(jColorUtilsCompanion7), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion6) - IntOffset.ToggleMessageCompanion(jColorUtilsCompanion7));
            NodeCoordinator nodeCoordinator = LookaheadLayoutCoordinatesKt.ColorUtils(this.ColorUtils).getColorUtils().WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator);
            NodeCoordinator nodeCoordinator2 = lookaheadDelegateColorUtils.getColorUtils().WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator2);
            return nodeCoordinator.IsEnabledMessage((LayoutCoordinates) nodeCoordinator2, OffsetKt.ColorUtils(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion8), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion8)));
        }
        LookaheadDelegate lookaheadDelegateColorUtils2 = LookaheadLayoutCoordinatesKt.ColorUtils(this.ColorUtils);
        long jIsEnabledMessage = IsEnabledMessage(lookaheadDelegateColorUtils2.getWakelockPlusApiCompanionExternalSyntheticLambda1(), p1);
        NodeCoordinator colorUtils = lookaheadDelegateColorUtils2.getColorUtils();
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return Offset.ColorUtils(jIsEnabledMessage, colorUtils.IsEnabledMessage(p0, Offset.Companion.IsEnabledMessageCompanion()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect ColorUtilsCompanion(LayoutCoordinates p0, boolean p1) {
        return this.ColorUtils.getColorUtils().ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final void IsEnabledMessage(LayoutCoordinates p0, float[] p1) {
        NodeCoordinator colorUtils = this.ColorUtils.getColorUtils();
        NodeCoordinator nodeCoordinatorIsEnabledMessageCompanion = NodeCoordinator.IsEnabledMessageCompanion(p0);
        nodeCoordinatorIsEnabledMessageCompanion.getIEngagementSignalsCallback().getICustomTabsCallback().ColorUtils();
        NodeCoordinator nodeCoordinatorColorUtils = colorUtils.ColorUtils(nodeCoordinatorIsEnabledMessageCompanion);
        Matrix.FlutterError(p1);
        nodeCoordinatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(nodeCoordinatorColorUtils, p1);
        colorUtils.IsEnabledMessage(nodeCoordinatorColorUtils, p1);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates IsEnabledMessage() {
        LookaheadDelegate flutterError;
        if (!this.ColorUtils.getColorUtils().getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        NodeCoordinator nodeCoordinator = this.ColorUtils.getColorUtils().WakelockPlusApiCodec;
        if (nodeCoordinator == null || (flutterError = nodeCoordinator.getFlutterError()) == null) {
            return null;
        }
        return flutterError.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates p_() {
        LookaheadDelegate flutterError;
        if (!this.ColorUtils.getColorUtils().getColorUtils().getToggleMessage()) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true".toString());
        }
        NodeCoordinator nodeCoordinator = this.ColorUtils.getColorUtils().getIEngagementSignalsCallback().ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec;
        if (nodeCoordinator == null || (flutterError = nodeCoordinator.getFlutterError()) == null) {
            return null;
        }
        return flutterError.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final long ToggleMessageCompanion() {
        LookaheadDelegate lookaheadDelegate = this.ColorUtils;
        return IntSizeKt.FlutterError(lookaheadDelegate.Messages_gKt, lookaheadDelegate.IsEnabledMessage);
    }
}
