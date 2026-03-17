package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes6.dex */
public class PruneWorkRunnable implements Runnable {
    private final WorkManagerImpl ColorUtilsCompanion;
    private final OperationImpl FlutterError;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.ColorUtilsCompanion.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();
            this.FlutterError.IsEnabledMessage(Operation.ColorUtils);
        } catch (Throwable th) {
            this.FlutterError.IsEnabledMessage(new Operation.State.FAILURE(th));
        }
    }
}
