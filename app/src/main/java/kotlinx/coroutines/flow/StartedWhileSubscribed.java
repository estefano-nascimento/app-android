package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016"}, d2 = {"Lkotlinx/coroutines/flow/StartedWhileSubscribed;", "Lkotlinx/coroutines/flow/SharingStarted;", "", "p0", "p1", "<init>", "(JJ)V", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/flow/StateFlow;)Lkotlinx/coroutines/flow/Flow;", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StartedWhileSubscribed implements SharingStarted {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessage = 0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils = Long.MAX_VALUE;

    public StartedWhileSubscribed(long j, long j2) {
    }

    @Override // kotlinx.coroutines.flow.SharingStarted
    public final Flow<SharingCommand> IsEnabledMessageCompanion(StateFlow<Integer> p0) {
        return FlowKt.ColorUtilsCompanion(FlowKt.FlutterError(FlowKt.FlutterError((Flow) p0, (Function3) new StartedWhileSubscribed$command$1(this, null)), (Function2) new StartedWhileSubscribed$command$2(null)));
    }

    public final String toString() {
        List listCreateListBuilder = CollectionsKt.createListBuilder(2);
        if (this.IsEnabledMessage > 0) {
            StringBuilder sb = new StringBuilder("stopTimeout=");
            sb.append(this.IsEnabledMessage);
            sb.append("ms");
            listCreateListBuilder.add(sb.toString());
        }
        if (this.ColorUtils < Long.MAX_VALUE) {
            StringBuilder sb2 = new StringBuilder("replayExpiration=");
            sb2.append(this.ColorUtils);
            sb2.append("ms");
            listCreateListBuilder.add(sb2.toString());
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        StringBuilder sb3 = new StringBuilder("SharingStarted.WhileSubscribed(");
        sb3.append(CollectionsKt.joinToString$default(listBuild, null, null, null, 0, null, null, 63, null));
        sb3.append(')');
        return sb3.toString();
    }

    public final boolean equals(Object p0) {
        if (p0 instanceof StartedWhileSubscribed) {
            StartedWhileSubscribed startedWhileSubscribed = (StartedWhileSubscribed) p0;
            if (this.IsEnabledMessage == startedWhileSubscribed.IsEnabledMessage && this.ColorUtils == startedWhileSubscribed.ColorUtils) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
    }
}
