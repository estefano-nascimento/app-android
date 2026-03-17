package androidx.work;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DelegatingWorkerFactory extends WorkerFactory {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("DelegatingWkrFctry");
    private final List<WorkerFactory> ColorUtilsCompanion = new CopyOnWriteArrayList();

    @Override // androidx.work.WorkerFactory
    public final ListenableWorker IsEnabledMessage(Context context, String str, WorkerParameters workerParameters) {
        Iterator<WorkerFactory> it = this.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            try {
                ListenableWorker listenableWorkerIsEnabledMessage = it.next().IsEnabledMessage(context, str, workerParameters);
                if (listenableWorkerIsEnabledMessage != null) {
                    return listenableWorkerIsEnabledMessage;
                }
            } catch (Throwable th) {
                Logger.FlutterError();
                throw th;
            }
        }
        return null;
    }
}
