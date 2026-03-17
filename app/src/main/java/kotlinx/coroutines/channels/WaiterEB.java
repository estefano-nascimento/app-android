package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.Waiter;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lkotlinx/coroutines/channels/WaiterEB;", "", "Lkotlinx/coroutines/Waiter;", "p0", "<init>", "(Lkotlinx/coroutines/Waiter;)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lkotlinx/coroutines/Waiter;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WaiterEB {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Waiter ColorUtils;

    public WaiterEB(Waiter waiter) {
        this.ColorUtils = waiter;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaiterEB(");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }
}
