package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DependencyGraph {
    public ConstraintWidgetContainer IsEnabledMessage;
    public ConstraintWidgetContainer IsEnabledMessageCompanion;
    public boolean ColorUtils = true;
    public boolean ToggleMessageCompanion = true;
    public ArrayList<WidgetRun> ToggleMessage = new ArrayList<>();
    private ArrayList<RunGroup> WakelockPlusApi = new ArrayList<>();
    public BasicMeasure.Measurer ColorUtilsCompanion = null;
    private BasicMeasure.Measure WakelockPlusApiCompanion = new BasicMeasure.Measure();
    ArrayList<RunGroup> FlutterError = new ArrayList<>();

    public DependencyGraph(ConstraintWidgetContainer constraintWidgetContainer) {
        this.IsEnabledMessage = constraintWidgetContainer;
        this.IsEnabledMessageCompanion = constraintWidgetContainer;
    }

    public final int IsEnabledMessage(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        int size = this.FlutterError.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            jMax = Math.max(jMax, this.FlutterError.get(i2).ColorUtils(constraintWidgetContainer, i));
        }
        return (int) jMax;
    }

    private void IsEnabledMessage(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        this.WakelockPlusApiCompanion.ColorUtils = dimensionBehaviour;
        this.WakelockPlusApiCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimensionBehaviour2;
        this.WakelockPlusApiCompanion.ColorUtilsCompanion = i;
        this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2 = i2;
        this.ColorUtilsCompanion.FlutterError(constraintWidget, this.WakelockPlusApiCompanion);
        constraintWidget.WakelockPlusApi(this.WakelockPlusApiCompanion.ArtificialStackFrames);
        constraintWidget.ColorUtilsCompanion(this.WakelockPlusApiCompanion.WakelockPlusApi);
        constraintWidget.WakelockPlusApi = this.WakelockPlusApiCompanion.ToggleMessage;
        int i3 = this.WakelockPlusApiCompanion.Messages_gKt;
        constraintWidget.WakelockPlusApiCodec = i3;
        constraintWidget.WakelockPlusApi = i3 > 0;
    }

    public final boolean ColorUtils(ConstraintWidgetContainer constraintWidgetContainer) {
        Iterator<ConstraintWidget> it = constraintWidgetContainer.RatingCompat.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = next.ITrustedWebActivityService[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = next.ITrustedWebActivityService[1];
            if (next.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                next.MediaBrowserCompatMediaBrowserImplApi23 = true;
            } else {
                if (next.RemoteActionCompatParcelizer < 1.0f && dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.INotificationSideChannel = 2;
                }
                if (next.INotificationSideChannel_Parcel < 1.0f && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.ITrustedWebActivityServiceStubProxy = 2;
                }
                if (next.ICustomTabsCallbackStub > 0.0f) {
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.INotificationSideChannel = 3;
                    } else if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.ITrustedWebActivityServiceStubProxy = 3;
                    } else if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        if (next.INotificationSideChannel == 0) {
                            next.INotificationSideChannel = 3;
                        }
                        if (next.ITrustedWebActivityServiceStubProxy == 0) {
                            next.ITrustedWebActivityServiceStubProxy = 3;
                        }
                    }
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.INotificationSideChannel == 1 && (next.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == null || next.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi == null)) {
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = dimensionBehaviour;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && next.ITrustedWebActivityServiceStubProxy == 1 && (next.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi == null || next.ArtificialStackFrames.WakelockPlusApi == null)) ? ConstraintWidget.DimensionBehaviour.WRAP_CONTENT : dimensionBehaviour2;
                next.ToggleMessageCompanion.ColorUtils = dimensionBehaviour3;
                next.ToggleMessageCompanion.WakelockPlusApiCompanion = next.INotificationSideChannel;
                next.MediaBrowserCompatMediaBrowserImplBase4.ColorUtils = dimensionBehaviour4;
                next.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanion = next.ITrustedWebActivityServiceStubProxy;
                if ((dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || (dimensionBehaviour4 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour4 != ConstraintWidget.DimensionBehaviour.FIXED && dimensionBehaviour4 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (next.INotificationSideChannel == 3) {
                            if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                                IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            }
                            int i = next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.IEngagementSignalsCallback;
                            int i2 = (int) ((i * next.ICustomTabsCallbackStub) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.FIXED;
                            IsEnabledMessage(next, dimensionBehaviour5, i2, dimensionBehaviour5, i);
                            next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                            next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                        } else if (next.INotificationSideChannel == 1) {
                            IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.ToggleMessageCompanion.FlutterError.WakelockPlusApiCompanioncodec2 = next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.MediaBrowserCompatMediaBrowserImplApi217 : 0;
                        } else if (next.INotificationSideChannel == 2) {
                            if (constraintWidgetContainer.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetContainer.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.RemoteActionCompatParcelizer * (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217)) + 0.5f), dimensionBehaviour4, next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.IEngagementSignalsCallback);
                                next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                                next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                                next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                            }
                        } else if (next.ITrustedWebActivityServiceDefault[0].WakelockPlusApi == null || next.ITrustedWebActivityServiceDefault[1].WakelockPlusApi == null) {
                            IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                            next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                        }
                    }
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (next.ITrustedWebActivityServiceStubProxy == 3) {
                            if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                                IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            }
                            int i3 = next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217;
                            float f = next.ICustomTabsCallbackStub;
                            if (next.u_() == -1) {
                                f = 1.0f / f;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                            IsEnabledMessage(next, dimensionBehaviour6, i3, dimensionBehaviour6, (int) ((i3 * f) + 0.5f));
                            next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                            next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                        } else if (next.ITrustedWebActivityServiceStubProxy == 1) {
                            IsEnabledMessage(next, dimensionBehaviour3, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApiCompanioncodec2 = next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0;
                        } else if (next.ITrustedWebActivityServiceStubProxy == 2) {
                            if (constraintWidgetContainer.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetContainer.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                                IsEnabledMessage(next, dimensionBehaviour3, next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217, ConstraintWidget.DimensionBehaviour.FIXED, (int) ((next.INotificationSideChannel_Parcel * (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback)) + 0.5f));
                                next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                                next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                                next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                            }
                        } else if (next.ITrustedWebActivityServiceDefault[2].WakelockPlusApi == null || next.ITrustedWebActivityServiceDefault[3].WakelockPlusApi == null) {
                            IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, dimensionBehaviour4, 0);
                            next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                            next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                        }
                    }
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        if (next.INotificationSideChannel == 1 || next.ITrustedWebActivityServiceStubProxy == 1) {
                            IsEnabledMessage(next, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                            next.ToggleMessageCompanion.FlutterError.WakelockPlusApiCompanioncodec2 = next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217;
                            next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApiCompanioncodec2 = next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0;
                        } else if (next.ITrustedWebActivityServiceStubProxy == 2 && next.INotificationSideChannel == 2 && (constraintWidgetContainer.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetContainer.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.FIXED)) {
                            if (constraintWidgetContainer.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.FIXED || constraintWidgetContainer.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                                float f2 = next.RemoteActionCompatParcelizer;
                                float f3 = next.INotificationSideChannel_Parcel;
                                int i4 = (int) ((f2 * (constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217)) + 0.5f);
                                int i5 = constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback;
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.FIXED;
                                IsEnabledMessage(next, dimensionBehaviour7, i4, dimensionBehaviour7, (int) ((f3 * i5) + 0.5f));
                                next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                                next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                                next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                            }
                        }
                    }
                } else {
                    int i6 = next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217;
                    if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        i6 = ((constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi217) - next.ITrustedWebActivityCallbackStubProxy.IsEnabledMessageCompanion) - next.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.IsEnabledMessageCompanion;
                        dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int i7 = i6;
                    int i8 = next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.IEngagementSignalsCallback;
                    if (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                        int i9 = constraintWidgetContainer.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidgetContainer.IEngagementSignalsCallback;
                        int i10 = next.MediaBrowserCompatMediaBrowserImpl.IsEnabledMessageCompanion;
                        int i11 = next.ArtificialStackFrames.IsEnabledMessageCompanion;
                        dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                        i8 = (i9 - i10) - i11;
                    }
                    IsEnabledMessage(next, dimensionBehaviour3, i7, dimensionBehaviour4, i8);
                    next.ToggleMessageCompanion.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : next.MediaBrowserCompatMediaBrowserImplApi217);
                    next.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(next.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? next.IEngagementSignalsCallback : 0);
                    next.MediaBrowserCompatMediaBrowserImplApi23 = true;
                }
            }
        }
    }

    public final void ColorUtilsCompanion() {
        for (ConstraintWidget constraintWidget : this.IsEnabledMessage.RatingCompat) {
            if (!constraintWidget.MediaBrowserCompatMediaBrowserImplApi23) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = constraintWidget.ITrustedWebActivityService[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = constraintWidget.ITrustedWebActivityService[1];
                int i = constraintWidget.INotificationSideChannel;
                int i2 = constraintWidget.ITrustedWebActivityServiceStubProxy;
                boolean z = dimensionBehaviour == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i == 1);
                boolean z2 = dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i2 == 1);
                boolean z3 = constraintWidget.ToggleMessageCompanion.FlutterError.Messages_gKt;
                boolean z4 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.Messages_gKt;
                if (z3 && z4) {
                    IsEnabledMessage(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, constraintWidget.ToggleMessageCompanion.FlutterError.ArtificialStackFrames, ConstraintWidget.DimensionBehaviour.FIXED, constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ArtificialStackFrames);
                    constraintWidget.MediaBrowserCompatMediaBrowserImplApi23 = true;
                } else if (z3 && z2) {
                    IsEnabledMessage(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, constraintWidget.ToggleMessageCompanion.FlutterError.ArtificialStackFrames, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ArtificialStackFrames);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApiCompanioncodec2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0;
                    } else {
                        constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ColorUtils(constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0);
                        constraintWidget.MediaBrowserCompatMediaBrowserImplApi23 = true;
                    }
                } else if (z4 && z) {
                    IsEnabledMessage(constraintWidget, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, constraintWidget.ToggleMessageCompanion.FlutterError.ArtificialStackFrames, ConstraintWidget.DimensionBehaviour.FIXED, constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ArtificialStackFrames);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget.ToggleMessageCompanion.FlutterError.WakelockPlusApiCompanioncodec2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi217 : 0;
                    } else {
                        constraintWidget.ToggleMessageCompanion.FlutterError.ColorUtils(constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi217 : 0);
                        constraintWidget.MediaBrowserCompatMediaBrowserImplApi23 = true;
                    }
                }
                if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi23 && constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessageCompanion != null) {
                    constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessageCompanion.ColorUtils(constraintWidget.WakelockPlusApiCodec);
                }
            }
        }
    }

    public final void IsEnabledMessage() {
        FlutterError(this.ToggleMessage);
        this.FlutterError.clear();
        RunGroup.ColorUtilsCompanion = 0;
        FlutterError(this.IsEnabledMessage.ToggleMessageCompanion, 0, this.FlutterError);
        FlutterError(this.IsEnabledMessage.MediaBrowserCompatMediaBrowserImplBase4, 1, this.FlutterError);
        this.ColorUtils = false;
    }

    private void FlutterError(ArrayList<WidgetRun> arrayList) {
        arrayList.clear();
        HorizontalWidgetRun horizontalWidgetRun = this.IsEnabledMessageCompanion.ToggleMessageCompanion;
        HashSet hashSet = null;
        horizontalWidgetRun.ToggleMessageCompanion = null;
        horizontalWidgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        horizontalWidgetRun.IsEnabledMessage.IsEnabledMessage();
        horizontalWidgetRun.FlutterError.IsEnabledMessage();
        horizontalWidgetRun.WakelockPlusApi = false;
        this.IsEnabledMessageCompanion.MediaBrowserCompatMediaBrowserImplBase4.FlutterError();
        arrayList.add(this.IsEnabledMessageCompanion.ToggleMessageCompanion);
        arrayList.add(this.IsEnabledMessageCompanion.MediaBrowserCompatMediaBrowserImplBase4);
        for (ConstraintWidget constraintWidget : this.IsEnabledMessageCompanion.RatingCompat) {
            if (constraintWidget instanceof Guideline) {
                arrayList.add(new GuidelineReference(constraintWidget));
            } else {
                if (constraintWidget.ArtificialStackFrames()) {
                    if (constraintWidget.Messages_gKt == null) {
                        constraintWidget.Messages_gKt = new ChainRun(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.Messages_gKt);
                } else {
                    arrayList.add(constraintWidget.ToggleMessageCompanion);
                }
                if (constraintWidget.WakelockPlusApiCompanioncodec2()) {
                    if (constraintWidget.MediaBrowserCompatMediaBrowserImplBase5 == null) {
                        constraintWidget.MediaBrowserCompatMediaBrowserImplBase5 = new ChainRun(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.MediaBrowserCompatMediaBrowserImplBase5);
                } else {
                    arrayList.add(constraintWidget.MediaBrowserCompatMediaBrowserImplBase4);
                }
                if (constraintWidget instanceof HelperWidget) {
                    arrayList.add(new HelperReferences(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().FlutterError();
        }
        for (WidgetRun widgetRun : arrayList) {
            if (widgetRun.WakelockPlusApiCodec != this.IsEnabledMessageCompanion) {
                widgetRun.ColorUtils();
            }
        }
    }

    private void IsEnabledMessage(DependencyNode dependencyNode, int i, int i2, DependencyNode dependencyNode2, ArrayList<RunGroup> arrayList, RunGroup runGroup) {
        WidgetRun widgetRun = dependencyNode.ToggleMessageCompanion;
        if (widgetRun.ToggleMessageCompanion != null || widgetRun == this.IsEnabledMessage.ToggleMessageCompanion || widgetRun == this.IsEnabledMessage.MediaBrowserCompatMediaBrowserImplBase4) {
            return;
        }
        if (runGroup == null) {
            runGroup = new RunGroup(widgetRun, i2);
            arrayList.add(runGroup);
        }
        widgetRun.ToggleMessageCompanion = runGroup;
        runGroup.ToggleMessageCompanion.add(widgetRun);
        runGroup.WakelockPlusApiCompanion = widgetRun;
        for (Dependency dependency : widgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion) {
            if (dependency instanceof DependencyNode) {
                IsEnabledMessage((DependencyNode) dependency, i, 0, dependencyNode2, arrayList, runGroup);
            }
        }
        for (Dependency dependency2 : widgetRun.IsEnabledMessage.IsEnabledMessageCompanion) {
            if (dependency2 instanceof DependencyNode) {
                IsEnabledMessage((DependencyNode) dependency2, i, 1, dependencyNode2, arrayList, runGroup);
            }
        }
        if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).ColorUtilsCompanion.IsEnabledMessageCompanion) {
                if (dependency3 instanceof DependencyNode) {
                    IsEnabledMessage((DependencyNode) dependency3, i, 2, dependencyNode2, arrayList, runGroup);
                }
            }
        }
        for (DependencyNode dependencyNode3 : widgetRun.WakelockPlusApiCompanioncodec2.WakelockPlusApi) {
            if (dependencyNode3 == dependencyNode2) {
                runGroup.IsEnabledMessage = true;
            }
            IsEnabledMessage(dependencyNode3, i, 0, dependencyNode2, arrayList, runGroup);
        }
        for (DependencyNode dependencyNode4 : widgetRun.IsEnabledMessage.WakelockPlusApi) {
            if (dependencyNode4 == dependencyNode2) {
                runGroup.IsEnabledMessage = true;
            }
            IsEnabledMessage(dependencyNode4, i, 1, dependencyNode2, arrayList, runGroup);
        }
        if (i == 1 && (widgetRun instanceof VerticalWidgetRun)) {
            Iterator<DependencyNode> it = ((VerticalWidgetRun) widgetRun).ColorUtilsCompanion.WakelockPlusApi.iterator();
            while (it.hasNext()) {
                IsEnabledMessage(it.next(), i, 2, dependencyNode2, arrayList, runGroup);
            }
        }
    }

    private void FlutterError(WidgetRun widgetRun, int i, ArrayList<RunGroup> arrayList) {
        for (Dependency dependency : widgetRun.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion) {
            if (dependency instanceof DependencyNode) {
                IsEnabledMessage((DependencyNode) dependency, i, 0, widgetRun.IsEnabledMessage, arrayList, null);
            } else if (dependency instanceof WidgetRun) {
                IsEnabledMessage(((WidgetRun) dependency).WakelockPlusApiCompanioncodec2, i, 0, widgetRun.IsEnabledMessage, arrayList, null);
            }
        }
        for (Dependency dependency2 : widgetRun.IsEnabledMessage.IsEnabledMessageCompanion) {
            if (dependency2 instanceof DependencyNode) {
                IsEnabledMessage((DependencyNode) dependency2, i, 1, widgetRun.WakelockPlusApiCompanioncodec2, arrayList, null);
            } else if (dependency2 instanceof WidgetRun) {
                IsEnabledMessage(((WidgetRun) dependency2).IsEnabledMessage, i, 1, widgetRun.WakelockPlusApiCompanioncodec2, arrayList, null);
            }
        }
        if (i == 1) {
            for (Dependency dependency3 : ((VerticalWidgetRun) widgetRun).ColorUtilsCompanion.IsEnabledMessageCompanion) {
                if (dependency3 instanceof DependencyNode) {
                    IsEnabledMessage((DependencyNode) dependency3, i, 2, null, arrayList, null);
                }
            }
        }
    }
}
