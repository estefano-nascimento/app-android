package androidx.compose.foundation;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.StartOffset;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MarqueeSpacing;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0003\u001a\u00020\u00008G¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/foundation/MarqueeSpacing;", "ColorUtilsCompanion", "Landroidx/compose/foundation/MarqueeSpacing;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BasicMarqueeKt {
    private static final MarqueeSpacing ColorUtilsCompanion;
    private static final float FlutterError;

    static {
        MarqueeSpacing.Companion companion = MarqueeSpacing.INSTANCE;
        ColorUtilsCompanion = MarqueeSpacing.Companion.IsEnabledMessageCompanion();
        FlutterError = Dp.FlutterError(30.0f);
    }

    public static final /* synthetic */ AnimationSpec ColorUtils(int i, float f, int i2, int i3, float f2, Density density) {
        TweenSpec tweenSpecColorUtilsCompanion = AnimationSpecKt.ColorUtilsCompanion((int) Math.ceil(f / (Math.abs(density.IsEnabledMessageCompanion(f2)) / 1000.0f)), i3, EasingKt.FlutterError());
        long jFlutterError = StartOffset.FlutterError((-i3) + i2);
        if (i == Integer.MAX_VALUE) {
            return AnimationSpecKt.ColorUtilsCompanion(tweenSpecColorUtilsCompanion, (RepeatMode) null, jFlutterError, 2);
        }
        return AnimationSpecKt.ColorUtils(i, tweenSpecColorUtilsCompanion, jFlutterError);
    }
}
