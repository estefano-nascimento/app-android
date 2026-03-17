package androidx.media3.extractor.mp4;

/* JADX INFO: loaded from: classes6.dex */
public final class SmtaAtomUtil {
    private SmtaAtomUtil() {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.media3.common.Metadata ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray r11, int r12) {
        /*
            r0 = 12
            r11.IsEnabledMessageCompanion(r0)
        L5:
            int r1 = r11.ColorUtils
            r2 = 0
            if (r1 >= r12) goto La4
            int r1 = r11.ColorUtils
            int r3 = r11.FlutterError()
            int r4 = r11.FlutterError()
            r5 = 1935766900(0x73617574, float:1.7862687E31)
            r6 = 0
            r7 = 1
            if (r4 != r5) goto L95
            r1 = 16
            if (r3 >= r1) goto L20
            return r2
        L20:
            r1 = 4
            r11.IsEnabledMessageCompanion(r1)
            r1 = -1
            r3 = r6
            r4 = r3
        L27:
            r5 = 2
            if (r3 >= r5) goto L4c
            byte[] r5 = r11.IsEnabledMessage
            int r8 = r11.ColorUtils
            int r9 = r8 + 1
            r11.ColorUtils = r9
            r5 = r5[r8]
            r5 = r5 & 255(0xff, float:3.57E-43)
            byte[] r8 = r11.IsEnabledMessage
            int r9 = r11.ColorUtils
            int r10 = r9 + 1
            r11.ColorUtils = r10
            r8 = r8[r9]
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r5 != 0) goto L46
            r1 = r8
            goto L49
        L46:
            if (r5 != r7) goto L49
            r4 = r8
        L49:
            int r3 = r3 + 1
            goto L27
        L4c:
            r3 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r1 != r0) goto L54
            r11 = 240(0xf0, float:3.36E-43)
            goto L82
        L54:
            r5 = 13
            if (r1 != r5) goto L5b
            r11 = 120(0x78, float:1.68E-43)
            goto L82
        L5b:
            r5 = 21
            if (r1 != r5) goto L81
            int r1 = r11.ColorUtilsCompanion
            int r5 = r11.ColorUtils
            int r1 = r1 - r5
            r5 = 8
            if (r1 < r5) goto L81
            int r1 = r11.ColorUtils
            int r1 = r1 + r5
            if (r1 > r12) goto L81
            int r12 = r11.FlutterError()
            int r1 = r11.FlutterError()
            if (r12 < r0) goto L81
            r12 = 1936877170(0x73726672, float:1.9204921E31)
            if (r1 != r12) goto L81
            int r11 = r11.ArtificialStackFrames()
            goto L82
        L81:
            r11 = r3
        L82:
            if (r11 != r3) goto L85
            return r2
        L85:
            androidx.media3.common.Metadata$Entry[] r12 = new androidx.media3.common.Metadata.Entry[r7]
            androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry r0 = new androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry
            float r11 = (float) r11
            r0.<init>(r11, r4)
            r12[r6] = r0
            androidx.media3.common.Metadata r11 = new androidx.media3.common.Metadata
            r11.<init>(r12)
            return r11
        L95:
            int r1 = r1 + r3
            if (r1 < 0) goto L9d
            int r2 = r11.ColorUtilsCompanion
            if (r1 > r2) goto L9d
            r6 = r7
        L9d:
            androidx.media3.common.util.Assertions.ColorUtilsCompanion(r6)
            r11.ColorUtils = r1
            goto L5
        La4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.SmtaAtomUtil.ColorUtilsCompanion(androidx.media3.common.util.ParsableByteArray, int):androidx.media3.common.Metadata");
    }
}
