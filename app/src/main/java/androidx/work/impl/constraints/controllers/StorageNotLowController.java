package androidx.work.impl.constraints.controllers;

import android.content.Context;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class StorageNotLowController extends ConstraintController<Boolean> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    public final /* synthetic */ boolean ColorUtilsCompanion(Boolean bool) {
        return !bool.booleanValue();
    }

    public StorageNotLowController(Context context, TaskExecutor taskExecutor) {
        super(Trackers.IsEnabledMessageCompanion(context, taskExecutor).IsEnabledMessageCompanion);
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    final boolean IsEnabledMessageCompanion(WorkSpec workSpec) {
        return workSpec.constraints.ToggleMessageCompanion;
    }
}
