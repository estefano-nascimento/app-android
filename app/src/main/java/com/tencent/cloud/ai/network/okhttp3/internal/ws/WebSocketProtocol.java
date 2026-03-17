package com.tencent.cloud.ai.network.okhttp3.internal.ws;

import com.tencent.cloud.ai.network.okio.e;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketProtocol {
    public WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }

    public static void ColorUtils(e.b bVar, byte[] bArr) {
        long j;
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = bVar.IsEnabledMessageCompanion;
            int i2 = bVar.ToggleMessage;
            int i3 = bVar.WakelockPlusApiCompanion;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
            j = bVar.IsEnabledMessage;
            if (j == bVar.FlutterError.IsEnabledMessage) {
                throw new IllegalStateException();
            }
        } while ((j == -1 ? bVar.ColorUtils(0L) : bVar.ColorUtils(j + ((long) (bVar.WakelockPlusApiCompanion - bVar.ToggleMessage)))) != -1);
    }

    public static String IsEnabledMessageCompanion(int i) {
        if (i < 1000 || i >= 5000) {
            StringBuilder sb = new StringBuilder("Code must be in range [1000,5000): ");
            sb.append(i);
            return sb.toString();
        }
        if ((i < 1004 || i > 1006) && (i < 1012 || i > 2999)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("Code ");
        sb2.append(i);
        sb2.append(" is reserved and may not be used.");
        return sb2.toString();
    }
}
