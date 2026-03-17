package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0014\u0010\u0007\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u001d\u0010\u0014\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u000e\u0010\f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/CircularProgressIndicatorTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "()F", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ColorUtilsCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CircularProgressIndicatorTokens {
    public static final CircularProgressIndicatorTokens INSTANCE = new CircularProgressIndicatorTokens();
    private static final ColorSchemeKeyTokens IsEnabledMessage = ColorSchemeKeyTokens.Primary;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final ShapeKeyTokens FlutterError = ShapeKeyTokens.CornerNone;
    private static final float ColorUtils = Dp.FlutterError(4.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens IsEnabledMessageCompanion = ColorSchemeKeyTokens.TertiaryContainer;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.Primary;
    private static final ColorSchemeKeyTokens WakelockPlusApiCompanion = ColorSchemeKeyTokens.Tertiary;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens WakelockPlusApi = ColorSchemeKeyTokens.PrimaryContainer;
    private static final float Messages_gKt = Dp.FlutterError(48.0f);

    private CircularProgressIndicatorTokens() {
    }

    public static float IsEnabledMessageCompanion() {
        return Messages_gKt;
    }

    public static float ColorUtils() {
        return ColorUtils;
    }

    public static ColorSchemeKeyTokens FlutterError() {
        return IsEnabledMessage;
    }
}
