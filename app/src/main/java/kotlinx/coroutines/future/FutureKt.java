package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FutureKt {
    public static /* synthetic */ Unit FlutterError(Job job, Throwable th) {
        if (th != null) {
            cancellationExceptionIsEnabledMessage = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionIsEnabledMessage == null) {
                cancellationExceptionIsEnabledMessage = ExceptionsKt.IsEnabledMessage("CompletableFuture was completed exceptionally", th);
            }
        }
        job.cancel(cancellationExceptionIsEnabledMessage);
        return Unit.INSTANCE;
    }
}
