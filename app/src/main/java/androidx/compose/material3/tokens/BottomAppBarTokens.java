package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0005\u001a\u00020\t8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\b\u0010\u0011R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/BottomAppBarTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessage", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "IsEnabledMessageCompanion", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomAppBarTokens {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage;
    public static final BottomAppBarTokens INSTANCE = new BottomAppBarTokens();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.Surface;
    private static final ShapeKeyTokens IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtils;

    private BottomAppBarTokens() {
    }

    static {
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        FlutterError = ElevationTokens.FlutterError();
        IsEnabledMessage = Dp.FlutterError(80.0f);
        IsEnabledMessageCompanion = ShapeKeyTokens.CornerNone;
        ColorUtils = ColorSchemeKeyTokens.SurfaceTint;
    }

    public static ShapeKeyTokens ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static float ColorUtils() {
        return IsEnabledMessage;
    }

    public static float FlutterError() {
        return FlutterError;
    }

    public static ColorSchemeKeyTokens IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
