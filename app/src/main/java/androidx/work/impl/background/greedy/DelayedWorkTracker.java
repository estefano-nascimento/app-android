package androidx.work.impl.background.greedy;

import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class DelayedWorkTracker {
    static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("DelayedWorkTracker");
    final GreedyScheduler ColorUtils;
    final RunnableScheduler IsEnabledMessage;
    final Map<String, Runnable> IsEnabledMessageCompanion = new HashMap();

    public DelayedWorkTracker(GreedyScheduler greedyScheduler, RunnableScheduler runnableScheduler) {
        this.ColorUtils = greedyScheduler;
        this.IsEnabledMessage = runnableScheduler;
    }

    public final void ColorUtils(final WorkSpec workSpec) {
        Runnable runnableRemove = this.IsEnabledMessageCompanion.remove(workSpec.id);
        if (runnableRemove != null) {
            this.IsEnabledMessage.ColorUtils(runnableRemove);
        }
        Runnable runnable = new Runnable() { // from class: androidx.work.impl.background.greedy.DelayedWorkTracker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.FlutterError();
                String str = DelayedWorkTracker.ColorUtilsCompanion;
                String str2 = workSpec.id;
                DelayedWorkTracker.this.ColorUtils.IsEnabledMessage(workSpec);
            }
        };
        this.IsEnabledMessageCompanion.put(workSpec.id, runnable);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.IsEnabledMessage.IsEnabledMessage(workSpec.calculateNextRunTime() - jCurrentTimeMillis, runnable);
    }
}
