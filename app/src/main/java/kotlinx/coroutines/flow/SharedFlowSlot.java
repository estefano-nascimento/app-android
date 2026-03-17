package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "<init>", "()V", "Lkotlin/coroutines/Continuation;", "", "ColorUtilsCompanion", "Lkotlin/coroutines/Continuation;", "ColorUtils", "", "IsEnabledMessageCompanion", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SharedFlowSlot extends AbstractSharedFlowSlot<SharedFlowImpl<?>> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Continuation<? super Unit> ColorUtils;
    public long IsEnabledMessageCompanion = -1;

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot
    public final /* bridge */ /* synthetic */ boolean IsEnabledMessage(SharedFlowImpl<?> sharedFlowImpl) {
        SharedFlowImpl<?> sharedFlowImpl2 = sharedFlowImpl;
        if (this.IsEnabledMessageCompanion >= 0) {
            return false;
        }
        long j = sharedFlowImpl2.ToggleMessage;
        if (j < sharedFlowImpl2.FlutterError) {
            sharedFlowImpl2.FlutterError = j;
        }
        this.IsEnabledMessageCompanion = j;
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot
    public final /* synthetic */ Continuation[] IsEnabledMessageCompanion(SharedFlowImpl<?> sharedFlowImpl) {
        SharedFlowImpl<?> sharedFlowImpl2 = sharedFlowImpl;
        if (DebugKt.IsEnabledMessage() && this.IsEnabledMessageCompanion < 0) {
            throw new AssertionError();
        }
        long j = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = -1L;
        this.ColorUtils = null;
        return sharedFlowImpl2.IsEnabledMessageCompanion(j);
    }
}
