package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.Chain;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class WidgetGroup {
    static int IsEnabledMessage;
    int ColorUtils;
    int FlutterError;
    public ArrayList<ConstraintWidget> Messages_gKt = new ArrayList<>();
    boolean ColorUtilsCompanion = false;
    ArrayList<MeasureResult> IsEnabledMessageCompanion = null;
    private int ToggleMessageCompanion = -1;

    public WidgetGroup(int i) {
        int i2 = IsEnabledMessage;
        IsEnabledMessage = i2 + 1;
        this.FlutterError = i2;
        this.ColorUtils = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.ColorUtils;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.FlutterError);
        sb.append("] <");
        String string = sb.toString();
        for (ConstraintWidget constraintWidget : this.Messages_gKt) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(" ");
            sb2.append(constraintWidget.ICustomTabsCallback_Parcel);
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string);
        sb3.append(" >");
        return sb3.toString();
    }

    public final void ColorUtils(int i, WidgetGroup widgetGroup) {
        for (ConstraintWidget constraintWidget : this.Messages_gKt) {
            if (!widgetGroup.Messages_gKt.contains(constraintWidget)) {
                widgetGroup.Messages_gKt.add(constraintWidget);
            }
            if (i == 0) {
                constraintWidget.ToggleMessage = widgetGroup.FlutterError;
            } else {
                constraintWidget.MediaBrowserCompatMediaBrowserImplBase3 = widgetGroup.FlutterError;
            }
        }
        this.ToggleMessageCompanion = widgetGroup.FlutterError;
    }

    final int ColorUtils(LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i) {
        int iIsEnabledMessage;
        int iIsEnabledMessage2;
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) arrayList.get(0).MediaBrowserCompatCallbackHandler;
        linearSystem.ColorUtils();
        constraintWidgetContainer.ColorUtils(linearSystem, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).ColorUtils(linearSystem, false);
        }
        if (i == 0 && constraintWidgetContainer.MediaBrowserCompatMediaBrowserServiceCallbackImpl > 0) {
            Chain.FlutterError(constraintWidgetContainer, linearSystem, arrayList, 0);
        }
        if (i == 1 && constraintWidgetContainer.MediaMetadataCompat > 0) {
            Chain.FlutterError(constraintWidgetContainer, linearSystem, arrayList, 1);
        }
        try {
            linearSystem.IsEnabledMessageCompanion();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.IsEnabledMessageCompanion = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.IsEnabledMessageCompanion.add(new MeasureResult(arrayList.get(i3), i));
        }
        if (i == 0) {
            iIsEnabledMessage = LinearSystem.IsEnabledMessage(constraintWidgetContainer.ITrustedWebActivityCallbackStubProxy);
            iIsEnabledMessage2 = LinearSystem.IsEnabledMessage(constraintWidgetContainer.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
            linearSystem.ColorUtils();
        } else {
            iIsEnabledMessage = LinearSystem.IsEnabledMessage(constraintWidgetContainer.MediaBrowserCompatMediaBrowserImpl);
            iIsEnabledMessage2 = LinearSystem.IsEnabledMessage(constraintWidgetContainer.ArtificialStackFrames);
            linearSystem.ColorUtils();
        }
        return iIsEnabledMessage2 - iIsEnabledMessage;
    }

    public final void IsEnabledMessageCompanion(ArrayList<WidgetGroup> arrayList) {
        int size = this.Messages_gKt.size();
        if (this.ToggleMessageCompanion != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                WidgetGroup widgetGroup = arrayList.get(i);
                if (this.ToggleMessageCompanion == widgetGroup.FlutterError) {
                    ColorUtils(this.ColorUtils, widgetGroup);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    class MeasureResult {
        int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        WeakReference<ConstraintWidget> Messages_gKt;
        int WakelockPlusApi;

        public MeasureResult(ConstraintWidget constraintWidget, int i) {
            this.Messages_gKt = new WeakReference<>(constraintWidget);
            this.IsEnabledMessage = LinearSystem.IsEnabledMessage(constraintWidget.ITrustedWebActivityCallbackStubProxy);
            this.WakelockPlusApi = LinearSystem.IsEnabledMessage(constraintWidget.MediaBrowserCompatMediaBrowserImpl);
            this.ColorUtilsCompanion = LinearSystem.IsEnabledMessage(constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
            this.FlutterError = LinearSystem.IsEnabledMessage(constraintWidget.ArtificialStackFrames);
            this.ColorUtils = LinearSystem.IsEnabledMessage(constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1);
            this.IsEnabledMessageCompanion = i;
        }
    }
}
