package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WidgetRun implements Dependency {
    protected ConstraintWidget.DimensionBehaviour ColorUtils;
    RunGroup ToggleMessageCompanion;
    public ConstraintWidget WakelockPlusApiCodec;
    public int WakelockPlusApiCompanion;
    public DimensionDependency FlutterError = new DimensionDependency(this);
    public int ToggleMessage = 0;
    public boolean WakelockPlusApi = false;
    public DependencyNode WakelockPlusApiCompanioncodec2 = new DependencyNode(this);
    public DependencyNode IsEnabledMessage = new DependencyNode(this);
    protected RunType Messages_gKt = RunType.NONE;

    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    abstract void ColorUtils();

    public abstract boolean ColorUtilsCompanion();

    abstract void FlutterError();

    public abstract void IsEnabledMessage();

    @Override // androidx.constraintlayout.solver.widgets.analyzer.Dependency
    public void ToggleMessage() {
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.WakelockPlusApiCodec = constraintWidget;
    }

    protected static DependencyNode FlutterError(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.WakelockPlusApi == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor.WakelockPlusApi.WakelockPlusApiCompanion;
        int i = AnonymousClass1.FlutterError[constraintAnchor.WakelockPlusApi.ToggleMessage.ordinal()];
        if (i == 1) {
            return constraintWidget.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2;
        }
        if (i == 2) {
            return constraintWidget.ToggleMessageCompanion.IsEnabledMessage;
        }
        if (i == 3) {
            return constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
        }
        if (i == 4) {
            return constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.ColorUtilsCompanion;
        }
        if (i != 5) {
            return null;
        }
        return constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.analyzer.WidgetRun$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            FlutterError = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    protected final void IsEnabledMessage(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        float f;
        int i2;
        int i3;
        DependencyNode dependencyNodeFlutterError = FlutterError(constraintAnchor);
        DependencyNode dependencyNodeFlutterError2 = FlutterError(constraintAnchor2);
        if (dependencyNodeFlutterError.Messages_gKt && dependencyNodeFlutterError2.Messages_gKt) {
            int iColorUtils = dependencyNodeFlutterError.ArtificialStackFrames + constraintAnchor.ColorUtils();
            int iColorUtils2 = dependencyNodeFlutterError2.ArtificialStackFrames - constraintAnchor2.ColorUtils();
            int i4 = iColorUtils2 - iColorUtils;
            if (!this.FlutterError.Messages_gKt && this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                int i5 = this.WakelockPlusApiCompanion;
                if (i5 == 0) {
                    i2 = i4;
                } else if (i5 == 1) {
                    this.FlutterError.ColorUtils(Math.min(FlutterError(this.FlutterError.WakelockPlusApiCompanioncodec2, i), i4));
                } else if (i5 != 2) {
                    if (i5 == 3 && (this.WakelockPlusApiCodec.ToggleMessageCompanion.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.WakelockPlusApiCodec.ToggleMessageCompanion.WakelockPlusApiCompanion != 3 || this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanion != 3)) {
                        ConstraintWidget constraintWidget = this.WakelockPlusApiCodec;
                        if ((i == 0 ? constraintWidget.MediaBrowserCompatMediaBrowserImplBase4 : constraintWidget.ToggleMessageCompanion).FlutterError.Messages_gKt) {
                            float f2 = this.WakelockPlusApiCodec.ICustomTabsCallbackStub;
                            if (i == 1) {
                                i3 = (int) ((r3.FlutterError.ArtificialStackFrames / f2) + 0.5f);
                            } else {
                                i3 = (int) ((f2 * r3.FlutterError.ArtificialStackFrames) + 0.5f);
                            }
                            this.FlutterError.ColorUtils(i3);
                        }
                    }
                } else {
                    ConstraintWidget constraintWidget2 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler;
                    if (constraintWidget2 != null) {
                        if ((i == 0 ? constraintWidget2.ToggleMessageCompanion : constraintWidget2.MediaBrowserCompatMediaBrowserImplBase4).FlutterError.Messages_gKt) {
                            ConstraintWidget constraintWidget3 = this.WakelockPlusApiCodec;
                            i2 = (int) ((r3.FlutterError.ArtificialStackFrames * (i == 0 ? constraintWidget3.RemoteActionCompatParcelizer : constraintWidget3.INotificationSideChannel_Parcel)) + 0.5f);
                        }
                    }
                }
                this.FlutterError.ColorUtils(FlutterError(i2, i));
            }
            if (this.FlutterError.Messages_gKt) {
                if (this.FlutterError.ArtificialStackFrames == i4) {
                    this.WakelockPlusApiCompanioncodec2.ColorUtils(iColorUtils);
                    this.IsEnabledMessage.ColorUtils(iColorUtils2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.WakelockPlusApiCodec;
                if (i == 0) {
                    f = constraintWidget4.IPostMessageServiceDefault;
                } else {
                    f = constraintWidget4.MediaBrowserCompatMediaBrowserImplApi21;
                }
                if (dependencyNodeFlutterError == dependencyNodeFlutterError2) {
                    iColorUtils = dependencyNodeFlutterError.ArtificialStackFrames;
                    iColorUtils2 = dependencyNodeFlutterError2.ArtificialStackFrames;
                    f = 0.5f;
                }
                this.WakelockPlusApiCompanioncodec2.ColorUtils((int) (iColorUtils + 0.5f + (((iColorUtils2 - iColorUtils) - this.FlutterError.ArtificialStackFrames) * f)));
                this.IsEnabledMessage.ColorUtils(this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames + this.FlutterError.ArtificialStackFrames);
            }
        }
    }

    protected final int FlutterError(int i, int i2) {
        int iMax;
        if (i2 == 0) {
            int i3 = this.WakelockPlusApiCodec.ITrustedWebActivityService_Parcel;
            iMax = Math.max(this.WakelockPlusApiCodec.INotificationSideChannelStubProxy, i);
            if (i3 > 0) {
                iMax = Math.min(i3, i);
            }
            if (iMax == i) {
                return i;
            }
        } else {
            int i4 = this.WakelockPlusApiCodec.INotificationSideChannelDefault;
            iMax = Math.max(this.WakelockPlusApiCodec.read, i);
            if (i4 > 0) {
                iMax = Math.min(i4, i);
            }
            if (iMax == i) {
                return i;
            }
        }
        return iMax;
    }

    protected static DependencyNode ColorUtils(ConstraintAnchor constraintAnchor, int i) {
        if (constraintAnchor.WakelockPlusApi == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor.WakelockPlusApi.WakelockPlusApiCompanion;
        WidgetRun widgetRun = i == 0 ? constraintWidget.ToggleMessageCompanion : constraintWidget.MediaBrowserCompatMediaBrowserImplBase4;
        int i2 = AnonymousClass1.FlutterError[constraintAnchor.WakelockPlusApi.ToggleMessage.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.IsEnabledMessage;
        }
        return widgetRun.WakelockPlusApiCompanioncodec2;
    }

    protected final void IsEnabledMessage(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i, DimensionDependency dimensionDependency) {
        dependencyNode.WakelockPlusApi.add(dependencyNode2);
        dependencyNode.WakelockPlusApi.add(this.FlutterError);
        dependencyNode.ColorUtils = i;
        dependencyNode.FlutterError = dimensionDependency;
        dependencyNode2.IsEnabledMessageCompanion.add(dependencyNode);
        dimensionDependency.IsEnabledMessageCompanion.add(dependencyNode);
    }

    public long IsEnabledMessageCompanion() {
        if (this.FlutterError.Messages_gKt) {
            return this.FlutterError.ArtificialStackFrames;
        }
        return 0L;
    }
}
