package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u001a\u0010\n\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000b\u0010\u000eR\u001a\u0010\u000b\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\n\u0010\u0012R\u001d\u0010\u0017\u001a\u00020\u00138\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\t\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0005\u0010\u0012R\u001d\u0010\u0019\u001a\u00020\u00138\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/BadgeTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ToggleMessageCompanion", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/ui/unit/Dp;", "ToggleMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "WakelockPlusApi", "Messages_gKt", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BadgeTokens {
    public static final BadgeTokens INSTANCE = new BadgeTokens();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlutterError = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.Error;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessage = ColorSchemeKeyTokens.OnError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final TypographyKeyTokens ColorUtils = TypographyKeyTokens.LabelSmall;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final ShapeKeyTokens IsEnabledMessageCompanion = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final float WakelockPlusApi = Dp.FlutterError(16.0f);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ShapeKeyTokens ToggleMessageCompanion = ShapeKeyTokens.CornerFull;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(6.0f);

    private BadgeTokens() {
    }

    public static float ToggleMessage() {
        return WakelockPlusApiCompanion;
    }

    public static ShapeKeyTokens IsEnabledMessage() {
        return ToggleMessageCompanion;
    }

    public static float FlutterError() {
        return WakelockPlusApi;
    }

    public static ShapeKeyTokens ColorUtils() {
        return IsEnabledMessageCompanion;
    }

    public static TypographyKeyTokens IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return FlutterError;
    }
}
