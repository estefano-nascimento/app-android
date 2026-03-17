package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.runtime.Composer;
import androidx.core.graphics.Insets;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0005\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\b\"\u0015\u0010\u0005\u001a\u00020\n*\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u000b\u001a\u00020\n*\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\f"}, d2 = {"Landroidx/core/graphics/Insets;", "p0", "", "p1", "Landroidx/compose/foundation/layout/ValueInsets;", "ColorUtilsCompanion", "(Landroidx/core/graphics/Insets;Ljava/lang/String;)Landroidx/compose/foundation/layout/ValueInsets;", "Landroidx/compose/foundation/layout/InsetsValues;", "(Landroidx/core/graphics/Insets;)Landroidx/compose/foundation/layout/InsetsValues;", "Landroidx/compose/foundation/layout/WindowInsets$Companion;", "Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsets;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowInsets_androidKt {
    public static final InsetsValues ColorUtilsCompanion(Insets insets) {
        return new InsetsValues(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils);
    }

    public static final ValueInsets ColorUtilsCompanion(Insets insets, String str) {
        return new ValueInsets(new InsetsValues(insets.IsEnabledMessageCompanion, insets.IsEnabledMessage, insets.FlutterError, insets.ColorUtils), str);
    }

    public static final WindowInsets IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(-675090670);
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.INSTANCE;
        AndroidWindowInsets androidWindowInsetsWakelockPlusApiCompanioncodec2 = WindowInsetsHolder.Companion.ColorUtilsCompanion(composer).getICustomTabsCallbackDefault();
        composer.Messages_gKt();
        return androidWindowInsetsWakelockPlusApiCompanioncodec2;
    }

    public static final WindowInsets ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(-282936756);
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.INSTANCE;
        AndroidWindowInsets androidWindowInsetsWakelockPlusApiCompanionExternalSyntheticLambda0 = WindowInsetsHolder.Companion.ColorUtilsCompanion(composer).get_BOUNDARY();
        composer.Messages_gKt();
        return androidWindowInsetsWakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
