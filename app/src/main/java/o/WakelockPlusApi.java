package o;

/* JADX INFO: loaded from: classes10.dex */
public class WakelockPlusApi {
    public static void IsEnabledMessage(byte[] bArr, byte b, long j) {
        for (int i = 0; i < bArr.length; i++) {
            if (((1 << i) & j) != 0) {
                bArr[i] = (byte) (bArr[i] ^ b);
            }
        }
    }
}
