package androidx.media3.extractor.mp4;

import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackEncryptionBox {
    public final boolean ColorUtils;
    public final byte[] ColorUtilsCompanion;
    public final int FlutterError;
    public final String IsEnabledMessage;
    public final TrackOutput.CryptoData IsEnabledMessageCompanion;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TrackEncryptionBox(boolean r5, java.lang.String r6, int r7, byte[] r8, int r9, int r10, byte[] r11) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            if (r11 == 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r1
        Lf:
            r2 = r2 ^ r3
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r2)
            r4.ColorUtils = r5
            r4.IsEnabledMessage = r6
            r4.FlutterError = r7
            r4.ColorUtilsCompanion = r11
            androidx.media3.extractor.TrackOutput$CryptoData r5 = new androidx.media3.extractor.TrackOutput$CryptoData
            if (r6 != 0) goto L20
            goto L77
        L20:
            r6.hashCode()
            int r7 = r6.hashCode()
            r11 = 3
            r2 = 2
            switch(r7) {
                case 3046605: goto L4b;
                case 3046671: goto L41;
                case 3049879: goto L37;
                case 3049895: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L54
        L2d:
            java.lang.String r7 = "cens"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L54
            r0 = r11
            goto L55
        L37:
            java.lang.String r7 = "cenc"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L54
            r0 = r2
            goto L55
        L41:
            java.lang.String r7 = "cbcs"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L54
            r0 = r1
            goto L55
        L4b:
            java.lang.String r7 = "cbc1"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L54
            goto L55
        L54:
            r0 = -1
        L55:
            if (r0 == 0) goto L76
            if (r0 == r1) goto L76
            if (r0 == r2) goto L77
            if (r0 == r11) goto L77
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r11 = "Unsupported protection scheme type '"
            r7.<init>(r11)
            r7.append(r6)
            java.lang.String r6 = "'. Assuming AES-CTR crypto mode."
            r7.append(r6)
            java.lang.String r6 = "TrackEncryptionBox"
            java.lang.String r7 = r7.toString()
            androidx.media3.common.util.Log.ColorUtils(r6, r7)
            goto L77
        L76:
            r1 = r2
        L77:
            r5.<init>(r1, r8, r9, r10)
            r4.IsEnabledMessageCompanion = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.TrackEncryptionBox.<init>(boolean, java.lang.String, int, byte[], int, int, byte[]):void");
    }
}
