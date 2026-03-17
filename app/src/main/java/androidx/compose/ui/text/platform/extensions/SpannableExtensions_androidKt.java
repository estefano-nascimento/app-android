package androidx.compose.ui.text.platform.extensions;

import android.os.Build;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.text.android.style.LineHeightSpan;
import androidx.compose.ui.text.android.style.LineHeightStyleSpan;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a.\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a.\u0010\u000e\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\r\u001a6\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0010\u001a.\u0010\u000e\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0011\u001a6\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0012H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0013\u001a-\u0010\f\u001a\u00020\u000b*\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\u0015\u001a+\u0010\u000e\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000e\u0010\u0017\u001a_\u0010\"\u001a\u00020\u000b*\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00182\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\u0006\u0010\u0005\u001a\u00020\u00042&\u0010\u000f\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001cH\u0000¢\u0006\u0004\b\"\u0010#\u001a-\u0010\u000e\u001a\u00020\u000b*\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010$2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/unit/TextUnit;", "p0", "", "p1", "Landroidx/compose/ui/unit/Density;", "p2", "IsEnabledMessageCompanion", "(JFLandroidx/compose/ui/unit/Density;)F", "Landroid/text/Spannable;", "Landroidx/compose/ui/graphics/Color;", "", "", "ColorUtilsCompanion", "(Landroid/text/Spannable;JII)V", "IsEnabledMessage", "p3", "(Landroid/text/Spannable;JLandroidx/compose/ui/unit/Density;II)V", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/text/style/LineHeightStyle;", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/style/LineHeightStyle;)V", "Landroidx/compose/ui/text/intl/LocaleList;", "(Landroid/text/Spannable;Landroidx/compose/ui/text/intl/LocaleList;II)V", "", "(Landroid/text/Spannable;Ljava/lang/Object;II)V", "Landroidx/compose/ui/text/TextStyle;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "ColorUtils", "(Landroid/text/Spannable;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/ui/text/style/TextIndent;", "(Landroid/text/Spannable;Landroidx/compose/ui/text/style/TextIndent;FLandroidx/compose/ui/unit/Density;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpannableExtensions_androidKt {
    public static final void IsEnabledMessage(Spannable spannable, Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    public static final void IsEnabledMessage(Spannable spannable, TextIndent textIndent, float f, Density density) {
        float fIsEnabledMessage;
        if (textIndent != null) {
            if ((TextUnit.FlutterError(textIndent.getIsEnabledMessage(), TextUnitKt.ColorUtilsCompanion(0)) && TextUnit.FlutterError(textIndent.getIsEnabledMessageCompanion(), TextUnitKt.ColorUtilsCompanion(0))) || TextUnitKt.ColorUtils(textIndent.getIsEnabledMessage()) || TextUnitKt.ColorUtils(textIndent.getIsEnabledMessageCompanion())) {
                return;
            }
            long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(textIndent.getIsEnabledMessage());
            TextUnitType.Companion companion = TextUnitType.INSTANCE;
            float fIsEnabledMessage2 = 0.0f;
            if (TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
                fIsEnabledMessage = density.ColorUtils(textIndent.getIsEnabledMessage());
            } else {
                TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
                fIsEnabledMessage = TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.ColorUtilsCompanion()) ? TextUnit.IsEnabledMessage(textIndent.getIsEnabledMessage()) * f : 0.0f;
            }
            long jColorUtilsCompanion2 = TextUnit.ColorUtilsCompanion(textIndent.getIsEnabledMessageCompanion());
            TextUnitType.Companion companion3 = TextUnitType.INSTANCE;
            if (TextUnitType.IsEnabledMessage(jColorUtilsCompanion2, TextUnitType.Companion.IsEnabledMessage())) {
                fIsEnabledMessage2 = density.ColorUtils(textIndent.getIsEnabledMessageCompanion());
            } else {
                TextUnitType.Companion companion4 = TextUnitType.INSTANCE;
                if (TextUnitType.IsEnabledMessage(jColorUtilsCompanion2, TextUnitType.Companion.ColorUtilsCompanion())) {
                    fIsEnabledMessage2 = TextUnit.IsEnabledMessage(textIndent.getIsEnabledMessageCompanion()) * f;
                }
            }
            spannable.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fIsEnabledMessage), (int) Math.ceil(fIsEnabledMessage2)), 0, spannable.length(), 33);
        }
    }

    public static final void ColorUtilsCompanion(Spannable spannable, long j, float f, Density density, LineHeightStyle lineHeightStyle) {
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(j, f, density);
        if (Float.isNaN(fIsEnabledMessageCompanion)) {
            return;
        }
        Spannable spannable2 = spannable;
        spannable.setSpan(new LineHeightStyleSpan(fIsEnabledMessageCompanion, 0, (spannable2.length() == 0 || StringsKt.last(spannable2) == '\n') ? spannable.length() + 1 : spannable.length(), LineHeightStyle.Trim.ColorUtils(lineHeightStyle.getIsEnabledMessage()), LineHeightStyle.Trim.FlutterError(lineHeightStyle.getIsEnabledMessage()), lineHeightStyle.getIsEnabledMessageCompanion()), 0, spannable.length(), 33);
    }

    public static final void IsEnabledMessage(Spannable spannable, long j, float f, Density density) {
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(j, f, density);
        if (Float.isNaN(fIsEnabledMessageCompanion)) {
            return;
        }
        spannable.setSpan(new LineHeightSpan(fIsEnabledMessageCompanion), 0, spannable.length(), 33);
    }

    private static final float IsEnabledMessageCompanion(long j, float f, Density density) {
        float fIsEnabledMessage;
        long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
            TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
            if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.ColorUtilsCompanion())) {
                return Float.NaN;
            }
            fIsEnabledMessage = TextUnit.IsEnabledMessage(j);
        } else {
            if (density.getIsEnabledMessage() <= 1.05d) {
                return density.ColorUtils(j);
            }
            fIsEnabledMessage = TextUnit.IsEnabledMessage(j) / TextUnit.IsEnabledMessage(density.IsEnabledMessage(f));
        }
        return fIsEnabledMessage * f;
    }

    public static final void ColorUtilsCompanion(Spannable spannable, LocaleList localeList, int i, int i2) {
        Locale localeIsEnabledMessageCompanion;
        Object localeSpan;
        if (localeList != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                LocaleListHelperMethods localeListHelperMethods = LocaleListHelperMethods.INSTANCE;
                localeSpan = LocaleListHelperMethods.FlutterError(localeList);
            } else {
                if (localeList.isEmpty()) {
                    Locale.Companion companion = Locale.INSTANCE;
                    localeIsEnabledMessageCompanion = Locale.Companion.IsEnabledMessageCompanion();
                } else {
                    localeIsEnabledMessageCompanion = localeList.IsEnabledMessage.get(0);
                }
                localeSpan = new LocaleSpan(LocaleExtensions_androidKt.IsEnabledMessage(localeIsEnabledMessageCompanion));
            }
            spannable.setSpan(localeSpan, i, i2, 33);
        }
    }

    public static final void ColorUtilsCompanion(Spannable spannable, long j, Density density, int i, int i2) {
        long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
            TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
            if (TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.ColorUtilsCompanion())) {
                spannable.setSpan(new RelativeSizeSpan(TextUnit.IsEnabledMessage(j)), i, i2, 33);
                return;
            }
            return;
        }
        spannable.setSpan(new AbsoluteSizeSpan(MathKt.roundToInt(density.ColorUtils(j)), false), i, i2, 33);
    }

    public static final void ColorUtilsCompanion(Spannable spannable, long j, int i, int i2) {
        Color.Companion companion = Color.INSTANCE;
        if (j != Color.Companion.FlutterError()) {
            spannable.setSpan(new BackgroundColorSpan(ColorKt.FlutterError(j)), i, i2, 33);
        }
    }

    public static final void IsEnabledMessage(Spannable spannable, long j, int i, int i2) {
        Color.Companion companion = Color.INSTANCE;
        if (j != Color.Companion.FlutterError()) {
            spannable.setSpan(new ForegroundColorSpan(ColorKt.FlutterError(j)), i, i2, 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final android.text.Spannable r33, androidx.compose.ui.text.TextStyle r34, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r35, androidx.compose.ui.unit.Density r36, final kotlin.jvm.functions.Function4<? super androidx.compose.ui.text.font.FontFamily, ? super androidx.compose.ui.text.font.FontWeight, ? super androidx.compose.ui.text.font.FontStyle, ? super androidx.compose.ui.text.font.FontSynthesis, ? extends android.graphics.Typeface> r37) {
        /*
            Method dump skipped, instruction units count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.ColorUtils(android.text.Spannable, androidx.compose.ui.text.TextStyle, java.util.List, androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function4):void");
    }
}
