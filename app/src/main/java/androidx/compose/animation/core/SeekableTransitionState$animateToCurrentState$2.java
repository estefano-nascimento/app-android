package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"S", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "", "IsEnabledMessage", "(Landroidx/compose/animation/core/Animatable;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SeekableTransitionState$animateToCurrentState$2 extends Lambda implements Function1<Animatable<Float, AnimationVector1D>, Unit> {
    final /* synthetic */ SeekableTransitionState<S> FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable) {
        IsEnabledMessage(animatable);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(Animatable<Float, AnimationVector1D> animatable) {
        this.FlutterError.IsEnabledMessage();
    }
}
