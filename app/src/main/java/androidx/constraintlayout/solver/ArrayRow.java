package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ArrayRow implements LinearSystem.Row {
    public ArrayRowVariables IsEnabledMessageCompanion;
    SolverVariable ColorUtilsCompanion = null;
    public float FlutterError = 0.0f;
    boolean ColorUtils = false;
    ArrayList<SolverVariable> WakelockPlusApiCompanion = new ArrayList<>();
    boolean IsEnabledMessage = false;

    public interface ArrayRowVariables {
        float ColorUtils(SolverVariable solverVariable, boolean z);

        void ColorUtils(SolverVariable solverVariable, float f);

        void ColorUtils(SolverVariable solverVariable, float f, boolean z);

        float ColorUtilsCompanion(ArrayRow arrayRow, boolean z);

        int ColorUtilsCompanion();

        SolverVariable ColorUtilsCompanion(int i);

        void ColorUtilsCompanion(float f);

        boolean FlutterError(SolverVariable solverVariable);

        float IsEnabledMessage(int i);

        float IsEnabledMessage(SolverVariable solverVariable);

        void IsEnabledMessage();

        void IsEnabledMessageCompanion();
    }

    public ArrayRow() {
    }

    public ArrayRow(Cache cache) {
        this.IsEnabledMessageCompanion = new ArrayLinkedVariables(this, cache);
    }

    final boolean IsEnabledMessageCompanion() {
        SolverVariable solverVariable = this.ColorUtilsCompanion;
        return solverVariable != null && (solverVariable.WakelockPlusApiCompanionExternalSyntheticLambda1 == SolverVariable.Type.UNRESTRICTED || this.FlutterError >= 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.toString():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.constraintlayout.solver.ArrayRow ColorUtils(androidx.constraintlayout.solver.SolverVariable r4, androidx.constraintlayout.solver.SolverVariable r5, androidx.constraintlayout.solver.SolverVariable r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L22
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.FlutterError = r7
            if (r2 == 0) goto L22
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r7 = r3.IsEnabledMessageCompanion
            r7.ColorUtils(r4, r0)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r5, r1)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r6, r1)
            goto L31
        L22:
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r7 = r3.IsEnabledMessageCompanion
            r7.ColorUtils(r4, r1)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r5, r0)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r6, r0)
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.ColorUtils(androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, int):androidx.constraintlayout.solver.ArrayRow");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.constraintlayout.solver.ArrayRow IsEnabledMessageCompanion(androidx.constraintlayout.solver.SolverVariable r4, androidx.constraintlayout.solver.SolverVariable r5, androidx.constraintlayout.solver.SolverVariable r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L22
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.FlutterError = r7
            if (r2 == 0) goto L22
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r7 = r3.IsEnabledMessageCompanion
            r7.ColorUtils(r4, r0)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r5, r1)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r6, r0)
            goto L31
        L22:
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r7 = r3.IsEnabledMessageCompanion
            r7.ColorUtils(r4, r1)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r5, r0)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r4 = r3.IsEnabledMessageCompanion
            r4.ColorUtils(r6, r1)
        L31:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.IsEnabledMessageCompanion(androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, int):androidx.constraintlayout.solver.ArrayRow");
    }

    public final ArrayRow ColorUtilsCompanion(LinearSystem linearSystem, int i) {
        this.IsEnabledMessageCompanion.ColorUtils(linearSystem.IsEnabledMessageCompanion(i, "ep"), 1.0f);
        this.IsEnabledMessageCompanion.ColorUtils(linearSystem.IsEnabledMessageCompanion(i, "em"), -1.0f);
        return this;
    }

    public final ArrayRow IsEnabledMessageCompanion(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable, -1.0f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable2, 1.0f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable3, f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable4, -f);
        return this;
    }

    public final ArrayRow ColorUtils(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable3, 0.5f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable4, 0.5f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable, -0.5f);
        this.IsEnabledMessageCompanion.ColorUtils(solverVariable2, -0.5f);
        this.FlutterError = -f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean IsEnabledMessage(androidx.constraintlayout.solver.LinearSystem r15) {
        /*
            r14 = this;
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r15 = r14.IsEnabledMessageCompanion
            int r15 = r15.ColorUtilsCompanion()
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = r0
            r7 = r1
            r8 = r7
            r4 = r2
            r5 = r4
            r6 = r5
        Lf:
            r9 = 1
            if (r4 >= r15) goto L67
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r10 = r14.IsEnabledMessageCompanion
            float r10 = r10.IsEnabledMessage(r4)
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r11 = r14.IsEnabledMessageCompanion
            androidx.constraintlayout.solver.SolverVariable r11 = r11.ColorUtilsCompanion(r4)
            androidx.constraintlayout.solver.SolverVariable$Type r12 = r11.WakelockPlusApiCompanionExternalSyntheticLambda1
            androidx.constraintlayout.solver.SolverVariable$Type r13 = androidx.constraintlayout.solver.SolverVariable.Type.UNRESTRICTED
            if (r12 != r13) goto L41
            if (r0 != 0) goto L2c
            int r0 = r11.ICustomTabsCallbackDefault
            if (r0 <= r9) goto L3f
        L2a:
            r9 = r2
            goto L3f
        L2c:
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r12 <= 0) goto L38
            int r0 = r11.ICustomTabsCallbackDefault
            if (r0 <= r9) goto L3f
            goto L2a
        L35:
            r7 = r10
            r0 = r11
            goto L64
        L38:
            if (r5 != 0) goto L64
            int r12 = r11.ICustomTabsCallbackDefault
            if (r12 <= r9) goto L3f
            goto L64
        L3f:
            r5 = r9
            goto L35
        L41:
            if (r0 != 0) goto L64
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 >= 0) goto L64
            if (r3 != 0) goto L4f
            int r3 = r11.ICustomTabsCallbackDefault
            if (r3 <= r9) goto L62
        L4d:
            r9 = r2
            goto L62
        L4f:
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto L5b
            int r3 = r11.ICustomTabsCallbackDefault
            if (r3 <= r9) goto L62
            goto L4d
        L58:
            r8 = r10
            r3 = r11
            goto L64
        L5b:
            if (r6 != 0) goto L64
            int r12 = r11.ICustomTabsCallbackDefault
            if (r12 <= r9) goto L62
            goto L64
        L62:
            r6 = r9
            goto L58
        L64:
            int r4 = r4 + 1
            goto Lf
        L67:
            if (r0 == 0) goto L6a
            goto L6b
        L6a:
            r0 = r3
        L6b:
            if (r0 != 0) goto L6f
            r2 = r9
            goto L72
        L6f:
            r14.ColorUtils(r0)
        L72:
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r15 = r14.IsEnabledMessageCompanion
            int r15 = r15.ColorUtilsCompanion()
            if (r15 != 0) goto L7c
            r14.IsEnabledMessage = r9
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.IsEnabledMessage(androidx.constraintlayout.solver.LinearSystem):boolean");
    }

    final void ColorUtils(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.ColorUtilsCompanion;
        if (solverVariable2 != null) {
            this.IsEnabledMessageCompanion.ColorUtils(solverVariable2, -1.0f);
            this.ColorUtilsCompanion.ColorUtils = -1;
            this.ColorUtilsCompanion = null;
        }
        float fColorUtils = this.IsEnabledMessageCompanion.ColorUtils(solverVariable, true) * (-1.0f);
        this.ColorUtilsCompanion = solverVariable;
        if (fColorUtils == 1.0f) {
            return;
        }
        this.FlutterError /= fColorUtils;
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(fColorUtils);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public boolean FlutterError() {
        return this.ColorUtilsCompanion == null && this.FlutterError == 0.0f && this.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0;
    }

    public void ColorUtilsCompanion(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        this.FlutterError += arrayRow.FlutterError * this.IsEnabledMessageCompanion.ColorUtilsCompanion(arrayRow, z);
        if (z) {
            arrayRow.ColorUtilsCompanion.ColorUtils(this);
        }
        if (LinearSystem.ColorUtils && this.ColorUtilsCompanion != null && this.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0) {
            this.IsEnabledMessage = true;
            linearSystem.ToggleMessageCompanion = true;
        }
    }

    public final void FlutterError(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable.ToggleMessage) {
            this.FlutterError += solverVariable.IsEnabledMessageCompanion * this.IsEnabledMessageCompanion.IsEnabledMessage(solverVariable);
            this.IsEnabledMessageCompanion.ColorUtils(solverVariable, z);
            if (z) {
                solverVariable.ColorUtils(this);
            }
            if (LinearSystem.ColorUtils && solverVariable != null && this.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0) {
                this.IsEnabledMessage = true;
                linearSystem.ToggleMessageCompanion = true;
            }
        }
    }

    final SolverVariable ColorUtilsCompanion(boolean[] zArr, SolverVariable solverVariable) {
        int iColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            float fIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(i);
            if (fIsEnabledMessage < 0.0f) {
                SolverVariable solverVariableColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
                if ((zArr == null || !zArr[solverVariableColorUtilsCompanion.FlutterError]) && solverVariableColorUtilsCompanion != solverVariable && ((solverVariableColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 == SolverVariable.Type.SLACK || solverVariableColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1 == SolverVariable.Type.ERROR) && fIsEnabledMessage < f)) {
                    f = fIsEnabledMessage;
                    solverVariable2 = solverVariableColorUtilsCompanion;
                }
            }
        }
        return solverVariable2;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public SolverVariable FlutterError(boolean[] zArr) {
        return ColorUtilsCompanion(zArr, (SolverVariable) null);
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public void IsEnabledMessage() {
        this.IsEnabledMessageCompanion.IsEnabledMessage();
        this.ColorUtilsCompanion = null;
        this.FlutterError = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public final void ColorUtils(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessageCompanion.IsEnabledMessage();
            for (int i = 0; i < arrayRow.IsEnabledMessageCompanion.ColorUtilsCompanion(); i++) {
                this.IsEnabledMessageCompanion.ColorUtils(arrayRow.IsEnabledMessageCompanion.ColorUtilsCompanion(i), arrayRow.IsEnabledMessageCompanion.IsEnabledMessage(i), true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtilsCompanion(androidx.constraintlayout.solver.SolverVariable r3) {
        /*
            r2 = this;
            int r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1 = 1
            if (r0 == r1) goto L28
            int r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1 = 2
            if (r0 != r1) goto Ld
            r0 = 1148846080(0x447a0000, float:1000.0)
            goto L2a
        Ld:
            int r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1 = 3
            if (r0 != r1) goto L16
            r0 = 1232348160(0x49742400, float:1000000.0)
            goto L2a
        L16:
            int r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1 = 4
            if (r0 != r1) goto L1f
            r0 = 1315859240(0x4e6e6b28, float:1.0E9)
            goto L2a
        L1f:
            int r0 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0
            r1 = 5
            if (r0 != r1) goto L28
            r0 = 1399379109(0x5368d4a5, float:1.0E12)
            goto L2a
        L28:
            r0 = 1065353216(0x3f800000, float:1.0)
        L2a:
            androidx.constraintlayout.solver.ArrayRow$ArrayRowVariables r1 = r2.IsEnabledMessageCompanion
            r1.ColorUtils(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.ArrayRow.ColorUtilsCompanion(androidx.constraintlayout.solver.SolverVariable):void");
    }

    public final void IsEnabledMessageCompanion(LinearSystem linearSystem) {
        if (linearSystem.WakelockPlusApiCompanionExternalSyntheticLambda1.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            for (int i = 0; i < iColorUtilsCompanion; i++) {
                SolverVariable solverVariableColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(i);
                if (solverVariableColorUtilsCompanion.ColorUtils != -1 || solverVariableColorUtilsCompanion.ToggleMessage || solverVariableColorUtilsCompanion.WakelockPlusApi) {
                    this.WakelockPlusApiCompanion.add(solverVariableColorUtilsCompanion);
                }
            }
            int size = this.WakelockPlusApiCompanion.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    SolverVariable solverVariable = this.WakelockPlusApiCompanion.get(i2);
                    if (solverVariable.ToggleMessage) {
                        FlutterError(linearSystem, solverVariable, true);
                    } else if (!solverVariable.WakelockPlusApi) {
                        ColorUtilsCompanion(linearSystem, linearSystem.WakelockPlusApiCompanionExternalSyntheticLambda1[solverVariable.ColorUtils], true);
                    } else if (solverVariable.WakelockPlusApi) {
                        float fIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(solverVariable);
                        this.FlutterError += solverVariable.WakelockPlusApiCodec * fIsEnabledMessage;
                        this.IsEnabledMessageCompanion.ColorUtils(solverVariable, true);
                        solverVariable.ColorUtils(this);
                        this.IsEnabledMessageCompanion.ColorUtils(linearSystem.WakelockPlusApiCodec.ColorUtils[solverVariable.WakelockPlusApiCompanioncodec2], fIsEnabledMessage, true);
                        if (LinearSystem.ColorUtils && solverVariable != null && this.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0) {
                            this.IsEnabledMessage = true;
                            linearSystem.ToggleMessageCompanion = true;
                        }
                    }
                }
                this.WakelockPlusApiCompanion.clear();
            } else {
                z = true;
            }
        }
        if (LinearSystem.ColorUtils && this.ColorUtilsCompanion != null && this.IsEnabledMessageCompanion.ColorUtilsCompanion() == 0) {
            this.IsEnabledMessage = true;
            linearSystem.ToggleMessageCompanion = true;
        }
    }

    @Override // androidx.constraintlayout.solver.LinearSystem.Row
    public final SolverVariable ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
