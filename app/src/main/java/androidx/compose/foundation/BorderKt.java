package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/BorderStroke;", "p0", "Landroidx/compose/ui/graphics/Shape;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "Landroidx/compose/ui/graphics/Color;", "p2", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BorderKt {
    public static final Modifier ColorUtilsCompanion(Modifier modifier, BorderStroke borderStroke, Shape shape) {
        return modifier.FlutterError(new BorderModifierNodeElement(borderStroke.getFlutterError(), borderStroke.getColorUtils(), shape, null));
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, float f, long j, Shape shape) {
        return modifier.FlutterError(new BorderModifierNodeElement(f, new SolidColor(j, null), shape, null));
    }

    public static final /* synthetic */ Path IsEnabledMessage(Path path, RoundRect roundRect, float f, boolean z) {
        path.WakelockPlusApi();
        path.IsEnabledMessageCompanion(roundRect);
        if (z) {
            return path;
        }
        Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
        float f2 = roundRect.IsEnabledMessageCompanion - roundRect.IsEnabledMessage;
        float f3 = roundRect.ColorUtilsCompanion - roundRect.ToggleMessageCompanion;
        long wakelockPlusApi = roundRect.getWakelockPlusApi();
        long jIsEnabledMessage = CornerRadiusKt.IsEnabledMessage(Math.max(0.0f, CornerRadius.ColorUtils(wakelockPlusApi) - f), Math.max(0.0f, CornerRadius.IsEnabledMessage(wakelockPlusApi) - f));
        long messages_gKt = roundRect.getMessages_gKt();
        long jIsEnabledMessage2 = CornerRadiusKt.IsEnabledMessage(Math.max(0.0f, CornerRadius.ColorUtils(messages_gKt) - f), Math.max(0.0f, CornerRadius.IsEnabledMessage(messages_gKt) - f));
        long colorUtils = roundRect.getColorUtils();
        long jIsEnabledMessage3 = CornerRadiusKt.IsEnabledMessage(Math.max(0.0f, CornerRadius.ColorUtils(colorUtils) - f), Math.max(0.0f, CornerRadius.IsEnabledMessage(colorUtils) - f));
        long flutterError = roundRect.getFlutterError();
        pathColorUtilsCompanion.IsEnabledMessageCompanion(new RoundRect(f, f, f2 - f, f3 - f, jIsEnabledMessage, jIsEnabledMessage2, CornerRadiusKt.IsEnabledMessage(Math.max(0.0f, CornerRadius.ColorUtils(flutterError) - f), Math.max(0.0f, CornerRadius.IsEnabledMessage(flutterError) - f)), jIsEnabledMessage3, null));
        PathOperation.Companion companion = PathOperation.INSTANCE;
        path.ColorUtils(path, pathColorUtilsCompanion, PathOperation.Companion.FlutterError());
        return path;
    }

    public static final /* synthetic */ DrawResult FlutterError(CacheDrawScope cacheDrawScope) {
        DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                IsEnabledMessage(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
                contentDrawScope.FlutterError();
            }
        });
        cacheDrawScope.FlutterError = drawResult;
        return drawResult;
    }

    public static final /* synthetic */ DrawResult ColorUtils(CacheDrawScope cacheDrawScope, final Brush brush, long j, long j2, boolean z, float f) {
        final long jIsEnabledMessageCompanion;
        if (z) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
        } else {
            jIsEnabledMessageCompanion = j;
        }
        final long jWakelockPlusApiCompanioncodec2 = z ? cacheDrawScope.IsEnabledMessage.WakelockPlusApiCompanioncodec2() : j2;
        final DrawStyle stroke = z ? Fill.INSTANCE : new Stroke(f, 0.0f, 0, 0, null, 30, null);
        DrawResult drawResult = new DrawResult(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                ColorUtils(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(ContentDrawScope contentDrawScope) {
                contentDrawScope.FlutterError();
                DrawScope.CC.IsEnabledMessageCompanion(contentDrawScope, brush, jIsEnabledMessageCompanion, jWakelockPlusApiCompanioncodec2, 0.0f, stroke, (ColorFilter) null, 0, 104);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        cacheDrawScope.FlutterError = drawResult;
        return drawResult;
    }
}
