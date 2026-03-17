package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlinx.coroutines.DebugStringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/internal/OpDescriptor;", "", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class OpDescriptor {
    public abstract Object IsEnabledMessageCompanion(Object p0);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(DebugStringsKt.FlutterError(this));
        sb.append('@');
        sb.append(DebugStringsKt.IsEnabledMessage(this));
        return sb.toString();
    }
}
