package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class LinearSystem {
    public static boolean ColorUtils = true;
    public static long ColorUtilsCompanion = 0;
    public static long FlutterError = 0;
    private static int ICustomTabsCallback = 1000;
    public static boolean IsEnabledMessage = false;
    public static boolean IsEnabledMessageCompanion = true;
    public static boolean Messages_gKt = true;
    public static Metrics ToggleMessage = null;
    public static boolean WakelockPlusApi = false;
    private Row ICustomTabsServiceDefault;
    public final Cache WakelockPlusApiCodec;
    ArrayRow[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Row _CREATION;
    public boolean ToggleMessageCompanion = false;
    int ArtificialStackFrames = 0;
    private HashMap<String, SolverVariable> ICustomTabsService_Parcel = null;
    private int _BOUNDARY = 32;
    private int ICustomTabsCallback_Parcel = 32;
    public boolean WakelockPlusApiCompanion = false;
    public boolean ICustomTabsCallbackDefault = false;
    private boolean[] CoroutineDebuggingKt = new boolean[32];
    int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    int WakelockPlusApiCompanioncodec2 = 0;
    private int ICustomTabsCallbackStubProxy = 32;
    private SolverVariable[] ICustomTabsCallbackStub = new SolverVariable[ICustomTabsCallback];
    private int ICustomTabsService = 0;

    interface Row {
        void ColorUtils(Row row);

        SolverVariable ColorUtilsCompanion();

        void ColorUtilsCompanion(SolverVariable solverVariable);

        SolverVariable FlutterError(boolean[] zArr);

        boolean FlutterError();

        void IsEnabledMessage();
    }

    class ValuesRow extends ArrayRow {
        public ValuesRow(Cache cache) {
            this.IsEnabledMessageCompanion = new SolverVariableValues(this, cache);
        }
    }

    public LinearSystem() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayRow[32];
        ToggleMessageCompanion();
        Cache cache = new Cache();
        this.WakelockPlusApiCodec = cache;
        this._CREATION = new PriorityGoalRow(cache);
        if (IsEnabledMessage) {
            this.ICustomTabsServiceDefault = new ValuesRow(cache);
        } else {
            this.ICustomTabsServiceDefault = new ArrayRow(cache);
        }
    }

    private void ToggleMessage() {
        int i = this._BOUNDARY * 2;
        this._BOUNDARY = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (ArrayRow[]) Arrays.copyOf(this.WakelockPlusApiCompanionExternalSyntheticLambda1, i);
        Cache cache = this.WakelockPlusApiCodec;
        cache.ColorUtils = (SolverVariable[]) Arrays.copyOf(cache.ColorUtils, this._BOUNDARY);
        int i2 = this._BOUNDARY;
        this.CoroutineDebuggingKt = new boolean[i2];
        this.ICustomTabsCallback_Parcel = i2;
        this.ICustomTabsCallbackStubProxy = i2;
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.IPostMessageServiceDefault++;
            Metrics metrics2 = ToggleMessage;
            metrics2._BOUNDARY = Math.max(metrics2._BOUNDARY, this._BOUNDARY);
            Metrics metrics3 = ToggleMessage;
            metrics3.WakelockPlusApiCompanioncodec2 = metrics3._BOUNDARY;
        }
    }

    private void ToggleMessageCompanion() {
        int i = 0;
        if (IsEnabledMessage) {
            while (i < this.WakelockPlusApiCompanioncodec2) {
                ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i];
                if (arrayRow != null) {
                    this.WakelockPlusApiCodec.ColorUtilsCompanion.IsEnabledMessageCompanion(arrayRow);
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1[i] = null;
                i++;
            }
            return;
        }
        while (i < this.WakelockPlusApiCompanioncodec2) {
            ArrayRow arrayRow2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i];
            if (arrayRow2 != null) {
                this.WakelockPlusApiCodec.IsEnabledMessageCompanion.IsEnabledMessageCompanion(arrayRow2);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1[i] = null;
            i++;
        }
    }

    public final void ColorUtils() {
        for (int i = 0; i < this.WakelockPlusApiCodec.ColorUtils.length; i++) {
            SolverVariable solverVariable = this.WakelockPlusApiCodec.ColorUtils[i];
            if (solverVariable != null) {
                solverVariable.ColorUtils();
            }
        }
        this.WakelockPlusApiCodec.FlutterError.IsEnabledMessage(this.ICustomTabsCallbackStub, this.ICustomTabsService);
        this.ICustomTabsService = 0;
        Arrays.fill(this.WakelockPlusApiCodec.ColorUtils, (Object) null);
        HashMap<String, SolverVariable> map = this.ICustomTabsService_Parcel;
        if (map != null) {
            map.clear();
        }
        this.ArtificialStackFrames = 0;
        this._CREATION.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        for (int i2 = 0; i2 < this.WakelockPlusApiCompanioncodec2; i2++) {
            ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i2];
            if (arrayRow != null) {
                arrayRow.ColorUtils = false;
            }
        }
        ToggleMessageCompanion();
        this.WakelockPlusApiCompanioncodec2 = 0;
        if (IsEnabledMessage) {
            this.ICustomTabsServiceDefault = new ValuesRow(this.WakelockPlusApiCodec);
        } else {
            this.ICustomTabsServiceDefault = new ArrayRow(this.WakelockPlusApiCodec);
        }
    }

    public final SolverVariable IsEnabledMessageCompanion(Object obj) {
        SolverVariable solverVariable = null;
        if (obj == null) {
            return null;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1 >= this.ICustomTabsCallback_Parcel) {
            ToggleMessage();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariable = constraintAnchor.Messages_gKt;
            if (solverVariable == null) {
                SolverVariable solverVariable2 = constraintAnchor.Messages_gKt;
                if (solverVariable2 == null) {
                    constraintAnchor.Messages_gKt = new SolverVariable(SolverVariable.Type.UNRESTRICTED);
                } else {
                    solverVariable2.ColorUtils();
                }
                solverVariable = constraintAnchor.Messages_gKt;
            }
            if (solverVariable.FlutterError == -1 || solverVariable.FlutterError > this.ArtificialStackFrames || this.WakelockPlusApiCodec.ColorUtils[solverVariable.FlutterError] == null) {
                if (solverVariable.FlutterError != -1) {
                    solverVariable.ColorUtils();
                }
                int i = this.ArtificialStackFrames + 1;
                this.ArtificialStackFrames = i;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
                solverVariable.FlutterError = i;
                solverVariable.WakelockPlusApiCompanionExternalSyntheticLambda1 = SolverVariable.Type.UNRESTRICTED;
                this.WakelockPlusApiCodec.ColorUtils[this.ArtificialStackFrames] = solverVariable;
            }
        }
        return solverVariable;
    }

    public final ArrayRow FlutterError() {
        ArrayRow arrayRowIsEnabledMessageCompanion;
        if (IsEnabledMessage) {
            arrayRowIsEnabledMessageCompanion = this.WakelockPlusApiCodec.ColorUtilsCompanion.IsEnabledMessageCompanion();
            if (arrayRowIsEnabledMessageCompanion == null) {
                arrayRowIsEnabledMessageCompanion = new ValuesRow(this.WakelockPlusApiCodec);
                FlutterError++;
            } else {
                arrayRowIsEnabledMessageCompanion.ColorUtilsCompanion = null;
                arrayRowIsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessage();
                arrayRowIsEnabledMessageCompanion.FlutterError = 0.0f;
                arrayRowIsEnabledMessageCompanion.IsEnabledMessage = false;
            }
        } else {
            arrayRowIsEnabledMessageCompanion = this.WakelockPlusApiCodec.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            if (arrayRowIsEnabledMessageCompanion == null) {
                arrayRowIsEnabledMessageCompanion = new ArrayRow(this.WakelockPlusApiCodec);
                ColorUtilsCompanion++;
            } else {
                arrayRowIsEnabledMessageCompanion.ColorUtilsCompanion = null;
                arrayRowIsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessage();
                arrayRowIsEnabledMessageCompanion.FlutterError = 0.0f;
                arrayRowIsEnabledMessageCompanion.IsEnabledMessage = false;
            }
        }
        SolverVariable.ColorUtilsCompanion();
        return arrayRowIsEnabledMessageCompanion;
    }

    public final SolverVariable ColorUtilsCompanion() {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.ICustomTabsService_Parcel++;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1 >= this.ICustomTabsCallback_Parcel) {
            ToggleMessage();
        }
        SolverVariable solverVariableIsEnabledMessage = IsEnabledMessage(SolverVariable.Type.SLACK);
        int i = this.ArtificialStackFrames + 1;
        this.ArtificialStackFrames = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
        solverVariableIsEnabledMessage.FlutterError = i;
        this.WakelockPlusApiCodec.ColorUtils[this.ArtificialStackFrames] = solverVariableIsEnabledMessage;
        return solverVariableIsEnabledMessage;
    }

    private SolverVariable Messages_gKt() {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.IsEnabledMessageCompanion++;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1 >= this.ICustomTabsCallback_Parcel) {
            ToggleMessage();
        }
        SolverVariable solverVariableIsEnabledMessage = IsEnabledMessage(SolverVariable.Type.SLACK);
        int i = this.ArtificialStackFrames + 1;
        this.ArtificialStackFrames = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
        solverVariableIsEnabledMessage.FlutterError = i;
        this.WakelockPlusApiCodec.ColorUtils[this.ArtificialStackFrames] = solverVariableIsEnabledMessage;
        return solverVariableIsEnabledMessage;
    }

    public final SolverVariable IsEnabledMessageCompanion(int i, String str) {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.FlutterError++;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 + 1 >= this.ICustomTabsCallback_Parcel) {
            ToggleMessage();
        }
        SolverVariable solverVariableIsEnabledMessage = IsEnabledMessage(SolverVariable.Type.ERROR);
        int i2 = this.ArtificialStackFrames + 1;
        this.ArtificialStackFrames = i2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0++;
        solverVariableIsEnabledMessage.FlutterError = i2;
        solverVariableIsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.WakelockPlusApiCodec.ColorUtils[this.ArtificialStackFrames] = solverVariableIsEnabledMessage;
        this._CREATION.ColorUtilsCompanion(solverVariableIsEnabledMessage);
        return solverVariableIsEnabledMessage;
    }

    private SolverVariable IsEnabledMessage(SolverVariable.Type type) {
        SolverVariable solverVariableIsEnabledMessageCompanion = this.WakelockPlusApiCodec.FlutterError.IsEnabledMessageCompanion();
        if (solverVariableIsEnabledMessageCompanion == null) {
            solverVariableIsEnabledMessageCompanion = new SolverVariable(type);
            solverVariableIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = type;
        } else {
            solverVariableIsEnabledMessageCompanion.ColorUtils();
            solverVariableIsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 = type;
        }
        int i = this.ICustomTabsService;
        int i2 = ICustomTabsCallback;
        if (i >= i2) {
            int i3 = i2 * 2;
            ICustomTabsCallback = i3;
            this.ICustomTabsCallbackStub = (SolverVariable[]) Arrays.copyOf(this.ICustomTabsCallbackStub, i3);
        }
        SolverVariable[] solverVariableArr = this.ICustomTabsCallbackStub;
        int i4 = this.ICustomTabsService;
        this.ICustomTabsService = i4 + 1;
        solverVariableArr[i4] = solverVariableIsEnabledMessageCompanion;
        return solverVariableIsEnabledMessageCompanion;
    }

    public static int IsEnabledMessage(Object obj) {
        SolverVariable solverVariable = ((ConstraintAnchor) obj).Messages_gKt;
        if (solverVariable != null) {
            return (int) (solverVariable.IsEnabledMessageCompanion + 0.5f);
        }
        return 0;
    }

    public final void IsEnabledMessageCompanion() throws Exception {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.ICustomTabsCallbackStub++;
        }
        if (this._CREATION.FlutterError()) {
            WakelockPlusApi();
            return;
        }
        if (this.WakelockPlusApiCompanion || this.ICustomTabsCallbackDefault) {
            Metrics metrics2 = ToggleMessage;
            if (metrics2 != null) {
                metrics2.Messages_gKt++;
            }
            for (int i = 0; i < this.WakelockPlusApiCompanioncodec2; i++) {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1[i].IsEnabledMessage) {
                    FlutterError(this._CREATION);
                    return;
                }
            }
            Metrics metrics3 = ToggleMessage;
            if (metrics3 != null) {
                metrics3.WakelockPlusApiCompanion++;
            }
            WakelockPlusApi();
            return;
        }
        FlutterError(this._CREATION);
    }

    private void FlutterError(Row row) throws Exception {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.ICustomTabsCallback_Parcel++;
            Metrics metrics2 = ToggleMessage;
            metrics2.ICustomTabsCallback = Math.max(metrics2.ICustomTabsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Metrics metrics3 = ToggleMessage;
            metrics3.ArtificialStackFrames = Math.max(metrics3.ArtificialStackFrames, this.WakelockPlusApiCompanioncodec2);
        }
        WakelockPlusApiCompanion();
        ColorUtils(row);
        WakelockPlusApi();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.constraintlayout.solver.ArrayRow r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            androidx.constraintlayout.solver.Metrics r0 = androidx.constraintlayout.solver.LinearSystem.ToggleMessage
            r1 = 1
            if (r0 == 0) goto L19
            long r3 = r0.IsEnabledMessage
            long r3 = r3 + r1
            r0.IsEnabledMessage = r3
            boolean r0 = r8.IsEnabledMessage
            if (r0 == 0) goto L19
            androidx.constraintlayout.solver.Metrics r0 = androidx.constraintlayout.solver.LinearSystem.ToggleMessage
            long r3 = r0.IEngagementSignalsCallback
            long r3 = r3 + r1
            r0.IEngagementSignalsCallback = r3
        L19:
            int r0 = r7.WakelockPlusApiCompanioncodec2
            r3 = 1
            int r0 = r0 + r3
            int r4 = r7.ICustomTabsCallbackStubProxy
            if (r0 >= r4) goto L28
            int r0 = r7.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r0 = r0 + r3
            int r4 = r7.ICustomTabsCallback_Parcel
            if (r0 < r4) goto L2b
        L28:
            r7.ToggleMessage()
        L2b:
            boolean r0 = r8.IsEnabledMessage
            if (r0 != 0) goto Lb2
            r8.IsEnabledMessageCompanion(r7)
            boolean r0 = r8.FlutterError()
            if (r0 == 0) goto L39
            return
        L39:
            float r0 = r8.FlutterError
            r4 = 0
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 >= 0) goto L4a
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = r0 * r4
            r8.FlutterError = r0
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r0 = r8.IsEnabledMessageCompanion
            r0.IsEnabledMessageCompanion()
        L4a:
            boolean r0 = r8.IsEnabledMessage(r7)
            if (r0 == 0) goto La8
            androidx.constraintlayout.solver.SolverVariable r0 = r7.Messages_gKt()
            r8.ColorUtilsCompanion = r0
            int r4 = r7.WakelockPlusApiCompanioncodec2
            r7.FlutterError(r8)
            int r5 = r7.WakelockPlusApiCompanioncodec2
            int r4 = r4 + r3
            if (r5 != r4) goto La8
            androidx.constraintlayout.solver.LinearSystem$Row r4 = r7.ICustomTabsServiceDefault
            r4.ColorUtils(r8)
            androidx.constraintlayout.solver.LinearSystem$Row r4 = r7.ICustomTabsServiceDefault
            r7.ColorUtils(r4)
            int r4 = r0.ColorUtils
            r5 = -1
            if (r4 != r5) goto La9
            androidx.constraintlayout.solver.SolverVariable r4 = r8.ColorUtilsCompanion
            if (r4 != r0) goto L86
            r4 = 0
            androidx.constraintlayout.solver.SolverVariable r0 = r8.ColorUtilsCompanion(r4, r0)
            if (r0 == 0) goto L86
            androidx.constraintlayout.solver.Metrics r4 = androidx.constraintlayout.solver.LinearSystem.ToggleMessage
            if (r4 == 0) goto L83
            long r5 = r4.IEngagementSignalsCallbackDefault
            long r5 = r5 + r1
            r4.IEngagementSignalsCallbackDefault = r5
        L83:
            r8.ColorUtils(r0)
        L86:
            boolean r0 = r8.IsEnabledMessage
            if (r0 != 0) goto L8f
            androidx.constraintlayout.solver.SolverVariable r0 = r8.ColorUtilsCompanion
            r0.ColorUtilsCompanion(r7, r8)
        L8f:
            boolean r0 = androidx.constraintlayout.solver.LinearSystem.IsEnabledMessage
            if (r0 == 0) goto L9b
            androidx.constraintlayout.solver.Cache r0 = r7.WakelockPlusApiCodec
            androidx.constraintlayout.solver.Pools$Pool<androidx.constraintlayout.solver.ArrayRow> r0 = r0.ColorUtilsCompanion
            r0.IsEnabledMessageCompanion(r8)
            goto La2
        L9b:
            androidx.constraintlayout.solver.Cache r0 = r7.WakelockPlusApiCodec
            androidx.constraintlayout.solver.Pools$Pool<androidx.constraintlayout.solver.ArrayRow> r0 = r0.IsEnabledMessageCompanion
            r0.IsEnabledMessageCompanion(r8)
        La2:
            int r0 = r7.WakelockPlusApiCompanioncodec2
            int r0 = r0 - r3
            r7.WakelockPlusApiCompanioncodec2 = r0
            goto La9
        La8:
            r3 = 0
        La9:
            boolean r0 = r8.IsEnabledMessageCompanion()
            if (r0 != 0) goto Lb0
            return
        Lb0:
            if (r3 != 0) goto Lb5
        Lb2:
            r7.FlutterError(r8)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.LinearSystem.ColorUtilsCompanion(androidx.constraintlayout.solver.ArrayRow):void");
    }

    private final void FlutterError(ArrayRow arrayRow) {
        int i;
        if (ColorUtils && arrayRow.IsEnabledMessage) {
            arrayRow.ColorUtilsCompanion.IsEnabledMessage(this, arrayRow.FlutterError);
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1[this.WakelockPlusApiCompanioncodec2] = arrayRow;
            arrayRow.ColorUtilsCompanion.ColorUtils = this.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanioncodec2++;
            arrayRow.ColorUtilsCompanion.ColorUtilsCompanion(this, arrayRow);
        }
        if (ColorUtils && this.ToggleMessageCompanion) {
            int i2 = 0;
            while (i2 < this.WakelockPlusApiCompanioncodec2) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1[i2] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i2];
                if (arrayRow2 != null && arrayRow2.IsEnabledMessage) {
                    ArrayRow arrayRow3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i2];
                    arrayRow3.ColorUtilsCompanion.IsEnabledMessage(this, arrayRow3.FlutterError);
                    if (IsEnabledMessage) {
                        this.WakelockPlusApiCodec.ColorUtilsCompanion.IsEnabledMessageCompanion(arrayRow3);
                    } else {
                        this.WakelockPlusApiCodec.IsEnabledMessageCompanion.IsEnabledMessageCompanion(arrayRow3);
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1[i2] = null;
                    int i3 = i2 + 1;
                    int i4 = i3;
                    while (true) {
                        i = this.WakelockPlusApiCompanioncodec2;
                        if (i3 >= i) {
                            break;
                        }
                        ArrayRow[] arrayRowArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        int i5 = i3 - 1;
                        ArrayRow arrayRow4 = arrayRowArr[i3];
                        arrayRowArr[i5] = arrayRow4;
                        if (arrayRow4.ColorUtilsCompanion.ColorUtils == i3) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1[i5].ColorUtilsCompanion.ColorUtils = i5;
                        }
                        i4 = i3;
                        i3++;
                    }
                    if (i4 < i) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1[i4] = null;
                    }
                    this.WakelockPlusApiCompanioncodec2 = i - 1;
                    i2--;
                }
                i2++;
            }
            this.ToggleMessageCompanion = false;
        }
    }

    private final int ColorUtils(Row row) {
        Metrics metrics = ToggleMessage;
        if (metrics != null) {
            metrics.ICustomTabsServiceStub++;
        }
        for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0; i++) {
            this.CoroutineDebuggingKt[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            Metrics metrics2 = ToggleMessage;
            if (metrics2 != null) {
                metrics2.WakelockPlusApiCompanionExternalSyntheticLambda0++;
            }
            i2++;
            if (i2 >= this.WakelockPlusApiCompanionExternalSyntheticLambda0 * 2) {
                return i2;
            }
            if (row.ColorUtilsCompanion() != null) {
                this.CoroutineDebuggingKt[row.ColorUtilsCompanion().FlutterError] = true;
            }
            SolverVariable solverVariableFlutterError = row.FlutterError(this.CoroutineDebuggingKt);
            if (solverVariableFlutterError != null) {
                if (this.CoroutineDebuggingKt[solverVariableFlutterError.FlutterError]) {
                    return i2;
                }
                this.CoroutineDebuggingKt[solverVariableFlutterError.FlutterError] = true;
            }
            if (solverVariableFlutterError != null) {
                float f = Float.MAX_VALUE;
                int i3 = -1;
                for (int i4 = 0; i4 < this.WakelockPlusApiCompanioncodec2; i4++) {
                    ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i4];
                    if (arrayRow.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 != SolverVariable.Type.UNRESTRICTED && !arrayRow.IsEnabledMessage && arrayRow.IsEnabledMessageCompanion.FlutterError(solverVariableFlutterError)) {
                        float fIsEnabledMessage = arrayRow.IsEnabledMessageCompanion.IsEnabledMessage(solverVariableFlutterError);
                        if (fIsEnabledMessage < 0.0f) {
                            float f2 = (-arrayRow.FlutterError) / fIsEnabledMessage;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    ArrayRow arrayRow2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i3];
                    arrayRow2.ColorUtilsCompanion.ColorUtils = -1;
                    Metrics metrics3 = ToggleMessage;
                    if (metrics3 != null) {
                        metrics3.IEngagementSignalsCallbackDefault++;
                    }
                    arrayRow2.ColorUtils(solverVariableFlutterError);
                    arrayRow2.ColorUtilsCompanion.ColorUtils = i3;
                    arrayRow2.ColorUtilsCompanion.ColorUtilsCompanion(this, arrayRow2);
                }
            } else {
                z = true;
            }
        }
        return i2;
    }

    private int WakelockPlusApiCompanion() throws Exception {
        for (int i = 0; i < this.WakelockPlusApiCompanioncodec2; i++) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1[i].ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 != SolverVariable.Type.UNRESTRICTED && this.WakelockPlusApiCompanionExternalSyntheticLambda1[i].FlutterError < 0.0f) {
                boolean z = false;
                int i2 = 0;
                while (!z) {
                    Metrics metrics = ToggleMessage;
                    if (metrics != null) {
                        metrics.ColorUtils++;
                    }
                    i2++;
                    float f = Float.MAX_VALUE;
                    int i3 = 0;
                    int i4 = -1;
                    int i5 = -1;
                    int i6 = 0;
                    while (true) {
                        if (i3 >= this.WakelockPlusApiCompanioncodec2) {
                            break;
                        }
                        ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i3];
                        if (arrayRow.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 != SolverVariable.Type.UNRESTRICTED && !arrayRow.IsEnabledMessage && arrayRow.FlutterError < 0.0f) {
                            int i7 = 9;
                            if (IsEnabledMessageCompanion) {
                                int iColorUtilsCompanion = arrayRow.IsEnabledMessageCompanion.ColorUtilsCompanion();
                                int i8 = 0;
                                while (i8 < iColorUtilsCompanion) {
                                    SolverVariable solverVariableColorUtilsCompanion = arrayRow.IsEnabledMessageCompanion.ColorUtilsCompanion(i8);
                                    float fIsEnabledMessage = arrayRow.IsEnabledMessageCompanion.IsEnabledMessage(solverVariableColorUtilsCompanion);
                                    if (fIsEnabledMessage > 0.0f) {
                                        int i9 = 0;
                                        while (i9 < i7) {
                                            float f2 = solverVariableColorUtilsCompanion.ArtificialStackFrames[i9] / fIsEnabledMessage;
                                            if ((f2 < f && i9 == i6) || i9 > i6) {
                                                i5 = solverVariableColorUtilsCompanion.FlutterError;
                                                i6 = i9;
                                                i4 = i3;
                                                f = f2;
                                            }
                                            i9++;
                                            i7 = 9;
                                        }
                                    }
                                    i8++;
                                    i7 = 9;
                                }
                            } else {
                                for (int i10 = 1; i10 < this.WakelockPlusApiCompanionExternalSyntheticLambda0; i10++) {
                                    SolverVariable solverVariable = this.WakelockPlusApiCodec.ColorUtils[i10];
                                    float fIsEnabledMessage2 = arrayRow.IsEnabledMessageCompanion.IsEnabledMessage(solverVariable);
                                    if (fIsEnabledMessage2 > 0.0f) {
                                        for (int i11 = 0; i11 < 9; i11++) {
                                            float f3 = solverVariable.ArtificialStackFrames[i11] / fIsEnabledMessage2;
                                            if ((f3 < f && i11 == i6) || i11 > i6) {
                                                i6 = i11;
                                                i4 = i3;
                                                i5 = i10;
                                                f = f3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i3++;
                    }
                    if (i4 != -1) {
                        ArrayRow arrayRow2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i4];
                        arrayRow2.ColorUtilsCompanion.ColorUtils = -1;
                        Metrics metrics2 = ToggleMessage;
                        if (metrics2 != null) {
                            metrics2.IEngagementSignalsCallbackDefault++;
                        }
                        arrayRow2.ColorUtils(this.WakelockPlusApiCodec.ColorUtils[i5]);
                        arrayRow2.ColorUtilsCompanion.ColorUtils = i4;
                        arrayRow2.ColorUtilsCompanion.ColorUtilsCompanion(this, arrayRow2);
                    } else {
                        z = true;
                    }
                    if (i2 > this.WakelockPlusApiCompanionExternalSyntheticLambda0 / 2) {
                        z = true;
                    }
                }
                return i2;
            }
        }
        return 0;
    }

    private void WakelockPlusApi() {
        for (int i = 0; i < this.WakelockPlusApiCompanioncodec2; i++) {
            ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i];
            arrayRow.ColorUtilsCompanion.IsEnabledMessageCompanion = arrayRow.FlutterError;
        }
    }

    public final void ColorUtils(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowFlutterError = FlutterError();
        SolverVariable solverVariableColorUtilsCompanion = ColorUtilsCompanion();
        solverVariableColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        arrayRowFlutterError.ColorUtils(solverVariable, solverVariable2, solverVariableColorUtilsCompanion, i);
        if (i2 != 8) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(IsEnabledMessageCompanion(i2, (String) null), (int) (arrayRowFlutterError.IsEnabledMessageCompanion.IsEnabledMessage(solverVariableColorUtilsCompanion) * (-1.0f)));
        }
        ColorUtilsCompanion(arrayRowFlutterError);
    }

    public final void IsEnabledMessage(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowFlutterError = FlutterError();
        SolverVariable solverVariableColorUtilsCompanion = ColorUtilsCompanion();
        solverVariableColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        arrayRowFlutterError.IsEnabledMessageCompanion(solverVariable, solverVariable2, solverVariableColorUtilsCompanion, i);
        if (i2 != 8) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(IsEnabledMessageCompanion(i2, (String) null), (int) (arrayRowFlutterError.IsEnabledMessageCompanion.IsEnabledMessage(solverVariableColorUtilsCompanion) * (-1.0f)));
        }
        ColorUtilsCompanion(arrayRowFlutterError);
    }

    public final void FlutterError(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow arrayRowFlutterError = FlutterError();
        if (solverVariable2 == solverVariable3) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, 1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable4, 1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable2, -2.0f);
        } else if (f == 0.5f) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, 1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable2, -1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable3, -1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                arrayRowFlutterError.FlutterError = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, -1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable2, 1.0f);
            arrayRowFlutterError.FlutterError = i;
        } else if (f >= 1.0f) {
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable4, -1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable3, 1.0f);
            arrayRowFlutterError.FlutterError = -i2;
        } else {
            float f2 = 1.0f - f;
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, f2 * 1.0f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable2, f2 * (-1.0f));
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable3, (-1.0f) * f);
            arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                arrayRowFlutterError.FlutterError = ((-i) * f2) + (i2 * f);
            }
        }
        if (i3 != 8) {
            arrayRowFlutterError.ColorUtilsCompanion(this, i3);
        }
        ColorUtilsCompanion(arrayRowFlutterError);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.constraintlayout.solver.ArrayRow IsEnabledMessageCompanion(androidx.constraintlayout.solver.SolverVariable r6, androidx.constraintlayout.solver.SolverVariable r7, int r8, int r9) {
        /*
            r5 = this;
            boolean r0 = androidx.constraintlayout.solver.LinearSystem.Messages_gKt
            r1 = 8
            if (r0 == 0) goto L1a
            if (r9 != r1) goto L1a
            boolean r0 = r7.ToggleMessage
            if (r0 == 0) goto L1a
            int r0 = r6.ColorUtils
            r2 = -1
            if (r0 != r2) goto L1a
            float r7 = r7.IsEnabledMessageCompanion
            float r8 = (float) r8
            float r7 = r7 + r8
            r6.IsEnabledMessage(r5, r7)
            r6 = 0
            return r6
        L1a:
            androidx.constraintlayout.solver.ArrayRow r0 = r5.FlutterError()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r8 == 0) goto L3b
            if (r8 >= 0) goto L2a
            int r8 = r8 * (-1)
            r4 = 1
            goto L2b
        L2a:
            r4 = 0
        L2b:
            float r8 = (float) r8
            r0.FlutterError = r8
            if (r4 == 0) goto L3b
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r8 = r0.IsEnabledMessageCompanion
            r8.ColorUtils(r6, r2)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r6 = r0.IsEnabledMessageCompanion
            r6.ColorUtils(r7, r3)
            goto L45
        L3b:
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r8 = r0.IsEnabledMessageCompanion
            r8.ColorUtils(r6, r3)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r6 = r0.IsEnabledMessageCompanion
            r6.ColorUtils(r7, r2)
        L45:
            if (r9 == r1) goto L4a
            r0.ColorUtilsCompanion(r5, r9)
        L4a:
            r5.ColorUtilsCompanion(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.LinearSystem.IsEnabledMessageCompanion(androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, int, int):androidx.constraintlayout.solver.ArrayRow");
    }

    public final void IsEnabledMessageCompanion(SolverVariable solverVariable, int i) {
        if (Messages_gKt && solverVariable.ColorUtils == -1) {
            float f = i;
            solverVariable.IsEnabledMessage(this, f);
            for (int i2 = 0; i2 < this.ArtificialStackFrames + 1; i2++) {
                SolverVariable solverVariable2 = this.WakelockPlusApiCodec.ColorUtils[i2];
                if (solverVariable2 != null && solverVariable2.WakelockPlusApi && solverVariable2.WakelockPlusApiCompanioncodec2 == solverVariable.FlutterError) {
                    solverVariable2.IsEnabledMessage(this, solverVariable2.WakelockPlusApiCodec + f);
                }
            }
            return;
        }
        int i3 = solverVariable.ColorUtils;
        if (solverVariable.ColorUtils != -1) {
            ArrayRow arrayRow = this.WakelockPlusApiCompanionExternalSyntheticLambda1[i3];
            if (arrayRow.IsEnabledMessage) {
                arrayRow.FlutterError = i;
                return;
            }
            if (arrayRow.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0) {
                arrayRow.IsEnabledMessage = true;
                arrayRow.FlutterError = i;
                return;
            }
            ArrayRow arrayRowFlutterError = FlutterError();
            if (i < 0) {
                arrayRowFlutterError.FlutterError = i * (-1);
                arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, 1.0f);
            } else {
                arrayRowFlutterError.FlutterError = i;
                arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, -1.0f);
            }
            ColorUtilsCompanion(arrayRowFlutterError);
            return;
        }
        ArrayRow arrayRowFlutterError2 = FlutterError();
        arrayRowFlutterError2.ColorUtilsCompanion = solverVariable;
        float f2 = i;
        solverVariable.IsEnabledMessageCompanion = f2;
        arrayRowFlutterError2.FlutterError = f2;
        arrayRowFlutterError2.IsEnabledMessage = true;
        ColorUtilsCompanion(arrayRowFlutterError2);
    }

    public static ArrayRow ColorUtils(LinearSystem linearSystem, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        ArrayRow arrayRowFlutterError = linearSystem.FlutterError();
        arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable, -1.0f);
        arrayRowFlutterError.IsEnabledMessageCompanion.ColorUtils(solverVariable2, f);
        return arrayRowFlutterError;
    }

    public static void FlutterError(Metrics metrics) {
        ToggleMessage = metrics;
    }

    public static Metrics IsEnabledMessage() {
        return ToggleMessage;
    }
}
