package androidx.compose.material.ripple;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u001a0\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"DefaultTweenSpec", "Landroidx/compose/animation/core/TweenSpec;", "", "incomingStateLayerAnimationSpecFor", "Landroidx/compose/animation/core/AnimationSpec;", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "outgoingStateLayerAnimationSpecFor", "rememberRipple", "Landroidx/compose/foundation/Indication;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "rememberRipple-9IZ8Weo", "(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;", "material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RippleKt {
    private static final TweenSpec<Float> ColorUtilsCompanion = new TweenSpec<>(15, 0, EasingKt.FlutterError(), 2, null);

    public static final Indication IsEnabledMessageCompanion(boolean z, float f, long j, Composer composer, int i, int i2) {
        composer.IsEnabledMessage(1635163520);
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            f = Dp.Companion.ColorUtils();
        }
        if ((i2 & 4) != 0) {
            Color.Companion companion2 = Color.INSTANCE;
            j = Color.Companion.FlutterError();
        }
        State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, (i >> 6) & 14);
        Dp dpIsEnabledMessageCompanion = Dp.IsEnabledMessageCompanion(f);
        composer.IsEnabledMessage(511388516);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(Boolean.valueOf(z));
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(dpIsEnabledMessageCompanion);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new PlatformRipple(z, f, stateIsEnabledMessageCompanion, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (PlatformRipple) objICustomTabsCallback_Parcel;
    }

    public static final /* synthetic */ AnimationSpec IsEnabledMessage(Interaction interaction) {
        if ((interaction instanceof HoverInteraction.Enter) || (!(interaction instanceof FocusInteraction.Focus) && !(interaction instanceof DragInteraction.Start))) {
            return ColorUtilsCompanion;
        }
        return new TweenSpec(45, 0, EasingKt.FlutterError(), 2, null);
    }

    public static final /* synthetic */ AnimationSpec IsEnabledMessageCompanion(Interaction interaction) {
        return ((interaction instanceof HoverInteraction.Enter) || (interaction instanceof FocusInteraction.Focus) || !(interaction instanceof DragInteraction.Start)) ? ColorUtilsCompanion : new TweenSpec(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, EasingKt.FlutterError(), 2, null);
    }
}
