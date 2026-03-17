package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "p0", "p1", "Landroidx/compose/ui/node/DiffCallback;", "p2", "", "FlutterError", "(IILandroidx/compose/ui/node/DiffCallback;)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MyersDiffKt {
    public static final /* synthetic */ void ColorUtilsCompanion(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0113, code lost:
    
        r26 = r6;
        r23 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0119, code lost:
    
        if ((r18 % 2) != 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011b, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011d, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011e, code lost:
    
        r0 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011f, code lost:
    
        if (r0 > r4) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0121, code lost:
    
        if (r0 == r8) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0123, code lost:
    
        if (r0 == r4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0131, code lost:
    
        if (androidx.compose.ui.node.CenteredArray.ColorUtils(r3, r0 + 1) < androidx.compose.ui.node.CenteredArray.ColorUtils(r3, r0 - 1)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0133, code lost:
    
        r1 = androidx.compose.ui.node.CenteredArray.ColorUtils(r3, r0 - 1);
        r6 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x013c, code lost:
    
        r1 = androidx.compose.ui.node.CenteredArray.ColorUtils(r3, r0 + 1);
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0143, code lost:
    
        r7 = r11 - ((r14 - r6) - r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0148, code lost:
    
        if (r4 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014a, code lost:
    
        if (r6 != r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x014c, code lost:
    
        r15 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014f, code lost:
    
        r15 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0150, code lost:
    
        if (r6 <= r12) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0152, code lost:
    
        if (r7 <= r13) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0154, code lost:
    
        r24 = r11;
        r25 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0160, code lost:
    
        if (r30.FlutterError(r6 - 1, r7 - 1) == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0162, code lost:
    
        r6 = r6 - 1;
        r7 = r7 - 1;
        r11 = r24;
        r14 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
    
        r24 = r11;
        r25 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016f, code lost:
    
        androidx.compose.ui.node.CenteredArray.ColorUtils(r3, r0, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0172, code lost:
    
        if (r5 == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0174, code lost:
    
        r11 = r18 - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0176, code lost:
    
        if (r11 < r8) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0178, code lost:
    
        if (r11 > r4) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017e, code lost:
    
        if (androidx.compose.ui.node.CenteredArray.ColorUtils(r9, r11) < r6) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0180, code lost:
    
        r10[0] = r6;
        r6 = 1;
        r10[1] = r7;
        r7 = 2;
        r10[2] = r1;
        r10[3] = r15;
        r10[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b6, code lost:
    
        r0 = r0 + 2;
        r26 = r26;
        r23 = r23;
        r11 = r24;
        r14 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ca, code lost:
    
        r4 = r4 + 1;
        r6 = r26;
        r5 = 2;
        r7 = r23;
        r11 = r11;
        r14 = r14;
        r8 = r20;
        r15 = r21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(int r28, int r29, androidx.compose.ui.node.DiffCallback r30) {
        /*
            Method dump skipped, instruction units count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MyersDiffKt.FlutterError(int, int, androidx.compose.ui.node.DiffCallback):void");
    }
}
