package androidx.compose.ui.geometry;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a \u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a8\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a8\u0010\r\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0015\u0010\u0005\u001a\u00020\u000f*\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "p0", "Landroidx/compose/ui/geometry/CornerRadius;", "p1", "Landroidx/compose/ui/geometry/RoundRect;", "FlutterError", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/RoundRect;", "p2", "p3", "p4", "ColorUtilsCompanion", "(Landroidx/compose/ui/geometry/Rect;JJJJ)Landroidx/compose/ui/geometry/RoundRect;", "", "ColorUtils", "(FFFFJ)Landroidx/compose/ui/geometry/RoundRect;", "", "(Landroidx/compose/ui/geometry/RoundRect;)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RoundRectKt {
    public static final RoundRect ColorUtils(float f, float f2, float f3, float f4, long j) {
        long jIsEnabledMessage = CornerRadiusKt.IsEnabledMessage(CornerRadius.ColorUtils(j), CornerRadius.IsEnabledMessage(j));
        return new RoundRect(f, f2, f3, f4, jIsEnabledMessage, jIsEnabledMessage, jIsEnabledMessage, jIsEnabledMessage, null);
    }

    public static final RoundRect FlutterError(Rect rect, long j) {
        float fColorUtils = CornerRadius.ColorUtils(j);
        float fIsEnabledMessage = CornerRadius.IsEnabledMessage(j);
        float colorUtils = rect.getColorUtils();
        float flutterError = rect.getFlutterError();
        float isEnabledMessageCompanion = rect.getIsEnabledMessageCompanion();
        float isEnabledMessage = rect.getIsEnabledMessage();
        long jIsEnabledMessage = CornerRadiusKt.IsEnabledMessage(fColorUtils, fIsEnabledMessage);
        return new RoundRect(colorUtils, flutterError, isEnabledMessageCompanion, isEnabledMessage, jIsEnabledMessage, jIsEnabledMessage, jIsEnabledMessage, jIsEnabledMessage, null);
    }

    public static final RoundRect ColorUtilsCompanion(Rect rect, long j, long j2, long j3, long j4) {
        return new RoundRect(rect.getColorUtils(), rect.getFlutterError(), rect.getIsEnabledMessageCompanion(), rect.getIsEnabledMessage(), j, j2, j3, j4, null);
    }

    public static final boolean ColorUtilsCompanion(RoundRect roundRect) {
        return CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.IsEnabledMessage(roundRect.getWakelockPlusApi()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.ColorUtils(roundRect.getMessages_gKt()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.IsEnabledMessage(roundRect.getMessages_gKt()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.ColorUtils(roundRect.getFlutterError()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.IsEnabledMessage(roundRect.getFlutterError()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.ColorUtils(roundRect.getColorUtils()) && CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) == CornerRadius.IsEnabledMessage(roundRect.getColorUtils());
    }
}
