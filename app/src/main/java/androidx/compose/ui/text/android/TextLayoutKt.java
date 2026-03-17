package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"", "p0", "Landroid/text/TextDirectionHeuristic;", "ColorUtilsCompanion", "(I)Landroid/text/TextDirectionHeuristic;", "Landroid/text/Layout;", "", "(Landroid/text/Layout;I)Z", "Landroidx/compose/ui/text/android/TextAndroidCanvas;", "ColorUtils", "Landroidx/compose/ui/text/android/TextAndroidCanvas;", "Landroidx/compose/ui/text/android/VerticalPaddings;", "IsEnabledMessageCompanion", "J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutKt {
    private static final TextAndroidCanvas ColorUtils = new TextAndroidCanvas();
    private static final long IsEnabledMessageCompanion = VerticalPaddings.IsEnabledMessage(0);

    public static final TextDirectionHeuristic ColorUtilsCompanion(int i) {
        if (i == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i == 4) {
            return TextDirectionHeuristics.ANYRTL_LTR;
        }
        if (i == 5) {
            return TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.FIRSTSTRONG_LTR;
    }

    public static final boolean ColorUtilsCompanion(Layout layout, int i) {
        return layout.getEllipsisCount(i) > 0;
    }

    public static final /* synthetic */ Paint.FontMetricsInt FlutterError(TextLayout textLayout, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, LineHeightStyleSpan[] lineHeightStyleSpanArr) {
        int iWakelockPlusApiCompanion = textLayout.WakelockPlusApiCompanion() - 1;
        if (textLayout.Messages_gKt().getLineStart(iWakelockPlusApiCompanion) != textLayout.Messages_gKt().getLineEnd(iWakelockPlusApiCompanion)) {
            return null;
        }
        if (!(true ^ (lineHeightStyleSpanArr.length == 0))) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        LineHeightStyleSpan lineHeightStyleSpan = (LineHeightStyleSpan) ArraysKt.first(lineHeightStyleSpanArr);
        spannableString.setSpan(new LineHeightStyleSpan(lineHeightStyleSpan.ToggleMessage, 0, spannableString.length(), (iWakelockPlusApiCompanion == 0 || !lineHeightStyleSpan.getWakelockPlusApiCodec()) ? lineHeightStyleSpan.getWakelockPlusApiCodec() : false, lineHeightStyleSpan.WakelockPlusApiCodec, lineHeightStyleSpan.WakelockPlusApiCompanion), 0, spannableString.length(), 33);
        StaticLayoutFactory staticLayoutFactory = StaticLayoutFactory.ColorUtilsCompanion;
        StaticLayout staticLayoutColorUtilsCompanion = StaticLayoutFactory.ColorUtilsCompanion(spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, LayoutCompat.INSTANCE.ColorUtilsCompanion(), Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, textLayout.IsEnabledMessageCompanion(), textLayout.ColorUtilsCompanion(), 0, 0, 0, 0, null, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutColorUtilsCompanion.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutColorUtilsCompanion.getLineDescent(0);
        fontMetricsInt.top = staticLayoutColorUtilsCompanion.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutColorUtilsCompanion.getLineBottom(0);
        return fontMetricsInt;
    }

    public static final /* synthetic */ long IsEnabledMessage(LineHeightStyleSpan[] lineHeightStyleSpanArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (LineHeightStyleSpan lineHeightStyleSpan : lineHeightStyleSpanArr) {
            if (lineHeightStyleSpan.FlutterError < 0) {
                iMax = Math.max(iMax, Math.abs(lineHeightStyleSpan.FlutterError));
            }
            if (lineHeightStyleSpan.Messages_gKt < 0) {
                iMax2 = Math.max(iMax, Math.abs(lineHeightStyleSpan.Messages_gKt));
            }
        }
        if (iMax == 0 && iMax2 == 0) {
            return IsEnabledMessageCompanion;
        }
        return VerticalPaddings.IsEnabledMessage((((long) iMax) << 32) | (((long) iMax2) & KeyboardMap.kValueMask));
    }

    public static final /* synthetic */ LineHeightStyleSpan[] FlutterError(TextLayout textLayout) {
        if (!(textLayout.FlutterError.getText() instanceof Spanned)) {
            return new LineHeightStyleSpan[0];
        }
        CharSequence text = textLayout.FlutterError.getText();
        Intrinsics.checkNotNull(text, "");
        LineHeightStyleSpan[] lineHeightStyleSpanArr = (LineHeightStyleSpan[]) ((Spanned) text).getSpans(0, textLayout.FlutterError.getText().length(), LineHeightStyleSpan.class);
        return lineHeightStyleSpanArr.length == 0 ? new LineHeightStyleSpan[0] : lineHeightStyleSpanArr;
    }

    public static final /* synthetic */ long IsEnabledMessage(TextLayout textLayout) {
        boolean zColorUtils;
        int topPadding;
        int bottomPadding;
        if (!textLayout.IsEnabledMessageCompanion()) {
            if (textLayout.ColorUtils) {
                BoringLayoutFactory boringLayoutFactory = BoringLayoutFactory.INSTANCE;
                Layout layout = textLayout.FlutterError;
                Intrinsics.checkNotNull(layout, "");
                zColorUtils = BoringLayoutFactory.IsEnabledMessageCompanion((BoringLayout) layout);
            } else {
                StaticLayoutFactory staticLayoutFactory = StaticLayoutFactory.ColorUtilsCompanion;
                Layout layout2 = textLayout.FlutterError;
                Intrinsics.checkNotNull(layout2, "");
                zColorUtils = StaticLayoutFactory.ColorUtils((StaticLayout) layout2, textLayout.IsEnabledMessageCompanion);
            }
            if (!zColorUtils) {
                TextPaint paint = textLayout.Messages_gKt().getPaint();
                CharSequence text = textLayout.Messages_gKt().getText();
                Rect rectColorUtils = PaintExtensionsKt.ColorUtils(paint, text, textLayout.Messages_gKt().getLineStart(0), textLayout.Messages_gKt().getLineEnd(0));
                int lineAscent = textLayout.Messages_gKt().getLineAscent(0);
                if (rectColorUtils.top < lineAscent) {
                    topPadding = lineAscent - rectColorUtils.top;
                } else {
                    topPadding = textLayout.Messages_gKt().getTopPadding();
                }
                if (textLayout.WakelockPlusApiCompanion() != 1) {
                    int iWakelockPlusApiCompanion = textLayout.WakelockPlusApiCompanion() - 1;
                    rectColorUtils = PaintExtensionsKt.ColorUtils(paint, text, textLayout.Messages_gKt().getLineStart(iWakelockPlusApiCompanion), textLayout.Messages_gKt().getLineEnd(iWakelockPlusApiCompanion));
                }
                int lineDescent = textLayout.Messages_gKt().getLineDescent(textLayout.WakelockPlusApiCompanion() - 1);
                if (rectColorUtils.bottom > lineDescent) {
                    bottomPadding = rectColorUtils.bottom - lineDescent;
                } else {
                    bottomPadding = textLayout.Messages_gKt().getBottomPadding();
                }
                if (topPadding == 0 && bottomPadding == 0) {
                    return IsEnabledMessageCompanion;
                }
                return VerticalPaddings.IsEnabledMessage((((long) topPadding) << 32) | (((long) bottomPadding) & KeyboardMap.kValueMask));
            }
        }
        return IsEnabledMessageCompanion;
    }
}
