package androidx.compose.material.ripple;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014JF\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006H&ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ripple/Ripple;", "Landroidx/compose/foundation/Indication;", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "p2", "<init>", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/foundation/IndicationInstance;", "ColorUtils", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/IndicationInstance;", "p3", "Landroidx/compose/material/ripple/RippleAlpha;", "p4", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "IsEnabledMessage", "Z", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/runtime/State;", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Ripple implements Indication {
    private final float ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final State<Color> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    public abstract RippleIndicationInstance ColorUtils(InteractionSource interactionSource, boolean z, float f, State<Color> state, State<RippleAlpha> state2, Composer composer, int i);

    private Ripple(boolean z, float f, State<Color> state) {
        this.IsEnabledMessageCompanion = z;
        this.ColorUtils = f;
        this.IsEnabledMessage = state;
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance ColorUtils(InteractionSource interactionSource, Composer composer) {
        long jIsEnabledMessage;
        composer.IsEnabledMessage(988743187);
        RippleTheme rippleTheme = (RippleTheme) composer.IsEnabledMessage((CompositionLocal) RippleThemeKt.IsEnabledMessageCompanion());
        composer.IsEnabledMessage(-1524341038);
        long j = this.IsEnabledMessage.getIsEnabledMessage().Messages_gKt;
        Color.Companion companion = Color.INSTANCE;
        if (j == Color.Companion.FlutterError()) {
            jIsEnabledMessage = rippleTheme.IsEnabledMessage(composer);
        } else {
            jIsEnabledMessage = this.IsEnabledMessage.getIsEnabledMessage().Messages_gKt;
        }
        composer.Messages_gKt();
        RippleIndicationInstance rippleIndicationInstanceColorUtils = ColorUtils(interactionSource, this.IsEnabledMessageCompanion, this.ColorUtils, SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(jIsEnabledMessage), composer, 0), SnapshotStateKt.IsEnabledMessageCompanion(rippleTheme.ColorUtilsCompanion(composer), composer, 0), composer, 0);
        EffectsKt.IsEnabledMessageCompanion(rippleIndicationInstanceColorUtils, interactionSource, new Ripple$rememberUpdatedInstance$1(interactionSource, rippleIndicationInstanceColorUtils, null), composer);
        composer.Messages_gKt();
        return rippleIndicationInstanceColorUtils;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Ripple)) {
            return false;
        }
        Ripple ripple = (Ripple) p0;
        return this.IsEnabledMessageCompanion == ripple.IsEnabledMessageCompanion && Dp.ColorUtils(this.ColorUtils, ripple.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, ripple.IsEnabledMessage);
    }

    public int hashCode() {
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        return (((iM * 31) + Dp.IsEnabledMessage(this.ColorUtils)) * 31) + this.IsEnabledMessage.hashCode();
    }

    public /* synthetic */ Ripple(boolean z, float f, State state, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state);
    }
}
