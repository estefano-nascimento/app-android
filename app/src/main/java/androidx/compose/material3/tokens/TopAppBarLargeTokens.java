package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0011\u001a\u00020\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u000b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/TopAppBarLargeTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtils", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "FlutterError", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCompanion", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TopAppBarLargeTokens {
    private static final float ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion;
    private static final ShapeKeyTokens FlutterError;
    private static final float IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final float Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final TypographyKeyTokens WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ToggleMessageCompanion;
    public static final TopAppBarLargeTokens INSTANCE = new TopAppBarLargeTokens();
    private static final ColorSchemeKeyTokens IsEnabledMessageCompanion = ColorSchemeKeyTokens.Surface;

    private TopAppBarLargeTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        IsEnabledMessage = ElevationTokens.IsEnabledMessage();
        ColorUtilsCompanion = Dp.FlutterError(152.0f);
        FlutterError = ShapeKeyTokens.CornerNone;
        ColorUtils = ColorSchemeKeyTokens.SurfaceTint;
        WakelockPlusApiCompanion = ColorSchemeKeyTokens.OnSurface;
        WakelockPlusApi = TypographyKeyTokens.HeadlineMedium;
        ToggleMessage = ColorSchemeKeyTokens.OnSurface;
        Messages_gKt = Dp.FlutterError(24.0f);
        ToggleMessageCompanion = ColorSchemeKeyTokens.OnSurfaceVariant;
        ArtificialStackFrames = Dp.FlutterError(24.0f);
    }

    public static ColorSchemeKeyTokens Messages_gKt() {
        return ToggleMessageCompanion;
    }

    public static ColorSchemeKeyTokens IsEnabledMessage() {
        return ToggleMessage;
    }

    public static TypographyKeyTokens FlutterError() {
        return WakelockPlusApi;
    }

    public static ColorSchemeKeyTokens IsEnabledMessageCompanion() {
        return WakelockPlusApiCompanion;
    }

    public static float ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }

    public static ColorSchemeKeyTokens ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
