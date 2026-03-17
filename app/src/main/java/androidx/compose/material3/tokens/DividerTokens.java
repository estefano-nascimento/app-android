package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\r\u001a\u00020\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/tokens/DividerTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FlutterError", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "IsEnabledMessageCompanion", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DividerTokens {
    public static final DividerTokens INSTANCE = new DividerTokens();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ColorUtilsCompanion = ColorSchemeKeyTokens.OutlineVariant;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float ColorUtils = Dp.FlutterError(1.0f);

    private DividerTokens() {
    }

    public static float ColorUtils() {
        return ColorUtils;
    }

    public static ColorSchemeKeyTokens IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }
}
