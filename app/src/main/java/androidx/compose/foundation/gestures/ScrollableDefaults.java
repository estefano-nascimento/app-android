package androidx.compose.foundation.gestures;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.AndroidOverscroll_androidKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0005\u0010\u0013"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "IsEnabledMessageCompanion", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/gestures/FlingBehavior;", "Landroidx/compose/foundation/OverscrollEffect;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/OverscrollEffect;", "Landroidx/compose/ui/unit/LayoutDirection;", "p0", "Landroidx/compose/foundation/gestures/Orientation;", "p1", "", "p2", "(Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/gestures/Orientation;Z)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScrollableDefaults {
    public static final ScrollableDefaults INSTANCE = new ScrollableDefaults();

    private ScrollableDefaults() {
    }

    public static FlingBehavior IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(1107739818);
        DecayAnimationSpec decayAnimationSpecColorUtils = SplineBasedFloatDecayAnimationSpec_androidKt.ColorUtils(composer);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(decayAnimationSpecColorUtils);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new DefaultFlingBehavior(decayAnimationSpecColorUtils, null, 2, 0 == true ? 1 : 0);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (DefaultFlingBehavior) objICustomTabsCallback_Parcel;
    }

    public static OverscrollEffect ColorUtils(Composer composer) {
        composer.IsEnabledMessage(1809802212);
        OverscrollEffect overscrollEffectIsEnabledMessage = AndroidOverscroll_androidKt.IsEnabledMessage(composer);
        composer.Messages_gKt();
        return overscrollEffectIsEnabledMessage;
    }

    public static boolean IsEnabledMessageCompanion(LayoutDirection p0, Orientation p1, boolean p2) {
        return (p0 != LayoutDirection.Rtl || p1 == Orientation.Vertical) ? !p2 : p2;
    }

    public static BringIntoViewSpec IsEnabledMessageCompanion() {
        BringIntoViewSpec.Companion companion = BringIntoViewSpec.INSTANCE;
        return BringIntoViewSpec.Companion.FlutterError();
    }
}
