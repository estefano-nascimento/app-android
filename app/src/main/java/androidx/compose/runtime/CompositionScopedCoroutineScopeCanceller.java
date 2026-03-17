package androidx.compose.runtime;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r"}, d2 = {"Landroidx/compose/runtime/CompositionScopedCoroutineScopeCanceller;", "Landroidx/compose/runtime/RememberObserver;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Lkotlinx/coroutines/CoroutineScope;", "()Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositionScopedCoroutineScopeCanceller implements RememberObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CoroutineScope ColorUtilsCompanion;

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
    }

    public CompositionScopedCoroutineScopeCanceller(CoroutineScope coroutineScope) {
        this.ColorUtilsCompanion = coroutineScope;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        CoroutineScopeKt.IsEnabledMessage(this.ColorUtilsCompanion, new LeftCompositionCancellationException());
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        CoroutineScopeKt.IsEnabledMessage(this.ColorUtilsCompanion, new LeftCompositionCancellationException());
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CoroutineScope getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
