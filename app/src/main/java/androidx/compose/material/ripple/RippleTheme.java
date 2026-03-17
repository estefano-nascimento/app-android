package androidx.compose.material.ripple;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0012\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/material/ripple/RippleTheme;", "", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)J", "Landroidx/compose/material/ripple/RippleAlpha;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/material/ripple/RippleAlpha;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface RippleTheme {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;

    RippleAlpha ColorUtilsCompanion(Composer composer);

    long IsEnabledMessage(Composer composer);

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ \u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/ripple/RippleTheme$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "p0", "", "p1", "Landroidx/compose/material/ripple/RippleAlpha;", "IsEnabledMessage", "(JZ)Landroidx/compose/material/ripple/RippleAlpha;", "FlutterError", "(JZ)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();

        private Companion() {
        }

        public static long FlutterError(long p0, boolean p1) {
            float fColorUtils = ColorKt.ColorUtils(p0);
            if (p1 || fColorUtils >= 0.5d) {
                return p0;
            }
            Color.Companion companion = Color.INSTANCE;
            return Color.Companion.Messages_gKt();
        }

        public static RippleAlpha IsEnabledMessage(long p0, boolean p1) {
            if (!p1) {
                return RippleThemeKt.ColorUtils;
            }
            if (ColorKt.ColorUtils(p0) <= 0.5d) {
                return RippleThemeKt.FlutterError;
            }
            return RippleThemeKt.IsEnabledMessage;
        }
    }
}
