package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0011\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\r\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/LinearProgressIndicatorTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ColorUtils", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "()F", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LinearProgressIndicatorTokens {
    public static final LinearProgressIndicatorTokens INSTANCE = new LinearProgressIndicatorTokens();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessage = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion = Dp.FlutterError(4.0f);
    private static final ShapeKeyTokens IsEnabledMessageCompanion = ShapeKeyTokens.CornerNone;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtils = ColorSchemeKeyTokens.TertiaryContainer;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlutterError = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApi = ColorSchemeKeyTokens.Tertiary;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ToggleMessageCompanion = ColorSchemeKeyTokens.PrimaryContainer;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ToggleMessage = ColorSchemeKeyTokens.SurfaceVariant;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(4.0f);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private static final ShapeKeyTokens Messages_gKt = ShapeKeyTokens.CornerNone;

    private LinearProgressIndicatorTokens() {
    }

    public static float IsEnabledMessageCompanion() {
        return WakelockPlusApiCompanion;
    }

    public static ColorSchemeKeyTokens ColorUtils() {
        return ToggleMessage;
    }

    public static ColorSchemeKeyTokens ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
