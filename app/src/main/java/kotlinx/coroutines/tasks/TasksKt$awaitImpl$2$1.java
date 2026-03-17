package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006*\u00028\u00008\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lcom/google/android/gms/tasks/Task;", "p0", "", "onComplete", "(Lcom/google/android/gms/tasks/Task;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TasksKt$awaitImpl$2$1<TResult> implements OnCompleteListener {
    final /* synthetic */ CancellableContinuation<T> $IsEnabledMessage;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<T> task) {
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                this.$IsEnabledMessage.IsEnabledMessageCompanion(null);
                return;
            }
            Continuation continuation = this.$IsEnabledMessage;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m1872constructorimpl(task.getResult()));
            return;
        }
        Continuation continuation2 = this.$IsEnabledMessage;
        Result.Companion companion2 = Result.INSTANCE;
        continuation2.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(exception)));
    }
}
