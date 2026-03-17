package androidx.work;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WorkerFactory {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("WorkerFactory");

    public abstract ListenableWorker IsEnabledMessage(Context context, String str, WorkerParameters workerParameters);

    public final ListenableWorker IsEnabledMessageCompanion(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        ListenableWorker listenableWorkerIsEnabledMessage = IsEnabledMessage(context, str, workerParameters);
        if (listenableWorkerIsEnabledMessage == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable unused) {
                Logger.FlutterError();
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    listenableWorkerIsEnabledMessage = (ListenableWorker) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable unused2) {
                    Logger.FlutterError();
                }
            }
        }
        if (listenableWorkerIsEnabledMessage == null || !listenableWorkerIsEnabledMessage.isUsed()) {
            return listenableWorkerIsEnabledMessage;
        }
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), str));
    }

    public static WorkerFactory ColorUtilsCompanion() {
        return new WorkerFactory() { // from class: androidx.work.WorkerFactory.1
            @Override // androidx.work.WorkerFactory
            public final ListenableWorker IsEnabledMessage(Context context, String str, WorkerParameters workerParameters) {
                return null;
            }
        };
    }
}
