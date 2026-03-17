package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.analyzer.Grouping;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class HelperWidget extends ConstraintWidget implements Helper {
    public ConstraintWidget[] MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26 = new ConstraintWidget[4];
    public int MediaDescriptionCompat = 0;

    @Override // androidx.constraintlayout.solver.widgets.Helper
    public void ToggleMessage() {
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    public final void FlutterError(ConstraintWidget constraintWidget) {
        if (constraintWidget == this || constraintWidget == null) {
            return;
        }
        int i = this.MediaDescriptionCompat;
        ConstraintWidget[] constraintWidgetArr = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26;
        if (i + 1 > constraintWidgetArr.length) {
            this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26 = (ConstraintWidget[]) Arrays.copyOf(constraintWidgetArr, constraintWidgetArr.length * 2);
        }
        ConstraintWidget[] constraintWidgetArr2 = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26;
        int i2 = this.MediaDescriptionCompat;
        constraintWidgetArr2[i2] = constraintWidget;
        this.MediaDescriptionCompat = i2 + 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public void ColorUtilsCompanion(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.ColorUtilsCompanion(constraintWidget, map);
        HelperWidget helperWidget = (HelperWidget) constraintWidget;
        this.MediaDescriptionCompat = 0;
        int i = helperWidget.MediaDescriptionCompat;
        for (int i2 = 0; i2 < i; i2++) {
            FlutterError(map.get(helperWidget.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i2]));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.Helper
    public final void ToggleMessageCompanion() {
        this.MediaDescriptionCompat = 0;
        Arrays.fill(this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, (Object) null);
    }

    public final void FlutterError(ArrayList<WidgetGroup> arrayList, int i, WidgetGroup widgetGroup) {
        for (int i2 = 0; i2 < this.MediaDescriptionCompat; i2++) {
            ConstraintWidget constraintWidget = this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i2];
            if (!widgetGroup.Messages_gKt.contains(constraintWidget)) {
                widgetGroup.Messages_gKt.add(constraintWidget);
            }
        }
        for (int i3 = 0; i3 < this.MediaDescriptionCompat; i3++) {
            Grouping.IsEnabledMessageCompanion(this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i3], i, arrayList, widgetGroup);
        }
    }
}
