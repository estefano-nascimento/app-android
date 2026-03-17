package com.tencent.cloud.ai.network.okhttp3;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    public final int ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final int FlutterError;
    public final boolean IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final int Messages_gKt;
    public final boolean ToggleMessage;
    public final boolean ToggleMessageCompanion;
    public final boolean WakelockPlusApi;
    public final int WakelockPlusApiCompanion;

    @Nullable
    public String WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final boolean WakelockPlusApiCompanioncodec2;

    public static final class a {
        public boolean IsEnabledMessage;
        public boolean IsEnabledMessageCompanion;
        public int ColorUtils = -1;
        public int FlutterError = -1;
        public int ColorUtilsCompanion = -1;
    }

    static {
        a aVar = new a();
        aVar.IsEnabledMessage = true;
        new d(aVar);
        a aVar2 = new a();
        aVar2.IsEnabledMessageCompanion = true;
        long seconds = TimeUnit.SECONDS.toSeconds(2147483647L);
        aVar2.FlutterError = seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE;
        new d(aVar2);
    }

    private d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessageCompanion = z2;
        this.ColorUtils = i;
        this.FlutterError = i2;
        this.IsEnabledMessage = z3;
        this.ToggleMessage = z4;
        this.ToggleMessageCompanion = z5;
        this.WakelockPlusApiCompanion = i3;
        this.Messages_gKt = i4;
        this.WakelockPlusApi = z6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z7;
        this.WakelockPlusApiCompanioncodec2 = z8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.cloud.ai.network.okhttp3.d ColorUtilsCompanion(com.tencent.cloud.ai.network.okhttp3.o r23) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(com.tencent.cloud.ai.network.okhttp3.o):com.tencent.cloud.ai.network.okhttp3.d");
    }

    public final String toString() {
        String string = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (string == null) {
            StringBuilder sb = new StringBuilder();
            if (this.ColorUtilsCompanion) {
                sb.append("no-cache, ");
            }
            if (this.IsEnabledMessageCompanion) {
                sb.append("no-store, ");
            }
            if (this.ColorUtils != -1) {
                sb.append("max-age=");
                sb.append(this.ColorUtils);
                sb.append(", ");
            }
            if (this.FlutterError != -1) {
                sb.append("s-maxage=");
                sb.append(this.FlutterError);
                sb.append(", ");
            }
            if (this.IsEnabledMessage) {
                sb.append("private, ");
            }
            if (this.ToggleMessage) {
                sb.append("public, ");
            }
            if (this.ToggleMessageCompanion) {
                sb.append("must-revalidate, ");
            }
            if (this.WakelockPlusApiCompanion != -1) {
                sb.append("max-stale=");
                sb.append(this.WakelockPlusApiCompanion);
                sb.append(", ");
            }
            if (this.Messages_gKt != -1) {
                sb.append("min-fresh=");
                sb.append(this.Messages_gKt);
                sb.append(", ");
            }
            if (this.WakelockPlusApi) {
                sb.append("only-if-cached, ");
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                sb.append("no-transform, ");
            }
            if (this.WakelockPlusApiCompanioncodec2) {
                sb.append("immutable, ");
            }
            if (sb.length() == 0) {
                string = "";
            } else {
                sb.delete(sb.length() - 2, sb.length());
                string = sb.toString();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = string;
        }
        return string;
    }

    private d(a aVar) {
        this.ColorUtilsCompanion = aVar.IsEnabledMessage;
        this.IsEnabledMessageCompanion = false;
        this.ColorUtils = aVar.ColorUtils;
        this.FlutterError = -1;
        this.IsEnabledMessage = false;
        this.ToggleMessage = false;
        this.ToggleMessageCompanion = false;
        this.WakelockPlusApiCompanion = aVar.FlutterError;
        this.Messages_gKt = aVar.ColorUtilsCompanion;
        this.WakelockPlusApi = aVar.IsEnabledMessageCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.WakelockPlusApiCompanioncodec2 = false;
    }
}
