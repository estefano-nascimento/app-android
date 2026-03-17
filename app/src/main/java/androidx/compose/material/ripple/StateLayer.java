package androidx.compose.material.ripple;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.runtime.State;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Landroidx/compose/material/ripple/StateLayer;", "", "", "p0", "Landroidx/compose/runtime/State;", "Landroidx/compose/material/ripple/RippleAlpha;", "p1", "<init>", "(ZLandroidx/compose/runtime/State;)V", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/Animatable;", "FlutterError", "IsEnabledMessage", "Z", "Landroidx/compose/foundation/interaction/Interaction;", "ColorUtils", "Landroidx/compose/foundation/interaction/Interaction;", "ColorUtilsCompanion", "", "Ljava/util/List;", "Landroidx/compose/runtime/State;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateLayer {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Interaction ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final State<RippleAlpha> ColorUtils;
    final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Animatable<Float, AnimationVector1D> FlutterError = AnimatableKt.FlutterError(0.0f);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final List<Interaction> IsEnabledMessageCompanion = new ArrayList();

    public StateLayer(boolean z, State<RippleAlpha> state) {
        this.IsEnabledMessage = z;
        this.ColorUtils = state;
    }
}
