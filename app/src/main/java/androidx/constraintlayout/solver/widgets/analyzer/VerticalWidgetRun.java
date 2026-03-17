package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalWidgetRun extends WidgetRun {
    public DependencyNode ColorUtilsCompanion;
    DimensionDependency IsEnabledMessageCompanion;

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.ColorUtilsCompanion = new DependencyNode(this);
        this.IsEnabledMessageCompanion = null;
        this.WakelockPlusApiCompanioncodec2.ToggleMessage = DependencyNode.Type.TOP;
        this.IsEnabledMessage.ToggleMessage = DependencyNode.Type.BOTTOM;
        this.ColorUtilsCompanion.ToggleMessage = DependencyNode.Type.BASELINE;
        this.ToggleMessage = 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VerticalRun ");
        sb.append(this.WakelockPlusApiCodec.ICustomTabsCallback_Parcel);
        return sb.toString();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void FlutterError() {
        this.ToggleMessageCompanion = null;
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        this.IsEnabledMessage.IsEnabledMessage();
        this.ColorUtilsCompanion.IsEnabledMessage();
        this.FlutterError.IsEnabledMessage();
        this.WakelockPlusApi = false;
    }

    public final void WakelockPlusApiCompanion() {
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        this.WakelockPlusApiCompanioncodec2.Messages_gKt = false;
        this.IsEnabledMessage.IsEnabledMessage();
        this.IsEnabledMessage.Messages_gKt = false;
        this.ColorUtilsCompanion.IsEnabledMessage();
        this.ColorUtilsCompanion.Messages_gKt = false;
        this.FlutterError.Messages_gKt = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean ColorUtilsCompanion() {
        return this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.WakelockPlusApiCodec.ITrustedWebActivityServiceStubProxy == 0;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    public final void ToggleMessage() {
        float f;
        float f2;
        float f3;
        int i;
        int i2 = AnonymousClass1.IsEnabledMessageCompanion[this.Messages_gKt.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 == 3) {
            IsEnabledMessage(this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImpl, this.WakelockPlusApiCodec.ArtificialStackFrames, 1);
            return;
        }
        if (this.FlutterError.WakelockPlusApiCompanion && !this.FlutterError.Messages_gKt && this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceStubProxy;
            if (i3 != 2) {
                if (i3 == 3 && this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.Messages_gKt) {
                    int iU_ = this.WakelockPlusApiCodec.u_();
                    if (iU_ == -1) {
                        f = this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.ArtificialStackFrames;
                        f2 = this.WakelockPlusApiCodec.ICustomTabsCallbackStub;
                    } else if (iU_ == 0) {
                        f3 = this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.ArtificialStackFrames * this.WakelockPlusApiCodec.ICustomTabsCallbackStub;
                        i = (int) (f3 + 0.5f);
                        this.FlutterError.ColorUtils(i);
                    } else if (iU_ == 1) {
                        f = this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.ArtificialStackFrames;
                        f2 = this.WakelockPlusApiCodec.ICustomTabsCallbackStub;
                    } else {
                        i = 0;
                        this.FlutterError.ColorUtils(i);
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    this.FlutterError.ColorUtils(i);
                }
            } else {
                ConstraintWidget constraintWidget = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler;
                if (constraintWidget != null && constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.Messages_gKt) {
                    this.FlutterError.ColorUtils((int) ((constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.ArtificialStackFrames * this.WakelockPlusApiCodec.INotificationSideChannel_Parcel) + 0.5f));
                }
            }
        }
        if (this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCompanion && this.IsEnabledMessage.WakelockPlusApiCompanion) {
            if (this.WakelockPlusApiCompanioncodec2.Messages_gKt && this.IsEnabledMessage.Messages_gKt && this.FlutterError.Messages_gKt) {
                return;
            }
            if (!this.FlutterError.Messages_gKt && this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.WakelockPlusApiCodec.INotificationSideChannel == 0 && !this.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2()) {
                DependencyNode dependencyNode = this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.get(0);
                DependencyNode dependencyNode2 = this.IsEnabledMessage.WakelockPlusApi.get(0);
                int i4 = dependencyNode.ArtificialStackFrames + this.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                int i5 = dependencyNode2.ArtificialStackFrames + this.IsEnabledMessage.IsEnabledMessage;
                this.WakelockPlusApiCompanioncodec2.ColorUtils(i4);
                this.IsEnabledMessage.ColorUtils(i5);
                this.FlutterError.ColorUtils(i5 - i4);
                return;
            }
            if (!this.FlutterError.Messages_gKt && this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.WakelockPlusApiCompanion == 1 && this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.size() > 0 && this.IsEnabledMessage.WakelockPlusApi.size() > 0) {
                int i6 = (this.IsEnabledMessage.WakelockPlusApi.get(0).ArtificialStackFrames + this.IsEnabledMessage.IsEnabledMessage) - (this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.get(0).ArtificialStackFrames + this.WakelockPlusApiCompanioncodec2.IsEnabledMessage);
                if (i6 < this.FlutterError.WakelockPlusApiCompanioncodec2) {
                    this.FlutterError.ColorUtils(i6);
                } else {
                    this.FlutterError.ColorUtils(this.FlutterError.WakelockPlusApiCompanioncodec2);
                }
            }
            if (this.FlutterError.Messages_gKt && this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.size() > 0 && this.IsEnabledMessage.WakelockPlusApi.size() > 0) {
                DependencyNode dependencyNode3 = this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.get(0);
                DependencyNode dependencyNode4 = this.IsEnabledMessage.WakelockPlusApi.get(0);
                int i7 = dependencyNode3.ArtificialStackFrames + this.WakelockPlusApiCompanioncodec2.IsEnabledMessage;
                int i8 = dependencyNode4.ArtificialStackFrames + this.IsEnabledMessage.IsEnabledMessage;
                float f4 = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi21;
                if (dependencyNode3 == dependencyNode4) {
                    i7 = dependencyNode3.ArtificialStackFrames;
                    i8 = dependencyNode4.ArtificialStackFrames;
                    f4 = 0.5f;
                }
                this.WakelockPlusApiCompanioncodec2.ColorUtils((int) (i7 + 0.5f + (((i8 - i7) - this.FlutterError.ArtificialStackFrames) * f4)));
                this.IsEnabledMessage.ColorUtils(this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames + this.FlutterError.ArtificialStackFrames);
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void ColorUtils() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        if (this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi23) {
            DimensionDependency dimensionDependency = this.FlutterError;
            ConstraintWidget constraintWidget3 = this.WakelockPlusApiCodec;
            dimensionDependency.ColorUtils(constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.IEngagementSignalsCallback);
        }
        if (!this.FlutterError.Messages_gKt) {
            this.ColorUtils = this.WakelockPlusApiCodec.ITrustedWebActivityService[1];
            if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                this.IsEnabledMessageCompanion = new BaselineDimensionDependency(this);
            }
            if (this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || (constraintWidget2 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler) == null || constraintWidget2.ITrustedWebActivityService[1] != ConstraintWidget.DimensionBehaviour.FIXED) {
                    if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.FIXED) {
                        DimensionDependency dimensionDependency2 = this.FlutterError;
                        ConstraintWidget constraintWidget4 = this.WakelockPlusApiCodec;
                        dimensionDependency2.ColorUtils(constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget4.IEngagementSignalsCallback);
                    }
                } else {
                    int i = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget2.IEngagementSignalsCallback : 0;
                    int iColorUtils = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
                    int iColorUtils2 = this.WakelockPlusApiCodec.ArtificialStackFrames.ColorUtils();
                    DependencyNode dependencyNode = this.WakelockPlusApiCompanioncodec2;
                    DependencyNode dependencyNode2 = constraintWidget2.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
                    int iColorUtils3 = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
                    dependencyNode.WakelockPlusApi.add(dependencyNode2);
                    dependencyNode.IsEnabledMessage = iColorUtils3;
                    dependencyNode2.IsEnabledMessageCompanion.add(dependencyNode);
                    DependencyNode dependencyNode3 = this.IsEnabledMessage;
                    DependencyNode dependencyNode4 = constraintWidget2.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage;
                    int i2 = -this.WakelockPlusApiCodec.ArtificialStackFrames.ColorUtils();
                    dependencyNode3.WakelockPlusApi.add(dependencyNode4);
                    dependencyNode3.IsEnabledMessage = i2;
                    dependencyNode4.IsEnabledMessageCompanion.add(dependencyNode3);
                    this.FlutterError.ColorUtils((i - iColorUtils) - iColorUtils2);
                    return;
                }
            }
        } else if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler) != null && constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            DependencyNode dependencyNode5 = this.WakelockPlusApiCompanioncodec2;
            DependencyNode dependencyNode6 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
            int iColorUtils4 = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImpl.ColorUtils();
            dependencyNode5.WakelockPlusApi.add(dependencyNode6);
            dependencyNode5.IsEnabledMessage = iColorUtils4;
            dependencyNode6.IsEnabledMessageCompanion.add(dependencyNode5);
            DependencyNode dependencyNode7 = this.IsEnabledMessage;
            DependencyNode dependencyNode8 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage;
            int i3 = -this.WakelockPlusApiCodec.ArtificialStackFrames.ColorUtils();
            dependencyNode7.WakelockPlusApi.add(dependencyNode8);
            dependencyNode7.IsEnabledMessage = i3;
            dependencyNode8.IsEnabledMessageCompanion.add(dependencyNode7);
            return;
        }
        if (this.FlutterError.Messages_gKt && this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi23) {
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].WakelockPlusApi != null && this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].WakelockPlusApi != null) {
                if (this.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2()) {
                    this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].ColorUtils();
                    this.IsEnabledMessage.IsEnabledMessage = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].ColorUtils();
                } else {
                    DependencyNode dependencyNodeFlutterError = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2]);
                    if (dependencyNodeFlutterError != null) {
                        DependencyNode dependencyNode9 = this.WakelockPlusApiCompanioncodec2;
                        int iColorUtils5 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].ColorUtils();
                        dependencyNode9.WakelockPlusApi.add(dependencyNodeFlutterError);
                        dependencyNode9.IsEnabledMessage = iColorUtils5;
                        dependencyNodeFlutterError.IsEnabledMessageCompanion.add(dependencyNode9);
                    }
                    DependencyNode dependencyNodeFlutterError2 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3]);
                    if (dependencyNodeFlutterError2 != null) {
                        DependencyNode dependencyNode10 = this.IsEnabledMessage;
                        int i4 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].ColorUtils();
                        dependencyNode10.WakelockPlusApi.add(dependencyNodeFlutterError2);
                        dependencyNode10.IsEnabledMessage = i4;
                        dependencyNodeFlutterError2.IsEnabledMessageCompanion.add(dependencyNode10);
                    }
                    this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion = true;
                    this.IsEnabledMessage.ColorUtilsCompanion = true;
                }
                if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                    DependencyNode dependencyNode11 = this.ColorUtilsCompanion;
                    DependencyNode dependencyNode12 = this.WakelockPlusApiCompanioncodec2;
                    int i5 = this.WakelockPlusApiCodec.WakelockPlusApiCodec;
                    dependencyNode11.WakelockPlusApi.add(dependencyNode12);
                    dependencyNode11.IsEnabledMessage = i5;
                    dependencyNode12.IsEnabledMessageCompanion.add(dependencyNode11);
                    return;
                }
                return;
            }
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].WakelockPlusApi != null) {
                DependencyNode dependencyNodeFlutterError3 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2]);
                if (dependencyNodeFlutterError3 != null) {
                    DependencyNode dependencyNode13 = this.WakelockPlusApiCompanioncodec2;
                    int iColorUtils6 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].ColorUtils();
                    dependencyNode13.WakelockPlusApi.add(dependencyNodeFlutterError3);
                    dependencyNode13.IsEnabledMessage = iColorUtils6;
                    dependencyNodeFlutterError3.IsEnabledMessageCompanion.add(dependencyNode13);
                    DependencyNode dependencyNode14 = this.IsEnabledMessage;
                    DependencyNode dependencyNode15 = this.WakelockPlusApiCompanioncodec2;
                    int i6 = this.FlutterError.ArtificialStackFrames;
                    dependencyNode14.WakelockPlusApi.add(dependencyNode15);
                    dependencyNode14.IsEnabledMessage = i6;
                    dependencyNode15.IsEnabledMessageCompanion.add(dependencyNode14);
                    if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                        DependencyNode dependencyNode16 = this.ColorUtilsCompanion;
                        DependencyNode dependencyNode17 = this.WakelockPlusApiCompanioncodec2;
                        int i7 = this.WakelockPlusApiCodec.WakelockPlusApiCodec;
                        dependencyNode16.WakelockPlusApi.add(dependencyNode17);
                        dependencyNode16.IsEnabledMessage = i7;
                        dependencyNode17.IsEnabledMessageCompanion.add(dependencyNode16);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].WakelockPlusApi != null) {
                DependencyNode dependencyNodeFlutterError4 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3]);
                if (dependencyNodeFlutterError4 != null) {
                    DependencyNode dependencyNode18 = this.IsEnabledMessage;
                    int i8 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].ColorUtils();
                    dependencyNode18.WakelockPlusApi.add(dependencyNodeFlutterError4);
                    dependencyNode18.IsEnabledMessage = i8;
                    dependencyNodeFlutterError4.IsEnabledMessageCompanion.add(dependencyNode18);
                    DependencyNode dependencyNode19 = this.WakelockPlusApiCompanioncodec2;
                    DependencyNode dependencyNode20 = this.IsEnabledMessage;
                    int i9 = -this.FlutterError.ArtificialStackFrames;
                    dependencyNode19.WakelockPlusApi.add(dependencyNode20);
                    dependencyNode19.IsEnabledMessage = i9;
                    dependencyNode20.IsEnabledMessageCompanion.add(dependencyNode19);
                }
                if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                    DependencyNode dependencyNode21 = this.ColorUtilsCompanion;
                    DependencyNode dependencyNode22 = this.WakelockPlusApiCompanioncodec2;
                    int i10 = this.WakelockPlusApiCodec.WakelockPlusApiCodec;
                    dependencyNode21.WakelockPlusApi.add(dependencyNode22);
                    dependencyNode21.IsEnabledMessage = i10;
                    dependencyNode22.IsEnabledMessageCompanion.add(dependencyNode21);
                    return;
                }
                return;
            }
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[4].WakelockPlusApi != null) {
                DependencyNode dependencyNodeFlutterError5 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[4]);
                if (dependencyNodeFlutterError5 != null) {
                    DependencyNode dependencyNode23 = this.ColorUtilsCompanion;
                    dependencyNode23.WakelockPlusApi.add(dependencyNodeFlutterError5);
                    dependencyNode23.IsEnabledMessage = 0;
                    dependencyNodeFlutterError5.IsEnabledMessageCompanion.add(dependencyNode23);
                    DependencyNode dependencyNode24 = this.WakelockPlusApiCompanioncodec2;
                    DependencyNode dependencyNode25 = this.ColorUtilsCompanion;
                    int i11 = -this.WakelockPlusApiCodec.WakelockPlusApiCodec;
                    dependencyNode24.WakelockPlusApi.add(dependencyNode25);
                    dependencyNode24.IsEnabledMessage = i11;
                    dependencyNode25.IsEnabledMessageCompanion.add(dependencyNode24);
                    DependencyNode dependencyNode26 = this.IsEnabledMessage;
                    DependencyNode dependencyNode27 = this.WakelockPlusApiCompanioncodec2;
                    int i12 = this.FlutterError.ArtificialStackFrames;
                    dependencyNode26.WakelockPlusApi.add(dependencyNode27);
                    dependencyNode26.IsEnabledMessage = i12;
                    dependencyNode27.IsEnabledMessageCompanion.add(dependencyNode26);
                    return;
                }
                return;
            }
            if ((this.WakelockPlusApiCodec instanceof Helper) || this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler == null || this.WakelockPlusApiCodec.IsEnabledMessage(ConstraintAnchor.Type.CENTER).WakelockPlusApi != null) {
                return;
            }
            DependencyNode dependencyNode28 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
            DependencyNode dependencyNode29 = this.WakelockPlusApiCompanioncodec2;
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda0();
            dependencyNode29.WakelockPlusApi.add(dependencyNode28);
            dependencyNode29.IsEnabledMessage = iWakelockPlusApiCompanionExternalSyntheticLambda0;
            dependencyNode28.IsEnabledMessageCompanion.add(dependencyNode29);
            DependencyNode dependencyNode30 = this.IsEnabledMessage;
            DependencyNode dependencyNode31 = this.WakelockPlusApiCompanioncodec2;
            int i13 = this.FlutterError.ArtificialStackFrames;
            dependencyNode30.WakelockPlusApi.add(dependencyNode31);
            dependencyNode30.IsEnabledMessage = i13;
            dependencyNode31.IsEnabledMessageCompanion.add(dependencyNode30);
            if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                DependencyNode dependencyNode32 = this.ColorUtilsCompanion;
                DependencyNode dependencyNode33 = this.WakelockPlusApiCompanioncodec2;
                int i14 = this.WakelockPlusApiCodec.WakelockPlusApiCodec;
                dependencyNode32.WakelockPlusApi.add(dependencyNode33);
                dependencyNode32.IsEnabledMessage = i14;
                dependencyNode33.IsEnabledMessageCompanion.add(dependencyNode32);
                return;
            }
            return;
        }
        if (!this.FlutterError.Messages_gKt && this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i15 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceStubProxy;
            if (i15 != 2) {
                if (i15 == 3 && !this.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2() && this.WakelockPlusApiCodec.INotificationSideChannel != 3) {
                    DimensionDependency dimensionDependency3 = this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError;
                    this.FlutterError.WakelockPlusApi.add(dimensionDependency3);
                    dimensionDependency3.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.FlutterError.ColorUtilsCompanion = true;
                    this.FlutterError.IsEnabledMessageCompanion.add(this.WakelockPlusApiCompanioncodec2);
                    this.FlutterError.IsEnabledMessageCompanion.add(this.IsEnabledMessage);
                }
            } else {
                ConstraintWidget constraintWidget5 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler;
                if (constraintWidget5 != null) {
                    DimensionDependency dimensionDependency4 = constraintWidget5.MediaBrowserCompatMediaBrowserImplBase4.FlutterError;
                    this.FlutterError.WakelockPlusApi.add(dimensionDependency4);
                    dimensionDependency4.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.FlutterError.ColorUtilsCompanion = true;
                    this.FlutterError.IsEnabledMessageCompanion.add(this.WakelockPlusApiCompanioncodec2);
                    this.FlutterError.IsEnabledMessageCompanion.add(this.IsEnabledMessage);
                }
            }
        } else {
            DimensionDependency dimensionDependency5 = this.FlutterError;
            dimensionDependency5.IsEnabledMessageCompanion.add(this);
            if (dimensionDependency5.Messages_gKt) {
                ToggleMessage();
            }
        }
        if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].WakelockPlusApi != null && this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].WakelockPlusApi != null) {
            if (this.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2()) {
                this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].ColorUtils();
                this.IsEnabledMessage.IsEnabledMessage = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].ColorUtils();
            } else {
                DependencyNode dependencyNodeFlutterError6 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2]);
                DependencyNode dependencyNodeFlutterError7 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3]);
                dependencyNodeFlutterError6.IsEnabledMessageCompanion.add(this);
                if (dependencyNodeFlutterError6.Messages_gKt) {
                    ToggleMessage();
                }
                dependencyNodeFlutterError7.IsEnabledMessageCompanion.add(this);
                if (dependencyNodeFlutterError7.Messages_gKt) {
                    ToggleMessage();
                }
                this.Messages_gKt = WidgetRun.RunType.CENTER;
            }
            if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                IsEnabledMessage(this.ColorUtilsCompanion, this.WakelockPlusApiCompanioncodec2, 1, this.IsEnabledMessageCompanion);
            }
        } else if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].WakelockPlusApi != null) {
            DependencyNode dependencyNodeFlutterError8 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2]);
            if (dependencyNodeFlutterError8 != null) {
                DependencyNode dependencyNode34 = this.WakelockPlusApiCompanioncodec2;
                int iColorUtils7 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[2].ColorUtils();
                dependencyNode34.WakelockPlusApi.add(dependencyNodeFlutterError8);
                dependencyNode34.IsEnabledMessage = iColorUtils7;
                dependencyNodeFlutterError8.IsEnabledMessageCompanion.add(dependencyNode34);
                IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2, 1, this.FlutterError);
                if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                    IsEnabledMessage(this.ColorUtilsCompanion, this.WakelockPlusApiCompanioncodec2, 1, this.IsEnabledMessageCompanion);
                }
                if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.WakelockPlusApiCodec.ICustomTabsCallbackStub > 0.0f && this.WakelockPlusApiCodec.ToggleMessageCompanion.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.FlutterError.WakelockPlusApi.add(this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError);
                    this.FlutterError.WakelockPlusApiCodec = this;
                }
            }
        } else if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].WakelockPlusApi != null) {
            DependencyNode dependencyNodeFlutterError9 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3]);
            if (dependencyNodeFlutterError9 != null) {
                DependencyNode dependencyNode35 = this.IsEnabledMessage;
                int i16 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[3].ColorUtils();
                dependencyNode35.WakelockPlusApi.add(dependencyNodeFlutterError9);
                dependencyNode35.IsEnabledMessage = i16;
                dependencyNodeFlutterError9.IsEnabledMessageCompanion.add(dependencyNode35);
                IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, this.IsEnabledMessage, -1, this.FlutterError);
                if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                    IsEnabledMessage(this.ColorUtilsCompanion, this.WakelockPlusApiCompanioncodec2, 1, this.IsEnabledMessageCompanion);
                }
            }
        } else if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[4].WakelockPlusApi != null) {
            DependencyNode dependencyNodeFlutterError10 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[4]);
            if (dependencyNodeFlutterError10 != null) {
                DependencyNode dependencyNode36 = this.ColorUtilsCompanion;
                dependencyNode36.WakelockPlusApi.add(dependencyNodeFlutterError10);
                dependencyNode36.IsEnabledMessage = 0;
                dependencyNodeFlutterError10.IsEnabledMessageCompanion.add(dependencyNode36);
                IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, this.ColorUtilsCompanion, -1, this.IsEnabledMessageCompanion);
                IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2, 1, this.FlutterError);
            }
        } else if (!(this.WakelockPlusApiCodec instanceof Helper) && this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler != null) {
            DependencyNode dependencyNode37 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2;
            DependencyNode dependencyNode38 = this.WakelockPlusApiCompanioncodec2;
            int iWakelockPlusApiCompanionExternalSyntheticLambda02 = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda0();
            dependencyNode38.WakelockPlusApi.add(dependencyNode37);
            dependencyNode38.IsEnabledMessage = iWakelockPlusApiCompanionExternalSyntheticLambda02;
            dependencyNode37.IsEnabledMessageCompanion.add(dependencyNode38);
            IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2, 1, this.FlutterError);
            if (this.WakelockPlusApiCodec.WakelockPlusApi) {
                IsEnabledMessage(this.ColorUtilsCompanion, this.WakelockPlusApiCompanioncodec2, 1, this.IsEnabledMessageCompanion);
            }
            if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.WakelockPlusApiCodec.ICustomTabsCallbackStub > 0.0f && this.WakelockPlusApiCodec.ToggleMessageCompanion.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError.IsEnabledMessageCompanion.add(this.FlutterError);
                this.FlutterError.WakelockPlusApi.add(this.WakelockPlusApiCodec.ToggleMessageCompanion.FlutterError);
                this.FlutterError.WakelockPlusApiCodec = this;
            }
        }
        if (this.FlutterError.WakelockPlusApi.size() == 0) {
            this.FlutterError.WakelockPlusApiCompanion = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanioncodec2.Messages_gKt) {
            this.WakelockPlusApiCodec.ToggleMessage(this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames);
        }
    }
}
