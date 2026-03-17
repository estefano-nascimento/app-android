package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\u0007R\u001d\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/ElevationTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtils", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ElevationTokens {
    public static final ElevationTokens INSTANCE = new ElevationTokens();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float ColorUtils = Dp.FlutterError(0.0f);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion = Dp.FlutterError(1.0f);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(3.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(6.0f);

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float FlutterError = Dp.FlutterError(8.0f);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(12.0f);

    private ElevationTokens() {
    }

    public static float ColorUtils() {
        return FlutterError;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }

    public static float FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static float IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static float IsEnabledMessage() {
        return ColorUtils;
    }
}
