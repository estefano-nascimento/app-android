package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TasksKt {
    public static /* synthetic */ void IsEnabledMessageCompanion(CompletableDeferred completableDeferred, Task task) {
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                completableDeferred.cancel((CancellationException) null);
                return;
            } else {
                completableDeferred.ColorUtilsCompanion(task.getResult());
                return;
            }
        }
        completableDeferred.FlutterError(exception);
    }
}
