package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class SolverVariable {
    private static int ICustomTabsCallback = 1;
    public boolean ColorUtilsCompanion;
    private String CoroutineDebuggingKt;
    public float IsEnabledMessageCompanion;
    Type WakelockPlusApiCompanionExternalSyntheticLambda1;
    public int FlutterError = -1;
    int ColorUtils = -1;
    public int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    public boolean ToggleMessage = false;
    float[] ArtificialStackFrames = new float[9];
    float[] IsEnabledMessage = new float[9];
    ArrayRow[] WakelockPlusApiCompanion = new ArrayRow[16];
    int Messages_gKt = 0;
    public int ICustomTabsCallbackDefault = 0;
    boolean WakelockPlusApi = false;
    int WakelockPlusApiCompanioncodec2 = -1;
    float WakelockPlusApiCodec = 0.0f;
    HashSet<ArrayRow> ToggleMessageCompanion = null;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.SolverVariable$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[Type.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[Type.UNRESTRICTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[Type.CONSTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[Type.SLACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[Type.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessage[Type.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public SolverVariable(Type type) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = type;
    }

    public final void IsEnabledMessage(ArrayRow arrayRow) {
        int i = 0;
        while (true) {
            int i2 = this.Messages_gKt;
            if (i < i2) {
                if (this.WakelockPlusApiCompanion[i] == arrayRow) {
                    return;
                } else {
                    i++;
                }
            } else {
                ArrayRow[] arrayRowArr = this.WakelockPlusApiCompanion;
                if (i2 >= arrayRowArr.length) {
                    this.WakelockPlusApiCompanion = (ArrayRow[]) Arrays.copyOf(arrayRowArr, arrayRowArr.length * 2);
                }
                ArrayRow[] arrayRowArr2 = this.WakelockPlusApiCompanion;
                int i3 = this.Messages_gKt;
                arrayRowArr2[i3] = arrayRow;
                this.Messages_gKt = i3 + 1;
                return;
            }
        }
    }

    public final void ColorUtils(ArrayRow arrayRow) {
        int i = this.Messages_gKt;
        int i2 = 0;
        while (i2 < i) {
            if (this.WakelockPlusApiCompanion[i2] == arrayRow) {
                while (i2 < i - 1) {
                    ArrayRow[] arrayRowArr = this.WakelockPlusApiCompanion;
                    int i3 = i2 + 1;
                    arrayRowArr[i2] = arrayRowArr[i3];
                    i2 = i3;
                }
                this.Messages_gKt--;
                return;
            }
            i2++;
        }
    }

    public final void ColorUtilsCompanion(LinearSystem linearSystem, ArrayRow arrayRow) {
        int i = this.Messages_gKt;
        for (int i2 = 0; i2 < i; i2++) {
            this.WakelockPlusApiCompanion[i2].ColorUtilsCompanion(linearSystem, arrayRow, false);
        }
        this.Messages_gKt = 0;
    }

    public final void IsEnabledMessage(LinearSystem linearSystem, float f) {
        this.IsEnabledMessageCompanion = f;
        this.ToggleMessage = true;
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.WakelockPlusApiCodec = 0.0f;
        int i = this.Messages_gKt;
        this.ColorUtils = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.WakelockPlusApiCompanion[i2].FlutterError(linearSystem, this, false);
        }
        this.Messages_gKt = 0;
    }

    public final void ColorUtils() {
        this.CoroutineDebuggingKt = null;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Type.UNKNOWN;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        this.FlutterError = -1;
        this.ColorUtils = -1;
        this.IsEnabledMessageCompanion = 0.0f;
        this.ToggleMessage = false;
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanioncodec2 = -1;
        this.WakelockPlusApiCodec = 0.0f;
        int i = this.Messages_gKt;
        for (int i2 = 0; i2 < i; i2++) {
            this.WakelockPlusApiCompanion[i2] = null;
        }
        this.Messages_gKt = 0;
        this.ICustomTabsCallbackDefault = 0;
        this.ColorUtilsCompanion = false;
        Arrays.fill(this.IsEnabledMessage, 0.0f);
    }

    public String toString() {
        if (this.CoroutineDebuggingKt != null) {
            StringBuilder sb = new StringBuilder("");
            sb.append(this.CoroutineDebuggingKt);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(this.FlutterError);
        return sb2.toString();
    }

    static void ColorUtilsCompanion() {
        ICustomTabsCallback++;
    }
}
