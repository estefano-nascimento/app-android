package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static float ColorUtilsCompanion = 0.5f;
    protected ConstraintWidget[] AudioAttributesCompatParcelizer;
    protected int AudioAttributesImplApi21Parcelizer;
    int AudioAttributesImplBaseParcelizer;
    private int ColorUtils;
    boolean CoroutineDebuggingKt;
    private boolean[] FlutterError;
    public ConstraintAnchor ICustomTabsCallback;
    public float ICustomTabsCallbackStub;
    public Object ICustomTabsCallbackStubProxy;
    public String ICustomTabsCallback_Parcel;
    protected int ICustomTabsService;
    int ICustomTabsServiceDefault;
    int ICustomTabsServiceStub;
    int ICustomTabsServiceStubProxy;
    int ICustomTabsService_Parcel;
    public int IEngagementSignalsCallback;
    boolean IEngagementSignalsCallbackDefault;
    boolean IEngagementSignalsCallbackStubProxy;
    public int IEngagementSignalsCallback_Parcel;
    ConstraintWidget IPostMessageService;
    public float IPostMessageServiceDefault;
    public boolean IPostMessageServiceStub;
    public boolean IPostMessageServiceStubProxy;
    boolean ITrustedWebActivityCallback;
    boolean ITrustedWebActivityCallback_Parcel;
    public DimensionBehaviour[] ITrustedWebActivityService;
    public ConstraintAnchor[] ITrustedWebActivityServiceDefault;
    protected ConstraintWidget[] ITrustedWebActivityServiceStub;
    protected int IconCompatParcelizer;
    protected int MediaBrowserCompatApi21Impl;
    public ConstraintWidget MediaBrowserCompatCallbackHandler;
    int MediaBrowserCompatConnectionCallback;
    boolean MediaBrowserCompatCustomActionResultReceiver;
    public int MediaBrowserCompatItemCallbackItemCallbackApi23;
    boolean MediaBrowserCompatItemReceiver;
    public float MediaBrowserCompatMediaBrowserImplApi21;
    boolean MediaBrowserCompatMediaBrowserImplApi211;
    boolean MediaBrowserCompatMediaBrowserImplApi212;
    public float[] MediaBrowserCompatMediaBrowserImplApi213;
    public int MediaBrowserCompatMediaBrowserImplApi214;
    ConstraintWidget MediaBrowserCompatMediaBrowserImplApi215;
    public int MediaBrowserCompatMediaBrowserImplApi217;
    protected int MediaBrowserCompatMediaBrowserImplApi26;
    protected int MediaBrowserCompatMediaBrowserImplBase1;
    private String MediaBrowserCompatMediaBrowserImplBase2;
    public int MediaBrowserCompatMediaBrowserImplBase3;
    public ChainRun MediaBrowserCompatMediaBrowserImplBase5;
    public ChainRun Messages_gKt;
    public int ToggleMessage;
    public int WakelockPlusApiCodec;
    public boolean WakelockPlusApiCompanion;
    protected ArrayList<ConstraintAnchor> WakelockPlusApiCompanioncodec2;
    protected int write;
    public boolean MediaBrowserCompatMediaBrowserImplApi23 = false;
    public WidgetRun[] MediaBrowserCompatMediaBrowserImplBase = new WidgetRun[2];
    public HorizontalWidgetRun ToggleMessageCompanion = null;
    public VerticalWidgetRun MediaBrowserCompatMediaBrowserImplBase4 = null;
    public boolean[] WakelockPlusApiCompanionExternalSyntheticLambda0 = {true, true};
    boolean MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = false;
    public boolean AudioAttributesImplApi26Parcelizer = true;
    private boolean IsEnabledMessageCompanion = false;
    private boolean IsEnabledMessage = true;
    private boolean MediaBrowserCompatMediaBrowserImplBase6 = false;
    private boolean MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = false;
    public int IEngagementSignalsCallbackStub = -1;
    public int MediaBrowserCompatMediaBrowserImplApi216 = -1;
    public int INotificationSideChannel = 0;
    public int ITrustedWebActivityServiceStubProxy = 0;
    public int[] MediaBrowserCompatItemCallback = new int[2];
    public int INotificationSideChannelStubProxy = 0;
    public int ITrustedWebActivityService_Parcel = 0;
    public float RemoteActionCompatParcelizer = 1.0f;
    public int read = 0;
    public int INotificationSideChannelDefault = 0;
    public float INotificationSideChannel_Parcel = 1.0f;
    int MediaBrowserCompatCustomActionCallback = -1;
    float MediaBrowserCompat = 1.0f;
    public int[] INotificationSideChannelStub = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float _CREATION = 0.0f;
    public boolean WakelockPlusApi = false;
    public boolean ITrustedWebActivityCallbackDefault = false;
    public int IPostMessageService_Parcel = 0;
    public int ITrustedWebActivityCallbackStub = 0;
    public ConstraintAnchor ITrustedWebActivityCallbackStubProxy = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
    public ConstraintAnchor MediaBrowserCompatMediaBrowserImpl = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
    public ConstraintAnchor MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
    public ConstraintAnchor ArtificialStackFrames = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
    public ConstraintAnchor WakelockPlusApiCompanionExternalSyntheticLambda1 = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
    ConstraintAnchor _BOUNDARY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
    ConstraintAnchor ICustomTabsCallbackDefault = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public final void ICustomTabsCallback() {
        this.MediaBrowserCompatMediaBrowserImplBase6 = false;
        this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = false;
        int size = this.WakelockPlusApiCompanioncodec2.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = this.WakelockPlusApiCompanioncodec2.get(i);
            constraintAnchor.FlutterError = false;
            constraintAnchor.ColorUtils = 0;
        }
    }

    public final boolean FlutterError(int i) {
        if (i == 0) {
            return (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi != null ? 1 : 0) + (this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null ? 1 : 0) < 2;
        }
        return ((this.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi != null ? 1 : 0) + (this.ArtificialStackFrames.WakelockPlusApi != null ? 1 : 0)) + (this.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApi != null ? 1 : 0) < 2;
    }

    protected final void FlutterError(int i, boolean z) {
        this.FlutterError[i] = z;
    }

    public void ICustomTabsCallbackDefault() {
        this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion();
        this.MediaBrowserCompatMediaBrowserImpl.ColorUtilsCompanion();
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtilsCompanion();
        this.ArtificialStackFrames.ColorUtilsCompanion();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
        this._BOUNDARY.ColorUtilsCompanion();
        this.ICustomTabsCallbackDefault.ColorUtilsCompanion();
        this.ICustomTabsCallback.ColorUtilsCompanion();
        this.MediaBrowserCompatCallbackHandler = null;
        this._CREATION = 0.0f;
        this.MediaBrowserCompatMediaBrowserImplApi217 = 0;
        this.IEngagementSignalsCallback = 0;
        this.ICustomTabsCallbackStub = 0.0f;
        this.ICustomTabsService = -1;
        this.MediaBrowserCompatMediaBrowserImplApi26 = 0;
        this.MediaBrowserCompatMediaBrowserImplBase1 = 0;
        this.AudioAttributesImplApi21Parcelizer = 0;
        this.MediaBrowserCompatApi21Impl = 0;
        this.WakelockPlusApiCodec = 0;
        this.write = 0;
        this.IconCompatParcelizer = 0;
        float f = ColorUtilsCompanion;
        this.IPostMessageServiceDefault = f;
        this.MediaBrowserCompatMediaBrowserImplApi21 = f;
        this.ITrustedWebActivityService[0] = DimensionBehaviour.FIXED;
        this.ITrustedWebActivityService[1] = DimensionBehaviour.FIXED;
        this.ICustomTabsCallbackStubProxy = null;
        this.ColorUtils = 0;
        this.MediaBrowserCompatMediaBrowserImplApi214 = 0;
        this.MediaBrowserCompatMediaBrowserImplBase2 = null;
        this.ITrustedWebActivityCallback = false;
        this.MediaBrowserCompatMediaBrowserImplApi212 = false;
        this.IEngagementSignalsCallback_Parcel = 0;
        this.MediaBrowserCompatItemCallbackItemCallbackApi23 = 0;
        this.IEngagementSignalsCallbackStubProxy = false;
        this.MediaBrowserCompatItemReceiver = false;
        float[] fArr = this.MediaBrowserCompatMediaBrowserImplApi213;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.IEngagementSignalsCallbackStub = -1;
        this.MediaBrowserCompatMediaBrowserImplApi216 = -1;
        int[] iArr = this.INotificationSideChannelStub;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.INotificationSideChannel = 0;
        this.ITrustedWebActivityServiceStubProxy = 0;
        this.RemoteActionCompatParcelizer = 1.0f;
        this.INotificationSideChannel_Parcel = 1.0f;
        this.ITrustedWebActivityService_Parcel = Integer.MAX_VALUE;
        this.INotificationSideChannelDefault = Integer.MAX_VALUE;
        this.INotificationSideChannelStubProxy = 0;
        this.read = 0;
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = false;
        this.MediaBrowserCompatCustomActionCallback = -1;
        this.MediaBrowserCompat = 1.0f;
        this.IEngagementSignalsCallbackDefault = false;
        boolean[] zArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        zArr[0] = true;
        zArr[1] = true;
        this.ITrustedWebActivityCallbackDefault = false;
        boolean[] zArr2 = this.FlutterError;
        zArr2[0] = false;
        zArr2[1] = false;
        this.AudioAttributesImplApi26Parcelizer = true;
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.ICustomTabsCallback = constraintAnchor;
        this.ITrustedWebActivityServiceDefault = new ConstraintAnchor[]{this.ITrustedWebActivityCallbackStubProxy, this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, this.MediaBrowserCompatMediaBrowserImpl, this.ArtificialStackFrames, this.WakelockPlusApiCompanionExternalSyntheticLambda1, constraintAnchor};
        this.WakelockPlusApiCompanioncodec2 = new ArrayList<>();
        this.FlutterError = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.ITrustedWebActivityService = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.MediaBrowserCompatCallbackHandler = null;
        this.MediaBrowserCompatMediaBrowserImplApi217 = 0;
        this.IEngagementSignalsCallback = 0;
        this.ICustomTabsCallbackStub = 0.0f;
        this.ICustomTabsService = -1;
        this.MediaBrowserCompatMediaBrowserImplApi26 = 0;
        this.MediaBrowserCompatMediaBrowserImplBase1 = 0;
        this.MediaBrowserCompatConnectionCallback = 0;
        this.AudioAttributesImplBaseParcelizer = 0;
        this.AudioAttributesImplApi21Parcelizer = 0;
        this.MediaBrowserCompatApi21Impl = 0;
        this.WakelockPlusApiCodec = 0;
        float f = ColorUtilsCompanion;
        this.IPostMessageServiceDefault = f;
        this.MediaBrowserCompatMediaBrowserImplApi21 = f;
        this.ColorUtils = 0;
        this.MediaBrowserCompatMediaBrowserImplApi214 = 0;
        this.ICustomTabsCallback_Parcel = null;
        this.MediaBrowserCompatMediaBrowserImplBase2 = null;
        this.IEngagementSignalsCallbackDefault = false;
        this.IEngagementSignalsCallback_Parcel = 0;
        this.MediaBrowserCompatItemCallbackItemCallbackApi23 = 0;
        this.MediaBrowserCompatMediaBrowserImplApi213 = new float[]{-1.0f, -1.0f};
        this.ITrustedWebActivityServiceStub = new ConstraintWidget[]{null, null};
        this.AudioAttributesCompatParcelizer = new ConstraintWidget[]{null, null};
        this.IPostMessageService = null;
        this.MediaBrowserCompatMediaBrowserImplApi215 = null;
        this.ToggleMessage = -1;
        this.MediaBrowserCompatMediaBrowserImplBase3 = -1;
        this.WakelockPlusApiCompanioncodec2.add(this.ITrustedWebActivityCallbackStubProxy);
        this.WakelockPlusApiCompanioncodec2.add(this.MediaBrowserCompatMediaBrowserImpl);
        this.WakelockPlusApiCompanioncodec2.add(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        this.WakelockPlusApiCompanioncodec2.add(this.ArtificialStackFrames);
        this.WakelockPlusApiCompanioncodec2.add(this._BOUNDARY);
        this.WakelockPlusApiCompanioncodec2.add(this.ICustomTabsCallbackDefault);
        this.WakelockPlusApiCompanioncodec2.add(this.ICustomTabsCallback);
        this.WakelockPlusApiCompanioncodec2.add(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    public final void Messages_gKt() {
        if (this.ToggleMessageCompanion == null) {
            this.ToggleMessageCompanion = new HorizontalWidgetRun(this);
        }
        if (this.MediaBrowserCompatMediaBrowserImplBase4 == null) {
            this.MediaBrowserCompatMediaBrowserImplBase4 = new VerticalWidgetRun(this);
        }
    }

    public void IsEnabledMessage(Cache cache) {
        ConstraintAnchor constraintAnchor = this.ITrustedWebActivityCallbackStubProxy;
        SolverVariable solverVariable = constraintAnchor.Messages_gKt;
        if (solverVariable == null) {
            constraintAnchor.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable.ColorUtils();
        }
        ConstraintAnchor constraintAnchor2 = this.MediaBrowserCompatMediaBrowserImpl;
        SolverVariable solverVariable2 = constraintAnchor2.Messages_gKt;
        if (solverVariable2 == null) {
            constraintAnchor2.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable2.ColorUtils();
        }
        ConstraintAnchor constraintAnchor3 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        SolverVariable solverVariable3 = constraintAnchor3.Messages_gKt;
        if (solverVariable3 == null) {
            constraintAnchor3.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable3.ColorUtils();
        }
        ConstraintAnchor constraintAnchor4 = this.ArtificialStackFrames;
        SolverVariable solverVariable4 = constraintAnchor4.Messages_gKt;
        if (solverVariable4 == null) {
            constraintAnchor4.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable4.ColorUtils();
        }
        ConstraintAnchor constraintAnchor5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        SolverVariable solverVariable5 = constraintAnchor5.Messages_gKt;
        if (solverVariable5 == null) {
            constraintAnchor5.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable5.ColorUtils();
        }
        ConstraintAnchor constraintAnchor6 = this.ICustomTabsCallback;
        SolverVariable solverVariable6 = constraintAnchor6.Messages_gKt;
        if (solverVariable6 == null) {
            constraintAnchor6.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable6.ColorUtils();
        }
        ConstraintAnchor constraintAnchor7 = this._BOUNDARY;
        SolverVariable solverVariable7 = constraintAnchor7.Messages_gKt;
        if (solverVariable7 == null) {
            constraintAnchor7.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable7.ColorUtils();
        }
        ConstraintAnchor constraintAnchor8 = this.ICustomTabsCallbackDefault;
        SolverVariable solverVariable8 = constraintAnchor8.Messages_gKt;
        if (solverVariable8 == null) {
            constraintAnchor8.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
        } else {
            solverVariable8.ColorUtils();
        }
    }

    public final void IsEnabledMessageCompanion(LinearSystem linearSystem) {
        linearSystem.IsEnabledMessageCompanion(this.ITrustedWebActivityCallbackStubProxy);
        linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImpl);
        linearSystem.IsEnabledMessageCompanion(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        linearSystem.IsEnabledMessageCompanion(this.ArtificialStackFrames);
        if (this.WakelockPlusApiCodec > 0) {
            linearSystem.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        String string2 = "";
        if (this.MediaBrowserCompatMediaBrowserImplBase2 != null) {
            StringBuilder sb2 = new StringBuilder("type: ");
            sb2.append(this.MediaBrowserCompatMediaBrowserImplBase2);
            sb2.append(" ");
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        if (this.ICustomTabsCallback_Parcel != null) {
            StringBuilder sb3 = new StringBuilder("id: ");
            sb3.append(this.ICustomTabsCallback_Parcel);
            sb3.append(" ");
            string2 = sb3.toString();
        }
        sb.append(string2);
        sb.append("(");
        sb.append(this.MediaBrowserCompatMediaBrowserImplApi26);
        sb.append(", ");
        sb.append(this.MediaBrowserCompatMediaBrowserImplBase1);
        sb.append(") - (");
        sb.append(this.MediaBrowserCompatMediaBrowserImplApi217);
        sb.append(" x ");
        sb.append(this.IEngagementSignalsCallback);
        sb.append(")");
        return sb.toString();
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda1() {
        ConstraintWidget constraintWidget = this.MediaBrowserCompatCallbackHandler;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.MediaBrowserCompatMediaBrowserImplApi26 : ((ConstraintWidgetContainer) constraintWidget).MediaBrowserCompatSearchResultReceiver + this.MediaBrowserCompatMediaBrowserImplApi26;
    }

    public final int WakelockPlusApiCompanionExternalSyntheticLambda0() {
        ConstraintWidget constraintWidget = this.MediaBrowserCompatCallbackHandler;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.MediaBrowserCompatMediaBrowserImplBase1 : ((ConstraintWidgetContainer) constraintWidget).MediaBrowserCompatSubscriptionCallback + this.MediaBrowserCompatMediaBrowserImplBase1;
    }

    public final int WakelockPlusApiCodec() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1() + this.MediaBrowserCompatMediaBrowserImplApi217;
    }

    public final int WakelockPlusApi() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0() + this.IEngagementSignalsCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0082 A[PHI: r0
      0x0082: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:44:0x0082, B:34:0x007b, B:22:0x004d, B:24:0x0053, B:26:0x005f, B:28:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0082 -> B:38:0x0083). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L8c
            int r1 = r9.length()
            if (r1 == 0) goto L8c
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = -1
            r4 = 0
            r5 = 1
            if (r2 <= 0) goto L35
            int r6 = r1 + (-1)
            if (r2 >= r6) goto L35
            java.lang.String r6 = r9.substring(r4, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L2a
            r3 = r4
            goto L33
        L2a:
            java.lang.String r4 = "H"
            boolean r4 = r6.equalsIgnoreCase(r4)
            if (r4 == 0) goto L33
            r3 = r5
        L33:
            int r4 = r2 + 1
        L35:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L73
            int r1 = r1 - r5
            if (r2 >= r1) goto L73
            java.lang.String r1 = r9.substring(r4, r2)
            int r2 = r2 + r5
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L82
            int r2 = r9.length()
            if (r2 <= 0) goto L82
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L82
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L82
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L82
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L82
            if (r3 != r5) goto L6d
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch: java.lang.NumberFormatException -> L82
            goto L83
        L6d:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch: java.lang.NumberFormatException -> L82
            goto L83
        L73:
            java.lang.String r9 = r9.substring(r4)
            int r1 = r9.length()
            if (r1 <= 0) goto L82
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L82
            goto L83
        L82:
            r9 = r0
        L83:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8b
            r8.ICustomTabsCallbackStub = r9
            r8.ICustomTabsService = r3
        L8b:
            return
        L8c:
            r8.ICustomTabsCallbackStub = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.ColorUtils(java.lang.String):void");
    }

    void FlutterError(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        boolean z;
        if (type == ConstraintAnchor.Type.CENTER) {
            if (type2 == ConstraintAnchor.Type.CENTER) {
                ConstraintAnchor constraintAnchorIsEnabledMessage = IsEnabledMessage(ConstraintAnchor.Type.LEFT);
                ConstraintAnchor constraintAnchorIsEnabledMessage2 = IsEnabledMessage(ConstraintAnchor.Type.RIGHT);
                ConstraintAnchor constraintAnchorIsEnabledMessage3 = IsEnabledMessage(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorIsEnabledMessage4 = IsEnabledMessage(ConstraintAnchor.Type.BOTTOM);
                boolean z2 = true;
                if ((constraintAnchorIsEnabledMessage == null || constraintAnchorIsEnabledMessage.WakelockPlusApi == null) && (constraintAnchorIsEnabledMessage2 == null || constraintAnchorIsEnabledMessage2.WakelockPlusApi == null)) {
                    FlutterError(ConstraintAnchor.Type.LEFT, constraintWidget, ConstraintAnchor.Type.LEFT, 0);
                    FlutterError(ConstraintAnchor.Type.RIGHT, constraintWidget, ConstraintAnchor.Type.RIGHT, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((constraintAnchorIsEnabledMessage3 == null || constraintAnchorIsEnabledMessage3.WakelockPlusApi == null) && (constraintAnchorIsEnabledMessage4 == null || constraintAnchorIsEnabledMessage4.WakelockPlusApi == null)) {
                    FlutterError(ConstraintAnchor.Type.TOP, constraintWidget, ConstraintAnchor.Type.TOP, 0);
                    FlutterError(ConstraintAnchor.Type.BOTTOM, constraintWidget, ConstraintAnchor.Type.BOTTOM, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    IsEnabledMessage(ConstraintAnchor.Type.CENTER).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.CENTER), 0, -1, false);
                    return;
                } else if (z) {
                    IsEnabledMessage(ConstraintAnchor.Type.CENTER_X).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.CENTER_X), 0, -1, false);
                    return;
                } else {
                    if (z2) {
                        IsEnabledMessage(ConstraintAnchor.Type.CENTER_Y).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.CENTER_Y), 0, -1, false);
                        return;
                    }
                    return;
                }
            }
            if (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT) {
                FlutterError(ConstraintAnchor.Type.LEFT, constraintWidget, type2, 0);
                FlutterError(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                IsEnabledMessage(ConstraintAnchor.Type.CENTER).FlutterError(constraintWidget.IsEnabledMessage(type2), 0, -1, false);
                return;
            } else {
                if (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM) {
                    FlutterError(ConstraintAnchor.Type.TOP, constraintWidget, type2, 0);
                    FlutterError(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    IsEnabledMessage(ConstraintAnchor.Type.CENTER).FlutterError(constraintWidget.IsEnabledMessage(type2), 0, -1, false);
                    return;
                }
                return;
            }
        }
        if (type == ConstraintAnchor.Type.CENTER_X && (type2 == ConstraintAnchor.Type.LEFT || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorIsEnabledMessage5 = IsEnabledMessage(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor constraintAnchorIsEnabledMessage6 = constraintWidget.IsEnabledMessage(type2);
            ConstraintAnchor constraintAnchorIsEnabledMessage7 = IsEnabledMessage(ConstraintAnchor.Type.RIGHT);
            constraintAnchorIsEnabledMessage5.FlutterError(constraintAnchorIsEnabledMessage6, 0, -1, false);
            constraintAnchorIsEnabledMessage7.FlutterError(constraintAnchorIsEnabledMessage6, 0, -1, false);
            IsEnabledMessage(ConstraintAnchor.Type.CENTER_X).FlutterError(constraintAnchorIsEnabledMessage6, 0, -1, false);
            return;
        }
        if (type == ConstraintAnchor.Type.CENTER_Y && (type2 == ConstraintAnchor.Type.TOP || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorIsEnabledMessage8 = constraintWidget.IsEnabledMessage(type2);
            IsEnabledMessage(ConstraintAnchor.Type.TOP).FlutterError(constraintAnchorIsEnabledMessage8, 0, -1, false);
            IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).FlutterError(constraintAnchorIsEnabledMessage8, 0, -1, false);
            IsEnabledMessage(ConstraintAnchor.Type.CENTER_Y).FlutterError(constraintAnchorIsEnabledMessage8, 0, -1, false);
            return;
        }
        if (type != ConstraintAnchor.Type.CENTER_X || type2 != ConstraintAnchor.Type.CENTER_X) {
            if (type != ConstraintAnchor.Type.CENTER_Y || type2 != ConstraintAnchor.Type.CENTER_Y) {
                ConstraintAnchor constraintAnchorIsEnabledMessage9 = IsEnabledMessage(type);
                ConstraintAnchor constraintAnchorIsEnabledMessage10 = constraintWidget.IsEnabledMessage(type2);
                if (constraintAnchorIsEnabledMessage9.FlutterError(constraintAnchorIsEnabledMessage10)) {
                    if (type == ConstraintAnchor.Type.BASELINE) {
                        ConstraintAnchor constraintAnchorIsEnabledMessage11 = IsEnabledMessage(ConstraintAnchor.Type.TOP);
                        ConstraintAnchor constraintAnchorIsEnabledMessage12 = IsEnabledMessage(ConstraintAnchor.Type.BOTTOM);
                        if (constraintAnchorIsEnabledMessage11 != null) {
                            constraintAnchorIsEnabledMessage11.ColorUtilsCompanion();
                        }
                        if (constraintAnchorIsEnabledMessage12 != null) {
                            constraintAnchorIsEnabledMessage12.ColorUtilsCompanion();
                        }
                        i = 0;
                    } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                        ConstraintAnchor constraintAnchorIsEnabledMessage13 = IsEnabledMessage(ConstraintAnchor.Type.BASELINE);
                        if (constraintAnchorIsEnabledMessage13 != null) {
                            constraintAnchorIsEnabledMessage13.ColorUtilsCompanion();
                        }
                        ConstraintAnchor constraintAnchorIsEnabledMessage14 = IsEnabledMessage(ConstraintAnchor.Type.CENTER);
                        if (constraintAnchorIsEnabledMessage14.WakelockPlusApi != constraintAnchorIsEnabledMessage10) {
                            constraintAnchorIsEnabledMessage14.ColorUtilsCompanion();
                        }
                        ConstraintAnchor constraintAnchorIsEnabledMessageCompanion = IsEnabledMessage(type).IsEnabledMessageCompanion();
                        ConstraintAnchor constraintAnchorIsEnabledMessage15 = IsEnabledMessage(ConstraintAnchor.Type.CENTER_Y);
                        if (constraintAnchorIsEnabledMessage15.WakelockPlusApi != null) {
                            constraintAnchorIsEnabledMessageCompanion.ColorUtilsCompanion();
                            constraintAnchorIsEnabledMessage15.ColorUtilsCompanion();
                        }
                    } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor constraintAnchorIsEnabledMessage16 = IsEnabledMessage(ConstraintAnchor.Type.CENTER);
                        if (constraintAnchorIsEnabledMessage16.WakelockPlusApi != constraintAnchorIsEnabledMessage10) {
                            constraintAnchorIsEnabledMessage16.ColorUtilsCompanion();
                        }
                        ConstraintAnchor constraintAnchorIsEnabledMessageCompanion2 = IsEnabledMessage(type).IsEnabledMessageCompanion();
                        ConstraintAnchor constraintAnchorIsEnabledMessage17 = IsEnabledMessage(ConstraintAnchor.Type.CENTER_X);
                        if (constraintAnchorIsEnabledMessage17.WakelockPlusApi != null) {
                            constraintAnchorIsEnabledMessageCompanion2.ColorUtilsCompanion();
                            constraintAnchorIsEnabledMessage17.ColorUtilsCompanion();
                        }
                    }
                    constraintAnchorIsEnabledMessage9.FlutterError(constraintAnchorIsEnabledMessage10, i, -1, false);
                    return;
                }
                return;
            }
            IsEnabledMessage(ConstraintAnchor.Type.TOP).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.TOP), 0, -1, false);
            IsEnabledMessage(ConstraintAnchor.Type.BOTTOM).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.BOTTOM), 0, -1, false);
            IsEnabledMessage(ConstraintAnchor.Type.CENTER_Y).FlutterError(constraintWidget.IsEnabledMessage(type2), 0, -1, false);
            return;
        }
        IsEnabledMessage(ConstraintAnchor.Type.LEFT).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.LEFT), 0, -1, false);
        IsEnabledMessage(ConstraintAnchor.Type.RIGHT).FlutterError(constraintWidget.IsEnabledMessage(ConstraintAnchor.Type.RIGHT), 0, -1, false);
        IsEnabledMessage(ConstraintAnchor.Type.CENTER_X).FlutterError(constraintWidget.IsEnabledMessage(type2), 0, -1, false);
    }

    public ConstraintAnchor IsEnabledMessage(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.ColorUtils[type.ordinal()]) {
            case 1:
                return this.ITrustedWebActivityCallbackStubProxy;
            case 2:
                return this.MediaBrowserCompatMediaBrowserImpl;
            case 3:
                return this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
            case 4:
                return this.ArtificialStackFrames;
            case 5:
                return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            case 6:
                return this.ICustomTabsCallback;
            case 7:
                return this._BOUNDARY;
            case 8:
                return this.ICustomTabsCallbackDefault;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public final boolean ArtificialStackFrames() {
        if (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == null || this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi.WakelockPlusApi != this.ITrustedWebActivityCallbackStubProxy) {
            return this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi != null && this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi.WakelockPlusApi == this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        }
        return true;
    }

    public final ConstraintWidget IsEnabledMessage(int i) {
        if (i == 0) {
            if (this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi == null) {
                return null;
            }
            ConstraintAnchor constraintAnchor = this.ITrustedWebActivityCallbackStubProxy.WakelockPlusApi.WakelockPlusApi;
            ConstraintAnchor constraintAnchor2 = this.ITrustedWebActivityCallbackStubProxy;
            if (constraintAnchor == constraintAnchor2) {
                return constraintAnchor2.WakelockPlusApi.WakelockPlusApiCompanion;
            }
            return null;
        }
        if (i != 1 || this.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi == null) {
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi.WakelockPlusApi;
        ConstraintAnchor constraintAnchor4 = this.MediaBrowserCompatMediaBrowserImpl;
        if (constraintAnchor3 == constraintAnchor4) {
            return constraintAnchor4.WakelockPlusApi.WakelockPlusApiCompanion;
        }
        return null;
    }

    public final ConstraintWidget IsEnabledMessageCompanion(int i) {
        if (i == 0) {
            if (this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi == null) {
                return null;
            }
            ConstraintAnchor constraintAnchor = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.WakelockPlusApi.WakelockPlusApi;
            ConstraintAnchor constraintAnchor2 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
            if (constraintAnchor == constraintAnchor2) {
                return constraintAnchor2.WakelockPlusApi.WakelockPlusApiCompanion;
            }
            return null;
        }
        if (i != 1 || this.ArtificialStackFrames.WakelockPlusApi == null) {
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.ArtificialStackFrames.WakelockPlusApi.WakelockPlusApi;
        ConstraintAnchor constraintAnchor4 = this.ArtificialStackFrames;
        if (constraintAnchor3 == constraintAnchor4) {
            return constraintAnchor4.WakelockPlusApi.WakelockPlusApiCompanion;
        }
        return null;
    }

    public final boolean WakelockPlusApiCompanioncodec2() {
        if (this.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi == null || this.MediaBrowserCompatMediaBrowserImpl.WakelockPlusApi.WakelockPlusApi != this.MediaBrowserCompatMediaBrowserImpl) {
            return this.ArtificialStackFrames.WakelockPlusApi != null && this.ArtificialStackFrames.WakelockPlusApi.WakelockPlusApi == this.ArtificialStackFrames;
        }
        return true;
    }

    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
        int i2 = i * 2;
        if (this.ITrustedWebActivityServiceDefault[i2].WakelockPlusApi != null) {
            ConstraintAnchor constraintAnchor = this.ITrustedWebActivityServiceDefault[i2].WakelockPlusApi.WakelockPlusApi;
            ConstraintAnchor[] constraintAnchorArr = this.ITrustedWebActivityServiceDefault;
            if (constraintAnchor != constraintAnchorArr[i2]) {
                int i3 = i2 + 1;
                if (constraintAnchorArr[i3].WakelockPlusApi != null && this.ITrustedWebActivityServiceDefault[i3].WakelockPlusApi.WakelockPlusApi == this.ITrustedWebActivityServiceDefault[i3]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x05bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x06d7  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v6, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r50v0, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtils(androidx.constraintlayout.solver.LinearSystem r51, boolean r52) {
        /*
            Method dump skipped, instruction units count: 1911
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.ColorUtils(androidx.constraintlayout.solver.LinearSystem, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x050f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:370:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(androidx.constraintlayout.solver.LinearSystem r37, boolean r38, boolean r39, boolean r40, boolean r41, androidx.constraintlayout.solver.SolverVariable r42, androidx.constraintlayout.solver.SolverVariable r43, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r44, boolean r45, androidx.constraintlayout.solver.widgets.ConstraintAnchor r46, androidx.constraintlayout.solver.widgets.ConstraintAnchor r47, int r48, int r49, int r50, int r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56, boolean r57, int r58, int r59, int r60, int r61, float r62, boolean r63) {
        /*
            Method dump skipped, instruction units count: 1361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.ColorUtilsCompanion(androidx.constraintlayout.solver.LinearSystem, boolean, boolean, boolean, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.ConstraintWidget$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            ColorUtils = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtils[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public void ColorUtilsCompanion(boolean z) {
        int i;
        int i2;
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int iIsEnabledMessage = LinearSystem.IsEnabledMessage(this.ITrustedWebActivityCallbackStubProxy);
        int iIsEnabledMessage2 = LinearSystem.IsEnabledMessage(this.MediaBrowserCompatMediaBrowserImpl);
        int iIsEnabledMessage3 = LinearSystem.IsEnabledMessage(this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
        int iIsEnabledMessage4 = LinearSystem.IsEnabledMessage(this.ArtificialStackFrames);
        if (z && (horizontalWidgetRun = this.ToggleMessageCompanion) != null && horizontalWidgetRun.WakelockPlusApiCompanioncodec2.Messages_gKt && this.ToggleMessageCompanion.IsEnabledMessage.Messages_gKt) {
            iIsEnabledMessage = this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
            iIsEnabledMessage3 = this.ToggleMessageCompanion.IsEnabledMessage.ArtificialStackFrames;
        }
        if (z && (verticalWidgetRun = this.MediaBrowserCompatMediaBrowserImplBase4) != null && verticalWidgetRun.WakelockPlusApiCompanioncodec2.Messages_gKt && this.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.Messages_gKt) {
            iIsEnabledMessage2 = this.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
            iIsEnabledMessage4 = this.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.ArtificialStackFrames;
        }
        if (iIsEnabledMessage3 - iIsEnabledMessage < 0 || iIsEnabledMessage4 - iIsEnabledMessage2 < 0 || iIsEnabledMessage == Integer.MIN_VALUE || iIsEnabledMessage == Integer.MAX_VALUE || iIsEnabledMessage2 == Integer.MIN_VALUE || iIsEnabledMessage2 == Integer.MAX_VALUE || iIsEnabledMessage3 == Integer.MIN_VALUE || iIsEnabledMessage3 == Integer.MAX_VALUE || iIsEnabledMessage4 == Integer.MIN_VALUE || iIsEnabledMessage4 == Integer.MAX_VALUE) {
            iIsEnabledMessage = 0;
            iIsEnabledMessage2 = 0;
            iIsEnabledMessage3 = 0;
            iIsEnabledMessage4 = 0;
        }
        int i3 = iIsEnabledMessage3 - iIsEnabledMessage;
        int i4 = iIsEnabledMessage4 - iIsEnabledMessage2;
        this.MediaBrowserCompatMediaBrowserImplApi26 = iIsEnabledMessage;
        this.MediaBrowserCompatMediaBrowserImplBase1 = iIsEnabledMessage2;
        if (this.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            this.MediaBrowserCompatMediaBrowserImplApi217 = 0;
            this.IEngagementSignalsCallback = 0;
            return;
        }
        if (this.ITrustedWebActivityService[0] == DimensionBehaviour.FIXED && i3 < (i2 = this.MediaBrowserCompatMediaBrowserImplApi217)) {
            i3 = i2;
        }
        if (this.ITrustedWebActivityService[1] == DimensionBehaviour.FIXED && i4 < (i = this.IEngagementSignalsCallback)) {
            i4 = i;
        }
        this.MediaBrowserCompatMediaBrowserImplApi217 = i3;
        this.IEngagementSignalsCallback = i4;
        int i5 = this.IconCompatParcelizer;
        if (i4 < i5) {
            this.IEngagementSignalsCallback = i5;
        }
        int i6 = this.write;
        if (i3 < i6) {
            this.MediaBrowserCompatMediaBrowserImplApi217 = i6;
        }
    }

    public void ColorUtilsCompanion(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.IEngagementSignalsCallbackStub = constraintWidget.IEngagementSignalsCallbackStub;
        this.MediaBrowserCompatMediaBrowserImplApi216 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi216;
        this.INotificationSideChannel = constraintWidget.INotificationSideChannel;
        this.ITrustedWebActivityServiceStubProxy = constraintWidget.ITrustedWebActivityServiceStubProxy;
        int[] iArr = this.MediaBrowserCompatItemCallback;
        int[] iArr2 = constraintWidget.MediaBrowserCompatItemCallback;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.INotificationSideChannelStubProxy = constraintWidget.INotificationSideChannelStubProxy;
        this.ITrustedWebActivityService_Parcel = constraintWidget.ITrustedWebActivityService_Parcel;
        this.read = constraintWidget.read;
        this.INotificationSideChannelDefault = constraintWidget.INotificationSideChannelDefault;
        this.INotificationSideChannel_Parcel = constraintWidget.INotificationSideChannel_Parcel;
        this.IPostMessageServiceStub = constraintWidget.IPostMessageServiceStub;
        this.IPostMessageServiceStubProxy = constraintWidget.IPostMessageServiceStubProxy;
        this.MediaBrowserCompatCustomActionCallback = constraintWidget.MediaBrowserCompatCustomActionCallback;
        this.MediaBrowserCompat = constraintWidget.MediaBrowserCompat;
        int[] iArr3 = constraintWidget.INotificationSideChannelStub;
        this.INotificationSideChannelStub = Arrays.copyOf(iArr3, iArr3.length);
        this._CREATION = constraintWidget._CREATION;
        this.WakelockPlusApi = constraintWidget.WakelockPlusApi;
        this.WakelockPlusApiCompanion = constraintWidget.WakelockPlusApiCompanion;
        this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion();
        this.MediaBrowserCompatMediaBrowserImpl.ColorUtilsCompanion();
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtilsCompanion();
        this.ArtificialStackFrames.ColorUtilsCompanion();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
        this._BOUNDARY.ColorUtilsCompanion();
        this.ICustomTabsCallbackDefault.ColorUtilsCompanion();
        this.ICustomTabsCallback.ColorUtilsCompanion();
        this.ITrustedWebActivityService = (DimensionBehaviour[]) Arrays.copyOf(this.ITrustedWebActivityService, 2);
        this.MediaBrowserCompatCallbackHandler = this.MediaBrowserCompatCallbackHandler == null ? null : map.get(constraintWidget.MediaBrowserCompatCallbackHandler);
        this.MediaBrowserCompatMediaBrowserImplApi217 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi217;
        this.IEngagementSignalsCallback = constraintWidget.IEngagementSignalsCallback;
        this.ICustomTabsCallbackStub = constraintWidget.ICustomTabsCallbackStub;
        this.ICustomTabsService = constraintWidget.ICustomTabsService;
        this.MediaBrowserCompatMediaBrowserImplApi26 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi26;
        this.MediaBrowserCompatMediaBrowserImplBase1 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase1;
        this.MediaBrowserCompatConnectionCallback = constraintWidget.MediaBrowserCompatConnectionCallback;
        this.AudioAttributesImplBaseParcelizer = constraintWidget.AudioAttributesImplBaseParcelizer;
        this.AudioAttributesImplApi21Parcelizer = constraintWidget.AudioAttributesImplApi21Parcelizer;
        this.MediaBrowserCompatApi21Impl = constraintWidget.MediaBrowserCompatApi21Impl;
        this.WakelockPlusApiCodec = constraintWidget.WakelockPlusApiCodec;
        this.write = constraintWidget.write;
        this.IconCompatParcelizer = constraintWidget.IconCompatParcelizer;
        this.IPostMessageServiceDefault = constraintWidget.IPostMessageServiceDefault;
        this.MediaBrowserCompatMediaBrowserImplApi21 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi21;
        this.ICustomTabsCallbackStubProxy = constraintWidget.ICustomTabsCallbackStubProxy;
        this.ColorUtils = constraintWidget.ColorUtils;
        this.MediaBrowserCompatMediaBrowserImplApi214 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi214;
        this.ICustomTabsCallback_Parcel = constraintWidget.ICustomTabsCallback_Parcel;
        this.MediaBrowserCompatMediaBrowserImplBase2 = constraintWidget.MediaBrowserCompatMediaBrowserImplBase2;
        this.ICustomTabsServiceStub = constraintWidget.ICustomTabsServiceStub;
        this.ICustomTabsService_Parcel = constraintWidget.ICustomTabsService_Parcel;
        this.ICustomTabsServiceStubProxy = constraintWidget.ICustomTabsServiceStubProxy;
        this.ICustomTabsServiceDefault = constraintWidget.ICustomTabsServiceDefault;
        this.ITrustedWebActivityCallback_Parcel = constraintWidget.ITrustedWebActivityCallback_Parcel;
        this.MediaBrowserCompatCustomActionResultReceiver = constraintWidget.MediaBrowserCompatCustomActionResultReceiver;
        this.MediaBrowserCompatMediaBrowserImplApi211 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi211;
        this.CoroutineDebuggingKt = constraintWidget.CoroutineDebuggingKt;
        this.ITrustedWebActivityCallback = constraintWidget.ITrustedWebActivityCallback;
        this.MediaBrowserCompatMediaBrowserImplApi212 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi212;
        this.IEngagementSignalsCallback_Parcel = constraintWidget.IEngagementSignalsCallback_Parcel;
        this.MediaBrowserCompatItemCallbackItemCallbackApi23 = constraintWidget.MediaBrowserCompatItemCallbackItemCallbackApi23;
        this.IEngagementSignalsCallbackStubProxy = constraintWidget.IEngagementSignalsCallbackStubProxy;
        this.MediaBrowserCompatItemReceiver = constraintWidget.MediaBrowserCompatItemReceiver;
        float[] fArr = this.MediaBrowserCompatMediaBrowserImplApi213;
        float[] fArr2 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi213;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.ITrustedWebActivityServiceStub;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.ITrustedWebActivityServiceStub;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.AudioAttributesCompatParcelizer;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.AudioAttributesCompatParcelizer;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.IPostMessageService;
        this.IPostMessageService = constraintWidget2 == null ? null : map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.MediaBrowserCompatMediaBrowserImplApi215;
        this.MediaBrowserCompatMediaBrowserImplApi215 = constraintWidget3 != null ? map.get(constraintWidget3) : null;
    }

    public final void FlutterError(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.IsEnabledMessageCompanion(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            ColorUtils(linearSystem, (constraintWidgetContainer.MediaBrowserCompatSubscription & 64) == 64);
        }
        if (i == 0) {
            HashSet<ConstraintAnchor> hashSet2 = this.ITrustedWebActivityCallbackStubProxy.ColorUtilsCompanion;
            if (hashSet2 != null) {
                Iterator<ConstraintAnchor> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().WakelockPlusApiCompanion.FlutterError(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
            }
            HashSet<ConstraintAnchor> hashSet3 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.ColorUtilsCompanion;
            if (hashSet3 != null) {
                Iterator<ConstraintAnchor> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().WakelockPlusApiCompanion.FlutterError(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> hashSet4 = this.MediaBrowserCompatMediaBrowserImpl.ColorUtilsCompanion;
        if (hashSet4 != null) {
            Iterator<ConstraintAnchor> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().WakelockPlusApiCompanion.FlutterError(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> hashSet5 = this.ArtificialStackFrames.ColorUtilsCompanion;
        if (hashSet5 != null) {
            Iterator<ConstraintAnchor> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().WakelockPlusApiCompanion.FlutterError(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> hashSet6 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion;
        if (hashSet6 != null) {
            Iterator<ConstraintAnchor> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().WakelockPlusApiCompanion.FlutterError(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
    }

    public final void IsEnabledMessage(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.WakelockPlusApiCompanion == this) {
            FlutterError(constraintAnchor.ToggleMessage, constraintAnchor2.WakelockPlusApiCompanion, constraintAnchor2.ToggleMessage, i);
        }
    }

    public boolean ColorUtils() {
        return this.MediaBrowserCompatMediaBrowserImplBase6 || (this.ITrustedWebActivityCallbackStubProxy.FlutterError && this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21.FlutterError);
    }

    public boolean ColorUtilsCompanion() {
        return this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection || (this.MediaBrowserCompatMediaBrowserImpl.FlutterError && this.ArtificialStackFrames.FlutterError);
    }

    public final void CoroutineDebuggingKt() {
        ConstraintWidget constraintWidget = this.MediaBrowserCompatCallbackHandler;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
        }
        int size = this.WakelockPlusApiCompanioncodec2.size();
        for (int i = 0; i < size; i++) {
            this.WakelockPlusApiCompanioncodec2.get(i).ColorUtilsCompanion();
        }
    }

    public final void ColorUtils(int i) {
        if (this.WakelockPlusApi) {
            int i2 = i - this.WakelockPlusApiCodec;
            int i3 = this.IEngagementSignalsCallback;
            this.MediaBrowserCompatMediaBrowserImplBase1 = i2;
            ConstraintAnchor constraintAnchor = this.MediaBrowserCompatMediaBrowserImpl;
            constraintAnchor.ColorUtils = i2;
            constraintAnchor.FlutterError = true;
            ConstraintAnchor constraintAnchor2 = this.ArtificialStackFrames;
            constraintAnchor2.ColorUtils = i3 + i2;
            constraintAnchor2.FlutterError = true;
            ConstraintAnchor constraintAnchor3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            constraintAnchor3.ColorUtils = i;
            constraintAnchor3.FlutterError = true;
            this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = true;
        }
    }

    public final void ColorUtils(int i, int i2) {
        ConstraintAnchor constraintAnchor = this.ITrustedWebActivityCallbackStubProxy;
        constraintAnchor.ColorUtils = i;
        constraintAnchor.FlutterError = true;
        ConstraintAnchor constraintAnchor2 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
        constraintAnchor2.ColorUtils = i2;
        constraintAnchor2.FlutterError = true;
        this.MediaBrowserCompatMediaBrowserImplApi26 = i;
        this.MediaBrowserCompatMediaBrowserImplApi217 = i2 - i;
        this.MediaBrowserCompatMediaBrowserImplBase6 = true;
    }

    public final void _BOUNDARY() {
        ConstraintAnchor constraintAnchor = this.ITrustedWebActivityCallbackStubProxy;
        constraintAnchor.ColorUtils = 0;
        constraintAnchor.FlutterError = true;
        this.MediaBrowserCompatMediaBrowserImplApi26 = 0;
    }

    public final void _CREATION() {
        ConstraintAnchor constraintAnchor = this.MediaBrowserCompatMediaBrowserImpl;
        constraintAnchor.ColorUtils = 0;
        constraintAnchor.FlutterError = true;
        this.MediaBrowserCompatMediaBrowserImplBase1 = 0;
    }

    public final void FlutterError(int i, int i2) {
        ConstraintAnchor constraintAnchor = this.MediaBrowserCompatMediaBrowserImpl;
        constraintAnchor.ColorUtils = i;
        constraintAnchor.FlutterError = true;
        ConstraintAnchor constraintAnchor2 = this.ArtificialStackFrames;
        constraintAnchor2.ColorUtils = i2;
        constraintAnchor2.FlutterError = true;
        this.MediaBrowserCompatMediaBrowserImplBase1 = i;
        this.IEngagementSignalsCallback = i2 - i;
        if (this.WakelockPlusApi) {
            ConstraintAnchor constraintAnchor3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            constraintAnchor3.ColorUtils = i + this.WakelockPlusApiCodec;
            constraintAnchor3.FlutterError = true;
        }
        this.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection = true;
    }

    public void IsEnabledMessageCompanion(boolean z, boolean z2) {
        int i;
        int i2;
        boolean z3 = z & this.ToggleMessageCompanion.WakelockPlusApi;
        boolean z4 = z2 & this.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApi;
        int i3 = this.ToggleMessageCompanion.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
        int i4 = this.MediaBrowserCompatMediaBrowserImplBase4.WakelockPlusApiCompanioncodec2.ArtificialStackFrames;
        int i5 = this.ToggleMessageCompanion.IsEnabledMessage.ArtificialStackFrames;
        int i6 = this.MediaBrowserCompatMediaBrowserImplBase4.IsEnabledMessage.ArtificialStackFrames;
        if (i5 - i3 < 0 || i6 - i4 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        if (z3) {
            this.MediaBrowserCompatMediaBrowserImplApi26 = i3;
        }
        if (z4) {
            this.MediaBrowserCompatMediaBrowserImplBase1 = i4;
        }
        if (this.MediaBrowserCompatMediaBrowserImplApi214 == 8) {
            this.MediaBrowserCompatMediaBrowserImplApi217 = 0;
            this.IEngagementSignalsCallback = 0;
            return;
        }
        if (z3) {
            if (this.ITrustedWebActivityService[0] == DimensionBehaviour.FIXED && i7 < (i2 = this.MediaBrowserCompatMediaBrowserImplApi217)) {
                i7 = i2;
            }
            this.MediaBrowserCompatMediaBrowserImplApi217 = i7;
            int i9 = this.write;
            if (i7 < i9) {
                this.MediaBrowserCompatMediaBrowserImplApi217 = i9;
            }
        }
        if (z4) {
            if (this.ITrustedWebActivityService[1] == DimensionBehaviour.FIXED && i8 < (i = this.IEngagementSignalsCallback)) {
                i8 = i;
            }
            this.IEngagementSignalsCallback = i8;
            int i10 = this.IconCompatParcelizer;
            if (i8 < i10) {
                this.IEngagementSignalsCallback = i10;
            }
        }
    }

    public final void ToggleMessage(int i) {
        this.MediaBrowserCompatMediaBrowserImplBase1 = i;
    }

    public final void WakelockPlusApiCompanion(int i) {
        this.MediaBrowserCompatMediaBrowserImplApi26 = i;
    }

    public final void WakelockPlusApi(int i) {
        this.MediaBrowserCompatMediaBrowserImplApi217 = i;
        int i2 = this.write;
        if (i < i2) {
            this.MediaBrowserCompatMediaBrowserImplApi217 = i2;
        }
    }

    public final void IsEnabledMessageCompanion(int i, int i2) {
        this.MediaBrowserCompatMediaBrowserImplBase1 = i;
        int i3 = i2 - i;
        this.IEngagementSignalsCallback = i3;
        int i4 = this.IconCompatParcelizer;
        if (i3 < i4) {
            this.IEngagementSignalsCallback = i4;
        }
    }

    public final void ColorUtilsCompanion(int i, int i2) {
        this.MediaBrowserCompatMediaBrowserImplApi26 = i;
        this.MediaBrowserCompatMediaBrowserImplBase1 = i2;
    }

    public final void Messages_gKt(int i) {
        if (i < 0) {
            this.write = 0;
        } else {
            this.write = i;
        }
    }

    public final void ToggleMessageCompanion(int i) {
        if (i < 0) {
            this.IconCompatParcelizer = 0;
        } else {
            this.IconCompatParcelizer = i;
        }
    }

    public final void IsEnabledMessage(int i, int i2) {
        this.MediaBrowserCompatMediaBrowserImplApi26 = i;
        int i3 = i2 - i;
        this.MediaBrowserCompatMediaBrowserImplApi217 = i3;
        int i4 = this.write;
        if (i3 < i4) {
            this.MediaBrowserCompatMediaBrowserImplApi217 = i4;
        }
    }

    public final void ColorUtilsCompanion(int i) {
        this.IEngagementSignalsCallback = i;
        int i2 = this.IconCompatParcelizer;
        if (i < i2) {
            this.IEngagementSignalsCallback = i2;
        }
    }

    public final int v_() {
        return this.write;
    }

    public final int WakelockPlusApiCompanion() {
        return this.IconCompatParcelizer;
    }

    public final int u_() {
        return this.ICustomTabsService;
    }

    public boolean FlutterError() {
        return this.MediaBrowserCompatMediaBrowserImplApi214 != 8;
    }
}
