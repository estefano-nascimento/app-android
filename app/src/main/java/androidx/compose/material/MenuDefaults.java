package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/material/MenuDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/PaddingValues;", "ColorUtils", "Landroidx/compose/foundation/layout/PaddingValues;", "FlutterError", "()Landroidx/compose/foundation/layout/PaddingValues;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuDefaults {
    public static final MenuDefaults INSTANCE = new MenuDefaults();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final PaddingValues IsEnabledMessageCompanion = PaddingKt.IsEnabledMessage(MenuKt.ColorUtilsCompanion, Dp.FlutterError(0.0f));

    private MenuDefaults() {
    }

    public static PaddingValues FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
