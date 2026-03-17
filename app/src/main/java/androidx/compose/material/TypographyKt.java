package androidx.compose.material;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.LineHeightStyle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\t\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\" \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0001\u0010\r"}, d2 = {"Landroidx/compose/ui/text/style/LineHeightStyle;", "ColorUtils", "Landroidx/compose/ui/text/style/LineHeightStyle;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/TextStyle;", "FlutterError", "Landroidx/compose/ui/text/TextStyle;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/TextStyle;", "IsEnabledMessage", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/Typography;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TypographyKt {
    private static final LineHeightStyle ColorUtils;
    private static final ProvidableCompositionLocal<Typography> ColorUtilsCompanion;
    private static final TextStyle FlutterError;

    static {
        LineHeightStyle.Alignment.Companion companion = LineHeightStyle.Alignment.INSTANCE;
        float fColorUtilsCompanion = LineHeightStyle.Alignment.Companion.ColorUtilsCompanion();
        LineHeightStyle.Trim.Companion companion2 = LineHeightStyle.Trim.INSTANCE;
        LineHeightStyle lineHeightStyle = new LineHeightStyle(fColorUtilsCompanion, LineHeightStyle.Trim.Companion.IsEnabledMessage(), null);
        ColorUtils = lineHeightStyle;
        TextStyle.Companion companion3 = TextStyle.INSTANCE;
        FlutterError = TextStyle.ColorUtilsCompanion(TextStyle.Companion.FlutterError(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, DefaultPlatformTextStyle_androidKt.FlutterError(), lineHeightStyle, 0, 0, null, 15204351);
        ColorUtilsCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<Typography>() { // from class: androidx.compose.material.TypographyKt$LocalTypography$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Typography invoke() {
                return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            }
        });
    }

    public static final /* synthetic */ TextStyle IsEnabledMessageCompanion(TextStyle textStyle, FontFamily fontFamily) {
        return textStyle.ColorUtils.getIsEnabledMessage() == null ? TextStyle.ColorUtilsCompanion(textStyle, 0L, 0L, null, null, null, fontFamily, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183) : textStyle;
    }

    public static final ProvidableCompositionLocal<Typography> ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static final TextStyle ColorUtilsCompanion() {
        return FlutterError;
    }
}
