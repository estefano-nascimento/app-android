package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class PriorityGoalRow extends ArrayRow {
    private SolverVariable[] ArtificialStackFrames;
    GoalVariableAccessor Messages_gKt;
    private int ToggleMessage;
    private SolverVariable[] ToggleMessageCompanion;
    Cache WakelockPlusApi;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    class GoalVariableAccessor implements Comparable {
        SolverVariable FlutterError;
        PriorityGoalRow IsEnabledMessage;

        public GoalVariableAccessor(PriorityGoalRow priorityGoalRow) {
            this.IsEnabledMessage = priorityGoalRow;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.FlutterError.FlutterError - ((SolverVariable) obj).FlutterError;
        }

        public String toString() {
            String string = "[ ";
            if (this.FlutterError != null) {
                for (int i = 0; i < 9; i++) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    sb.append(this.FlutterError.IsEnabledMessage[i]);
                    sb.append(" ");
                    string = sb.toString();
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append("] ");
            sb2.append(this.FlutterError);
            return sb2.toString();
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.FlutterError = 0.0f;
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        this.ToggleMessage = 128;
        this.ToggleMessageCompanion = new SolverVariable[128];
        this.ArtificialStackFrames = new SolverVariable[128];
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.Messages_gKt = new GoalVariableAccessor(this);
        this.WakelockPlusApi = cache;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    public final SolverVariable FlutterError(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.WakelockPlusApiCompanionExternalSyntheticLambda1; i2++) {
            SolverVariable solverVariable = this.ToggleMessageCompanion[i2];
            if (!zArr[solverVariable.FlutterError]) {
                this.Messages_gKt.FlutterError = solverVariable;
                int i3 = 8;
                if (i == -1) {
                    GoalVariableAccessor goalVariableAccessor = this.Messages_gKt;
                    while (i3 >= 0) {
                        float f = goalVariableAccessor.FlutterError.IsEnabledMessage[i3];
                        if (f > 0.0f) {
                            break;
                        }
                        if (f < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                } else {
                    GoalVariableAccessor goalVariableAccessor2 = this.Messages_gKt;
                    SolverVariable solverVariable2 = this.ToggleMessageCompanion[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = solverVariable2.IsEnabledMessage[i3];
                            float f3 = goalVariableAccessor2.FlutterError.IsEnabledMessage[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 < f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.ToggleMessageCompanion[i];
    }

    private final void IsEnabledMessage(SolverVariable solverVariable) {
        int i;
        int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        SolverVariable[] solverVariableArr = this.ToggleMessageCompanion;
        if (i2 + 1 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.ToggleMessageCompanion = solverVariableArr2;
            this.ArtificialStackFrames = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.ToggleMessageCompanion;
        int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        solverVariableArr3[i3] = solverVariable;
        int i4 = i3 + 1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i4;
        if (i4 > 1 && solverVariable.FlutterError > solverVariable.FlutterError) {
            int i5 = 0;
            while (true) {
                i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (i5 >= i) {
                    break;
                }
                this.ArtificialStackFrames[i5] = this.ToggleMessageCompanion[i5];
                i5++;
            }
            Arrays.sort(this.ArtificialStackFrames, 0, i, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.solver.PriorityGoalRow.1
                @Override // java.util.Comparator
                public /* bridge */ /* synthetic */ int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.FlutterError - solverVariable3.FlutterError;
                }
            });
            for (int i6 = 0; i6 < this.WakelockPlusApiCompanionExternalSyntheticLambda1; i6++) {
                this.ToggleMessageCompanion[i6] = this.ArtificialStackFrames[i6];
            }
        }
        solverVariable.ColorUtilsCompanion = true;
        solverVariable.IsEnabledMessage(this);
    }

    private final void FlutterError(SolverVariable solverVariable) {
        int i = 0;
        while (i < this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            if (this.ToggleMessageCompanion[i] == solverVariable) {
                while (true) {
                    int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 - 1;
                    if (i < i2) {
                        SolverVariable[] solverVariableArr = this.ToggleMessageCompanion;
                        int i3 = i + 1;
                        solverVariableArr[i] = solverVariableArr[i3];
                        i = i3;
                    } else {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
                        solverVariable.ColorUtilsCompanion = false;
                        return;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow
    public final void ColorUtilsCompanion(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        SolverVariable solverVariable = arrayRow.ColorUtilsCompanion;
        if (solverVariable == null) {
            return;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = arrayRowVariables.ColorUtilsCompanion();
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            SolverVariable solverVariableColorUtilsCompanion = arrayRowVariables.ColorUtilsCompanion(i);
            float fIsEnabledMessage = arrayRowVariables.IsEnabledMessage(i);
            this.Messages_gKt.FlutterError = solverVariableColorUtilsCompanion;
            GoalVariableAccessor goalVariableAccessor = this.Messages_gKt;
            if (goalVariableAccessor.FlutterError.ColorUtilsCompanion) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr = goalVariableAccessor.FlutterError.IsEnabledMessage;
                    fArr[i2] = fArr[i2] + (solverVariable.IsEnabledMessage[i2] * fIsEnabledMessage);
                    if (Math.abs(goalVariableAccessor.FlutterError.IsEnabledMessage[i2]) < 1.0E-4f) {
                        goalVariableAccessor.FlutterError.IsEnabledMessage[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    PriorityGoalRow.this.FlutterError(goalVariableAccessor.FlutterError);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f = solverVariable.IsEnabledMessage[i3];
                    if (f != 0.0f) {
                        float f2 = f * fIsEnabledMessage;
                        if (Math.abs(f2) < 1.0E-4f) {
                            f2 = 0.0f;
                        }
                        goalVariableAccessor.FlutterError.IsEnabledMessage[i3] = f2;
                    } else {
                        goalVariableAccessor.FlutterError.IsEnabledMessage[i3] = 0.0f;
                    }
                }
                IsEnabledMessage(solverVariableColorUtilsCompanion);
            }
            this.FlutterError += arrayRow.FlutterError * fIsEnabledMessage;
        }
        FlutterError(solverVariable);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow
    public String toString() {
        StringBuilder sb = new StringBuilder(" goal -> (");
        sb.append(this.FlutterError);
        sb.append(") : ");
        String string = sb.toString();
        for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda1; i++) {
            this.Messages_gKt.FlutterError = this.ToggleMessageCompanion[i];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string);
            sb2.append(this.Messages_gKt);
            sb2.append(" ");
            string = sb2.toString();
        }
        return string;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    public final void ColorUtilsCompanion(SolverVariable solverVariable) {
        this.Messages_gKt.FlutterError = solverVariable;
        Arrays.fill(this.Messages_gKt.FlutterError.IsEnabledMessage, 0.0f);
        solverVariable.IsEnabledMessage[solverVariable.WakelockPlusApiCompanionExternalSyntheticLambda0] = 1.0f;
        IsEnabledMessage(solverVariable);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow, androidx.constraintlayout.solver.LinearSystem.Row
    public final boolean FlutterError() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0;
    }
}
