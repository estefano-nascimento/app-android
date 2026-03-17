package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "p0", "p1", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/CoroutineScope;JJ)Lkotlinx/coroutines/channels/ReceiveChannel;"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__DelayKt {
    public static /* synthetic */ ReceiveChannel IsEnabledMessageCompanion$default(CoroutineScope coroutineScope, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        return FlowKt.IsEnabledMessageCompanion(coroutineScope, j, j2);
    }

    public static final ReceiveChannel<Unit> IsEnabledMessageCompanion(CoroutineScope coroutineScope, long j, long j2) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("Expected non-negative delay, but has ");
            sb.append(j);
            sb.append(" ms");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (j2 < 0) {
            StringBuilder sb2 = new StringBuilder("Expected non-negative initial delay, but has ");
            sb2.append(j2);
            sb2.append(" ms");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        return ProduceKt.IsEnabledMessageCompanion(coroutineScope, null, 0, new FlowKt__DelayKt$fixedPeriodTicker$3(j2, j, null), 1);
    }
}
