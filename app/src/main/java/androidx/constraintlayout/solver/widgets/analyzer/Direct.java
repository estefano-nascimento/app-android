package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class Direct {
    private static BasicMeasure.Measure IsEnabledMessage = new BasicMeasure.Measure();

    public static void IsEnabledMessage(ConstraintWidgetContainer constraintWidgetContainer, BasicMeasure.Measurer measurer) {
        int i;
        Barrier barrier;
        int i2;
        int i3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidgetContainer.ITrustedWebActivityService[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidgetContainer.ITrustedWebActivityService[1];
        constraintWidgetContainer.ICustomTabsCallback();
        ArrayList<ConstraintWidget> arrayList = constraintWidgetContainer.RatingCompat;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.get(i4).ICustomTabsCallback();
        }
        boolean z = constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
        if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED) {
            constraintWidgetContainer.ColorUtils(0, constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217);
        } else {
            constraintWidgetContainer._BOUNDARY();
        }
        boolean z2 = false;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            ConstraintWidget constraintWidget = arrayList.get(i5);
            if (constraintWidget instanceof Guideline) {
                Guideline guideline = (Guideline) constraintWidget;
                if (guideline.IsEnabledMessage == 1) {
                    if (guideline.IsEnabledMessageCompanion() != -1) {
                        int iIsEnabledMessageCompanion = guideline.IsEnabledMessageCompanion();
                        ConstraintAnchor constraintAnchor = guideline.ColorUtils;
                        constraintAnchor.ColorUtils = iIsEnabledMessageCompanion;
                        constraintAnchor.FlutterError = true;
                        guideline.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    } else if (guideline.IsEnabledMessage() != -1 && constraintWidgetContainer.ColorUtils()) {
                        int iIsEnabledMessage = (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217) - guideline.IsEnabledMessage();
                        ConstraintAnchor constraintAnchor2 = guideline.ColorUtils;
                        constraintAnchor2.ColorUtils = iIsEnabledMessage;
                        constraintAnchor2.FlutterError = true;
                        guideline.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    } else if (constraintWidgetContainer.ColorUtils()) {
                        float fICustomTabsCallbackStub = guideline.ICustomTabsCallbackStub();
                        int i6 = constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217;
                        ConstraintAnchor constraintAnchor3 = guideline.ColorUtils;
                        constraintAnchor3.ColorUtils = (int) ((fICustomTabsCallbackStub * i6) + 0.5f);
                        constraintAnchor3.FlutterError = true;
                        guideline.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    }
                    z2 = true;
                }
            } else if (constraintWidget instanceof Barrier) {
                int i7 = ((Barrier) constraintWidget).ColorUtils;
                if (i7 == 0 || i7 == 1) {
                    z3 = true;
                } else if (i7 != 2) {
                }
            }
        }
        if (z2) {
            for (int i8 = 0; i8 < size; i8++) {
                ConstraintWidget constraintWidget2 = arrayList.get(i8);
                if (constraintWidget2 instanceof Guideline) {
                    Guideline guideline2 = (Guideline) constraintWidget2;
                    if (guideline2.IsEnabledMessage == 1) {
                        IsEnabledMessageCompanion(guideline2, measurer, z);
                    }
                }
            }
        }
        IsEnabledMessageCompanion(constraintWidgetContainer, measurer, z);
        if (z3) {
            for (int i9 = 0; i9 < size; i9++) {
                ConstraintWidget constraintWidget3 = arrayList.get(i9);
                if (constraintWidget3 instanceof Barrier) {
                    Barrier barrier2 = (Barrier) constraintWidget3;
                    int i10 = barrier2.ColorUtils;
                    if (i10 == 0 || i10 == 1) {
                        if (barrier2.IsEnabledMessage()) {
                            IsEnabledMessageCompanion(barrier2, measurer, z);
                        }
                    } else if (i10 != 2) {
                    }
                }
            }
        }
        if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED) {
            i = 0;
            constraintWidgetContainer.FlutterError(0, constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback);
        } else {
            i = 0;
            constraintWidgetContainer._CREATION();
        }
        int i11 = i;
        int i12 = i11;
        int i13 = i12;
        while (i11 < size) {
            ConstraintWidget constraintWidget4 = arrayList.get(i11);
            if (constraintWidget4 instanceof Guideline) {
                Guideline guideline3 = (Guideline) constraintWidget4;
                if (guideline3.IsEnabledMessage == 0) {
                    if (guideline3.IsEnabledMessageCompanion() != -1) {
                        int iIsEnabledMessageCompanion2 = guideline3.IsEnabledMessageCompanion();
                        ConstraintAnchor constraintAnchor4 = guideline3.ColorUtils;
                        constraintAnchor4.ColorUtils = iIsEnabledMessageCompanion2;
                        constraintAnchor4.FlutterError = true;
                        guideline3.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    } else if (guideline3.IsEnabledMessage() != -1 && constraintWidgetContainer.ColorUtilsCompanion()) {
                        int iIsEnabledMessage2 = (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? i : constraintWidgetContainer.IEngagementSignalsCallback) - guideline3.IsEnabledMessage();
                        ConstraintAnchor constraintAnchor5 = guideline3.ColorUtils;
                        constraintAnchor5.ColorUtils = iIsEnabledMessage2;
                        constraintAnchor5.FlutterError = true;
                        guideline3.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    } else if (constraintWidgetContainer.ColorUtilsCompanion()) {
                        int iICustomTabsCallbackStub = (int) ((guideline3.ICustomTabsCallbackStub() * (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? i : constraintWidgetContainer.IEngagementSignalsCallback)) + 0.5f);
                        ConstraintAnchor constraintAnchor6 = guideline3.ColorUtils;
                        constraintAnchor6.ColorUtils = iICustomTabsCallbackStub;
                        constraintAnchor6.FlutterError = true;
                        guideline3.MediaBrowserCompatMediaBrowserImplBase6 = true;
                    }
                    i12 = 1;
                }
            } else if ((constraintWidget4 instanceof Barrier) && (i3 = ((Barrier) constraintWidget4).ColorUtils) != 0 && i3 != 1 && (i3 == 2 || i3 == 3)) {
                i13 = 1;
            }
            i11++;
        }
        if (i12 != 0) {
            for (int i14 = i; i14 < size; i14++) {
                ConstraintWidget constraintWidget5 = arrayList.get(i14);
                if (constraintWidget5 instanceof Guideline) {
                    Guideline guideline4 = (Guideline) constraintWidget5;
                    if (guideline4.IsEnabledMessage == 0) {
                        ColorUtilsCompanion(guideline4, measurer);
                    }
                }
            }
        }
        ColorUtilsCompanion(constraintWidgetContainer, measurer);
        if (i13 != 0) {
            for (int i15 = i; i15 < size; i15++) {
                ConstraintWidget constraintWidget6 = arrayList.get(i15);
                if ((constraintWidget6 instanceof Barrier) && (i2 = (barrier = (Barrier) constraintWidget6).ColorUtils) != 0 && i2 != 1) {
                    if ((i2 == 2 || i2 == 3) && barrier.IsEnabledMessage()) {
                        ColorUtilsCompanion(barrier, measurer);
                    }
                }
            }
        }
        while (i < size) {
            ConstraintWidget constraintWidget7 = arrayList.get(i);
            if (constraintWidget7.AudioAttributesImplApi26Parcelizer && constraintWidget7.MediaBrowserCompatMediaBrowserImplApi214 != 8 && IsEnabledMessageCompanion(constraintWidget7)) {
                ConstraintWidgetContainer.FlutterError(constraintWidget7, measurer, IsEnabledMessage, BasicMeasure.Measure.IsEnabledMessage);
                IsEnabledMessageCompanion(constraintWidget7, measurer, z);
                ColorUtilsCompanion(constraintWidget7, measurer);
            }
            i++;
        }
    }

    private static void IsEnabledMessageCompanion(ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, boolean z) {
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.AudioAttributesImplApi26Parcelizer && constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 && IsEnabledMessageCompanion(constraintWidget)) {
            ConstraintWidgetContainer.FlutterError(constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
        }
        ConstraintAnchor constraintAnchorIsEnabledMessage = constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorIsEnabledMessage2 = constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.RIGHT);
        int i = !constraintAnchorIsEnabledMessage.FlutterError ? 0 : constraintAnchorIsEnabledMessage.ColorUtils;
        int i2 = !constraintAnchorIsEnabledMessage2.FlutterError ? 0 : constraintAnchorIsEnabledMessage2.ColorUtils;
        if (constraintAnchorIsEnabledMessage.ColorUtilsCompanion != null && constraintAnchorIsEnabledMessage.FlutterError) {
            for (ConstraintAnchor constraintAnchor : constraintAnchorIsEnabledMessage.ColorUtilsCompanion) {
                ConstraintWidget constraintWidget2 = constraintAnchor.WakelockPlusApiCompanion;
                boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(constraintWidget2);
                if (constraintWidget2.AudioAttributesImplApi26Parcelizer && constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8 && zIsEnabledMessageCompanion) {
                    ConstraintWidgetContainer.FlutterError(constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
                }
                if (constraintWidget2.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !zIsEnabledMessageCompanion) {
                    if (constraintWidget2.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.ITrustedWebActivityService_Parcel >= 0 && constraintWidget2.INotificationSideChannelStubProxy >= 0 && (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 || (constraintWidget2.INotificationSideChannel == 0 && constraintWidget2.ICustomTabsCallbackStub == 0.0f))) {
                        if (!constraintWidget2.ArtificialStackFrames() && !constraintWidget2.ITrustedWebActivityCallbackDefault && ((constraintAnchor == constraintWidget2.ITrustedWebActivityCallbackStubProxy && constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null && constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi.FlutterError) || (constraintAnchor == constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 && constraintWidget2.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi != null && constraintWidget2.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi.FlutterError))) {
                            if (!constraintWidget2.ArtificialStackFrames()) {
                                FlutterError(constraintWidget, measurer, constraintWidget2, z);
                            }
                        }
                    }
                } else if (!constraintWidget2.AudioAttributesImplApi26Parcelizer || constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    if (constraintAnchor == constraintWidget2.ITrustedWebActivityCallbackStubProxy && constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi == null) {
                        int iColorUtils = constraintWidget2.ITrustedWebActivityCallbackStubProxy.ColorUtils() + i;
                        constraintWidget2.ColorUtils(iColorUtils, (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217) + iColorUtils);
                        IsEnabledMessageCompanion(constraintWidget2, measurer, z);
                    } else if (constraintAnchor == constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 && constraintWidget2.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == null) {
                        int iColorUtils2 = i - constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
                        constraintWidget2.ColorUtils(iColorUtils2 - (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217), iColorUtils2);
                        IsEnabledMessageCompanion(constraintWidget2, measurer, z);
                    } else if (constraintAnchor == constraintWidget2.ITrustedWebActivityCallbackStubProxy && constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null && constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi.FlutterError && !constraintWidget2.ArtificialStackFrames()) {
                        FlutterError(measurer, constraintWidget2, z);
                    }
                }
            }
        }
        if ((constraintWidget instanceof Guideline) || constraintAnchorIsEnabledMessage2.ColorUtilsCompanion == null || !constraintAnchorIsEnabledMessage2.FlutterError) {
            return;
        }
        Iterator<ConstraintAnchor> it = constraintAnchorIsEnabledMessage2.ColorUtilsCompanion.iterator();
        while (it.hasNext()) {
            ConstraintAnchor next = it.next();
            ConstraintWidget constraintWidget3 = next.WakelockPlusApiCompanion;
            boolean zIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(constraintWidget3);
            if (constraintWidget3.AudioAttributesImplApi26Parcelizer && constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 != 8 && zIsEnabledMessageCompanion2) {
                ConstraintWidgetContainer.FlutterError(constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
            }
            boolean z2 = (next == constraintWidget3.ITrustedWebActivityCallbackStubProxy && constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null && constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi.FlutterError) || (next == constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 && constraintWidget3.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi != null && constraintWidget3.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi.FlutterError);
            if (constraintWidget3.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !zIsEnabledMessageCompanion2) {
                if (constraintWidget3.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.ITrustedWebActivityService_Parcel >= 0 && constraintWidget3.INotificationSideChannelStubProxy >= 0 && (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 || (constraintWidget3.INotificationSideChannel == 0 && constraintWidget3.ICustomTabsCallbackStub == 0.0f))) {
                    if (!constraintWidget3.ArtificialStackFrames() && !constraintWidget3.ITrustedWebActivityCallbackDefault && z2 && !constraintWidget3.ArtificialStackFrames()) {
                        FlutterError(constraintWidget, measurer, constraintWidget3, z);
                    }
                }
            } else if (!constraintWidget3.AudioAttributesImplApi26Parcelizer || constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                if (next == constraintWidget3.ITrustedWebActivityCallbackStubProxy && constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi == null) {
                    int iColorUtils3 = constraintWidget3.ITrustedWebActivityCallbackStubProxy.ColorUtils() + i2;
                    constraintWidget3.ColorUtils(iColorUtils3, (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.MediaBrowserCompatMediaBrowserImplApi217) + iColorUtils3);
                    IsEnabledMessageCompanion(constraintWidget3, measurer, z);
                } else if (next == constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 && constraintWidget3.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == null) {
                    int iColorUtils4 = i2 - constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
                    constraintWidget3.ColorUtils(iColorUtils4 - (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.MediaBrowserCompatMediaBrowserImplApi217), iColorUtils4);
                    IsEnabledMessageCompanion(constraintWidget3, measurer, z);
                } else if (z2 && !constraintWidget3.ArtificialStackFrames()) {
                    FlutterError(measurer, constraintWidget3, z);
                }
            }
        }
    }

    private static void ColorUtilsCompanion(ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer) {
        if (!(constraintWidget instanceof ConstraintWidgetContainer) && constraintWidget.AudioAttributesImplApi26Parcelizer && constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 && IsEnabledMessageCompanion(constraintWidget)) {
            ConstraintWidgetContainer.FlutterError(constraintWidget, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
        }
        ConstraintAnchor constraintAnchorIsEnabledMessage = constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP);
        ConstraintAnchor constraintAnchorIsEnabledMessage2 = constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM);
        int i = !constraintAnchorIsEnabledMessage.FlutterError ? 0 : constraintAnchorIsEnabledMessage.ColorUtils;
        int i2 = !constraintAnchorIsEnabledMessage2.FlutterError ? 0 : constraintAnchorIsEnabledMessage2.ColorUtils;
        if (constraintAnchorIsEnabledMessage.ColorUtilsCompanion != null && constraintAnchorIsEnabledMessage.FlutterError) {
            for (ConstraintAnchor constraintAnchor : constraintAnchorIsEnabledMessage.ColorUtilsCompanion) {
                ConstraintWidget constraintWidget2 = constraintAnchor.WakelockPlusApiCompanion;
                boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(constraintWidget2);
                if (constraintWidget2.AudioAttributesImplApi26Parcelizer && constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8 && zIsEnabledMessageCompanion) {
                    ConstraintWidgetContainer.FlutterError(constraintWidget2, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
                }
                if (constraintWidget2.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !zIsEnabledMessageCompanion) {
                    if (constraintWidget2.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget2.INotificationSideChannelDefault >= 0 && constraintWidget2.read >= 0 && (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 || (constraintWidget2.ITrustedWebActivityServiceStubProxy == 0 && constraintWidget2.ICustomTabsCallbackStub == 0.0f))) {
                        if (!constraintWidget2.WakelockPlusApiCompanioncodec2() && !constraintWidget2.ITrustedWebActivityCallbackDefault && ((constraintAnchor == constraintWidget2.MediaBrowserCompatMediaBrowserImpl && constraintWidget2.ArtificialStackFrames.WakelockPlusApi != null && constraintWidget2.ArtificialStackFrames.WakelockPlusApi.FlutterError) || (constraintAnchor == constraintWidget2.ArtificialStackFrames && constraintWidget2.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi != null && constraintWidget2.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi.FlutterError))) {
                            if (!constraintWidget2.WakelockPlusApiCompanioncodec2()) {
                                FlutterError(constraintWidget, measurer, constraintWidget2);
                            }
                        }
                    }
                } else if (!constraintWidget2.AudioAttributesImplApi26Parcelizer || constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    if (constraintAnchor == constraintWidget2.MediaBrowserCompatMediaBrowserImpl && constraintWidget2.ArtificialStackFrames.WakelockPlusApi == null) {
                        int iColorUtils = constraintWidget2.MediaBrowserCompatMediaBrowserImpl.ColorUtils() + i;
                        constraintWidget2.FlutterError(iColorUtils, (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.IEngagementSignalsCallback) + iColorUtils);
                        ColorUtilsCompanion(constraintWidget2, measurer);
                    } else if (constraintAnchor == constraintWidget2.ArtificialStackFrames && constraintWidget2.ArtificialStackFrames.WakelockPlusApi == null) {
                        int iColorUtils2 = i - constraintWidget2.ArtificialStackFrames.ColorUtils();
                        constraintWidget2.FlutterError(iColorUtils2 - (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.IEngagementSignalsCallback), iColorUtils2);
                        ColorUtilsCompanion(constraintWidget2, measurer);
                    } else if (constraintAnchor == constraintWidget2.MediaBrowserCompatMediaBrowserImpl && constraintWidget2.ArtificialStackFrames.WakelockPlusApi != null && constraintWidget2.ArtificialStackFrames.WakelockPlusApi.FlutterError) {
                        IsEnabledMessage(measurer, constraintWidget2);
                    }
                }
            }
        }
        if (constraintWidget instanceof Guideline) {
            return;
        }
        if (constraintAnchorIsEnabledMessage2.ColorUtilsCompanion != null && constraintAnchorIsEnabledMessage2.FlutterError) {
            Iterator<ConstraintAnchor> it = constraintAnchorIsEnabledMessage2.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                ConstraintAnchor next = it.next();
                ConstraintWidget constraintWidget3 = next.WakelockPlusApiCompanion;
                boolean zIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(constraintWidget3);
                if (constraintWidget3.AudioAttributesImplApi26Parcelizer && constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 != 8 && zIsEnabledMessageCompanion2) {
                    ConstraintWidgetContainer.FlutterError(constraintWidget3, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
                }
                boolean z = (next == constraintWidget3.MediaBrowserCompatMediaBrowserImpl && constraintWidget3.ArtificialStackFrames.WakelockPlusApi != null && constraintWidget3.ArtificialStackFrames.WakelockPlusApi.FlutterError) || (next == constraintWidget3.ArtificialStackFrames && constraintWidget3.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi != null && constraintWidget3.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi.FlutterError);
                if (constraintWidget3.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !zIsEnabledMessageCompanion2) {
                    if (constraintWidget3.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget3.INotificationSideChannelDefault >= 0 && constraintWidget3.read >= 0 && (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 || (constraintWidget3.ITrustedWebActivityServiceStubProxy == 0 && constraintWidget3.ICustomTabsCallbackStub == 0.0f))) {
                        if (!constraintWidget3.WakelockPlusApiCompanioncodec2() && !constraintWidget3.ITrustedWebActivityCallbackDefault && z && !constraintWidget3.WakelockPlusApiCompanioncodec2()) {
                            FlutterError(constraintWidget, measurer, constraintWidget3);
                        }
                    }
                } else if (!constraintWidget3.AudioAttributesImplApi26Parcelizer || constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    if (next == constraintWidget3.MediaBrowserCompatMediaBrowserImpl && constraintWidget3.ArtificialStackFrames.WakelockPlusApi == null) {
                        int iColorUtils3 = constraintWidget3.MediaBrowserCompatMediaBrowserImpl.ColorUtils() + i2;
                        constraintWidget3.FlutterError(iColorUtils3, (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.IEngagementSignalsCallback) + iColorUtils3);
                        ColorUtilsCompanion(constraintWidget3, measurer);
                    } else if (next == constraintWidget3.ArtificialStackFrames && constraintWidget3.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi == null) {
                        int iColorUtils4 = i2 - constraintWidget3.ArtificialStackFrames.ColorUtils();
                        constraintWidget3.FlutterError(iColorUtils4 - (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.IEngagementSignalsCallback), iColorUtils4);
                        ColorUtilsCompanion(constraintWidget3, measurer);
                    } else if (z && !constraintWidget3.WakelockPlusApiCompanioncodec2()) {
                        IsEnabledMessage(measurer, constraintWidget3);
                    }
                }
            }
        }
        ConstraintAnchor constraintAnchorIsEnabledMessage3 = constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BASELINE);
        if (constraintAnchorIsEnabledMessage3.ColorUtilsCompanion == null || !constraintAnchorIsEnabledMessage3.FlutterError) {
            return;
        }
        int i3 = constraintAnchorIsEnabledMessage3.FlutterError ? constraintAnchorIsEnabledMessage3.ColorUtils : 0;
        for (ConstraintAnchor constraintAnchor2 : constraintAnchorIsEnabledMessage3.ColorUtilsCompanion) {
            ConstraintWidget constraintWidget4 = constraintAnchor2.WakelockPlusApiCompanion;
            boolean zIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(constraintWidget4);
            if (constraintWidget4.AudioAttributesImplApi26Parcelizer && constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 != 8 && zIsEnabledMessageCompanion3) {
                ConstraintWidgetContainer.FlutterError(constraintWidget4, measurer, new BasicMeasure.Measure(), BasicMeasure.Measure.IsEnabledMessage);
            }
            if (constraintWidget4.ITrustedWebActivityService[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || zIsEnabledMessageCompanion3) {
                if (!constraintWidget4.AudioAttributesImplApi26Parcelizer || constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    if (constraintAnchor2 == constraintWidget4.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                        constraintWidget4.ColorUtils(i3);
                        ColorUtilsCompanion(constraintWidget4, measurer);
                    }
                }
            }
        }
    }

    private static boolean IsEnabledMessageCompanion(ConstraintWidget constraintWidget) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget.ITrustedWebActivityService[0];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget.ITrustedWebActivityService[1];
        ConstraintWidgetContainer constraintWidgetContainer = constraintWidget.MediaBrowserCompatCallbackHandler != null ? (ConstraintWidgetContainer) constraintWidget.MediaBrowserCompatCallbackHandler : null;
        if (constraintWidgetContainer != null) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidgetContainer.ITrustedWebActivityService[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (constraintWidgetContainer != null) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = constraintWidgetContainer.ITrustedWebActivityService[1];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        boolean z = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.INotificationSideChannel == 0 && constraintWidget.ICustomTabsCallbackStub == 0.0f && constraintWidget.FlutterError(0)) || constraintWidget.ColorUtils();
        boolean z2 = dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.ITrustedWebActivityServiceStubProxy == 0 && constraintWidget.ICustomTabsCallbackStub == 0.0f && constraintWidget.FlutterError(1)) || constraintWidget.ColorUtilsCompanion();
        if (constraintWidget.ICustomTabsCallbackStub <= 0.0f || !(z || z2)) {
            return z && z2;
        }
        return true;
    }

    private static void FlutterError(BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget, boolean z) {
        float f = constraintWidget.IPostMessageServiceDefault;
        ConstraintAnchor constraintAnchor = constraintWidget.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi;
        int i = !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils;
        ConstraintAnchor constraintAnchor2 = constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi;
        int i2 = !constraintAnchor2.FlutterError ? 0 : constraintAnchor2.ColorUtils;
        int iColorUtils = constraintWidget.ITrustedWebActivityCallbackStubProxy.ColorUtils();
        int iColorUtils2 = constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
        if (i == i2) {
            f = 0.5f;
        } else {
            i += iColorUtils;
            i2 -= iColorUtils2;
        }
        int i3 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi217 : 0;
        int i4 = (i2 - i) - i3;
        if (i > i2) {
            i4 = (i - i2) - i3;
        }
        int i5 = ((int) ((f * i4) + 0.5f)) + i;
        int i6 = i5 + i3;
        if (i > i2) {
            i6 = i5 - i3;
        }
        constraintWidget.ColorUtils(i5, i6);
        IsEnabledMessageCompanion(constraintWidget, measurer, z);
    }

    private static void FlutterError(ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2, boolean z) {
        float f = constraintWidget2.IPostMessageServiceDefault;
        ConstraintAnchor constraintAnchor = constraintWidget2.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi;
        int i = 0;
        int iColorUtils = (!constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils) + constraintWidget2.ITrustedWebActivityCallbackStubProxy.ColorUtils();
        ConstraintAnchor constraintAnchor2 = constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi;
        int iColorUtils2 = (!constraintAnchor2.FlutterError ? 0 : constraintAnchor2.ColorUtils) - constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
        if (iColorUtils2 >= iColorUtils) {
            int iMax = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217;
            if (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                if (constraintWidget2.INotificationSideChannel == 2) {
                    if (constraintWidget instanceof ConstraintWidgetContainer) {
                        if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            i = constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
                        }
                    } else {
                        ConstraintWidget constraintWidget3 = constraintWidget.MediaBrowserCompatCallbackHandler;
                        if (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            i = constraintWidget3.MediaBrowserCompatMediaBrowserImplApi217;
                        }
                    }
                    iMax = (int) (constraintWidget2.IPostMessageServiceDefault * 0.5f * i);
                } else if (constraintWidget2.INotificationSideChannel == 0) {
                    iMax = iColorUtils2 - iColorUtils;
                }
                iMax = Math.max(constraintWidget2.INotificationSideChannelStubProxy, iMax);
                if (constraintWidget2.ITrustedWebActivityService_Parcel > 0) {
                    iMax = Math.min(constraintWidget2.ITrustedWebActivityService_Parcel, iMax);
                }
            }
            int i2 = iColorUtils + ((int) ((f * ((iColorUtils2 - iColorUtils) - iMax)) + 0.5f));
            constraintWidget2.ColorUtils(i2, iMax + i2);
            IsEnabledMessageCompanion(constraintWidget2, measurer, z);
        }
    }

    private static void IsEnabledMessage(BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget) {
        float f = constraintWidget.MediaBrowserCompatMediaBrowserImplApi21;
        ConstraintAnchor constraintAnchor = constraintWidget.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi;
        int i = !constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils;
        ConstraintAnchor constraintAnchor2 = constraintWidget.ArtificialStackFrames.WakelockPlusApi;
        int i2 = !constraintAnchor2.FlutterError ? 0 : constraintAnchor2.ColorUtils;
        int iColorUtils = constraintWidget.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
        int iColorUtils2 = constraintWidget.ArtificialStackFrames.ColorUtils();
        if (i == i2) {
            f = 0.5f;
        } else {
            i += iColorUtils;
            i2 -= iColorUtils2;
        }
        int i3 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0;
        int i4 = (i2 - i) - i3;
        if (i > i2) {
            i4 = (i - i2) - i3;
        }
        int i5 = (int) ((f * i4) + 0.5f);
        int i6 = i + i5;
        int i7 = i6 + i3;
        if (i > i2) {
            i6 = i - i5;
            i7 = i6 - i3;
        }
        constraintWidget.FlutterError(i6, i7);
        ColorUtilsCompanion(constraintWidget, measurer);
    }

    private static void FlutterError(ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, ConstraintWidget constraintWidget2) {
        float f = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi21;
        ConstraintAnchor constraintAnchor = constraintWidget2.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi;
        int i = 0;
        int iColorUtils = (!constraintAnchor.FlutterError ? 0 : constraintAnchor.ColorUtils) + constraintWidget2.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
        ConstraintAnchor constraintAnchor2 = constraintWidget2.ArtificialStackFrames.WakelockPlusApi;
        int iColorUtils2 = (!constraintAnchor2.FlutterError ? 0 : constraintAnchor2.ColorUtils) - constraintWidget2.ArtificialStackFrames.ColorUtils();
        if (iColorUtils2 >= iColorUtils) {
            int iMax = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.IEngagementSignalsCallback;
            if (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                if (constraintWidget2.ITrustedWebActivityServiceStubProxy == 2) {
                    if (constraintWidget instanceof ConstraintWidgetContainer) {
                        if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            i = constraintWidget.IEngagementSignalsCallback;
                        }
                    } else {
                        ConstraintWidget constraintWidget3 = constraintWidget.MediaBrowserCompatCallbackHandler;
                        if (constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            i = constraintWidget3.IEngagementSignalsCallback;
                        }
                    }
                    iMax = (int) (f * 0.5f * i);
                } else if (constraintWidget2.ITrustedWebActivityServiceStubProxy == 0) {
                    iMax = iColorUtils2 - iColorUtils;
                }
                iMax = Math.max(constraintWidget2.read, iMax);
                if (constraintWidget2.INotificationSideChannelDefault > 0) {
                    iMax = Math.min(constraintWidget2.INotificationSideChannelDefault, iMax);
                }
            }
            int i2 = iColorUtils + ((int) ((f * ((iColorUtils2 - iColorUtils) - iMax)) + 0.5f));
            constraintWidget2.FlutterError(i2, iMax + i2);
            ColorUtilsCompanion(constraintWidget2, measurer);
        }
    }
}
