package androidx.compose.ui.text;

import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/TextStyle;", "p0", "p1", "", "p2", "FlutterError", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;F)Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/unit/LayoutDirection;", "ColorUtils", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/ui/text/style/TextDirection;", "IsEnabledMessage", "(Landroidx/compose/ui/unit/LayoutDirection;I)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextStyleKt {
    public static final TextStyle ColorUtils(TextStyle textStyle, LayoutDirection layoutDirection) {
        return new TextStyle(SpanStyleKt.ColorUtils(textStyle.getColorUtils()), ParagraphStyleKt.ColorUtilsCompanion(textStyle.getColorUtilsCompanion(), layoutDirection), textStyle.getIsEnabledMessageCompanion());
    }

    public static final int IsEnabledMessage(LayoutDirection layoutDirection, int i) {
        TextDirection.Companion companion = TextDirection.INSTANCE;
        if (TextDirection.IsEnabledMessageCompanion(i, TextDirection.Companion.FlutterError())) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
            if (i2 == 1) {
                TextDirection.Companion companion2 = TextDirection.INSTANCE;
                return TextDirection.Companion.ColorUtilsCompanion();
            }
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            TextDirection.Companion companion3 = TextDirection.INSTANCE;
            return TextDirection.Companion.ColorUtils();
        }
        TextDirection.Companion companion4 = TextDirection.INSTANCE;
        if (!TextDirection.IsEnabledMessageCompanion(i, TextDirection.Companion.ToggleMessageCompanion())) {
            return i;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i3 == 1) {
            TextDirection.Companion companion5 = TextDirection.INSTANCE;
            return TextDirection.Companion.IsEnabledMessageCompanion();
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        TextDirection.Companion companion6 = TextDirection.INSTANCE;
        return TextDirection.Companion.IsEnabledMessage();
    }

    public static final TextStyle FlutterError(TextStyle textStyle, TextStyle textStyle2, float f) {
        return new TextStyle(SpanStyleKt.ColorUtils(textStyle.ColorUtils, textStyle2.ColorUtils, f), ParagraphStyleKt.ColorUtilsCompanion(textStyle.ColorUtilsCompanion, textStyle2.ColorUtilsCompanion, f));
    }

    public static final /* synthetic */ PlatformTextStyle ColorUtils(PlatformSpanStyle platformSpanStyle, PlatformParagraphStyle platformParagraphStyle) {
        if (platformSpanStyle == null && platformParagraphStyle == null) {
            return null;
        }
        return AndroidTextStyle_androidKt.ColorUtilsCompanion(platformSpanStyle, platformParagraphStyle);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
