package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/DisposeOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "Lkotlinx/coroutines/DisposableHandle;", "p0", "<init>", "(Lkotlinx/coroutines/DisposableHandle;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lkotlinx/coroutines/DisposableHandle;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DisposeOnCancel extends CancelHandler {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final DisposableHandle IsEnabledMessage;

    public DisposeOnCancel(DisposableHandle disposableHandle) {
        this.IsEnabledMessage = disposableHandle;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        this.IsEnabledMessage.dispose();
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CancelHandlerBase
    public final void ColorUtilsCompanion(Throwable p0) {
        this.IsEnabledMessage.dispose();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DisposeOnCancel[");
        sb.append(this.IsEnabledMessage);
        sb.append(']');
        return sb.toString();
    }
}
