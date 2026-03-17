package androidx.compose.material;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\b\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\n\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/SwipeableDefaults;", "", "<init>", "()V", "Landroidx/compose/animation/core/SpringSpec;", "", "ColorUtils", "Landroidx/compose/animation/core/SpringSpec;", "ColorUtilsCompanion", "()Landroidx/compose/animation/core/SpringSpec;", "FlutterError", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SwipeableDefaults {
    public static final SwipeableDefaults INSTANCE = new SwipeableDefaults();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final SpringSpec<Float> FlutterError = new SpringSpec<>(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: FlutterError */
    private static final float ColorUtilsCompanion = Dp.FlutterError(125.0f);

    private SwipeableDefaults() {
    }

    public static /* synthetic */ ResistanceConfig ColorUtilsCompanion(Set set) {
        if (set.size() <= 1) {
            return null;
        }
        Set set2 = set;
        Float fMaxOrNull = CollectionsKt.maxOrNull((Iterable<? extends Float>) set2);
        Intrinsics.checkNotNull(fMaxOrNull);
        float fFloatValue = fMaxOrNull.floatValue();
        Float fMinOrNull = CollectionsKt.minOrNull((Iterable<? extends Float>) set2);
        Intrinsics.checkNotNull(fMinOrNull);
        return new ResistanceConfig(fFloatValue - fMinOrNull.floatValue(), 10.0f, 10.0f);
    }

    public static float FlutterError() {
        return ColorUtilsCompanion;
    }

    public static SpringSpec<Float> ColorUtilsCompanion() {
        return FlutterError;
    }
}
