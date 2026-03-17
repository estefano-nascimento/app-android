package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConstraintTracker<T> {
    private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("ConstraintTracker");
    T ColorUtils;
    protected final Context FlutterError;
    protected final TaskExecutor IsEnabledMessage;
    private final Object ToggleMessageCompanion = new Object();
    private final Set<ConstraintListener<T>> IsEnabledMessageCompanion = new LinkedHashSet();

    public abstract void FlutterError();

    public abstract T IsEnabledMessage();

    public abstract void IsEnabledMessageCompanion();

    ConstraintTracker(Context context, TaskExecutor taskExecutor) {
        this.FlutterError = context.getApplicationContext();
        this.IsEnabledMessage = taskExecutor;
    }

    public final void IsEnabledMessageCompanion(ConstraintListener<T> constraintListener) {
        synchronized (this.ToggleMessageCompanion) {
            if (this.IsEnabledMessageCompanion.add(constraintListener)) {
                if (this.IsEnabledMessageCompanion.size() == 1) {
                    this.ColorUtils = IsEnabledMessage();
                    Logger.FlutterError();
                    getClass().getSimpleName();
                    FlutterError();
                }
                constraintListener.IsEnabledMessage(this.ColorUtils);
            }
        }
    }

    public final void ColorUtils(ConstraintListener<T> constraintListener) {
        synchronized (this.ToggleMessageCompanion) {
            if (this.IsEnabledMessageCompanion.remove(constraintListener) && this.IsEnabledMessageCompanion.isEmpty()) {
                IsEnabledMessageCompanion();
            }
        }
    }

    public final void ColorUtilsCompanion(T t) {
        synchronized (this.ToggleMessageCompanion) {
            T t2 = this.ColorUtils;
            if (t2 != t && (t2 == null || !t2.equals(t))) {
                this.ColorUtils = t;
                final ArrayList arrayList = new ArrayList(this.IsEnabledMessageCompanion);
                this.IsEnabledMessage.IsEnabledMessageCompanion().execute(new Runnable() { // from class: androidx.work.impl.constraints.trackers.ConstraintTracker.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((ConstraintListener) it.next()).IsEnabledMessage(ConstraintTracker.this.ColorUtils);
                        }
                    }
                });
            }
        }
    }
}
