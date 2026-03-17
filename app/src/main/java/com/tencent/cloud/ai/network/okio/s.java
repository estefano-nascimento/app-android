package com.tencent.cloud.ai.network.okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class s {
    public int ColorUtils;
    public boolean ColorUtilsCompanion;
    public int FlutterError;
    public boolean IsEnabledMessage;
    public final byte[] IsEnabledMessageCompanion;
    public s Messages_gKt;
    public s WakelockPlusApiCompanion;

    public s() {
        this.IsEnabledMessageCompanion = new byte[8192];
        this.ColorUtilsCompanion = true;
        this.IsEnabledMessage = false;
    }

    @Nullable
    public final s IsEnabledMessage() {
        s sVar = this.Messages_gKt;
        s sVar2 = sVar != this ? sVar : null;
        s sVar3 = this.WakelockPlusApiCompanion;
        sVar3.Messages_gKt = sVar;
        this.Messages_gKt.WakelockPlusApiCompanion = sVar3;
        this.Messages_gKt = null;
        this.WakelockPlusApiCompanion = null;
        return sVar2;
    }

    public s(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.IsEnabledMessageCompanion = bArr;
        this.FlutterError = i;
        this.ColorUtils = i2;
        this.IsEnabledMessage = z;
        this.ColorUtilsCompanion = z2;
    }

    public final void ColorUtilsCompanion(s sVar, int i) {
        if (sVar.ColorUtilsCompanion) {
            int i2 = sVar.ColorUtils;
            int i3 = i2 + i;
            if (i3 > 8192) {
                if (!sVar.IsEnabledMessage) {
                    int i4 = sVar.FlutterError;
                    if (i3 - i4 <= 8192) {
                        byte[] bArr = sVar.IsEnabledMessageCompanion;
                        System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
                        sVar.ColorUtils -= sVar.FlutterError;
                        sVar.FlutterError = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.IsEnabledMessageCompanion, this.FlutterError, sVar.IsEnabledMessageCompanion, sVar.ColorUtils, i);
            sVar.ColorUtils += i;
            this.FlutterError += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
