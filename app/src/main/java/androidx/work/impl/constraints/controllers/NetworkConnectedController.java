package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkConnectedController extends ConstraintController<NetworkState> {
    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    public final /* bridge */ /* synthetic */ boolean ColorUtilsCompanion(NetworkState networkState) {
        NetworkState networkState2 = networkState;
        if (Build.VERSION.SDK_INT >= 26) {
            return (networkState2.ColorUtilsCompanion && networkState2.IsEnabledMessage) ? false : true;
        }
        return !networkState2.ColorUtilsCompanion;
    }

    public NetworkConnectedController(Context context, TaskExecutor taskExecutor) {
        super(Trackers.IsEnabledMessageCompanion(context, taskExecutor).ColorUtilsCompanion);
    }

    @Override // androidx.work.impl.constraints.controllers.ConstraintController
    final boolean IsEnabledMessageCompanion(WorkSpec workSpec) {
        return workSpec.constraints.IsEnabledMessage == NetworkType.CONNECTED;
    }
}
