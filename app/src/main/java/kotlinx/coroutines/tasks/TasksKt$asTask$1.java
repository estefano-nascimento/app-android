package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "p0", "", "ColorUtils", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TasksKt$asTask$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ TaskCompletionSource<T> $FlutterError;
    final /* synthetic */ Deferred<T> $IsEnabledMessage;
    final /* synthetic */ CancellationTokenSource $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        ColorUtils(th);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void ColorUtils(Throwable th) {
        if (th instanceof CancellationException) {
            this.$IsEnabledMessageCompanion.cancel();
            return;
        }
        Throwable thR_ = this.$IsEnabledMessage.R_();
        if (thR_ == null) {
            this.$FlutterError.setResult((T) this.$IsEnabledMessage.ColorUtilsCompanion());
            return;
        }
        TaskCompletionSource<T> taskCompletionSource = this.$FlutterError;
        RuntimeExecutionException runtimeExecutionException = thR_ instanceof Exception ? (Exception) thR_ : null;
        if (runtimeExecutionException == null) {
            runtimeExecutionException = new RuntimeExecutionException(thR_);
        }
        taskCompletionSource.setException(runtimeExecutionException);
    }
}
