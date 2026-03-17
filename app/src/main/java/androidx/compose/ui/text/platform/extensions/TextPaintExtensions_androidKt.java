package androidx.compose.ui.text.platform.extensions;

import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.compose.ui.text.style.TextMotion;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aU\u0010\u0011\u001a\u0004\u0018\u00010\u0005*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00052&\u0010\f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0011\u001a\u00020\u000f*\u00020\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0013\u001a\u001d\u0010\u0002\u001a\u00020\u0015*\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0002\u0010\u0016"}, d2 = {"", "p0", "ColorUtils", "(F)F", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroidx/compose/ui/text/SpanStyle;", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "p1", "Landroidx/compose/ui/unit/Density;", "p2", "", "p3", "FlutterError", "(Landroidx/compose/ui/text/platform/AndroidTextPaint;Landroidx/compose/ui/text/SpanStyle;Lkotlin/jvm/functions/Function4;Landroidx/compose/ui/unit/Density;Z)Landroidx/compose/ui/text/SpanStyle;", "(Landroidx/compose/ui/text/SpanStyle;)Z", "Landroidx/compose/ui/text/style/TextMotion;", "", "(Landroidx/compose/ui/text/platform/AndroidTextPaint;Landroidx/compose/ui/text/style/TextMotion;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextPaintExtensions_androidKt {
    public static final float ColorUtils(float f) {
        if (f == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.text.SpanStyle FlutterError(androidx.compose.ui.text.platform.AndroidTextPaint r32, androidx.compose.ui.text.SpanStyle r33, kotlin.jvm.functions.Function4<? super androidx.compose.ui.text.font.FontFamily, ? super androidx.compose.ui.text.font.FontWeight, ? super androidx.compose.ui.text.font.FontStyle, ? super androidx.compose.ui.text.font.FontSynthesis, ? extends android.graphics.Typeface> r34, androidx.compose.ui.unit.Density r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.FlutterError(androidx.compose.ui.text.platform.AndroidTextPaint, androidx.compose.ui.text.SpanStyle, kotlin.jvm.functions.Function4, androidx.compose.ui.unit.Density, boolean):androidx.compose.ui.text.SpanStyle");
    }

    public static final void ColorUtils(AndroidTextPaint androidTextPaint, TextMotion textMotion) {
        int flags;
        if (textMotion == null) {
            TextMotion.Companion companion = TextMotion.INSTANCE;
            textMotion = TextMotion.Companion.IsEnabledMessageCompanion();
        }
        if (textMotion.getColorUtilsCompanion()) {
            flags = androidTextPaint.getFlags() | 128;
        } else {
            flags = androidTextPaint.getFlags() & (-129);
        }
        androidTextPaint.setFlags(flags);
        int colorUtils = textMotion.getColorUtils();
        TextMotion.Linearity.Companion companion2 = TextMotion.Linearity.INSTANCE;
        if (TextMotion.Linearity.FlutterError(colorUtils, TextMotion.Linearity.Companion.IsEnabledMessage())) {
            androidTextPaint.setFlags(androidTextPaint.getFlags() | 64);
            androidTextPaint.setHinting(0);
            return;
        }
        TextMotion.Linearity.Companion companion3 = TextMotion.Linearity.INSTANCE;
        if (TextMotion.Linearity.FlutterError(colorUtils, TextMotion.Linearity.Companion.ColorUtilsCompanion())) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(1);
            return;
        }
        TextMotion.Linearity.Companion companion4 = TextMotion.Linearity.INSTANCE;
        if (TextMotion.Linearity.FlutterError(colorUtils, TextMotion.Linearity.Companion.FlutterError())) {
            androidTextPaint.getFlags();
            androidTextPaint.setHinting(0);
        } else {
            androidTextPaint.getFlags();
        }
    }

    public static final boolean FlutterError(SpanStyle spanStyle) {
        return (spanStyle.getIsEnabledMessage() == null && spanStyle.getWakelockPlusApiCompanion() == null && spanStyle.getToggleMessageCompanion() == null) ? false : true;
    }
}
