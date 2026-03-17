package androidx.compose.material.ripple;

import androidx.compose.material.ripple.RippleTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/ripple/DebugRippleTheme;", "Landroidx/compose/material/ripple/RippleTheme;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)J", "Landroidx/compose/material/ripple/RippleAlpha;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material/ripple/RippleAlpha;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DebugRippleTheme implements RippleTheme {
    public static final DebugRippleTheme INSTANCE = new DebugRippleTheme();

    private DebugRippleTheme() {
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    public final long IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(2042140174);
        Color.Companion companion = Color.INSTANCE;
        long jFlutterError = RippleTheme.Companion.FlutterError(Color.Companion.IsEnabledMessageCompanion(), true);
        composer.Messages_gKt();
        return jFlutterError;
    }

    @Override // androidx.compose.material.ripple.RippleTheme
    public final RippleAlpha ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-1629816343);
        Color.Companion companion = Color.INSTANCE;
        RippleAlpha rippleAlphaIsEnabledMessage = RippleTheme.Companion.IsEnabledMessage(Color.Companion.IsEnabledMessageCompanion(), true);
        composer.Messages_gKt();
        return rippleAlphaIsEnabledMessage;
    }
}
