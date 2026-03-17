package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\t\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/ChildHandleNode;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/ChildHandle;", "Lkotlinx/coroutines/ChildJob;", "p0", "<init>", "(Lkotlinx/coroutines/ChildJob;)V", "", "", "ColorUtils", "(Ljava/lang/Throwable;)Z", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/Job;", "ColorUtilsCompanion", "()Lkotlinx/coroutines/Job;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChildHandleNode extends JobCancellingNode implements ChildHandle {
    public final ChildJob FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        ChildJob childJob = this.FlutterError;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        childJob.IsEnabledMessage(jobSupport);
        return Unit.INSTANCE;
    }

    public ChildHandleNode(ChildJob childJob) {
        this.FlutterError = childJob;
    }

    @Override // kotlinx.coroutines.ChildHandle
    public final Job ColorUtilsCompanion() {
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        return jobSupport;
    }

    @Override // kotlinx.coroutines.CompletionHandlerBase
    public final void FlutterError(Throwable p0) {
        ChildJob childJob = this.FlutterError;
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        childJob.IsEnabledMessage(jobSupport);
    }

    @Override // kotlinx.coroutines.ChildHandle
    public final boolean ColorUtils(Throwable p0) {
        JobSupport jobSupport = this.IsEnabledMessage;
        if (jobSupport == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            jobSupport = null;
        }
        return jobSupport.Messages_gKt(p0);
    }
}
