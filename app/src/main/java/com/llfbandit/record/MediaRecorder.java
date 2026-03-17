package com.llfbandit.record;

import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class MediaRecorder implements RecorderBase {
    private String ColorUtils;
    private final Context IsEnabledMessage;
    private boolean ColorUtilsCompanion = false;
    private boolean FlutterError = false;
    private android.media.MediaRecorder WakelockPlusApi = null;
    private Double IsEnabledMessageCompanion = Double.valueOf(-160.0d);

    MediaRecorder(Context context) {
        this.IsEnabledMessage = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    @Override // com.llfbandit.record.RecorderBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(java.lang.String r6, java.lang.String r7, int r8, int r9, int r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.llfbandit.record.MediaRecorder.ColorUtilsCompanion(java.lang.String, java.lang.String, int, int, int):void");
    }

    @Override // com.llfbandit.record.RecorderBase
    public final String ToggleMessageCompanion() {
        Messages_gKt();
        return this.ColorUtils;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void ColorUtilsCompanion() {
        android.media.MediaRecorder mediaRecorder;
        if (Build.VERSION.SDK_INT < 24 || (mediaRecorder = this.WakelockPlusApi) == null) {
            return;
        }
        try {
            if (this.ColorUtilsCompanion) {
                mediaRecorder.pause();
                this.FlutterError = true;
            }
        } catch (IllegalStateException e) {
            e.getMessage();
        }
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void WakelockPlusApi() {
        android.media.MediaRecorder mediaRecorder;
        if (Build.VERSION.SDK_INT < 24 || (mediaRecorder = this.WakelockPlusApi) == null) {
            return;
        }
        try {
            if (this.FlutterError) {
                mediaRecorder.resume();
                this.FlutterError = false;
            }
        } catch (IllegalStateException e) {
            e.getMessage();
        }
    }

    @Override // com.llfbandit.record.RecorderBase
    public final Map<String, Object> IsEnabledMessage() {
        double dLog10;
        HashMap map = new HashMap();
        if (this.ColorUtilsCompanion) {
            dLog10 = Math.log10(((double) this.WakelockPlusApi.getMaxAmplitude()) / 32768.0d) * 20.0d;
            if (dLog10 > this.IsEnabledMessageCompanion.doubleValue()) {
                this.IsEnabledMessageCompanion = Double.valueOf(dLog10);
            }
        } else {
            dLog10 = -160.0d;
        }
        map.put("current", Double.valueOf(dLog10));
        map.put("max", this.IsEnabledMessageCompanion);
        return map;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean ColorUtils(String str) {
        return FlutterError(str) != null;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final void ColorUtils() {
        Messages_gKt();
    }

    private void Messages_gKt() {
        android.media.MediaRecorder mediaRecorder = this.WakelockPlusApi;
        if (mediaRecorder != null) {
            try {
                if (this.ColorUtilsCompanion || this.FlutterError) {
                    mediaRecorder.stop();
                }
            } catch (IllegalStateException unused) {
            } catch (Throwable th) {
                this.WakelockPlusApi.reset();
                this.WakelockPlusApi.release();
                this.WakelockPlusApi = null;
                throw th;
            }
            this.WakelockPlusApi.reset();
            this.WakelockPlusApi.release();
            this.WakelockPlusApi = null;
        }
        this.ColorUtilsCompanion = false;
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = Double.valueOf(-160.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer FlutterError(java.lang.String r7) {
        /*
            r7.hashCode()
            int r0 = r7.hashCode()
            r1 = 6
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            switch(r0) {
                case -1645474052: goto L4d;
                case -1425339046: goto L43;
                case 3418175: goto L39;
                case 92568736: goto L2f;
                case 92568858: goto L25;
                case 92940826: goto L1b;
                case 92941105: goto L11;
                default: goto L10;
            }
        L10:
            goto L57
        L11:
            java.lang.String r0 = "amrWb"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r1
            goto L58
        L1b:
            java.lang.String r0 = "amrNb"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r2
            goto L58
        L25:
            java.lang.String r0 = "aacLc"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r3
            goto L58
        L2f:
            java.lang.String r0 = "aacHe"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r4
            goto L58
        L39:
            java.lang.String r0 = "opus"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r5
            goto L58
        L43:
            java.lang.String r0 = "aacEld"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = r6
            goto L58
        L4d:
            java.lang.String r0 = "vorbisOgg"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L57
            r7 = 0
            goto L58
        L57:
            r7 = -1
        L58:
            switch(r7) {
                case 0: goto L82;
                case 1: goto L7d;
                case 2: goto L71;
                case 3: goto L6c;
                case 4: goto L67;
                case 5: goto L62;
                case 6: goto L5d;
                default: goto L5b;
            }
        L5b:
            r7 = 0
            return r7
        L5d:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            return r7
        L62:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            return r7
        L67:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            return r7
        L6c:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            return r7
        L71:
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r7 < r0) goto L82
            r7 = 7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            return r7
        L7d:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            return r7
        L82:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.llfbandit.record.MediaRecorder.FlutterError(java.lang.String):java.lang.Integer");
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // com.llfbandit.record.RecorderBase
    public final boolean FlutterError() {
        return this.FlutterError;
    }
}
