package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class WidgetContainer extends ConstraintWidget {
    public ArrayList<ConstraintWidget> RatingCompat = new ArrayList<>();

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void ICustomTabsCallbackDefault() {
        this.RatingCompat.clear();
        super.ICustomTabsCallbackDefault();
    }

    public final void IsEnabledMessage(ConstraintWidget constraintWidget) {
        this.RatingCompat.add(constraintWidget);
        if (constraintWidget.MediaBrowserCompatCallbackHandler != null) {
            ((WidgetContainer) constraintWidget.MediaBrowserCompatCallbackHandler).RatingCompat.remove(constraintWidget);
            constraintWidget.ICustomTabsCallbackDefault();
        }
        constraintWidget.MediaBrowserCompatCallbackHandler = this;
    }

    public void ICustomTabsServiceDefault() {
        ArrayList<ConstraintWidget> arrayList = this.RatingCompat;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.RatingCompat.get(i);
            if (constraintWidget instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget).ICustomTabsServiceDefault();
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void IsEnabledMessage(Cache cache) {
        super.IsEnabledMessage(cache);
        int size = this.RatingCompat.size();
        for (int i = 0; i < size; i++) {
            this.RatingCompat.get(i).IsEnabledMessage(cache);
        }
    }
}
