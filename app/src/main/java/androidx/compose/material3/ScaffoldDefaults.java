package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/material3/ScaffoldDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsets;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScaffoldDefaults {
    public static final ScaffoldDefaults INSTANCE = new ScaffoldDefaults();

    private ScaffoldDefaults() {
    }

    public static WindowInsets IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(757124140);
        WindowInsets.Companion companion = WindowInsets.INSTANCE;
        WindowInsets windowInsetsColorUtilsCompanion = SystemBarsDefaultInsets_androidKt.ColorUtilsCompanion(composer);
        composer.Messages_gKt();
        return windowInsetsColorUtilsCompanion;
    }
}
