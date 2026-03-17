package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Flow extends VirtualLayout {
    private ConstraintWidget[] IMediaSessionStubProxy;
    public int MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = -1;
    public int MediaBrowserCompatSubscriptionCallback = -1;
    public int ColorUtils = -1;
    public int IsEnabledMessageCompanion = -1;
    public int MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = -1;
    public int MediaBrowserCompatSubscription = -1;
    public float MediaBrowserCompatMediaBrowserImplBase2 = 0.5f;
    public float MediaBrowserCompatSearchResultReceiver = 0.5f;
    public float FlutterError = 0.5f;
    public float IsEnabledMessage = 0.5f;
    public float MediaBrowserCompatMediaBrowserServiceCallbackImpl = 0.5f;
    public float MediaBrowserCompatMediaItem = 0.5f;
    public int MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = 0;
    public int MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 = 0;
    public int MediaBrowserCompatMediaBrowserImplBase6 = 2;
    public int MediaBrowserCompatServiceBinderWrapper = 2;
    public int MediaDescriptionCompat1 = 0;
    public int MediaBrowserCompatMediaItem1 = -1;
    public int MediaBrowserCompatSearchCallback = 0;
    private ArrayList<WidgetsList> IMediaControllerCallback_Parcel = new ArrayList<>();
    private ConstraintWidget[] IMediaControllerCallback = null;
    private ConstraintWidget[] IMediaControllerCallbackDefault = null;
    private int[] IMediaSessionDefault = null;
    private int IMediaSessionStub = 0;

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtilsCompanion(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        super.ColorUtilsCompanion(constraintWidget, map);
        Flow flow = (Flow) constraintWidget;
        this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1 = flow.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
        this.MediaBrowserCompatSubscriptionCallback = flow.MediaBrowserCompatSubscriptionCallback;
        this.ColorUtils = flow.ColorUtils;
        this.IsEnabledMessageCompanion = flow.IsEnabledMessageCompanion;
        this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = flow.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection;
        this.MediaBrowserCompatSubscription = flow.MediaBrowserCompatSubscription;
        this.MediaBrowserCompatMediaBrowserImplBase2 = flow.MediaBrowserCompatMediaBrowserImplBase2;
        this.MediaBrowserCompatSearchResultReceiver = flow.MediaBrowserCompatSearchResultReceiver;
        this.FlutterError = flow.FlutterError;
        this.IsEnabledMessage = flow.IsEnabledMessage;
        this.MediaBrowserCompatMediaBrowserServiceCallbackImpl = flow.MediaBrowserCompatMediaBrowserServiceCallbackImpl;
        this.MediaBrowserCompatMediaItem = flow.MediaBrowserCompatMediaItem;
        this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 = flow.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
        this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 = flow.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
        this.MediaBrowserCompatMediaBrowserImplBase6 = flow.MediaBrowserCompatMediaBrowserImplBase6;
        this.MediaBrowserCompatServiceBinderWrapper = flow.MediaBrowserCompatServiceBinderWrapper;
        this.MediaDescriptionCompat1 = flow.MediaDescriptionCompat1;
        this.MediaBrowserCompatMediaItem1 = flow.MediaBrowserCompatMediaItem1;
        this.MediaBrowserCompatSearchCallback = flow.MediaBrowserCompatSearchCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int ColorUtilsCompanion(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.INotificationSideChannel == 0) {
                return 0;
            }
            if (constraintWidget.INotificationSideChannel == 2) {
                int i2 = (int) (constraintWidget.RemoteActionCompatParcelizer * i);
                if (i2 != (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217)) {
                    constraintWidget.AudioAttributesImplApi26Parcelizer = true;
                    IsEnabledMessageCompanion(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i2, constraintWidget.ITrustedWebActivityService[1], constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0);
                }
                return i2;
            }
            if (constraintWidget.INotificationSideChannel != 1) {
                if (constraintWidget.INotificationSideChannel == 3) {
                    return (int) (((constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.IEngagementSignalsCallback : 0) * constraintWidget.ICustomTabsCallbackStub) + 0.5f);
                }
            } else {
                if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    return 0;
                }
                return constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
            }
        }
        if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            return 0;
        }
        return constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int ColorUtils(ConstraintWidget constraintWidget, int i) {
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (constraintWidget.ITrustedWebActivityServiceStubProxy == 0) {
                return 0;
            }
            if (constraintWidget.ITrustedWebActivityServiceStubProxy == 2) {
                int i2 = (int) (constraintWidget.INotificationSideChannel_Parcel * i);
                if (i2 != (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback)) {
                    constraintWidget.AudioAttributesImplApi26Parcelizer = true;
                    IsEnabledMessageCompanion(constraintWidget, constraintWidget.ITrustedWebActivityService[0], constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi217 : 0, ConstraintWidget.DimensionBehaviour.FIXED, i2);
                }
                return i2;
            }
            if (constraintWidget.ITrustedWebActivityServiceStubProxy != 1) {
                if (constraintWidget.ITrustedWebActivityServiceStubProxy == 3) {
                    return (int) (((constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? constraintWidget.MediaBrowserCompatMediaBrowserImplApi217 : 0) * constraintWidget.ICustomTabsCallbackStub) + 0.5f);
                }
            } else {
                if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                    return 0;
                }
                return constraintWidget.IEngagementSignalsCallback;
            }
        }
        if (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            return 0;
        }
        return constraintWidget.IEngagementSignalsCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x0220 -> B:169:0x0222). Please report as a decompilation issue!!! */
    @Override // androidx.constraintlayout.solver.widgets.VirtualLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(int r34, int r35, int r36, int r37) {
        /*
            Method dump skipped, instruction units count: 1465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Flow.IsEnabledMessage(int, int, int, int):void");
    }

    class WidgetsList {
        private int ArtificialStackFrames;
        private ConstraintAnchor CoroutineDebuggingKt;
        private ConstraintAnchor ICustomTabsCallbackDefault;
        private ConstraintAnchor Messages_gKt;
        int ToggleMessage;
        private ConstraintAnchor WakelockPlusApiCodec;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private int WakelockPlusApiCompanionExternalSyntheticLambda1;
        private int WakelockPlusApiCompanioncodec2;
        private int _BOUNDARY;
        ConstraintWidget FlutterError = null;
        int IsEnabledMessageCompanion = 0;
        int WakelockPlusApi = 0;
        int ColorUtils = 0;
        int ToggleMessageCompanion = 0;
        int IsEnabledMessage = 0;
        int ColorUtilsCompanion = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            this._BOUNDARY = 0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
            this.WakelockPlusApiCompanioncodec2 = 0;
            this.ArtificialStackFrames = 0;
            this.ToggleMessage = i;
            this.WakelockPlusApiCodec = constraintAnchor;
            this.ICustomTabsCallbackDefault = constraintAnchor2;
            this.CoroutineDebuggingKt = constraintAnchor3;
            this.Messages_gKt = constraintAnchor4;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Flow.this.IMediaControllerCallbackStubProxy;
            this._BOUNDARY = Flow.this.RatingCompatStyle;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Flow.this.IMediaControllerCallbackStub;
            this.WakelockPlusApiCompanioncodec2 = Flow.this.RatingCompatApi19Impl;
            this.ArtificialStackFrames = i2;
        }

        public final void IsEnabledMessage(ConstraintWidget constraintWidget) {
            if (this.ToggleMessage == 0) {
                int iColorUtilsCompanion = Flow.this.ColorUtilsCompanion(constraintWidget, this.ArtificialStackFrames);
                if (constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.ColorUtilsCompanion++;
                    iColorUtilsCompanion = 0;
                }
                this.WakelockPlusApi += iColorUtilsCompanion + (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? Flow.this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 : 0);
                int iColorUtils = Flow.this.ColorUtils(constraintWidget, this.ArtificialStackFrames);
                if (this.FlutterError == null || this.IsEnabledMessageCompanion < iColorUtils) {
                    this.FlutterError = constraintWidget;
                    this.IsEnabledMessageCompanion = iColorUtils;
                    this.ColorUtils = iColorUtils;
                }
            } else {
                int iColorUtilsCompanion2 = Flow.this.ColorUtilsCompanion(constraintWidget, this.ArtificialStackFrames);
                int iColorUtils2 = Flow.this.ColorUtils(constraintWidget, this.ArtificialStackFrames);
                if (constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.ColorUtilsCompanion++;
                    iColorUtils2 = 0;
                }
                this.ColorUtils += iColorUtils2 + (constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8 ? Flow.this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21 : 0);
                if (this.FlutterError == null || this.IsEnabledMessageCompanion < iColorUtilsCompanion2) {
                    this.FlutterError = constraintWidget;
                    this.IsEnabledMessageCompanion = iColorUtilsCompanion2;
                    this.WakelockPlusApi = iColorUtilsCompanion2;
                }
            }
            this.IsEnabledMessage++;
        }

        /* JADX WARN: Removed duplicated region for block: B:184:0x037e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessageCompanion(boolean r17, int r18, boolean r19) {
            /*
                Method dump skipped, instruction units count: 902
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Flow.WidgetsList.IsEnabledMessageCompanion(boolean, int, boolean):void");
        }

        public final void ColorUtils(int i) {
            int i2 = this.ColorUtilsCompanion;
            if (i2 == 0) {
                return;
            }
            int i3 = this.IsEnabledMessage;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3; i5++) {
                if (this.ToggleMessageCompanion + i5 >= Flow.this.IMediaSessionStub) {
                    break;
                }
                ConstraintWidget constraintWidget = Flow.this.IMediaSessionStubProxy[this.ToggleMessageCompanion + i5];
                if (this.ToggleMessage == 0) {
                    if (constraintWidget != null && constraintWidget.ITrustedWebActivityService[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.INotificationSideChannel == 0) {
                        Flow.this.IsEnabledMessageCompanion(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.ITrustedWebActivityService[1], constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.IEngagementSignalsCallback);
                    }
                } else if (constraintWidget != null && constraintWidget.ITrustedWebActivityService[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.ITrustedWebActivityServiceStubProxy == 0) {
                    Flow.this.IsEnabledMessageCompanion(constraintWidget, constraintWidget.ITrustedWebActivityService[0], constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget.MediaBrowserCompatMediaBrowserImplApi217, ConstraintWidget.DimensionBehaviour.FIXED, i4);
                }
            }
            this.WakelockPlusApi = 0;
            this.ColorUtils = 0;
            this.FlutterError = null;
            this.IsEnabledMessageCompanion = 0;
            int i6 = this.IsEnabledMessage;
            for (int i7 = 0; i7 < i6; i7++) {
                if (this.ToggleMessageCompanion + i7 >= Flow.this.IMediaSessionStub) {
                    return;
                }
                ConstraintWidget constraintWidget2 = Flow.this.IMediaSessionStubProxy[this.ToggleMessageCompanion + i7];
                if (this.ToggleMessage != 0) {
                    int iColorUtilsCompanion = Flow.this.ColorUtilsCompanion(constraintWidget2, this.ArtificialStackFrames);
                    int iColorUtils = Flow.this.ColorUtils(constraintWidget2, this.ArtificialStackFrames);
                    int i8 = Flow.this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
                    if (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                        i8 = 0;
                    }
                    this.ColorUtils += iColorUtils + i8;
                    if (this.FlutterError == null || this.IsEnabledMessageCompanion < iColorUtilsCompanion) {
                        this.FlutterError = constraintWidget2;
                        this.IsEnabledMessageCompanion = iColorUtilsCompanion;
                        this.WakelockPlusApi = iColorUtilsCompanion;
                    }
                } else {
                    int i9 = constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8 ? 0 : constraintWidget2.MediaBrowserCompatMediaBrowserImplApi217;
                    int i10 = Flow.this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                    if (constraintWidget2.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
                        i10 = 0;
                    }
                    this.WakelockPlusApi += i9 + i10;
                    int iColorUtils2 = Flow.this.ColorUtils(constraintWidget2, this.ArtificialStackFrames);
                    if (this.FlutterError == null || this.IsEnabledMessageCompanion < iColorUtils2) {
                        this.FlutterError = constraintWidget2;
                        this.IsEnabledMessageCompanion = iColorUtils2;
                        this.ColorUtils = iColorUtils2;
                    }
                }
            }
        }

        public final void IsEnabledMessageCompanion(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.ToggleMessage = i;
            this.WakelockPlusApiCodec = constraintAnchor;
            this.ICustomTabsCallbackDefault = constraintAnchor2;
            this.CoroutineDebuggingKt = constraintAnchor3;
            this.Messages_gKt = constraintAnchor4;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
            this._BOUNDARY = i3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
            this.WakelockPlusApiCompanioncodec2 = i5;
            this.ArtificialStackFrames = i6;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void ColorUtils(LinearSystem linearSystem, boolean z) {
        ConstraintWidget constraintWidget;
        super.ColorUtils(linearSystem, z);
        boolean z2 = this.MediaBrowserCompatCallbackHandler != null ? ((ConstraintWidgetContainer) this.MediaBrowserCompatCallbackHandler).MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2 : false;
        int i = this.MediaDescriptionCompat1;
        if (i != 0) {
            if (i == 1) {
                int size = this.IMediaControllerCallback_Parcel.size();
                int i2 = 0;
                while (i2 < size) {
                    this.IMediaControllerCallback_Parcel.get(i2).IsEnabledMessageCompanion(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2 && this.IMediaSessionDefault != null && this.IMediaControllerCallbackDefault != null && this.IMediaControllerCallback != null) {
                for (int i3 = 0; i3 < this.IMediaSessionStub; i3++) {
                    this.IMediaSessionStubProxy[i3].CoroutineDebuggingKt();
                }
                int[] iArr = this.IMediaSessionDefault;
                int i4 = iArr[0];
                int i5 = iArr[1];
                ConstraintWidget constraintWidget2 = null;
                for (int i6 = 0; i6 < i4; i6++) {
                    ConstraintWidget constraintWidget3 = this.IMediaControllerCallbackDefault[z2 ? (i4 - i6) - 1 : i6];
                    if (constraintWidget3 != null && constraintWidget3.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                        if (i6 == 0) {
                            constraintWidget3.IsEnabledMessage(constraintWidget3.ITrustedWebActivityCallbackStubProxy, this.ITrustedWebActivityCallbackStubProxy, this.IMediaControllerCallbackStubProxy);
                            constraintWidget3.IEngagementSignalsCallback_Parcel = this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
                            constraintWidget3.IPostMessageServiceDefault = this.MediaBrowserCompatMediaBrowserImplBase2;
                        }
                        if (i6 == i4 - 1) {
                            constraintWidget3.IsEnabledMessage(constraintWidget3.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, this.IMediaControllerCallbackStub);
                        }
                        if (i6 > 0) {
                            constraintWidget3.IsEnabledMessage(constraintWidget3.ITrustedWebActivityCallbackStubProxy, constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2);
                            constraintWidget2.IsEnabledMessage(constraintWidget2.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, constraintWidget3.ITrustedWebActivityCallbackStubProxy, 0);
                        }
                        constraintWidget2 = constraintWidget3;
                    }
                }
                for (int i7 = 0; i7 < i5; i7++) {
                    ConstraintWidget constraintWidget4 = this.IMediaControllerCallback[i7];
                    if (constraintWidget4 != null && constraintWidget4.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                        if (i7 == 0) {
                            constraintWidget4.IsEnabledMessage(constraintWidget4.MediaBrowserCompatMediaBrowserImpl, this.MediaBrowserCompatMediaBrowserImpl, this.RatingCompatStyle);
                            constraintWidget4.MediaBrowserCompatItemCallbackItemCallbackApi23 = this.MediaBrowserCompatSubscriptionCallback;
                            constraintWidget4.MediaBrowserCompatMediaBrowserImplApi21 = this.MediaBrowserCompatSearchResultReceiver;
                        }
                        if (i7 == i5 - 1) {
                            constraintWidget4.IsEnabledMessage(constraintWidget4.ArtificialStackFrames, this.ArtificialStackFrames, this.RatingCompatApi19Impl);
                        }
                        if (i7 > 0) {
                            constraintWidget4.IsEnabledMessage(constraintWidget4.MediaBrowserCompatMediaBrowserImpl, constraintWidget2.ArtificialStackFrames, this.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21);
                            constraintWidget2.IsEnabledMessage(constraintWidget2.ArtificialStackFrames, constraintWidget4.MediaBrowserCompatMediaBrowserImpl, 0);
                        }
                        constraintWidget2 = constraintWidget4;
                    }
                }
                for (int i8 = 0; i8 < i4; i8++) {
                    for (int i9 = 0; i9 < i5; i9++) {
                        int i10 = (i9 * i4) + i8;
                        if (this.MediaBrowserCompatSearchCallback == 1) {
                            i10 = (i8 * i5) + i9;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.IMediaSessionStubProxy;
                        if (i10 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i10]) != null && constraintWidget.MediaBrowserCompatMediaBrowserImplApi214 != 8) {
                            ConstraintWidget constraintWidget5 = this.IMediaControllerCallbackDefault[i8];
                            ConstraintWidget constraintWidget6 = this.IMediaControllerCallback[i9];
                            if (constraintWidget != constraintWidget5) {
                                constraintWidget.IsEnabledMessage(constraintWidget.ITrustedWebActivityCallbackStubProxy, constraintWidget5.ITrustedWebActivityCallbackStubProxy, 0);
                                constraintWidget.IsEnabledMessage(constraintWidget.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, constraintWidget5.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 0);
                            }
                            if (constraintWidget != constraintWidget6) {
                                constraintWidget.IsEnabledMessage(constraintWidget.MediaBrowserCompatMediaBrowserImpl, constraintWidget6.MediaBrowserCompatMediaBrowserImpl, 0);
                                constraintWidget.IsEnabledMessage(constraintWidget.ArtificialStackFrames, constraintWidget6.ArtificialStackFrames, 0);
                            }
                        }
                    }
                }
            }
        } else if (this.IMediaControllerCallback_Parcel.size() > 0) {
            this.IMediaControllerCallback_Parcel.get(0).IsEnabledMessageCompanion(z2, 0, true);
        }
        this.MediaDescriptionCompatApi21Impl = false;
    }
}
