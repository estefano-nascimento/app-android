package androidx.compose.material3;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.material3.tokens.CircularProgressIndicatorTokens;
import androidx.compose.material3.tokens.LinearProgressIndicatorTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u0007\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00138Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00138Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\t\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00138Gø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0014\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/ProgressIndicatorDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/StrokeCap;", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "()I", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "()F", "Landroidx/compose/animation/core/SpringSpec;", "", "WakelockPlusApi", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/Composer;)J", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProgressIndicatorDefaults {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final int IsEnabledMessageCompanion;
    private static final int ColorUtilsCompanion;
    public static final ProgressIndicatorDefaults INSTANCE = new ProgressIndicatorDefaults();
    private static final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private static final SpringSpec<Float> FlutterError;

    private ProgressIndicatorDefaults() {
    }

    public static long ColorUtils(Composer composer) {
        composer.IsEnabledMessage(-914312983);
        LinearProgressIndicatorTokens linearProgressIndicatorTokens = LinearProgressIndicatorTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(LinearProgressIndicatorTokens.ColorUtilsCompanion(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(1803349725);
        CircularProgressIndicatorTokens circularProgressIndicatorTokens = CircularProgressIndicatorTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(CircularProgressIndicatorTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1677541593);
        LinearProgressIndicatorTokens linearProgressIndicatorTokens = LinearProgressIndicatorTokens.INSTANCE;
        long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(LinearProgressIndicatorTokens.ColorUtils(), composer);
        composer.Messages_gKt();
        return jColorUtilsCompanion;
    }

    public static long FlutterError(Composer composer) {
        composer.IsEnabledMessage(-404222247);
        Color.Companion companion = Color.INSTANCE;
        long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
        composer.Messages_gKt();
        return jIsEnabledMessage;
    }

    static {
        CircularProgressIndicatorTokens circularProgressIndicatorTokens = CircularProgressIndicatorTokens.INSTANCE;
        IsEnabledMessage = CircularProgressIndicatorTokens.ColorUtils();
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        ColorUtilsCompanion = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeCap.Companion companion2 = StrokeCap.INSTANCE;
        ColorUtils = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeCap.Companion companion3 = StrokeCap.INSTANCE;
        IsEnabledMessageCompanion = StrokeCap.Companion.ColorUtils();
        FlutterError = new SpringSpec<>(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    public static int IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static float FlutterError() {
        return IsEnabledMessage;
    }

    public static int ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static int IsEnabledMessage() {
        return ColorUtils;
    }
}
