package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.WorkContinuation;
import androidx.work.WorkRequest;
import androidx.work.impl.utils.EnqueueRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class WorkContinuationImpl extends WorkContinuation {
    private static final String WakelockPlusApi = Logger.ColorUtilsCompanion("WorkContinuationImpl");
    public boolean ColorUtils;
    public final List<String> ColorUtilsCompanion;
    public final List<WorkContinuationImpl> FlutterError;
    public final ExistingWorkPolicy IsEnabledMessage;
    public final String IsEnabledMessageCompanion;
    public final List<? extends WorkRequest> Messages_gKt;
    private Operation ToggleMessage;
    private final List<String> ToggleMessageCompanion;
    public final WorkManagerImpl WakelockPlusApiCompanion;

    public WorkContinuationImpl(WorkManagerImpl workManagerImpl, List<? extends WorkRequest> list) {
        this(workManagerImpl, null, ExistingWorkPolicy.KEEP, list, null);
    }

    public WorkContinuationImpl(WorkManagerImpl workManagerImpl, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends WorkRequest> list) {
        this(workManagerImpl, str, existingWorkPolicy, list, null);
    }

    private WorkContinuationImpl(WorkManagerImpl workManagerImpl, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends WorkRequest> list, List<WorkContinuationImpl> list2) {
        this.WakelockPlusApiCompanion = workManagerImpl;
        this.IsEnabledMessageCompanion = str;
        this.IsEnabledMessage = existingWorkPolicy;
        this.Messages_gKt = list;
        this.FlutterError = list2;
        this.ColorUtilsCompanion = new ArrayList(list.size());
        this.ToggleMessageCompanion = new ArrayList();
        if (list2 != null) {
            Iterator<WorkContinuationImpl> it = list2.iterator();
            while (it.hasNext()) {
                this.ToggleMessageCompanion.addAll(it.next().ToggleMessageCompanion);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String string = list.get(i).IsEnabledMessageCompanion.toString();
            this.ColorUtilsCompanion.add(string);
            this.ToggleMessageCompanion.add(string);
        }
    }

    @Override // androidx.work.WorkContinuation
    public final WorkContinuation IsEnabledMessage(List<OneTimeWorkRequest> list) {
        return list.isEmpty() ? this : new WorkContinuationImpl(this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion, ExistingWorkPolicy.KEEP, list, Collections.singletonList(this));
    }

    @Override // androidx.work.WorkContinuation
    public final Operation FlutterError() {
        if (!this.ColorUtils) {
            EnqueueRunnable enqueueRunnable = new EnqueueRunnable(this);
            this.WakelockPlusApiCompanion.ToggleMessageCompanion.IsEnabledMessageCompanion(enqueueRunnable);
            this.ToggleMessage = enqueueRunnable.IsEnabledMessage;
        } else {
            Logger.FlutterError();
            TextUtils.join(", ", this.ColorUtilsCompanion);
        }
        return this.ToggleMessage;
    }

    public static Set<String> IsEnabledMessageCompanion(WorkContinuationImpl workContinuationImpl) {
        HashSet hashSet = new HashSet();
        List<WorkContinuationImpl> list = workContinuationImpl.FlutterError;
        if (list != null && !list.isEmpty()) {
            Iterator<WorkContinuationImpl> it = list.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().ColorUtilsCompanion);
            }
        }
        return hashSet;
    }

    public static boolean ColorUtils(WorkContinuationImpl workContinuationImpl, Set<String> set) {
        set.addAll(workContinuationImpl.ColorUtilsCompanion);
        Set<String> setIsEnabledMessageCompanion = IsEnabledMessageCompanion(workContinuationImpl);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setIsEnabledMessageCompanion.contains(it.next())) {
                return true;
            }
        }
        List<WorkContinuationImpl> list = workContinuationImpl.FlutterError;
        if (list != null && !list.isEmpty()) {
            Iterator<WorkContinuationImpl> it2 = list.iterator();
            while (it2.hasNext()) {
                if (ColorUtils(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(workContinuationImpl.ColorUtilsCompanion);
        return false;
    }
}
