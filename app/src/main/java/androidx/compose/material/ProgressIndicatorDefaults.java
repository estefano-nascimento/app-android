package androidx.compose.material;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\t8\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ProgressIndicatorDefaults;", "", "<init>", "()V", "Landroidx/compose/animation/core/SpringSpec;", "", "IsEnabledMessage", "Landroidx/compose/animation/core/SpringSpec;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/Dp;", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "()F", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProgressIndicatorDefaults {
    public static final ProgressIndicatorDefaults INSTANCE = new ProgressIndicatorDefaults();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final float FlutterError = Dp.FlutterError(4.0f);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final SpringSpec<Float> IsEnabledMessageCompanion = new SpringSpec<>(1.0f, 50.0f, Float.valueOf(0.001f));

    private ProgressIndicatorDefaults() {
    }

    public static float IsEnabledMessageCompanion() {
        return FlutterError;
    }
}
