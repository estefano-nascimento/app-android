package androidx.work.impl.constraints;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.constraints.controllers.BatteryChargingController;
import androidx.work.impl.constraints.controllers.BatteryNotLowController;
import androidx.work.impl.constraints.controllers.ConstraintController;
import androidx.work.impl.constraints.controllers.NetworkConnectedController;
import androidx.work.impl.constraints.controllers.NetworkMeteredController;
import androidx.work.impl.constraints.controllers.NetworkNotRoamingController;
import androidx.work.impl.constraints.controllers.NetworkUnmeteredController;
import androidx.work.impl.constraints.controllers.StorageNotLowController;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WorkConstraintsTracker implements ConstraintController.OnConstraintUpdatedCallback {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("WorkConstraintsTracker");
    private final WorkConstraintsCallback ColorUtilsCompanion;
    private final Object FlutterError;
    private final ConstraintController<?>[] IsEnabledMessage;

    public WorkConstraintsTracker(Context context, TaskExecutor taskExecutor, WorkConstraintsCallback workConstraintsCallback) {
        Context applicationContext = context.getApplicationContext();
        this.ColorUtilsCompanion = workConstraintsCallback;
        this.IsEnabledMessage = new ConstraintController[]{new BatteryChargingController(applicationContext, taskExecutor), new BatteryNotLowController(applicationContext, taskExecutor), new StorageNotLowController(applicationContext, taskExecutor), new NetworkConnectedController(applicationContext, taskExecutor), new NetworkUnmeteredController(applicationContext, taskExecutor), new NetworkNotRoamingController(applicationContext, taskExecutor), new NetworkMeteredController(applicationContext, taskExecutor)};
        this.FlutterError = new Object();
    }

    public final void ColorUtils(Iterable<WorkSpec> iterable) {
        synchronized (this.FlutterError) {
            for (ConstraintController<?> constraintController : this.IsEnabledMessage) {
                if (constraintController.ColorUtilsCompanion != null) {
                    constraintController.ColorUtilsCompanion = null;
                    constraintController.IsEnabledMessageCompanion(null, constraintController.IsEnabledMessage);
                }
            }
            for (ConstraintController<?> constraintController2 : this.IsEnabledMessage) {
                constraintController2.FlutterError(iterable);
            }
            for (ConstraintController<?> constraintController3 : this.IsEnabledMessage) {
                if (constraintController3.ColorUtilsCompanion != this) {
                    constraintController3.ColorUtilsCompanion = this;
                    constraintController3.IsEnabledMessageCompanion(this, constraintController3.IsEnabledMessage);
                }
            }
        }
    }

    public final void IsEnabledMessageCompanion() {
        synchronized (this.FlutterError) {
            for (ConstraintController<?> constraintController : this.IsEnabledMessage) {
                if (!constraintController.ColorUtils.isEmpty()) {
                    constraintController.ColorUtils.clear();
                    constraintController.IsEnabledMessageCompanion.ColorUtils(constraintController);
                }
            }
        }
    }

    public final boolean IsEnabledMessageCompanion(String str) {
        synchronized (this.FlutterError) {
            for (ConstraintController<?> constraintController : this.IsEnabledMessage) {
                Object obj = constraintController.IsEnabledMessage;
                if (obj != null && constraintController.ColorUtilsCompanion(obj) && constraintController.ColorUtils.contains(str)) {
                    Logger.FlutterError();
                    constraintController.getClass().getSimpleName();
                    return false;
                }
            }
            return true;
        }
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController.OnConstraintUpdatedCallback
    public final void IsEnabledMessageCompanion(List<String> list) {
        synchronized (this.FlutterError) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (IsEnabledMessageCompanion(str)) {
                    Logger.FlutterError();
                    arrayList.add(str);
                }
            }
            WorkConstraintsCallback workConstraintsCallback = this.ColorUtilsCompanion;
            if (workConstraintsCallback != null) {
                workConstraintsCallback.FlutterError(arrayList);
            }
        }
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController.OnConstraintUpdatedCallback
    public final void ColorUtilsCompanion(List<String> list) {
        synchronized (this.FlutterError) {
            WorkConstraintsCallback workConstraintsCallback = this.ColorUtilsCompanion;
            if (workConstraintsCallback != null) {
                workConstraintsCallback.ColorUtilsCompanion(list);
            }
        }
    }
}
