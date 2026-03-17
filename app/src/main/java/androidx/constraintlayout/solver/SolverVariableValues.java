package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
    private static float Messages_gKt = 0.001f;
    protected final Cache FlutterError;
    private final ArrayRow WakelockPlusApiCodec;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0 = -1;
    private int WakelockPlusApiCompanioncodec2 = 16;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1 = 16;
    int[] IsEnabledMessage = new int[16];
    int[] ToggleMessage = new int[16];
    int[] ToggleMessageCompanion = new int[16];
    float[] WakelockPlusApiCompanion = new float[16];
    int[] WakelockPlusApi = new int[16];
    int[] ColorUtilsCompanion = new int[16];
    int IsEnabledMessageCompanion = 0;
    int ColorUtils = -1;

    SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        this.WakelockPlusApiCodec = arrayRow;
        this.FlutterError = cache;
        IsEnabledMessage();
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final SolverVariable ColorUtilsCompanion(int i) {
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.ColorUtils;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.FlutterError.ColorUtils[this.ToggleMessageCompanion[i3]];
            }
            i3 = this.ColorUtilsCompanion[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float IsEnabledMessage(int i) {
        int i2 = this.IsEnabledMessageCompanion;
        int i3 = this.ColorUtils;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.WakelockPlusApiCompanion[i3];
            }
            i3 = this.ColorUtilsCompanion[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final boolean FlutterError(SolverVariable solverVariable) {
        return IsEnabledMessageCompanion(solverVariable) != -1;
    }

    private int IsEnabledMessageCompanion(SolverVariable solverVariable) {
        if (this.IsEnabledMessageCompanion != 0 && solverVariable != null) {
            int i = solverVariable.FlutterError;
            int i2 = this.IsEnabledMessage[i % this.WakelockPlusApiCompanionExternalSyntheticLambda1];
            if (i2 == -1) {
                return -1;
            }
            if (this.ToggleMessageCompanion[i2] == i) {
                return i2;
            }
            do {
                i2 = this.ToggleMessage[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.ToggleMessageCompanion[i2] != i);
            if (i2 != -1 && this.ToggleMessageCompanion[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float IsEnabledMessage(SolverVariable solverVariable) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(solverVariable);
        if (iIsEnabledMessageCompanion != -1) {
            return this.WakelockPlusApiCompanion[iIsEnabledMessageCompanion];
        }
        return 0.0f;
    }

    public String toString() {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder();
        sb.append(hashCode());
        sb.append(" { ");
        String string3 = sb.toString();
        int i = this.IsEnabledMessageCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariableColorUtilsCompanion = ColorUtilsCompanion(i2);
            if (solverVariableColorUtilsCompanion != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string3);
                sb2.append(solverVariableColorUtilsCompanion);
                sb2.append(" = ");
                sb2.append(IsEnabledMessage(i2));
                sb2.append(" ");
                String string4 = sb2.toString();
                int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(solverVariableColorUtilsCompanion);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(string4);
                sb3.append("[p: ");
                String string5 = sb3.toString();
                if (this.WakelockPlusApi[iIsEnabledMessageCompanion] != -1) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(string5);
                    sb4.append(this.FlutterError.ColorUtils[this.ToggleMessageCompanion[this.WakelockPlusApi[iIsEnabledMessageCompanion]]]);
                    string = sb4.toString();
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(string5);
                    sb5.append("none");
                    string = sb5.toString();
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(", n: ");
                String string6 = sb6.toString();
                if (this.ColorUtilsCompanion[iIsEnabledMessageCompanion] != -1) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(string6);
                    sb7.append(this.FlutterError.ColorUtils[this.ToggleMessageCompanion[this.ColorUtilsCompanion[iIsEnabledMessageCompanion]]]);
                    string2 = sb7.toString();
                } else {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(string6);
                    sb8.append("none");
                    string2 = sb8.toString();
                }
                StringBuilder sb9 = new StringBuilder();
                sb9.append(string2);
                sb9.append("]");
                string3 = sb9.toString();
            }
        }
        StringBuilder sb10 = new StringBuilder();
        sb10.append(string3);
        sb10.append(" }");
        return sb10.toString();
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void IsEnabledMessage() {
        int i = this.IsEnabledMessageCompanion;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariableColorUtilsCompanion = ColorUtilsCompanion(i2);
            if (solverVariableColorUtilsCompanion != null) {
                solverVariableColorUtilsCompanion.ColorUtils(this.WakelockPlusApiCodec);
            }
        }
        for (int i3 = 0; i3 < this.WakelockPlusApiCompanioncodec2; i3++) {
            this.ToggleMessageCompanion[i3] = -1;
            this.ToggleMessage[i3] = -1;
        }
        for (int i4 = 0; i4 < this.WakelockPlusApiCompanionExternalSyntheticLambda1; i4++) {
            this.IsEnabledMessage[i4] = -1;
        }
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtils = -1;
    }

    private void ColorUtils() {
        int i = this.WakelockPlusApiCompanioncodec2 * 2;
        this.ToggleMessageCompanion = Arrays.copyOf(this.ToggleMessageCompanion, i);
        this.WakelockPlusApiCompanion = Arrays.copyOf(this.WakelockPlusApiCompanion, i);
        this.WakelockPlusApi = Arrays.copyOf(this.WakelockPlusApi, i);
        this.ColorUtilsCompanion = Arrays.copyOf(this.ColorUtilsCompanion, i);
        this.ToggleMessage = Arrays.copyOf(this.ToggleMessage, i);
        for (int i2 = this.WakelockPlusApiCompanioncodec2; i2 < i; i2++) {
            this.ToggleMessageCompanion[i2] = -1;
            this.ToggleMessage[i2] = -1;
        }
        this.WakelockPlusApiCompanioncodec2 = i;
    }

    private void ColorUtils(SolverVariable solverVariable, int i) {
        int[] iArr;
        int i2 = solverVariable.FlutterError % this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int[] iArr2 = this.IsEnabledMessage;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.ToggleMessage;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.ToggleMessage[i] = -1;
    }

    private void ColorUtils(SolverVariable solverVariable) {
        int[] iArr;
        int i;
        int i2 = solverVariable.FlutterError % this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = this.IsEnabledMessage[i2];
        if (i3 == -1) {
            return;
        }
        int i4 = solverVariable.FlutterError;
        if (this.ToggleMessageCompanion[i3] == i4) {
            int[] iArr2 = this.IsEnabledMessage;
            int[] iArr3 = this.ToggleMessage;
            iArr2[i2] = iArr3[i3];
            iArr3[i3] = -1;
            return;
        }
        while (true) {
            iArr = this.ToggleMessage;
            i = iArr[i3];
            if (i == -1 || this.ToggleMessageCompanion[i] == i4) {
                break;
            } else {
                i3 = i;
            }
        }
        if (i == -1 || this.ToggleMessageCompanion[i] != i4) {
            return;
        }
        iArr[i3] = iArr[i];
        iArr[i] = -1;
    }

    private void FlutterError(int i, SolverVariable solverVariable, float f) {
        this.ToggleMessageCompanion[i] = solverVariable.FlutterError;
        this.WakelockPlusApiCompanion[i] = f;
        this.WakelockPlusApi[i] = -1;
        this.ColorUtilsCompanion[i] = -1;
        solverVariable.IsEnabledMessage(this.WakelockPlusApiCodec);
        solverVariable.ICustomTabsCallbackDefault++;
        this.IsEnabledMessageCompanion++;
    }

    private void ColorUtils(int i, SolverVariable solverVariable, float f) {
        int i2 = 0;
        while (true) {
            if (i2 >= this.WakelockPlusApiCompanioncodec2) {
                i2 = -1;
                break;
            } else if (this.ToggleMessageCompanion[i2] == -1) {
                break;
            } else {
                i2++;
            }
        }
        FlutterError(i2, solverVariable, f);
        if (i != -1) {
            this.WakelockPlusApi[i2] = i;
            int[] iArr = this.ColorUtilsCompanion;
            iArr[i2] = iArr[i];
            iArr[i] = i2;
        } else {
            this.WakelockPlusApi[i2] = -1;
            if (this.IsEnabledMessageCompanion > 0) {
                this.ColorUtilsCompanion[i2] = this.ColorUtils;
                this.ColorUtils = i2;
            } else {
                this.ColorUtilsCompanion[i2] = -1;
            }
        }
        int i3 = this.ColorUtilsCompanion[i2];
        if (i3 != -1) {
            this.WakelockPlusApi[i3] = i2;
        }
        ColorUtils(solverVariable, i2);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtils(SolverVariable solverVariable, float f) {
        float f2 = Messages_gKt;
        if (f > (-f2) && f < f2) {
            ColorUtils(solverVariable, true);
            return;
        }
        if (this.IsEnabledMessageCompanion == 0) {
            FlutterError(0, solverVariable, f);
            ColorUtils(solverVariable, 0);
            this.ColorUtils = 0;
            return;
        }
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(solverVariable);
        if (iIsEnabledMessageCompanion != -1) {
            this.WakelockPlusApiCompanion[iIsEnabledMessageCompanion] = f;
            return;
        }
        if (this.IsEnabledMessageCompanion + 1 >= this.WakelockPlusApiCompanioncodec2) {
            ColorUtils();
        }
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtils;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            if (this.ToggleMessageCompanion[i2] == solverVariable.FlutterError) {
                this.WakelockPlusApiCompanion[i2] = f;
                return;
            }
            if (this.ToggleMessageCompanion[i2] < solverVariable.FlutterError) {
                i3 = i2;
            }
            i2 = this.ColorUtilsCompanion[i2];
            if (i2 == -1) {
                break;
            }
        }
        ColorUtils(i3, solverVariable, f);
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float ColorUtils(SolverVariable solverVariable, boolean z) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(solverVariable);
        if (iIsEnabledMessageCompanion == -1) {
            return 0.0f;
        }
        ColorUtils(solverVariable);
        float f = this.WakelockPlusApiCompanion[iIsEnabledMessageCompanion];
        if (this.ColorUtils == iIsEnabledMessageCompanion) {
            this.ColorUtils = this.ColorUtilsCompanion[iIsEnabledMessageCompanion];
        }
        this.ToggleMessageCompanion[iIsEnabledMessageCompanion] = -1;
        int[] iArr = this.WakelockPlusApi;
        int i = iArr[iIsEnabledMessageCompanion];
        if (i != -1) {
            int[] iArr2 = this.ColorUtilsCompanion;
            iArr2[i] = iArr2[iIsEnabledMessageCompanion];
        }
        int i2 = this.ColorUtilsCompanion[iIsEnabledMessageCompanion];
        if (i2 != -1) {
            iArr[i2] = iArr[iIsEnabledMessageCompanion];
        }
        this.IsEnabledMessageCompanion--;
        solverVariable.ICustomTabsCallbackDefault--;
        if (z) {
            solverVariable.ColorUtils(this.WakelockPlusApiCodec);
        }
        return f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtils(SolverVariable solverVariable, float f, boolean z) {
        float f2 = Messages_gKt;
        if (f <= (-f2) || f >= f2) {
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(solverVariable);
            if (iIsEnabledMessageCompanion == -1) {
                ColorUtils(solverVariable, f);
                return;
            }
            float[] fArr = this.WakelockPlusApiCompanion;
            float f3 = fArr[iIsEnabledMessageCompanion] + f;
            fArr[iIsEnabledMessageCompanion] = f3;
            float f4 = Messages_gKt;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iIsEnabledMessageCompanion] = 0.0f;
            ColorUtils(solverVariable, z);
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float ColorUtilsCompanion(ArrayRow arrayRow, boolean z) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(arrayRow.ColorUtilsCompanion);
        float f = iIsEnabledMessageCompanion != -1 ? this.WakelockPlusApiCompanion[iIsEnabledMessageCompanion] : 0.0f;
        ColorUtils(arrayRow.ColorUtilsCompanion, z);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.IsEnabledMessageCompanion;
        int i = solverVariableValues.IsEnabledMessageCompanion;
        int i2 = solverVariableValues.ColorUtils;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (solverVariableValues.ToggleMessageCompanion[i4] != -1) {
                ColorUtils(this.FlutterError.ColorUtils[solverVariableValues.ToggleMessageCompanion[i4]], solverVariableValues.WakelockPlusApiCompanion[i4] * f, z);
                i3++;
            }
            i4++;
        }
        return f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void IsEnabledMessageCompanion() {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtils;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.WakelockPlusApiCompanion;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.ColorUtilsCompanion[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtilsCompanion(float f) {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.ColorUtils;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.WakelockPlusApiCompanion;
            fArr[i2] = fArr[i2] / f;
            i2 = this.ColorUtilsCompanion[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
