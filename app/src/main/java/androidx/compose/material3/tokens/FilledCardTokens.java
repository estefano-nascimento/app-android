package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\u0005\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0011\u0010\rR\u001d\u0010\u0013\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0016\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\u0014\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0017\u0010\u0012\u001a\u00020\n8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\fR\u001d\u0010\u0017\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0014\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/FilledCardTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtils", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "FlutterError", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilledCardTokens {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ShapeKeyTokens FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessage;
    private static final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final float ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private static final float ToggleMessageCompanion;
    private static final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private static final float WakelockPlusApiCodec;
    public static final FilledCardTokens INSTANCE = new FilledCardTokens();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.SurfaceVariant;

    private FilledCardTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        IsEnabledMessageCompanion = ElevationTokens.IsEnabledMessage();
        FlutterError = ShapeKeyTokens.CornerMedium;
        IsEnabledMessage = ColorSchemeKeyTokens.SurfaceVariant;
        ElevationTokens elevationTokens2 = ElevationTokens.INSTANCE;
        ColorUtils = ElevationTokens.IsEnabledMessage();
        ElevationTokens elevationTokens3 = ElevationTokens.INSTANCE;
        WakelockPlusApiCompanion = ElevationTokens.ColorUtilsCompanion();
        ElevationTokens elevationTokens4 = ElevationTokens.INSTANCE;
        ToggleMessage = ElevationTokens.IsEnabledMessage();
        ElevationTokens elevationTokens5 = ElevationTokens.INSTANCE;
        WakelockPlusApi = ElevationTokens.IsEnabledMessageCompanion();
        Messages_gKt = ColorSchemeKeyTokens.Primary;
        ToggleMessageCompanion = Dp.FlutterError(24.0f);
        ElevationTokens elevationTokens6 = ElevationTokens.INSTANCE;
        WakelockPlusApiCodec = ElevationTokens.IsEnabledMessage();
    }

    public static float WakelockPlusApi() {
        return WakelockPlusApiCodec;
    }

    public static float ToggleMessageCompanion() {
        return WakelockPlusApi;
    }

    public static float Messages_gKt() {
        return ToggleMessage;
    }

    public static float WakelockPlusApiCompanion() {
        return WakelockPlusApiCompanion;
    }

    public static float FlutterError() {
        return ColorUtils;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static ShapeKeyTokens IsEnabledMessageCompanion() {
        return FlutterError;
    }

    public static float ColorUtils() {
        return IsEnabledMessageCompanion;
    }

    public static ColorSchemeKeyTokens IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
