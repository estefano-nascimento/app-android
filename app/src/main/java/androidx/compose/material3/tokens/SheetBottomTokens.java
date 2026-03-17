package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0005\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\bR\u001d\u0010\r\u001a\u00020\u000f8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012R\u001d\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\r\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0014\u001a\u00020\u000f8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u000f8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/SheetBottomTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/Dp;", "WakelockPlusApi", CoreConstants.Wrapper.Type.FLUTTER, "()F", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SheetBottomTokens {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final float Messages_gKt;
    public static final SheetBottomTokens INSTANCE = new SheetBottomTokens();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.Surface;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final ShapeKeyTokens IsEnabledMessage = ShapeKeyTokens.CornerExtraLargeTop;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlutterError = ColorSchemeKeyTokens.SurfaceTint;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessageCompanion = ColorSchemeKeyTokens.OnSurfaceVariant;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final float ColorUtils = Dp.FlutterError(4.0f);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final float WakelockPlusApi = Dp.FlutterError(32.0f);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final ShapeKeyTokens WakelockPlusApiCompanion = ShapeKeyTokens.CornerNone;

    private SheetBottomTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        ToggleMessageCompanion = ElevationTokens.IsEnabledMessageCompanion();
        ElevationTokens elevationTokens2 = ElevationTokens.INSTANCE;
        Messages_gKt = ElevationTokens.IsEnabledMessageCompanion();
    }

    public static float ToggleMessage() {
        return ToggleMessageCompanion;
    }

    public static float ColorUtils() {
        return WakelockPlusApi;
    }

    public static float IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static ShapeKeyTokens IsEnabledMessage() {
        return IsEnabledMessage;
    }

    public static ColorSchemeKeyTokens FlutterError() {
        return ColorUtilsCompanion;
    }
}
