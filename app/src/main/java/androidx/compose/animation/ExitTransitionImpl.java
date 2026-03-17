package androidx.compose.animation;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Landroidx/compose/animation/ExitTransitionImpl;", "Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/animation/TransitionData;", "p0", "<init>", "(Landroidx/compose/animation/TransitionData;)V", "IsEnabledMessageCompanion", "Landroidx/compose/animation/TransitionData;", "()Landroidx/compose/animation/TransitionData;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExitTransitionImpl extends ExitTransition {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TransitionData IsEnabledMessage;

    public ExitTransitionImpl(TransitionData transitionData) {
        super(null);
        this.IsEnabledMessage = transitionData;
    }

    @Override // androidx.compose.animation.ExitTransition
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final TransitionData getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
