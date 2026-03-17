package br.com.topaz.f1;

/* JADX INFO: loaded from: classes6.dex */
public class t {
    public int a(char[] cArr, char[] cArr2) {
        int[] iArr = new int[cArr2.length + 1];
        for (int i = 0; i < cArr2.length + 1; i++) {
            iArr[i] = i;
        }
        int i2 = 1;
        while (i2 < cArr.length + 1) {
            int[] iArr2 = new int[cArr2.length + 1];
            iArr2[0] = i2;
            for (int i3 = 1; i3 < cArr2.length + 1; i3++) {
                int i4 = iArr[i3];
                int i5 = i3 - 1;
                int i6 = iArr2[i5];
                int i7 = iArr[i5];
                if (cArr[i2 - 1] != cArr2[i5]) {
                    i7++;
                }
                iArr2[i3] = Math.min(Math.min(i4 + 1, i6 + 1), i7);
            }
            i2++;
            iArr = iArr2;
        }
        return iArr[cArr2.length];
    }
}
