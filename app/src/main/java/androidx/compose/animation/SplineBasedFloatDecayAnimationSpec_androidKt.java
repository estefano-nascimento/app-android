package androidx.compose.animation;

import android.view.ViewConfiguration;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"T", "Landroidx/compose/animation/core/DecayAnimationSpec;", "ColorUtils", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/animation/core/DecayAnimationSpec;", "", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "IsEnabledMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SplineBasedFloatDecayAnimationSpec_androidKt {
    private static final float IsEnabledMessageCompanion = ViewConfiguration.getScrollFriction();

    public static final <T> DecayAnimationSpec<T> ColorUtils(Composer composer) {
        composer.IsEnabledMessage(904445851);
        Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        float isEnabledMessageCompanion = density.getIsEnabledMessageCompanion();
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(Float.valueOf(isEnabledMessageCompanion));
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = DecayAnimationSpecKt.IsEnabledMessage(new SplineBasedFloatDecayAnimationSpec(density));
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        DecayAnimationSpec<T> decayAnimationSpec = (DecayAnimationSpec) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return decayAnimationSpec;
    }

    public static final float ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
