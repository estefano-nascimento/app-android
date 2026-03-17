package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.OpDescriptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u00020\u000f8\u0007@\u0007X\u0087,¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0014"}, d2 = {"Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/CompletionHandlerBase;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/Incomplete;", "<init>", "()V", "", "dispose", "", "toString", "()Ljava/lang/String;", "", "T_", "()Z", "FlutterError", "Lkotlinx/coroutines/JobSupport;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/JobSupport;", "IsEnabledMessage", "Lkotlinx/coroutines/NodeList;", "()Lkotlinx/coroutines/NodeList;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class JobNode extends CompletionHandlerBase implements DisposableHandle, Incomplete {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public JobSupport IsEnabledMessage;

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final NodeList getIsEnabledMessage() {
        return null;
    }

    @Override // kotlinx.coroutines.Incomplete
    /* JADX INFO: renamed from: T_ */
    public final boolean getColorUtils() {
        return true;
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public void dispose() {
        Object obj;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                } else {
                    ((OpDescriptor) obj).IsEnabledMessageCompanion(jobSupport);
                }
            }
            if (!(obj instanceof JobNode)) {
                if (!(obj instanceof Incomplete) || ((Incomplete) obj).getIsEnabledMessage() == null) {
                    return;
                }
                IsEnabledMessage();
                return;
            }
            if (obj != this) {
                return;
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(JobSupport.ColorUtils, jobSupport, obj, JobSupportKt.IsEnabledMessageCompanion));
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(DebugStringsKt.FlutterError(this));
        sb.append('@');
        sb.append(DebugStringsKt.IsEnabledMessage(this));
        sb.append("[job@");
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        sb.append(DebugStringsKt.IsEnabledMessage(jobSupport));
        sb.append(']');
        return sb.toString();
    }
}
