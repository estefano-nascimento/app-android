package androidx.compose.animation.core;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H ¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR%\u0010\b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8@@AX\u0081\u008e\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\"\u0004\b\b\u0010\u000fR\u0014\u0010\u0011\u001a\u00028\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\n\u0082\u0001\u0003\u0012\u0013\u0014"}, d2 = {"Landroidx/compose/animation/core/TransitionState;", "S", "", "<init>", "()V", "Landroidx/compose/animation/core/Transition;", "p0", "", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/Transition;)V", "()Ljava/lang/Object;", "ColorUtils", "", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "(Z)V", "FlutterError", "IsEnabledMessage", "Landroidx/compose/animation/core/MutableTransitionState;", "Landroidx/compose/animation/core/PreventExhaustiveWhenTransitionState;", "Landroidx/compose/animation/core/SeekableTransitionState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class TransitionState<S> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    public abstract S ColorUtilsCompanion();

    public abstract void ColorUtilsCompanion(Transition<S> p0);

    public abstract S FlutterError();

    private TransitionState() {
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
    }

    public final void ColorUtilsCompanion(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public /* synthetic */ TransitionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
