package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class TasksKt$$ExternalSyntheticLambda0 implements OnCompleteListener {
    public final /* synthetic */ CompletableDeferred IsEnabledMessage;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        TasksKt.IsEnabledMessageCompanion(this.IsEnabledMessage, task);
    }
}
