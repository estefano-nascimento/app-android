package androidx.work.impl.constraints.controllers;

import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ConstraintController<T> implements ConstraintListener<T> {
    public final List<String> ColorUtils = new ArrayList();
    public OnConstraintUpdatedCallback ColorUtilsCompanion;
    public T IsEnabledMessage;
    public ConstraintTracker<T> IsEnabledMessageCompanion;

    public interface OnConstraintUpdatedCallback {
        void ColorUtilsCompanion(List<String> list);

        void IsEnabledMessageCompanion(List<String> list);
    }

    public abstract boolean ColorUtilsCompanion(T t);

    abstract boolean IsEnabledMessageCompanion(WorkSpec workSpec);

    ConstraintController(ConstraintTracker<T> constraintTracker) {
        this.IsEnabledMessageCompanion = constraintTracker;
    }

    public final void FlutterError(Iterable<WorkSpec> iterable) {
        this.ColorUtils.clear();
        for (WorkSpec workSpec : iterable) {
            if (IsEnabledMessageCompanion(workSpec)) {
                this.ColorUtils.add(workSpec.id);
            }
        }
        if (this.ColorUtils.isEmpty()) {
            this.IsEnabledMessageCompanion.ColorUtils(this);
        } else {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    public final void IsEnabledMessageCompanion(OnConstraintUpdatedCallback onConstraintUpdatedCallback, T t) {
        if (this.ColorUtils.isEmpty() || onConstraintUpdatedCallback == null) {
            return;
        }
        if (t == null || ColorUtilsCompanion(t)) {
            onConstraintUpdatedCallback.ColorUtilsCompanion(this.ColorUtils);
        } else {
            onConstraintUpdatedCallback.IsEnabledMessageCompanion(this.ColorUtils);
        }
    }

    @Override // androidx.work.impl.constraints.ConstraintListener
    public final void IsEnabledMessage(T t) {
        this.IsEnabledMessage = t;
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, t);
    }
}
