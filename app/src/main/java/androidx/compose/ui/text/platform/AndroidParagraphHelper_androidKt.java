package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.platform.extensions.PlaceholderExtensions_androidKt;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.emoji2.text.EmojiCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"", "p0", "", "p1", "Landroidx/compose/ui/text/TextStyle;", "p2", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "p3", "Landroidx/compose/ui/text/Placeholder;", "p4", "Landroidx/compose/ui/unit/Density;", "p5", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "p6", "", "p7", "", "ColorUtils", "(Ljava/lang/String;FLandroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/TextStyle;)Z", "Landroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt$NoopSpan$1;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt$NoopSpan$1;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidParagraphHelper_androidKt {
    private static final AndroidParagraphHelper_androidKt$NoopSpan$1 IsEnabledMessageCompanion = new CharacterStyle() { // from class: androidx.compose.ui.text.platform.AndroidParagraphHelper_androidKt$NoopSpan$1
        @Override // android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint p0) {
        }
    };

    public static final CharSequence ColorUtils(String str, float f, TextStyle textStyle, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, Density density, Function4<? super FontFamily, ? super FontWeight, ? super FontStyle, ? super FontSynthesis, ? extends Typeface> function4, boolean z) {
        String strColorUtilsCompanion;
        SpannableString spannableString;
        PlatformParagraphStyle isEnabledMessage;
        if (z && EmojiCompat.IsEnabledMessage()) {
            strColorUtilsCompanion = EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion(str);
            Intrinsics.checkNotNull(strColorUtilsCompanion);
        } else {
            strColorUtilsCompanion = str;
        }
        if (list.isEmpty() && list2.isEmpty()) {
            TextIndent messages_gKt = textStyle.ColorUtilsCompanion.getMessages_gKt();
            TextIndent.Companion companion = TextIndent.INSTANCE;
            if (Intrinsics.areEqual(messages_gKt, TextIndent.Companion.IsEnabledMessageCompanion()) && TextUnitKt.ColorUtils(textStyle.ColorUtilsCompanion.getColorUtilsCompanion())) {
                return strColorUtilsCompanion;
            }
        }
        if (strColorUtilsCompanion instanceof Spannable) {
            spannableString = (Spannable) strColorUtilsCompanion;
        } else {
            spannableString = new SpannableString(strColorUtilsCompanion);
        }
        TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = textStyle.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        TextDecoration.Companion companion2 = TextDecoration.INSTANCE;
        if (Intrinsics.areEqual(wakelockPlusApiCompanionExternalSyntheticLambda1, TextDecoration.Companion.FlutterError())) {
            SpannableExtensions_androidKt.IsEnabledMessage(spannableString, IsEnabledMessageCompanion, 0, str.length());
        }
        PlatformTextStyle isEnabledMessageCompanion = textStyle.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion != null && (isEnabledMessage = isEnabledMessageCompanion.getIsEnabledMessage()) != null && isEnabledMessage.getIsEnabledMessage() && textStyle.ColorUtilsCompanion.getIsEnabledMessage() == null) {
            SpannableExtensions_androidKt.IsEnabledMessage(spannableString, textStyle.ColorUtilsCompanion.getColorUtilsCompanion(), f, density);
        } else {
            LineHeightStyle isEnabledMessage2 = textStyle.ColorUtilsCompanion.getIsEnabledMessage();
            if (isEnabledMessage2 == null) {
                LineHeightStyle.Companion companion3 = LineHeightStyle.INSTANCE;
                isEnabledMessage2 = LineHeightStyle.Companion.FlutterError();
            }
            SpannableExtensions_androidKt.ColorUtilsCompanion(spannableString, textStyle.ColorUtilsCompanion.getColorUtilsCompanion(), f, density, isEnabledMessage2);
        }
        SpannableExtensions_androidKt.IsEnabledMessage(spannableString, textStyle.ColorUtilsCompanion.getMessages_gKt(), f, density);
        SpannableExtensions_androidKt.ColorUtils(spannableString, textStyle, list, density, function4);
        PlaceholderExtensions_androidKt.IsEnabledMessageCompanion(spannableString, list2, density);
        return spannableString;
    }

    public static final boolean ColorUtilsCompanion(TextStyle textStyle) {
        PlatformParagraphStyle isEnabledMessage;
        PlatformTextStyle isEnabledMessageCompanion = textStyle.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null || (isEnabledMessage = isEnabledMessageCompanion.getIsEnabledMessage()) == null) {
            return false;
        }
        return isEnabledMessage.getIsEnabledMessage();
    }
}
