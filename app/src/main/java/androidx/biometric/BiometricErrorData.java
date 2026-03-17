package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
class BiometricErrorData {
    final int ColorUtils;
    final CharSequence ColorUtilsCompanion;

    BiometricErrorData(int i, CharSequence charSequence) {
        this.ColorUtils = i;
        this.ColorUtilsCompanion = charSequence;
    }

    public int hashCode() {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(this.ColorUtils);
        CharSequence charSequence = this.ColorUtilsCompanion;
        objArr[1] = charSequence != null ? charSequence.toString() : null;
        return Arrays.hashCode(objArr);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BiometricErrorData)) {
            return false;
        }
        BiometricErrorData biometricErrorData = (BiometricErrorData) obj;
        if (this.ColorUtils != biometricErrorData.ColorUtils) {
            return false;
        }
        CharSequence charSequence = biometricErrorData.ColorUtilsCompanion;
        CharSequence charSequence2 = this.ColorUtilsCompanion;
        String string = charSequence2 != null ? charSequence2.toString() : null;
        String string2 = charSequence != null ? charSequence.toString() : null;
        return (string == null && string2 == null) || (string != null && string.equals(string2));
    }
}
