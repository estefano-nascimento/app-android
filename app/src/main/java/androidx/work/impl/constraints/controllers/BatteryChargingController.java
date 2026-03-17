package androidx.work.impl.constraints.controllers;

import android.content.Context;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class BatteryChargingController extends ConstraintController<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    public final /* synthetic */ boolean ColorUtilsCompanion(Boolean bool) {
        return !bool.booleanValue();
    }

    public BatteryChargingController(Context context, TaskExecutor taskExecutor) {
        super(Trackers.IsEnabledMessageCompanion(context, taskExecutor).FlutterError);
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    final boolean IsEnabledMessageCompanion(WorkSpec workSpec) {
        return workSpec.constraints.IsEnabledMessageCompanion;
    }
}
