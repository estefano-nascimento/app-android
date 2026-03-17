package com.tencent.cloud.ai.network.okio;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class u extends ByteString {
    public final transient int[] ToggleMessageCompanion;
    public final transient byte[][] WakelockPlusApi;

    public u(e eVar, int i) {
        super(null);
        y.IsEnabledMessage(eVar.IsEnabledMessage, 0L, i);
        s sVar = eVar.ColorUtils;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = sVar.ColorUtils;
            int i6 = sVar.FlutterError;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            sVar = sVar.Messages_gKt;
        }
        this.WakelockPlusApi = new byte[i4][];
        this.ToggleMessageCompanion = new int[i4 * 2];
        s sVar2 = eVar.ColorUtils;
        int i7 = 0;
        while (i2 < i) {
            this.WakelockPlusApi[i7] = sVar2.IsEnabledMessageCompanion;
            i2 += sVar2.ColorUtils - sVar2.FlutterError;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.ToggleMessageCompanion;
            iArr[i7] = i2;
            iArr[this.WakelockPlusApi.length + i7] = sVar2.FlutterError;
            sVar2.IsEnabledMessage = true;
            i7++;
            sVar2 = sVar2.Messages_gKt;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final byte ColorUtilsCompanion(int i) {
        y.IsEnabledMessage(this.ToggleMessageCompanion[this.WakelockPlusApi.length - 1], i, 1L);
        int iBinarySearch = Arrays.binarySearch(this.ToggleMessageCompanion, 0, this.WakelockPlusApi.length, i + 1);
        if (iBinarySearch < 0) {
            iBinarySearch = ~iBinarySearch;
        }
        int i2 = iBinarySearch != 0 ? this.ToggleMessageCompanion[iBinarySearch - 1] : 0;
        int[] iArr = this.ToggleMessageCompanion;
        byte[][] bArr = this.WakelockPlusApi;
        return bArr[iBinarySearch][(i - i2) + iArr[bArr.length + iBinarySearch]];
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final int FlutterError() {
        return this.ToggleMessageCompanion[this.WakelockPlusApi.length - 1];
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final boolean FlutterError(ByteString byteString, int i, int i2) {
        int[] iArr = this.ToggleMessageCompanion;
        byte[][] bArr = this.WakelockPlusApi;
        if (iArr[bArr.length - 1] - i2 < 0) {
            return false;
        }
        int iBinarySearch = Arrays.binarySearch(iArr, 0, bArr.length, 1);
        if (iBinarySearch < 0) {
            iBinarySearch = ~iBinarySearch;
        }
        int i3 = 0;
        while (i2 > 0) {
            int i4 = iBinarySearch == 0 ? 0 : this.ToggleMessageCompanion[iBinarySearch - 1];
            int iMin = Math.min(i2, ((this.ToggleMessageCompanion[iBinarySearch] - i4) + i4) - i3);
            int[] iArr2 = this.ToggleMessageCompanion;
            byte[][] bArr2 = this.WakelockPlusApi;
            if (!byteString.ColorUtilsCompanion(i, bArr2[iBinarySearch], (i3 - i4) + iArr2[bArr2.length + iBinarySearch], iMin)) {
                return false;
            }
            i3 += iMin;
            i += iMin;
            i2 -= iMin;
            iBinarySearch++;
        }
        return true;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final byte[] Messages_gKt() {
        int[] iArr = this.ToggleMessageCompanion;
        byte[][] bArr = this.WakelockPlusApi;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.ToggleMessageCompanion;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.WakelockPlusApi[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            int iFlutterError = byteString.FlutterError();
            int[] iArr = this.ToggleMessageCompanion;
            byte[][] bArr = this.WakelockPlusApi;
            if (iFlutterError == iArr[bArr.length - 1] && FlutterError(byteString, 0, iArr[bArr.length - 1])) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final int hashCode() {
        int i = this.ColorUtils;
        if (i != 0) {
            return i;
        }
        int length = this.WakelockPlusApi.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.WakelockPlusApi[i2];
            int[] iArr = this.ToggleMessageCompanion;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            for (int i7 = i5; i7 < (i6 - i4) + i5; i7++) {
                i3 = (i3 * 31) + bArr[i7];
            }
            i2++;
            i4 = i6;
        }
        this.ColorUtils = i3;
        return i3;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final void ColorUtils(e eVar) {
        int length = this.WakelockPlusApi.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.ToggleMessageCompanion;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            s sVar = new s(this.WakelockPlusApi[i], i3, (i3 + i4) - i2, true, false);
            s sVar2 = eVar.ColorUtils;
            if (sVar2 == null) {
                sVar.WakelockPlusApiCompanion = sVar;
                sVar.Messages_gKt = sVar;
                eVar.ColorUtils = sVar;
            } else {
                s sVar3 = sVar2.WakelockPlusApiCompanion;
                sVar.WakelockPlusApiCompanion = sVar3;
                sVar.Messages_gKt = sVar3.Messages_gKt;
                sVar3.Messages_gKt.WakelockPlusApiCompanion = sVar;
                sVar3.Messages_gKt = sVar;
            }
            i++;
            i2 = i4;
        }
        eVar.IsEnabledMessage += (long) i2;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final boolean ColorUtilsCompanion(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            int[] iArr = this.ToggleMessageCompanion;
            byte[][] bArr2 = this.WakelockPlusApi;
            if (i <= iArr[bArr2.length - 1] - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
                int iBinarySearch = Arrays.binarySearch(iArr, 0, bArr2.length, i + 1);
                if (iBinarySearch < 0) {
                    iBinarySearch = ~iBinarySearch;
                }
                while (i3 > 0) {
                    int i4 = iBinarySearch == 0 ? 0 : this.ToggleMessageCompanion[iBinarySearch - 1];
                    int iMin = Math.min(i3, ((this.ToggleMessageCompanion[iBinarySearch] - i4) + i4) - i);
                    int[] iArr2 = this.ToggleMessageCompanion;
                    byte[][] bArr3 = this.WakelockPlusApi;
                    if (!y.IsEnabledMessageCompanion(bArr3[iBinarySearch], (i - i4) + iArr2[bArr3.length + iBinarySearch], bArr, i2, iMin)) {
                        return false;
                    }
                    i += iMin;
                    i2 += iMin;
                    i3 -= iMin;
                    iBinarySearch++;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final String IsEnabledMessage() {
        return new ByteString(Messages_gKt()).IsEnabledMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final String ColorUtilsCompanion() {
        return new ByteString(Messages_gKt()).ColorUtilsCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final ByteString IsEnabledMessageCompanion() {
        return new ByteString(Messages_gKt()).IsEnabledMessageCompanion();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final ByteString ColorUtils() {
        return new ByteString(Messages_gKt()).ColorUtils();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final ByteString ColorUtilsCompanion(int i, int i2) {
        return new ByteString(Messages_gKt()).ColorUtilsCompanion(i, i2);
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final ByteString ToggleMessage() {
        return new ByteString(Messages_gKt()).ToggleMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final String toString() {
        return new ByteString(Messages_gKt()).toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.ByteString
    public final String WakelockPlusApiCompanion() {
        return new ByteString(Messages_gKt()).WakelockPlusApiCompanion();
    }
}
