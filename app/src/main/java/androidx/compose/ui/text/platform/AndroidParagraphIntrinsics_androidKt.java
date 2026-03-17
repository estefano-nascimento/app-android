package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.EmojiSupportMatch;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001aW\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0012H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "p2", "Landroidx/compose/ui/text/Placeholder;", "p3", "Landroidx/compose/ui/unit/Density;", "p4", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p5", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "ColorUtilsCompanion", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/ParagraphIntrinsics;", "Landroidx/compose/ui/text/style/TextDirection;", "Landroidx/compose/ui/text/intl/LocaleList;", "", "ColorUtils", "(ILandroidx/compose/ui/text/intl/LocaleList;)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidParagraphIntrinsics_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int ColorUtils(int r4, androidx.compose.ui.text.intl.LocaleList r5) {
        /*
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.ColorUtilsCompanion()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            r1 = 2
            if (r0 == 0) goto Lf
            goto L89
        Lf:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.ColorUtils()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            if (r0 == 0) goto L1d
            goto L88
        L1d:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.IsEnabledMessageCompanion()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            r2 = 0
            if (r0 == 0) goto L2c
            r1 = r2
            goto L89
        L2c:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.IsEnabledMessage()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            r3 = 1
            if (r0 == 0) goto L3b
            r1 = r3
            goto L89
        L3b:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            if (r0 != 0) goto L60
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.INSTANCE
            int r0 = androidx.compose.ui.text.style.TextDirection.Companion.ToggleMessageCompanion()
            boolean r4 = androidx.compose.ui.text.style.TextDirection.IsEnabledMessageCompanion(r4, r0)
            if (r4 == 0) goto L54
            goto L60
        L54:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Invalid TextDirection."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L60:
            if (r5 == 0) goto L7b
            java.util.List<androidx.compose.ui.text.intl.Locale> r4 = r5.IsEnabledMessage
            java.lang.Object r4 = r4.get(r2)
            androidx.compose.ui.text.intl.Locale r4 = (androidx.compose.ui.text.intl.Locale) r4
            androidx.compose.ui.text.intl.PlatformLocale r4 = r4.getIsEnabledMessageCompanion()
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
            androidx.compose.ui.text.intl.AndroidLocale r4 = (androidx.compose.ui.text.intl.AndroidLocale) r4
            java.util.Locale r4 = r4.getColorUtils()
            if (r4 != 0) goto L7f
        L7b:
            java.util.Locale r4 = java.util.Locale.getDefault()
        L7f:
            int r4 = androidx.core.text.TextUtilsCompat.ColorUtilsCompanion(r4)
            if (r4 == 0) goto L89
            if (r4 == r3) goto L88
            goto L89
        L88:
            r1 = 3
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.ColorUtils(int, androidx.compose.ui.text.intl.LocaleList):int");
    }

    public static final ParagraphIntrinsics ColorUtilsCompanion(String str, TextStyle textStyle, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, Density density, FontFamily.Resolver resolver) {
        return new AndroidParagraphIntrinsics(str, textStyle, list, list2, resolver, density);
    }

    public static final /* synthetic */ boolean IsEnabledMessage(TextStyle textStyle) {
        PlatformParagraphStyle isEnabledMessage;
        PlatformTextStyle isEnabledMessageCompanion = textStyle.getIsEnabledMessageCompanion();
        EmojiSupportMatch emojiSupportMatchIsEnabledMessage = (isEnabledMessageCompanion == null || (isEnabledMessage = isEnabledMessageCompanion.getIsEnabledMessage()) == null) ? null : EmojiSupportMatch.IsEnabledMessage(isEnabledMessage.getColorUtils());
        EmojiSupportMatch.Companion companion = EmojiSupportMatch.INSTANCE;
        return !(emojiSupportMatchIsEnabledMessage == null ? false : EmojiSupportMatch.IsEnabledMessage(emojiSupportMatchIsEnabledMessage.IsEnabledMessage, EmojiSupportMatch.Companion.IsEnabledMessageCompanion()));
    }
}
