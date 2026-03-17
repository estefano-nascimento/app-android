package androidx.compose.ui.text;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/text/PlatformSpanStyle;", "p0", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "p1", "Landroidx/compose/ui/text/PlatformTextStyle;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;)Landroidx/compose/ui/text/PlatformTextStyle;", "", "p2", "ColorUtils", "(Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/PlatformParagraphStyle;F)Landroidx/compose/ui/text/PlatformParagraphStyle;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/PlatformSpanStyle;)Landroidx/compose/ui/text/PlatformSpanStyle;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextStyle_androidKt {
    public static final PlatformSpanStyle IsEnabledMessageCompanion(PlatformSpanStyle platformSpanStyle) {
        return platformSpanStyle;
    }

    public static final PlatformTextStyle ColorUtilsCompanion(PlatformSpanStyle platformSpanStyle, PlatformParagraphStyle platformParagraphStyle) {
        return new PlatformTextStyle(platformSpanStyle, platformParagraphStyle);
    }

    public static final PlatformParagraphStyle ColorUtils(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f) {
        if (platformParagraphStyle.getIsEnabledMessage() == platformParagraphStyle2.getIsEnabledMessage()) {
            return platformParagraphStyle;
        }
        return new PlatformParagraphStyle(((EmojiSupportMatch) SpanStyleKt.ColorUtilsCompanion(EmojiSupportMatch.IsEnabledMessage(platformParagraphStyle.getColorUtils()), EmojiSupportMatch.IsEnabledMessage(platformParagraphStyle2.getColorUtils()), f)).IsEnabledMessage, ((Boolean) SpanStyleKt.ColorUtilsCompanion(Boolean.valueOf(platformParagraphStyle.getIsEnabledMessage()), Boolean.valueOf(platformParagraphStyle2.getIsEnabledMessage()), f)).booleanValue(), null);
    }
}
