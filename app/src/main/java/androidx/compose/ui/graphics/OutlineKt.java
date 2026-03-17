package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/graphics/Outline;", "p0", "", "FlutterError", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Outline;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OutlineKt {
    public static final void FlutterError(Path path, Outline outline) {
        if (outline instanceof Outline.Rectangle) {
            path.ColorUtils(((Outline.Rectangle) outline).getColorUtils());
        } else if (outline instanceof Outline.Rounded) {
            path.IsEnabledMessageCompanion(((Outline.Rounded) outline).getFlutterError());
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            Path.CC.FlutterError(path, ((Outline.Generic) outline).getColorUtilsCompanion());
        }
    }

    public static /* synthetic */ void IsEnabledMessage(DrawScope drawScope, Outline outline, long j) {
        Path colorUtilsCompanion;
        Fill fill = Fill.INSTANCE;
        DrawScope.Companion companion = DrawScope.IsEnabledMessage;
        int iColorUtilsCompanion = DrawScope.Companion.ColorUtilsCompanion();
        if (outline instanceof Outline.Rectangle) {
            Rect colorUtils = ((Outline.Rectangle) outline).getColorUtils();
            drawScope.ColorUtils(j, OffsetKt.ColorUtils(colorUtils.getColorUtils(), colorUtils.getFlutterError()), SizeKt.ColorUtils(colorUtils.IsEnabledMessageCompanion - colorUtils.ColorUtils, colorUtils.IsEnabledMessage - colorUtils.FlutterError), 1.0f, fill, (ColorFilter) null, iColorUtilsCompanion);
            return;
        }
        if (outline instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outline;
            Path colorUtils2 = rounded.getColorUtils();
            if (colorUtils2 == null) {
                RoundRect flutterError = rounded.getFlutterError();
                float fColorUtils = CornerRadius.ColorUtils(flutterError.getColorUtils());
                drawScope.IsEnabledMessageCompanion(j, OffsetKt.ColorUtils(flutterError.getIsEnabledMessage(), flutterError.getToggleMessageCompanion()), SizeKt.ColorUtils(flutterError.IsEnabledMessageCompanion - flutterError.IsEnabledMessage, flutterError.ColorUtilsCompanion - flutterError.ToggleMessageCompanion), CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(fColorUtils)) << 32) | (((long) Float.floatToRawIntBits(fColorUtils)) & KeyboardMap.kValueMask)), fill, 1.0f, null, iColorUtilsCompanion);
                return;
            }
            colorUtilsCompanion = colorUtils2;
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            colorUtilsCompanion = ((Outline.Generic) outline).getColorUtilsCompanion();
        }
        drawScope.FlutterError(colorUtilsCompanion, j, 1.0f, fill, null, iColorUtilsCompanion);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DrawScope drawScope, Outline outline, Brush brush, float f) {
        Path colorUtilsCompanion;
        Fill fill = Fill.INSTANCE;
        DrawScope.Companion companion = DrawScope.IsEnabledMessage;
        int iColorUtilsCompanion = DrawScope.Companion.ColorUtilsCompanion();
        if (outline instanceof Outline.Rectangle) {
            Rect colorUtils = ((Outline.Rectangle) outline).getColorUtils();
            drawScope.ColorUtils(brush, OffsetKt.ColorUtils(colorUtils.getColorUtils(), colorUtils.getFlutterError()), SizeKt.ColorUtils(colorUtils.IsEnabledMessageCompanion - colorUtils.ColorUtils, colorUtils.IsEnabledMessage - colorUtils.FlutterError), f, fill, (ColorFilter) null, iColorUtilsCompanion);
            return;
        }
        if (outline instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outline;
            Path colorUtils2 = rounded.getColorUtils();
            if (colorUtils2 == null) {
                RoundRect flutterError = rounded.getFlutterError();
                float fColorUtils = CornerRadius.ColorUtils(flutterError.getColorUtils());
                drawScope.ColorUtils(brush, OffsetKt.ColorUtils(flutterError.getIsEnabledMessage(), flutterError.getToggleMessageCompanion()), SizeKt.ColorUtils(flutterError.IsEnabledMessageCompanion - flutterError.IsEnabledMessage, flutterError.ColorUtilsCompanion - flutterError.ToggleMessageCompanion), CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(fColorUtils)) << 32) | (((long) Float.floatToRawIntBits(fColorUtils)) & KeyboardMap.kValueMask)), f, fill, null, iColorUtilsCompanion);
                return;
            }
            colorUtilsCompanion = colorUtils2;
        } else {
            if (!(outline instanceof Outline.Generic)) {
                throw new NoWhenBranchMatchedException();
            }
            colorUtilsCompanion = ((Outline.Generic) outline).getColorUtilsCompanion();
        }
        drawScope.ColorUtils(colorUtilsCompanion, brush, f, fill, null, iColorUtilsCompanion);
    }

    public static final /* synthetic */ boolean IsEnabledMessage(RoundRect roundRect) {
        return ((CornerRadius.ColorUtils(roundRect.getColorUtils()) > CornerRadius.ColorUtils(roundRect.getFlutterError()) ? 1 : (CornerRadius.ColorUtils(roundRect.getColorUtils()) == CornerRadius.ColorUtils(roundRect.getFlutterError()) ? 0 : -1)) == 0 && (CornerRadius.ColorUtils(roundRect.getFlutterError()) > CornerRadius.ColorUtils(roundRect.getMessages_gKt()) ? 1 : (CornerRadius.ColorUtils(roundRect.getFlutterError()) == CornerRadius.ColorUtils(roundRect.getMessages_gKt()) ? 0 : -1)) == 0 && (CornerRadius.ColorUtils(roundRect.getMessages_gKt()) > CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) ? 1 : (CornerRadius.ColorUtils(roundRect.getMessages_gKt()) == CornerRadius.ColorUtils(roundRect.getWakelockPlusApi()) ? 0 : -1)) == 0) && ((CornerRadius.IsEnabledMessage(roundRect.getColorUtils()) > CornerRadius.IsEnabledMessage(roundRect.getFlutterError()) ? 1 : (CornerRadius.IsEnabledMessage(roundRect.getColorUtils()) == CornerRadius.IsEnabledMessage(roundRect.getFlutterError()) ? 0 : -1)) == 0 && (CornerRadius.IsEnabledMessage(roundRect.getFlutterError()) > CornerRadius.IsEnabledMessage(roundRect.getMessages_gKt()) ? 1 : (CornerRadius.IsEnabledMessage(roundRect.getFlutterError()) == CornerRadius.IsEnabledMessage(roundRect.getMessages_gKt()) ? 0 : -1)) == 0 && (CornerRadius.IsEnabledMessage(roundRect.getMessages_gKt()) > CornerRadius.IsEnabledMessage(roundRect.getWakelockPlusApi()) ? 1 : (CornerRadius.IsEnabledMessage(roundRect.getMessages_gKt()) == CornerRadius.IsEnabledMessage(roundRect.getWakelockPlusApi()) ? 0 : -1)) == 0);
    }
}
