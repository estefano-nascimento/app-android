package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.SpanStyleKt;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle;", "p0", "p1", "", "p2", "IsEnabledMessage", "(Landroidx/compose/ui/text/style/TextForegroundStyle;Landroidx/compose/ui/text/style/TextForegroundStyle;F)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", "ColorUtils", "(JF)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextDrawStyleKt {
    public static final TextForegroundStyle IsEnabledMessage(TextForegroundStyle textForegroundStyle, TextForegroundStyle textForegroundStyle2, float f) {
        boolean z = textForegroundStyle instanceof BrushStyle;
        if (!z && !(textForegroundStyle2 instanceof BrushStyle)) {
            TextForegroundStyle.Companion companion = TextForegroundStyle.ColorUtilsCompanion;
            return TextForegroundStyle.Companion.IsEnabledMessage(ColorKt.ColorUtils(textForegroundStyle.getIsEnabledMessageCompanion(), textForegroundStyle2.getIsEnabledMessageCompanion(), f));
        }
        if (z && (textForegroundStyle2 instanceof BrushStyle)) {
            TextForegroundStyle.Companion companion2 = TextForegroundStyle.ColorUtilsCompanion;
            return TextForegroundStyle.Companion.IsEnabledMessageCompanion((Brush) SpanStyleKt.ColorUtilsCompanion(((BrushStyle) textForegroundStyle).FlutterError, ((BrushStyle) textForegroundStyle2).FlutterError, f), MathHelpersKt.FlutterError(textForegroundStyle.getColorUtilsCompanion(), textForegroundStyle2.getColorUtilsCompanion(), f));
        }
        return (TextForegroundStyle) SpanStyleKt.ColorUtilsCompanion(textForegroundStyle, textForegroundStyle2, f);
    }

    public static final long ColorUtils(long j, float f) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : Color.FlutterError(j, Color.ToggleMessage(j) * f);
    }

    public static final /* synthetic */ float IsEnabledMessage(float f, Function0 function0) {
        return Float.isNaN(f) ? ((Number) function0.invoke()).floatValue() : f;
    }
}
