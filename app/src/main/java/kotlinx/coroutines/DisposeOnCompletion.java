package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlinx/coroutines/DisposeOnCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/DisposableHandle;", "p0", "<init>", "(Lkotlinx/coroutines/DisposableHandle;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/DisposableHandle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DisposeOnCompletion extends JobNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DisposableHandle FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        this.FlutterError.dispose();
        return Unit.INSTANCE;
    }

    public DisposeOnCompletion(DisposableHandle disposableHandle) {
        this.FlutterError = disposableHandle;
    }

    @Override // kotlinx.coroutines.CompletionHandlerBase
    public final void FlutterError(Throwable p0) {
        this.FlutterError.dispose();
    }
}
