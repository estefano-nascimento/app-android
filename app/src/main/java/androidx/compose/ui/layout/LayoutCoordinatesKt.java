package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\n"}, d2 = {"Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "ColorUtils", "FlutterError", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)J", "ToggleMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LayoutCoordinatesKt {
    public static final long ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return layoutCoordinates.IsEnabledMessage(Offset.Companion.IsEnabledMessageCompanion());
    }

    public static final long ToggleMessage(LayoutCoordinates layoutCoordinates) {
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        return layoutCoordinates.FlutterError(Offset.Companion.IsEnabledMessageCompanion());
    }

    public static final Rect ColorUtils(LayoutCoordinates layoutCoordinates) {
        return IsEnabledMessage(layoutCoordinates).ColorUtilsCompanion(layoutCoordinates, true);
    }

    public static final Rect FlutterError(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesIsEnabledMessage = IsEnabledMessage(layoutCoordinates);
        Rect rectColorUtilsCompanion = IsEnabledMessage(layoutCoordinates).ColorUtilsCompanion(layoutCoordinates, true);
        float fColorUtilsCompanion = IntSize.ColorUtilsCompanion(layoutCoordinatesIsEnabledMessage.ToggleMessageCompanion());
        float fIsEnabledMessageCompanion = IntSize.IsEnabledMessageCompanion(layoutCoordinatesIsEnabledMessage.ToggleMessageCompanion());
        float fCoerceIn = RangesKt.coerceIn(rectColorUtilsCompanion.getColorUtils(), 0.0f, fColorUtilsCompanion);
        float fCoerceIn2 = RangesKt.coerceIn(rectColorUtilsCompanion.getFlutterError(), 0.0f, fIsEnabledMessageCompanion);
        float fCoerceIn3 = RangesKt.coerceIn(rectColorUtilsCompanion.getIsEnabledMessageCompanion(), 0.0f, fColorUtilsCompanion);
        float fCoerceIn4 = RangesKt.coerceIn(rectColorUtilsCompanion.getIsEnabledMessage(), 0.0f, fIsEnabledMessageCompanion);
        if (fCoerceIn == fCoerceIn3 || fCoerceIn2 == fCoerceIn4) {
            Rect.Companion companion = Rect.INSTANCE;
            return Rect.Companion.ColorUtilsCompanion();
        }
        long jFlutterError = layoutCoordinatesIsEnabledMessage.FlutterError(OffsetKt.ColorUtils(fCoerceIn, fCoerceIn2));
        long jFlutterError2 = layoutCoordinatesIsEnabledMessage.FlutterError(OffsetKt.ColorUtils(fCoerceIn3, fCoerceIn2));
        long jFlutterError3 = layoutCoordinatesIsEnabledMessage.FlutterError(OffsetKt.ColorUtils(fCoerceIn3, fCoerceIn4));
        long jFlutterError4 = layoutCoordinatesIsEnabledMessage.FlutterError(OffsetKt.ColorUtils(fCoerceIn, fCoerceIn4));
        return new Rect(ComparisonsKt.minOf(Offset.ToggleMessage(jFlutterError), Offset.ToggleMessage(jFlutterError2), Offset.ToggleMessage(jFlutterError4), Offset.ToggleMessage(jFlutterError3)), ComparisonsKt.minOf(Offset.Messages_gKt(jFlutterError), Offset.Messages_gKt(jFlutterError2), Offset.Messages_gKt(jFlutterError4), Offset.Messages_gKt(jFlutterError3)), ComparisonsKt.maxOf(Offset.ToggleMessage(jFlutterError), Offset.ToggleMessage(jFlutterError2), Offset.ToggleMessage(jFlutterError4), Offset.ToggleMessage(jFlutterError3)), ComparisonsKt.maxOf(Offset.Messages_gKt(jFlutterError), Offset.Messages_gKt(jFlutterError2), Offset.Messages_gKt(jFlutterError4), Offset.Messages_gKt(jFlutterError3)));
    }

    public static final Rect IsEnabledMessageCompanion(LayoutCoordinates layoutCoordinates) {
        Rect rectColorUtilsCompanion;
        LayoutCoordinates layoutCoordinatesP_ = layoutCoordinates.p_();
        return (layoutCoordinatesP_ == null || (rectColorUtilsCompanion = layoutCoordinatesP_.ColorUtilsCompanion(layoutCoordinates, true)) == null) ? new Rect(0.0f, 0.0f, IntSize.ColorUtilsCompanion(layoutCoordinates.ToggleMessageCompanion()), IntSize.IsEnabledMessageCompanion(layoutCoordinates.ToggleMessageCompanion())) : rectColorUtilsCompanion;
    }

    public static final LayoutCoordinates IsEnabledMessage(LayoutCoordinates layoutCoordinates) {
        LayoutCoordinates layoutCoordinatesP_ = layoutCoordinates.p_();
        while (layoutCoordinatesP_ != null) {
            LayoutCoordinates layoutCoordinates2 = layoutCoordinatesP_;
            layoutCoordinatesP_ = layoutCoordinatesP_.p_();
            layoutCoordinates = layoutCoordinates2;
        }
        NodeCoordinator nodeCoordinator = layoutCoordinates instanceof NodeCoordinator ? (NodeCoordinator) layoutCoordinates : null;
        if (nodeCoordinator == null) {
            return layoutCoordinates;
        }
        for (NodeCoordinator nodeCoordinator2 = nodeCoordinator.WakelockPlusApiCodec; nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCodec) {
            nodeCoordinator = nodeCoordinator2;
        }
        return nodeCoordinator;
    }
}
