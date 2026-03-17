package com.bumptech.glide.load.resource.bitmap;

import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class HardwareConfigState {
    private static final File FlutterError = new File("/proc/self/fd");
    private static volatile HardwareConfigState IsEnabledMessage;
    private final int ColorUtils;
    private int ColorUtilsCompanion;
    private boolean IsEnabledMessageCompanion = true;
    private final boolean ToggleMessage;
    private final int ToggleMessageCompanion;

    public static HardwareConfigState FlutterError() {
        if (IsEnabledMessage == null) {
            synchronized (HardwareConfigState.class) {
                if (IsEnabledMessage == null) {
                    IsEnabledMessage = new HardwareConfigState();
                }
            }
        }
        return IsEnabledMessage;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    HardwareConfigState() {
        /*
            r4 = this;
            r4.<init>()
            r0 = 1
            r4.IsEnabledMessageCompanion = r0
            java.lang.String r1 = android.os.Build.MODEL
            r2 = 0
            if (r1 == 0) goto L7a
            java.lang.String r1 = android.os.Build.MODEL
            int r1 = r1.length()
            r3 = 7
            if (r1 >= r3) goto L16
            goto L7a
        L16:
            java.lang.String r1 = android.os.Build.MODEL
            java.lang.String r1 = r1.substring(r2, r3)
            r1.hashCode()
            int r3 = r1.hashCode()
            switch(r3) {
                case -1398613787: goto L63;
                case -1398431166: goto L59;
                case -1398431161: goto L4f;
                case -1398431073: goto L45;
                case -1398431068: goto L3b;
                case -1398343746: goto L31;
                case -1398222624: goto L27;
                default: goto L26;
            }
        L26:
            goto L6d
        L27:
            java.lang.String r3 = "SM-N935"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = 6
            goto L6e
        L31:
            java.lang.String r3 = "SM-J720"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = 5
            goto L6e
        L3b:
            java.lang.String r3 = "SM-G965"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = 4
            goto L6e
        L45:
            java.lang.String r3 = "SM-G960"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = 3
            goto L6e
        L4f:
            java.lang.String r3 = "SM-G935"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = 2
            goto L6e
        L59:
            java.lang.String r3 = "SM-G930"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = r0
            goto L6e
        L63:
            java.lang.String r3 = "SM-A520"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6d
            r1 = r2
            goto L6e
        L6d:
            r1 = -1
        L6e:
            switch(r1) {
                case 0: goto L72;
                case 1: goto L72;
                case 2: goto L72;
                case 3: goto L72;
                case 4: goto L72;
                case 5: goto L72;
                case 6: goto L72;
                default: goto L71;
            }
        L71:
            goto L7a
        L72:
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r1 == r3) goto L79
            goto L7a
        L79:
            r0 = r2
        L7a:
            r4.ToggleMessage = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L89
            r0 = 20000(0x4e20, float:2.8026E-41)
            r4.ColorUtils = r0
            r4.ToggleMessageCompanion = r2
            return
        L89:
            r0 = 700(0x2bc, float:9.81E-43)
            r4.ColorUtils = r0
            r0 = 128(0x80, float:1.8E-43)
            r4.ToggleMessageCompanion = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.HardwareConfigState.<init>():void");
    }

    public final boolean FlutterError(int i, int i2, boolean z, boolean z2) {
        int i3;
        return z && this.ToggleMessage && Build.VERSION.SDK_INT >= 26 && !z2 && i >= (i3 = this.ToggleMessageCompanion) && i2 >= i3 && ColorUtils();
    }

    private boolean ColorUtils() {
        boolean z;
        synchronized (this) {
            boolean z2 = true;
            int i = this.ColorUtilsCompanion + 1;
            this.ColorUtilsCompanion = i;
            if (i >= 50) {
                this.ColorUtilsCompanion = 0;
                if (FlutterError.list().length >= this.ColorUtils) {
                    z2 = false;
                }
                this.IsEnabledMessageCompanion = z2;
                if (!z2) {
                    Log.isLoggable("Downsampler", 5);
                }
            }
            z = this.IsEnabledMessageCompanion;
        }
        return z;
    }
}
