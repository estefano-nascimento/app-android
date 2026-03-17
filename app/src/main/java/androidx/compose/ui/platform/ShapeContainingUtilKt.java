package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\u000b\u001a:\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/graphics/Outline;", "p0", "", "p1", "p2", "Landroidx/compose/ui/graphics/Path;", "p3", "p4", "", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/Outline;FFLandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Z", "(Landroidx/compose/ui/graphics/Path;FFLandroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;)Z", "Landroidx/compose/ui/geometry/CornerRadius;", "IsEnabledMessageCompanion", "(FFJFF)Z"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShapeContainingUtilKt {
    public static final boolean IsEnabledMessage(Outline outline, float f, float f2, Path path, Path path2) {
        boolean zIsEnabledMessageCompanion = true;
        boolean zIsEnabledMessage = false;
        if (outline instanceof Outline.Rectangle) {
            Rect colorUtils = ((Outline.Rectangle) outline).getColorUtils();
            if (colorUtils.getColorUtils() <= f && f < colorUtils.getIsEnabledMessageCompanion() && colorUtils.getFlutterError() <= f2 && f2 < colorUtils.getIsEnabledMessage()) {
                return true;
            }
        } else {
            if (!(outline instanceof Outline.Rounded)) {
                if (outline instanceof Outline.Generic) {
                    return IsEnabledMessage(((Outline.Generic) outline).getColorUtilsCompanion(), f, f2, path, path2);
                }
                throw new NoWhenBranchMatchedException();
            }
            RoundRect flutterError = ((Outline.Rounded) outline).getFlutterError();
            if (f >= flutterError.getIsEnabledMessage() && f < flutterError.getIsEnabledMessageCompanion() && f2 >= flutterError.getToggleMessageCompanion() && f2 < flutterError.getColorUtilsCompanion()) {
                if (CornerRadius.ColorUtils(flutterError.getWakelockPlusApi()) + CornerRadius.ColorUtils(flutterError.getMessages_gKt()) > flutterError.IsEnabledMessageCompanion - flutterError.IsEnabledMessage || CornerRadius.ColorUtils(flutterError.getColorUtils()) + CornerRadius.ColorUtils(flutterError.getFlutterError()) > flutterError.IsEnabledMessageCompanion - flutterError.IsEnabledMessage || CornerRadius.IsEnabledMessage(flutterError.getWakelockPlusApi()) + CornerRadius.IsEnabledMessage(flutterError.getColorUtils()) > flutterError.ColorUtilsCompanion - flutterError.ToggleMessageCompanion || CornerRadius.IsEnabledMessage(flutterError.getMessages_gKt()) + CornerRadius.IsEnabledMessage(flutterError.getFlutterError()) > flutterError.ColorUtilsCompanion - flutterError.ToggleMessageCompanion) {
                    Path pathColorUtilsCompanion = path2 == null ? AndroidPath_androidKt.ColorUtilsCompanion() : path2;
                    pathColorUtilsCompanion.IsEnabledMessageCompanion(flutterError);
                    zIsEnabledMessage = IsEnabledMessage(pathColorUtilsCompanion, f, f2, path, path2);
                } else {
                    float fColorUtils = CornerRadius.ColorUtils(flutterError.getWakelockPlusApi()) + flutterError.getIsEnabledMessage();
                    float fIsEnabledMessage = CornerRadius.IsEnabledMessage(flutterError.getWakelockPlusApi()) + flutterError.getToggleMessageCompanion();
                    float isEnabledMessageCompanion = flutterError.getIsEnabledMessageCompanion() - CornerRadius.ColorUtils(flutterError.getMessages_gKt());
                    float fIsEnabledMessage2 = CornerRadius.IsEnabledMessage(flutterError.getMessages_gKt()) + flutterError.getToggleMessageCompanion();
                    float isEnabledMessageCompanion2 = flutterError.getIsEnabledMessageCompanion() - CornerRadius.ColorUtils(flutterError.getFlutterError());
                    float colorUtilsCompanion = flutterError.getColorUtilsCompanion() - CornerRadius.IsEnabledMessage(flutterError.getFlutterError());
                    float colorUtilsCompanion2 = flutterError.getColorUtilsCompanion() - CornerRadius.IsEnabledMessage(flutterError.getColorUtils());
                    float fColorUtils2 = CornerRadius.ColorUtils(flutterError.getColorUtils()) + flutterError.getIsEnabledMessage();
                    if (f < fColorUtils && f2 < fIsEnabledMessage) {
                        zIsEnabledMessageCompanion = IsEnabledMessageCompanion(f, f2, flutterError.getWakelockPlusApi(), fColorUtils, fIsEnabledMessage);
                    } else if (f < fColorUtils2 && f2 > colorUtilsCompanion2) {
                        zIsEnabledMessageCompanion = IsEnabledMessageCompanion(f, f2, flutterError.getColorUtils(), fColorUtils2, colorUtilsCompanion2);
                    } else if (f > isEnabledMessageCompanion && f2 < fIsEnabledMessage2) {
                        zIsEnabledMessageCompanion = IsEnabledMessageCompanion(f, f2, flutterError.getMessages_gKt(), isEnabledMessageCompanion, fIsEnabledMessage2);
                    } else if (f > isEnabledMessageCompanion2 && f2 > colorUtilsCompanion) {
                        zIsEnabledMessageCompanion = IsEnabledMessageCompanion(f, f2, flutterError.getFlutterError(), isEnabledMessageCompanion2, colorUtilsCompanion);
                    }
                    zIsEnabledMessage = zIsEnabledMessageCompanion;
                }
            }
        }
        return zIsEnabledMessage;
    }

    private static final boolean IsEnabledMessageCompanion(float f, float f2, long j, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fColorUtils = CornerRadius.ColorUtils(j);
        float fIsEnabledMessage = CornerRadius.IsEnabledMessage(j);
        return ((f5 * f5) / (fColorUtils * fColorUtils)) + ((f6 * f6) / (fIsEnabledMessage * fIsEnabledMessage)) <= 1.0f;
    }

    private static final boolean IsEnabledMessage(Path path, float f, float f2, Path path2, Path path3) {
        Rect rect = new Rect(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (path2 == null) {
            path2 = AndroidPath_androidKt.ColorUtilsCompanion();
        }
        path2.ColorUtils(rect);
        if (path3 == null) {
            path3 = AndroidPath_androidKt.ColorUtilsCompanion();
        }
        PathOperation.Companion companion = PathOperation.INSTANCE;
        path3.ColorUtils(path, path2, PathOperation.Companion.IsEnabledMessageCompanion());
        boolean zToggleMessage = path3.ToggleMessage();
        path3.WakelockPlusApi();
        path2.WakelockPlusApi();
        return !zToggleMessage;
    }
}
