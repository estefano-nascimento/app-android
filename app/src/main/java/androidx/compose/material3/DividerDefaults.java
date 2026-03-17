package androidx.compose.material3;

import androidx.compose.material3.tokens.DividerTokens;
import androidx.compose.runtime.Composer;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/DividerDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "ColorUtils", "Landroidx/compose/ui/graphics/Color;", "FlutterError", "(Landroidx/compose/runtime/Composer;)J", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DividerDefaults {
    public static final DividerDefaults INSTANCE = new DividerDefaults();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float ColorUtils;

    private DividerDefaults() {
    }

    static {
        DividerTokens dividerTokens = DividerTokens.INSTANCE;
        ColorUtils = DividerTokens.ColorUtils();
    }

    public static long FlutterError(Composer composer) {
        composer.IsEnabledMessage(77461041);
        DividerTokens dividerTokens = DividerTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(DividerTokens.IsEnabledMessageCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static float ColorUtilsCompanion() {
        return ColorUtils;
    }
}
