package androidx.compose.animation.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0010¢\u0006\u0004\b\b\u0010\tR+\u0010\b\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008W@QX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f\"\u0004\b\n\u0010\u0005R+\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000b\u001a\u0004\b\u000e\u0010\f\"\u0004\b\b\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/MutableTransitionState;", "S", "Landroidx/compose/animation/core/TransitionState;", "p0", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/animation/core/Transition;", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/Transition;)V", "IsEnabledMessage", "Landroidx/compose/runtime/MutableState;", "()Ljava/lang/Object;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableTransitionState<S> extends TransitionState<S> {
    public static final int FlutterError = 0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    @Override // androidx.compose.animation.core.TransitionState
    public final void ColorUtilsCompanion(Transition<S> p0) {
    }

    public MutableTransitionState(S s) {
        super(null);
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(s, null, 2, null);
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(s, null, 2, null);
    }

    @Override // androidx.compose.animation.core.TransitionState
    public final S ColorUtilsCompanion() {
        return (S) this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.compose.animation.core.TransitionState
    public final S FlutterError() {
        return (S) this.IsEnabledMessageCompanion.IsEnabledMessage();
    }

    public final void IsEnabledMessage(S s) {
        this.ColorUtilsCompanion.IsEnabledMessage(s);
    }

    public final void ColorUtilsCompanion(S s) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(s);
    }
}
