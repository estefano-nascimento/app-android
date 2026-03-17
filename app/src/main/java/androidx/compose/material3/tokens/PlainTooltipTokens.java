package androidx.compose.material3.tokens;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0007\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0005\u0010\u0011"}, d2 = {"Landroidx/compose/material3/tokens/PlainTooltipTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtils", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IsEnabledMessageCompanion", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlainTooltipTokens {
    public static final PlainTooltipTokens INSTANCE = new PlainTooltipTokens();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlutterError = ColorSchemeKeyTokens.InverseSurface;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ShapeKeyTokens IsEnabledMessageCompanion = ShapeKeyTokens.CornerExtraSmall;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtils = ColorSchemeKeyTokens.InverseOnSurface;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final TypographyKeyTokens ColorUtilsCompanion = TypographyKeyTokens.BodySmall;

    private PlainTooltipTokens() {
    }

    public static TypographyKeyTokens ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static ColorSchemeKeyTokens IsEnabledMessage() {
        return ColorUtils;
    }

    public static ShapeKeyTokens IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return FlutterError;
    }
}
