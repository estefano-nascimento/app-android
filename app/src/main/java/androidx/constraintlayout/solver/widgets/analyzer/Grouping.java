package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class Grouping {
    private static boolean FlutterError(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        return (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT));
    }

    private static WidgetGroup ColorUtils(ArrayList<WidgetGroup> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            WidgetGroup widgetGroup = arrayList.get(i2);
            if (i == widgetGroup.FlutterError) {
                return widgetGroup;
            }
        }
        return null;
    }

    public static WidgetGroup IsEnabledMessageCompanion(ConstraintWidget constraintWidget, int i, ArrayList<WidgetGroup> arrayList, WidgetGroup widgetGroup) {
        int i2;
        int i3;
        if (i == 0) {
            i2 = constraintWidget.ToggleMessage;
        } else {
            i2 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase3;
        }
        if (i2 != -1 && (widgetGroup == null || i2 != widgetGroup.FlutterError)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                WidgetGroup widgetGroup2 = arrayList.get(i4);
                if (widgetGroup2.FlutterError == i2) {
                    if (widgetGroup != null) {
                        widgetGroup.ColorUtils(i, widgetGroup2);
                        arrayList.remove(widgetGroup);
                    }
                    widgetGroup = widgetGroup2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return widgetGroup;
        }
        if (widgetGroup == null) {
            if (constraintWidget instanceof HelperWidget) {
                HelperWidget helperWidget = (HelperWidget) constraintWidget;
                int i5 = 0;
                while (true) {
                    if (i5 >= helperWidget.MediaDescriptionCompat) {
                        i3 = -1;
                        break;
                    }
                    ConstraintWidget constraintWidget2 = helperWidget.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26[i5];
                    if (i == 0 && constraintWidget2.ToggleMessage != -1) {
                        i3 = constraintWidget2.ToggleMessage;
                        break;
                    }
                    if (i == 1 && constraintWidget2.MediaBrowserCompatMediaBrowserImplBase3 != -1) {
                        i3 = constraintWidget2.MediaBrowserCompatMediaBrowserImplBase3;
                        break;
                    }
                    i5++;
                }
                if (i3 != -1) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        WidgetGroup widgetGroup3 = arrayList.get(i6);
                        if (widgetGroup3.FlutterError == i3) {
                            widgetGroup = widgetGroup3;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (widgetGroup == null) {
                widgetGroup = new WidgetGroup(i);
            }
            arrayList.add(widgetGroup);
        }
        if (!widgetGroup.Messages_gKt.contains(constraintWidget)) {
            widgetGroup.Messages_gKt.add(constraintWidget);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                guideline.ColorUtils.IsEnabledMessage(guideline.IsEnabledMessage == 0 ? 1 : 0, arrayList, widgetGroup);
            }
            if (i == 0) {
                constraintWidget.ToggleMessage = widgetGroup.FlutterError;
                constraintWidget.ITrustedWebActivityCallbackStubProxy.IsEnabledMessage(i, arrayList, widgetGroup);
                constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.IsEnabledMessage(i, arrayList, widgetGroup);
            } else {
                constraintWidget.MediaBrowserCompatMediaBrowserImplBase3 = widgetGroup.FlutterError;
                constraintWidget.MediaBrowserCompatMediaBrowserImpl.IsEnabledMessage(i, arrayList, widgetGroup);
                constraintWidget.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(i, arrayList, widgetGroup);
                constraintWidget.ArtificialStackFrames.IsEnabledMessage(i, arrayList, widgetGroup);
            }
            constraintWidget.ICustomTabsCallback.IsEnabledMessage(i, arrayList, widgetGroup);
        }
        return widgetGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:434:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x035d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean IsEnabledMessageCompanion(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r17, androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure.Measurer r18) {
        /*
            Method dump skipped, instruction units count: 953
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.Grouping.IsEnabledMessageCompanion(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer, androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure$Measurer):boolean");
    }
}
