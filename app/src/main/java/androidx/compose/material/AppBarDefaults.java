package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000e\u0010\u0007\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/AppBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtilsCompanion", "Landroidx/compose/foundation/layout/PaddingValues;", "ColorUtils", "Landroidx/compose/foundation/layout/PaddingValues;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/layout/PaddingValues;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AppBarDefaults {
    public static final AppBarDefaults INSTANCE = new AppBarDefaults();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(4.0f);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final float ColorUtilsCompanion = Dp.FlutterError(8.0f);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final PaddingValues FlutterError = PaddingKt.ColorUtils(AppBarKt.FlutterError, 0.0f, AppBarKt.FlutterError, 0.0f, 10);

    private AppBarDefaults() {
    }

    public static float FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static PaddingValues IsEnabledMessageCompanion() {
        return FlutterError;
    }

    public static float IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
