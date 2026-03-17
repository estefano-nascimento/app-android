package androidx.compose.material3.tokens;

import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\t\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u001a\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/material3/tokens/TypefaceTokens;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/GenericFontFamily;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/GenericFontFamily;", "FlutterError", "()Landroidx/compose/ui/text/font/GenericFontFamily;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontWeight;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/FontWeight;", "ColorUtils", "()Landroidx/compose/ui/text/font/FontWeight;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TypefaceTokens {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final FontWeight IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final GenericFontFamily FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final GenericFontFamily ColorUtilsCompanion;
    public static final TypefaceTokens INSTANCE = new TypefaceTokens();
    private static final FontWeight IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final FontWeight ColorUtils;

    private TypefaceTokens() {
    }

    static {
        FontFamily.Companion companion = FontFamily.INSTANCE;
        FlutterError = FontFamily.Companion.ColorUtils();
        FontFamily.Companion companion2 = FontFamily.INSTANCE;
        ColorUtilsCompanion = FontFamily.Companion.ColorUtils();
        FontWeight.Companion companion3 = FontWeight.INSTANCE;
        IsEnabledMessage = FontWeight.Companion.IsEnabledMessage();
        FontWeight.Companion companion4 = FontWeight.INSTANCE;
        IsEnabledMessageCompanion = FontWeight.Companion.ColorUtils();
        FontWeight.Companion companion5 = FontWeight.INSTANCE;
        ColorUtils = FontWeight.Companion.IsEnabledMessageCompanion();
    }

    public static FontWeight ColorUtils() {
        return ColorUtils;
    }

    public static FontWeight IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static GenericFontFamily IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static GenericFontFamily FlutterError() {
        return FlutterError;
    }
}
