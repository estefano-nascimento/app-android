package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.ArrayRow;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {
    private static float IsEnabledMessage = 0.001f;
    protected final Cache FlutterError;
    private final ArrayRow WakelockPlusApiCodec;
    int ColorUtils = 0;
    private int ColorUtilsCompanion = 8;
    private SolverVariable IsEnabledMessageCompanion = null;
    private int[] ToggleMessage = new int[8];
    private int[] WakelockPlusApiCompanion = new int[8];
    private float[] ToggleMessageCompanion = new float[8];
    private int WakelockPlusApi = -1;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
    private boolean Messages_gKt = false;

    ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        this.WakelockPlusApiCodec = arrayRow;
        this.FlutterError = cache;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtils(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            ColorUtils(solverVariable, true);
            return;
        }
        int i = this.WakelockPlusApi;
        if (i == -1) {
            this.WakelockPlusApi = 0;
            this.ToggleMessageCompanion[0] = f;
            this.ToggleMessage[0] = solverVariable.FlutterError;
            this.WakelockPlusApiCompanion[this.WakelockPlusApi] = -1;
            solverVariable.ICustomTabsCallbackDefault++;
            solverVariable.IsEnabledMessage(this.WakelockPlusApiCodec);
            this.ColorUtils++;
            if (this.Messages_gKt) {
                return;
            }
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
            int[] iArr = this.ToggleMessage;
            if (i2 >= iArr.length) {
                this.Messages_gKt = true;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.ColorUtils; i4++) {
            if (this.ToggleMessage[i] == solverVariable.FlutterError) {
                this.ToggleMessageCompanion[i] = f;
                return;
            }
            if (this.ToggleMessage[i] < solverVariable.FlutterError) {
                i3 = i;
            }
            i = this.WakelockPlusApiCompanion[i];
        }
        int length = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (this.Messages_gKt) {
            int[] iArr2 = this.ToggleMessage;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length++;
        }
        int[] iArr3 = this.ToggleMessage;
        if (length >= iArr3.length && this.ColorUtils < iArr3.length) {
            int i5 = 0;
            while (true) {
                int[] iArr4 = this.ToggleMessage;
                if (i5 >= iArr4.length) {
                    break;
                }
                if (iArr4[i5] == -1) {
                    length = i5;
                    break;
                }
                i5++;
            }
        }
        int[] iArr5 = this.ToggleMessage;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i6 = this.ColorUtilsCompanion * 2;
            this.ColorUtilsCompanion = i6;
            this.Messages_gKt = false;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = length - 1;
            this.ToggleMessageCompanion = Arrays.copyOf(this.ToggleMessageCompanion, i6);
            this.ToggleMessage = Arrays.copyOf(this.ToggleMessage, this.ColorUtilsCompanion);
            this.WakelockPlusApiCompanion = Arrays.copyOf(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
        }
        this.ToggleMessage[length] = solverVariable.FlutterError;
        this.ToggleMessageCompanion[length] = f;
        if (i3 != -1) {
            int[] iArr6 = this.WakelockPlusApiCompanion;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.WakelockPlusApiCompanion[length] = this.WakelockPlusApi;
            this.WakelockPlusApi = length;
        }
        solverVariable.ICustomTabsCallbackDefault++;
        solverVariable.IsEnabledMessage(this.WakelockPlusApiCodec);
        int i7 = this.ColorUtils + 1;
        this.ColorUtils = i7;
        if (!this.Messages_gKt) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1++;
        }
        int[] iArr7 = this.ToggleMessage;
        if (i7 >= iArr7.length) {
            this.Messages_gKt = true;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 >= iArr7.length) {
            this.Messages_gKt = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtils(SolverVariable solverVariable, float f, boolean z) {
        float f2 = IsEnabledMessage;
        if (f <= (-f2) || f >= f2) {
            int i = this.WakelockPlusApi;
            if (i == -1) {
                this.WakelockPlusApi = 0;
                this.ToggleMessageCompanion[0] = f;
                this.ToggleMessage[0] = solverVariable.FlutterError;
                this.WakelockPlusApiCompanion[this.WakelockPlusApi] = -1;
                solverVariable.ICustomTabsCallbackDefault++;
                solverVariable.IsEnabledMessage(this.WakelockPlusApiCodec);
                this.ColorUtils++;
                if (this.Messages_gKt) {
                    return;
                }
                int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
                int[] iArr = this.ToggleMessage;
                if (i2 >= iArr.length) {
                    this.Messages_gKt = true;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.ColorUtils; i4++) {
                if (this.ToggleMessage[i] == solverVariable.FlutterError) {
                    float[] fArr = this.ToggleMessageCompanion;
                    float f3 = fArr[i] + f;
                    float f4 = IsEnabledMessage;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.WakelockPlusApi) {
                            this.WakelockPlusApi = this.WakelockPlusApiCompanion[i];
                        } else {
                            int[] iArr2 = this.WakelockPlusApiCompanion;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.ColorUtils(this.WakelockPlusApiCodec);
                        }
                        if (this.Messages_gKt) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
                        }
                        solverVariable.ICustomTabsCallbackDefault--;
                        this.ColorUtils--;
                        return;
                    }
                    return;
                }
                if (this.ToggleMessage[i] < solverVariable.FlutterError) {
                    i3 = i;
                }
                i = this.WakelockPlusApiCompanion[i];
            }
            int length = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (this.Messages_gKt) {
                int[] iArr3 = this.ToggleMessage;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length++;
            }
            int[] iArr4 = this.ToggleMessage;
            if (length >= iArr4.length && this.ColorUtils < iArr4.length) {
                int i5 = 0;
                while (true) {
                    int[] iArr5 = this.ToggleMessage;
                    if (i5 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i5] == -1) {
                        length = i5;
                        break;
                    }
                    i5++;
                }
            }
            int[] iArr6 = this.ToggleMessage;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i6 = this.ColorUtilsCompanion * 2;
                this.ColorUtilsCompanion = i6;
                this.Messages_gKt = false;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = length - 1;
                this.ToggleMessageCompanion = Arrays.copyOf(this.ToggleMessageCompanion, i6);
                this.ToggleMessage = Arrays.copyOf(this.ToggleMessage, this.ColorUtilsCompanion);
                this.WakelockPlusApiCompanion = Arrays.copyOf(this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
            }
            this.ToggleMessage[length] = solverVariable.FlutterError;
            this.ToggleMessageCompanion[length] = f;
            if (i3 != -1) {
                int[] iArr7 = this.WakelockPlusApiCompanion;
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                this.WakelockPlusApiCompanion[length] = this.WakelockPlusApi;
                this.WakelockPlusApi = length;
            }
            solverVariable.ICustomTabsCallbackDefault++;
            solverVariable.IsEnabledMessage(this.WakelockPlusApiCodec);
            this.ColorUtils++;
            if (!this.Messages_gKt) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1++;
            }
            int i7 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int[] iArr8 = this.ToggleMessage;
            if (i7 >= iArr8.length) {
                this.Messages_gKt = true;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float ColorUtilsCompanion(ArrayRow arrayRow, boolean z) {
        float fIsEnabledMessage = IsEnabledMessage(arrayRow.ColorUtilsCompanion);
        ColorUtils(arrayRow.ColorUtilsCompanion, z);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = arrayRowVariables.ColorUtilsCompanion();
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            SolverVariable solverVariableColorUtilsCompanion = arrayRowVariables.ColorUtilsCompanion(i);
            ColorUtils(solverVariableColorUtilsCompanion, arrayRowVariables.IsEnabledMessage(solverVariableColorUtilsCompanion) * fIsEnabledMessage, z);
        }
        return fIsEnabledMessage;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float ColorUtils(SolverVariable solverVariable, boolean z) {
        if (this.IsEnabledMessageCompanion == solverVariable) {
            this.IsEnabledMessageCompanion = null;
        }
        int i = this.WakelockPlusApi;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.ColorUtils) {
            if (this.ToggleMessage[i] == solverVariable.FlutterError) {
                if (i == this.WakelockPlusApi) {
                    this.WakelockPlusApi = this.WakelockPlusApiCompanion[i];
                } else {
                    int[] iArr = this.WakelockPlusApiCompanion;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.ColorUtils(this.WakelockPlusApiCodec);
                }
                solverVariable.ICustomTabsCallbackDefault--;
                this.ColorUtils--;
                this.ToggleMessage[i] = -1;
                if (this.Messages_gKt) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
                }
                return this.ToggleMessageCompanion[i];
            }
            i2++;
            i3 = i;
            i = this.WakelockPlusApiCompanion[i];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void IsEnabledMessage() {
        int i = this.WakelockPlusApi;
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            SolverVariable solverVariable = this.FlutterError.ColorUtils[this.ToggleMessage[i]];
            if (solverVariable != null) {
                solverVariable.ColorUtils(this.WakelockPlusApiCodec);
            }
            i = this.WakelockPlusApiCompanion[i];
        }
        this.WakelockPlusApi = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        this.Messages_gKt = false;
        this.ColorUtils = 0;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final boolean FlutterError(SolverVariable solverVariable) {
        int i = this.WakelockPlusApi;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            if (this.ToggleMessage[i] == solverVariable.FlutterError) {
                return true;
            }
            i = this.WakelockPlusApiCompanion[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void IsEnabledMessageCompanion() {
        int i = this.WakelockPlusApi;
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            float[] fArr = this.ToggleMessageCompanion;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.WakelockPlusApiCompanion[i];
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final void ColorUtilsCompanion(float f) {
        int i = this.WakelockPlusApi;
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            float[] fArr = this.ToggleMessageCompanion;
            fArr[i] = fArr[i] / f;
            i = this.WakelockPlusApiCompanion[i];
        }
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final SolverVariable ColorUtilsCompanion(int i) {
        int i2 = this.WakelockPlusApi;
        for (int i3 = 0; i2 != -1 && i3 < this.ColorUtils; i3++) {
            if (i3 == i) {
                return this.FlutterError.ColorUtils[this.ToggleMessage[i2]];
            }
            i2 = this.WakelockPlusApiCompanion[i2];
        }
        return null;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float IsEnabledMessage(int i) {
        int i2 = this.WakelockPlusApi;
        for (int i3 = 0; i2 != -1 && i3 < this.ColorUtils; i3++) {
            if (i3 == i) {
                return this.ToggleMessageCompanion[i2];
            }
            i2 = this.WakelockPlusApiCompanion[i2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final float IsEnabledMessage(SolverVariable solverVariable) {
        int i = this.WakelockPlusApi;
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            if (this.ToggleMessage[i] == solverVariable.FlutterError) {
                return this.ToggleMessageCompanion[i];
            }
            i = this.WakelockPlusApiCompanion[i];
        }
        return 0.0f;
    }

    public String toString() {
        int i = this.WakelockPlusApi;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.ColorUtils; i2++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(" -> ");
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            sb2.append(this.ToggleMessageCompanion[i]);
            sb2.append(" : ");
            String string3 = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string3);
            sb3.append(this.FlutterError.ColorUtils[this.ToggleMessage[i]]);
            string = sb3.toString();
            i = this.WakelockPlusApiCompanion[i];
        }
        return string;
    }

    @Override // androidx.constraintlayout.solver.ArrayRow.ArrayRowVariables
    public final int ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
