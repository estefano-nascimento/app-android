package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0017@\u0016X\u0097\f¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010"}, d2 = {"Landroidx/compose/animation/AnimatedVisibilityScopeImpl;", "Landroidx/compose/animation/AnimatedVisibilityScope;", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "p0", "<init>", "(Landroidx/compose/animation/core/Transition;)V", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/unit/IntSize;", "FlutterError", "Landroidx/compose/runtime/MutableState;", "IsEnabledMessage", "()Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "ColorUtils", "Landroidx/compose/animation/core/Transition;", "()Landroidx/compose/animation/core/Transition;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AnimatedVisibilityScopeImpl implements AnimatedVisibilityScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Transition<EnterExitState> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableState<IntSize> ColorUtilsCompanion;

    public AnimatedVisibilityScopeImpl(Transition<EnterExitState> transition) {
        this.IsEnabledMessageCompanion = transition;
        IntSize.Companion companion = IntSize.INSTANCE;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntSize.IsEnabledMessage(IntSize.Companion.IsEnabledMessage()), null, 2, null);
    }

    @Override // androidx.compose.animation.AnimatedVisibilityScope
    public final Transition<EnterExitState> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    public final MutableState<IntSize> IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
