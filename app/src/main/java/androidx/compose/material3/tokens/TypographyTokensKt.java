package androidx.compose.material3.tokens;

import androidx.compose.material3.DefaultPlatformTextStyle_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.LineHeightStyle;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle;", "IsEnabledMessage", "Landroidx/compose/ui/text/style/LineHeightStyle;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/TextStyle;", "ColorUtils", "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TypographyTokensKt {
    private static final TextStyle ColorUtils;
    private static final LineHeightStyle IsEnabledMessage;

    static {
        LineHeightStyle.Alignment.Companion companion = LineHeightStyle.Alignment.INSTANCE;
        float fColorUtilsCompanion = LineHeightStyle.Alignment.Companion.ColorUtilsCompanion();
        LineHeightStyle.Trim.Companion companion2 = LineHeightStyle.Trim.INSTANCE;
        LineHeightStyle lineHeightStyle = new LineHeightStyle(fColorUtilsCompanion, LineHeightStyle.Trim.Companion.IsEnabledMessage(), null);
        IsEnabledMessage = lineHeightStyle;
        TextStyle.Companion companion3 = TextStyle.INSTANCE;
        ColorUtils = TextStyle.ColorUtilsCompanion(TextStyle.Companion.FlutterError(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, DefaultPlatformTextStyle_androidKt.ColorUtils(), lineHeightStyle, 0, 0, null, 15204351);
    }

    public static final TextStyle ColorUtils() {
        return ColorUtils;
    }
}
