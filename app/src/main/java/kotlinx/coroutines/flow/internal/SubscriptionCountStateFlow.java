package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "p0", "<init>", "(I)V", "", "ColorUtilsCompanion", "(I)Z", "WakelockPlusApiCompanion", "()Ljava/lang/Integer;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SubscriptionCountStateFlow extends SharedFlowImpl<Integer> implements StateFlow<Integer> {
    public SubscriptionCountStateFlow(int i) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        FlutterError(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.coroutines.flow.StateFlow
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: merged with bridge method [inline-methods] */
    public Integer ColorUtilsCompanion() {
        int iIntValue;
        synchronized (this) {
            iIntValue = Messages_gKt().intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public final boolean ColorUtilsCompanion(int p0) {
        boolean zFlutterError;
        synchronized (this) {
            zFlutterError = FlutterError(Integer.valueOf(Messages_gKt().intValue() + p0));
        }
        return zFlutterError;
    }
}
