package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalWidgetRun extends WidgetRun {
    private static int[] ColorUtilsCompanion = new int[2];

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.WakelockPlusApiCompanioncodec2.ToggleMessage = DependencyNode.Type.LEFT;
        this.IsEnabledMessage.ToggleMessage = DependencyNode.Type.RIGHT;
        this.ToggleMessage = 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HorizontalRun ");
        sb.append(this.WakelockPlusApiCodec.ICustomTabsCallback_Parcel);
        return sb.toString();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void FlutterError() {
        this.ToggleMessageCompanion = null;
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        this.IsEnabledMessage.IsEnabledMessage();
        this.FlutterError.IsEnabledMessage();
        this.WakelockPlusApi = false;
    }

    public final void ToggleMessageCompanion() {
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage();
        this.WakelockPlusApiCompanioncodec2.Messages_gKt = false;
        this.IsEnabledMessage.IsEnabledMessage();
        this.IsEnabledMessage.Messages_gKt = false;
        this.FlutterError.Messages_gKt = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean ColorUtilsCompanion() {
        return this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.WakelockPlusApiCodec.INotificationSideChannel == 0;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    final void ColorUtils() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        if (this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi23) {
            DimensionDependency dimensionDependency = this.FlutterError;
            ConstraintWidget constraintWidget3 = this.WakelockPlusApiCodec;
            dimensionDependency.ColorUtils(constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget3.MediaBrowserCompatMediaBrowserImplApi217);
        }
        if (!this.FlutterError.Messages_gKt) {
            this.ColorUtils = this.WakelockPlusApiCodec.ITrustedWebActivityService[0];
            if (this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (this.ColorUtils != ConstraintWidget.DimensionBehaviour.MATCH_PARENT || (((constraintWidget2 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler) == null || constraintWidget2.ITrustedWebActivityService[0] != ConstraintWidget.DimensionBehaviour.FIXED) && constraintWidget2.ITrustedWebActivityService[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
                    if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.FIXED) {
                        DimensionDependency dimensionDependency2 = this.FlutterError;
                        ConstraintWidget constraintWidget4 = this.WakelockPlusApiCodec;
                        dimensionDependency2.ColorUtils(constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget4.MediaBrowserCompatMediaBrowserImplApi217);
                    }
                } else {
                    int i = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217 : 0;
                    int iColorUtils = this.WakelockPlusApiCodec.ITrustedWebActivityCallbackStubProxy.ColorUtils();
                    int iColorUtils2 = this.WakelockPlusApiCodec.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
                    DependencyNode dependencyNode = this.WakelockPlusApiCompanioncodec2;
                    DependencyNode dependencyNode2 = constraintWidget2.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2;
                    int iColorUtils3 = this.WakelockPlusApiCodec.ITrustedWebActivityCallbackStubProxy.ColorUtils();
                    dependencyNode.WakelockPlusApi.add(dependencyNode2);
                    dependencyNode.IsEnabledMessage = iColorUtils3;
                    dependencyNode2.IsEnabledMessageCompanion.add(dependencyNode);
                    DependencyNode dependencyNode3 = this.IsEnabledMessage;
                    DependencyNode dependencyNode4 = constraintWidget2.ToggleMessageCompanion.IsEnabledMessage;
                    int i2 = -this.WakelockPlusApiCodec.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
                    dependencyNode3.WakelockPlusApi.add(dependencyNode4);
                    dependencyNode3.IsEnabledMessage = i2;
                    dependencyNode4.IsEnabledMessageCompanion.add(dependencyNode3);
                    this.FlutterError.ColorUtils((i - iColorUtils) - iColorUtils2);
                    return;
                }
            }
        } else if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (((constraintWidget = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler) != null && constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT)) {
            DependencyNode dependencyNode5 = this.WakelockPlusApiCompanioncodec2;
            DependencyNode dependencyNode6 = constraintWidget.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2;
            int iColorUtils4 = this.WakelockPlusApiCodec.ITrustedWebActivityCallbackStubProxy.ColorUtils();
            dependencyNode5.WakelockPlusApi.add(dependencyNode6);
            dependencyNode5.IsEnabledMessage = iColorUtils4;
            dependencyNode6.IsEnabledMessageCompanion.add(dependencyNode5);
            DependencyNode dependencyNode7 = this.IsEnabledMessage;
            DependencyNode dependencyNode8 = constraintWidget.ToggleMessageCompanion.IsEnabledMessage;
            int i3 = -this.WakelockPlusApiCodec.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtils();
            dependencyNode7.WakelockPlusApi.add(dependencyNode8);
            dependencyNode7.IsEnabledMessage = i3;
            dependencyNode8.IsEnabledMessageCompanion.add(dependencyNode7);
            return;
        }
        if (this.FlutterError.Messages_gKt && this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplApi23) {
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].WakelockPlusApi != null && this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].WakelockPlusApi != null) {
                if (this.WakelockPlusApiCodec.ArtificialStackFrames()) {
                    this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].ColorUtils();
                    this.IsEnabledMessage.IsEnabledMessage = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].ColorUtils();
                    return;
                }
                DependencyNode dependencyNodeFlutterError = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0]);
                if (dependencyNodeFlutterError != null) {
                    DependencyNode dependencyNode9 = this.WakelockPlusApiCompanioncodec2;
                    int iColorUtils5 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].ColorUtils();
                    dependencyNode9.WakelockPlusApi.add(dependencyNodeFlutterError);
                    dependencyNode9.IsEnabledMessage = iColorUtils5;
                    dependencyNodeFlutterError.IsEnabledMessageCompanion.add(dependencyNode9);
                }
                DependencyNode dependencyNodeFlutterError2 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1]);
                if (dependencyNodeFlutterError2 != null) {
                    DependencyNode dependencyNode10 = this.IsEnabledMessage;
                    int i4 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].ColorUtils();
                    dependencyNode10.WakelockPlusApi.add(dependencyNodeFlutterError2);
                    dependencyNode10.IsEnabledMessage = i4;
                    dependencyNodeFlutterError2.IsEnabledMessageCompanion.add(dependencyNode10);
                }
                this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion = true;
                this.IsEnabledMessage.ColorUtilsCompanion = true;
                return;
            }
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].WakelockPlusApi != null) {
                DependencyNode dependencyNodeFlutterError3 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0]);
                if (dependencyNodeFlutterError3 != null) {
                    DependencyNode dependencyNode11 = this.WakelockPlusApiCompanioncodec2;
                    int iColorUtils6 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].ColorUtils();
                    dependencyNode11.WakelockPlusApi.add(dependencyNodeFlutterError3);
                    dependencyNode11.IsEnabledMessage = iColorUtils6;
                    dependencyNodeFlutterError3.IsEnabledMessageCompanion.add(dependencyNode11);
                    DependencyNode dependencyNode12 = this.IsEnabledMessage;
                    DependencyNode dependencyNode13 = this.WakelockPlusApiCompanioncodec2;
                    int i5 = this.FlutterError.ArtificialStackFrames;
                    dependencyNode12.WakelockPlusApi.add(dependencyNode13);
                    dependencyNode12.IsEnabledMessage = i5;
                    dependencyNode13.IsEnabledMessageCompanion.add(dependencyNode12);
                    return;
                }
                return;
            }
            if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].WakelockPlusApi != null) {
                DependencyNode dependencyNodeFlutterError4 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1]);
                if (dependencyNodeFlutterError4 != null) {
                    DependencyNode dependencyNode14 = this.IsEnabledMessage;
                    int i6 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].ColorUtils();
                    dependencyNode14.WakelockPlusApi.add(dependencyNodeFlutterError4);
                    dependencyNode14.IsEnabledMessage = i6;
                    dependencyNodeFlutterError4.IsEnabledMessageCompanion.add(dependencyNode14);
                    DependencyNode dependencyNode15 = this.WakelockPlusApiCompanioncodec2;
                    DependencyNode dependencyNode16 = this.IsEnabledMessage;
                    int i7 = -this.FlutterError.ArtificialStackFrames;
                    dependencyNode15.WakelockPlusApi.add(dependencyNode16);
                    dependencyNode15.IsEnabledMessage = i7;
                    dependencyNode16.IsEnabledMessageCompanion.add(dependencyNode15);
                    return;
                }
                return;
            }
            if ((this.WakelockPlusApiCodec instanceof Helper) || this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler == null || this.WakelockPlusApiCodec.IsEnabledMessage(ConstraintAnchor.Type.CENTER).WakelockPlusApi != null) {
                return;
            }
            DependencyNode dependencyNode17 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2;
            DependencyNode dependencyNode18 = this.WakelockPlusApiCompanioncodec2;
            int iWakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda1();
            dependencyNode18.WakelockPlusApi.add(dependencyNode17);
            dependencyNode18.IsEnabledMessage = iWakelockPlusApiCompanionExternalSyntheticLambda1;
            dependencyNode17.IsEnabledMessageCompanion.add(dependencyNode18);
            DependencyNode dependencyNode19 = this.IsEnabledMessage;
            DependencyNode dependencyNode20 = this.WakelockPlusApiCompanioncodec2;
            int i8 = this.FlutterError.ArtificialStackFrames;
            dependencyNode19.WakelockPlusApi.add(dependencyNode20);
            dependencyNode19.IsEnabledMessage = i8;
            dependencyNode20.IsEnabledMessageCompanion.add(dependencyNode19);
            return;
        }
        if (this.ColorUtils == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i9 = this.WakelockPlusApiCodec.INotificationSideChannel;
            if (i9 == 2) {
                ConstraintWidget constraintWidget5 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler;
                if (constraintWidget5 != null) {
                    DimensionDependency dimensionDependency3 = constraintWidget5.MediaBrowserCompatMediaBrowserImplBase4.FlutterError;
                    this.FlutterError.WakelockPlusApi.add(dimensionDependency3);
                    dimensionDependency3.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.FlutterError.ColorUtilsCompanion = true;
                    this.FlutterError.IsEnabledMessageCompanion.add(this.WakelockPlusApiCompanioncodec2);
                    this.FlutterError.IsEnabledMessageCompanion.add(this.IsEnabledMessage);
                }
            } else if (i9 == 3) {
                if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceStubProxy == 3) {
                    this.WakelockPlusApiCompanioncodec2.WakelockPlusApiCodec = this;
                    this.IsEnabledMessage.WakelockPlusApiCodec = this;
                    this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2.WakelockPlusApiCodec = this;
                    this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.WakelockPlusApiCodec = this;
                    this.FlutterError.WakelockPlusApiCodec = this;
                    if (this.WakelockPlusApiCodec.WakelockPlusApiCompanioncodec2()) {
                        this.FlutterError.WakelockPlusApi.add(this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError);
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.IsEnabledMessageCompanion.add(this.FlutterError);
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApiCodec = this;
                        this.FlutterError.WakelockPlusApi.add(this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2);
                        this.FlutterError.WakelockPlusApi.add(this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage);
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion.add(this.FlutterError);
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.IsEnabledMessageCompanion.add(this.FlutterError);
                    } else if (this.WakelockPlusApiCodec.ArtificialStackFrames()) {
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApi.add(this.FlutterError);
                        this.FlutterError.IsEnabledMessageCompanion.add(this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError);
                    } else {
                        this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError.WakelockPlusApi.add(this.FlutterError);
                    }
                } else {
                    DimensionDependency dimensionDependency4 = this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.FlutterError;
                    this.FlutterError.WakelockPlusApi.add(dimensionDependency4);
                    dimensionDependency4.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.WakelockPlusApiCodec.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.IsEnabledMessageCompanion.add(this.FlutterError);
                    this.FlutterError.ColorUtilsCompanion = true;
                    this.FlutterError.IsEnabledMessageCompanion.add(this.WakelockPlusApiCompanioncodec2);
                    this.FlutterError.IsEnabledMessageCompanion.add(this.IsEnabledMessage);
                    this.WakelockPlusApiCompanioncodec2.WakelockPlusApi.add(this.FlutterError);
                    this.IsEnabledMessage.WakelockPlusApi.add(this.FlutterError);
                }
            }
        }
        if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].WakelockPlusApi != null && this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].WakelockPlusApi != null) {
            if (this.WakelockPlusApiCodec.ArtificialStackFrames()) {
                this.WakelockPlusApiCompanioncodec2.IsEnabledMessage = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].ColorUtils();
                this.IsEnabledMessage.IsEnabledMessage = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].ColorUtils();
                return;
            }
            DependencyNode dependencyNodeFlutterError5 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0]);
            DependencyNode dependencyNodeFlutterError6 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1]);
            dependencyNodeFlutterError5.IsEnabledMessageCompanion.add(this);
            if (dependencyNodeFlutterError5.Messages_gKt) {
                ToggleMessage();
            }
            dependencyNodeFlutterError6.IsEnabledMessageCompanion.add(this);
            if (dependencyNodeFlutterError6.Messages_gKt) {
                ToggleMessage();
            }
            this.Messages_gKt = WidgetRun.RunType.CENTER;
            return;
        }
        if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].WakelockPlusApi != null) {
            DependencyNode dependencyNodeFlutterError7 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0]);
            if (dependencyNodeFlutterError7 != null) {
                DependencyNode dependencyNode21 = this.WakelockPlusApiCompanioncodec2;
                int iColorUtils7 = this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[0].ColorUtils();
                dependencyNode21.WakelockPlusApi.add(dependencyNodeFlutterError7);
                dependencyNode21.IsEnabledMessage = iColorUtils7;
                dependencyNodeFlutterError7.IsEnabledMessageCompanion.add(dependencyNode21);
                IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2, 1, this.FlutterError);
                return;
            }
            return;
        }
        if (this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].WakelockPlusApi != null) {
            DependencyNode dependencyNodeFlutterError8 = FlutterError(this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1]);
            if (dependencyNodeFlutterError8 != null) {
                DependencyNode dependencyNode22 = this.IsEnabledMessage;
                int i10 = -this.WakelockPlusApiCodec.ITrustedWebActivityServiceDefault[1].ColorUtils();
                dependencyNode22.WakelockPlusApi.add(dependencyNodeFlutterError8);
                dependencyNode22.IsEnabledMessage = i10;
                dependencyNodeFlutterError8.IsEnabledMessageCompanion.add(dependencyNode22);
                IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, this.IsEnabledMessage, -1, this.FlutterError);
                return;
            }
            return;
        }
        if ((this.WakelockPlusApiCodec instanceof Helper) || this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler == null) {
            return;
        }
        DependencyNode dependencyNode23 = this.WakelockPlusApiCodec.MediaBrowserCompatCallbackHandler.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2;
        DependencyNode dependencyNode24 = this.WakelockPlusApiCompanioncodec2;
        int iWakelockPlusApiCompanionExternalSyntheticLambda12 = this.WakelockPlusApiCodec.WakelockPlusApiCompanionExternalSyntheticLambda1();
        dependencyNode24.WakelockPlusApi.add(dependencyNode23);
        dependencyNode24.IsEnabledMessage = iWakelockPlusApiCompanionExternalSyntheticLambda12;
        dependencyNode23.IsEnabledMessageCompanion.add(dependencyNode24);
        IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2, 1, this.FlutterError);
    }

    private static void ColorUtilsCompanion(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 == 1) {
                    iArr[0] = i6;
                    iArr[1] = (int) ((i6 * f) + 0.5f);
                    return;
                }
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:293:0x02ef  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ToggleMessage() {
        /*
            Method dump skipped, instruction units count: 1113
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun.ToggleMessage():void");
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanioncodec2.Messages_gKt) {
            this.WakelockPlusApiCodec.WakelockPlusApiCompanion(this.WakelockPlusApiCompanioncodec2.ArtificialStackFrames);
        }
    }
}
