package com.tencent.cloud.ai.network.okhttp3.internal.cache;

import com.tencent.cloud.ai.network.okhttp3.Request;
import com.tencent.cloud.ai.network.okhttp3.Response;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class c {

    @Nullable
    public final Request ColorUtils;

    @Nullable
    public final Response ColorUtilsCompanion;

    public c(Request request, Response response) {
        this.ColorUtils = request;
        this.ColorUtilsCompanion = response;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        if (r0.IsEnabledMessage == false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.Response r3, com.tencent.cloud.ai.network.okhttp3.Request r4) {
        /*
            int r0 = r3.ColorUtilsCompanion
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L6f
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L6f
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L6f
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L6f
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L6f
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L6f
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L2f
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L6f
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L6f
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L6f
            switch(r0) {
                case 300: goto L6f;
                case 301: goto L6f;
                case 302: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L6e
        L2f:
            com.tencent.cloud.ai.network.okhttp3.o r0 = r3.Messages_gKt
            java.lang.String r1 = "Expires"
            java.lang.String r0 = r0.ColorUtils(r1)
            if (r0 == 0) goto L3a
            goto L3b
        L3a:
            r0 = 0
        L3b:
            if (r0 != 0) goto L6f
            com.tencent.cloud.ai.network.okhttp3.d r0 = r3.WakelockPlusApiCodec
            if (r0 != 0) goto L49
            com.tencent.cloud.ai.network.okhttp3.o r0 = r3.Messages_gKt
            com.tencent.cloud.ai.network.okhttp3.d r0 = com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(r0)
            r3.WakelockPlusApiCodec = r0
        L49:
            int r0 = r0.ColorUtils
            r1 = -1
            if (r0 != r1) goto L6f
            com.tencent.cloud.ai.network.okhttp3.d r0 = r3.WakelockPlusApiCodec
            if (r0 != 0) goto L5a
            com.tencent.cloud.ai.network.okhttp3.o r0 = r3.Messages_gKt
            com.tencent.cloud.ai.network.okhttp3.d r0 = com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(r0)
            r3.WakelockPlusApiCodec = r0
        L5a:
            boolean r0 = r0.ToggleMessage
            if (r0 != 0) goto L6f
            com.tencent.cloud.ai.network.okhttp3.d r0 = r3.WakelockPlusApiCodec
            if (r0 != 0) goto L6a
            com.tencent.cloud.ai.network.okhttp3.o r0 = r3.Messages_gKt
            com.tencent.cloud.ai.network.okhttp3.d r0 = com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(r0)
            r3.WakelockPlusApiCodec = r0
        L6a:
            boolean r0 = r0.IsEnabledMessage
            if (r0 != 0) goto L6f
        L6e:
            return r2
        L6f:
            com.tencent.cloud.ai.network.okhttp3.d r0 = r3.WakelockPlusApiCodec
            if (r0 != 0) goto L7b
            com.tencent.cloud.ai.network.okhttp3.o r0 = r3.Messages_gKt
            com.tencent.cloud.ai.network.okhttp3.d r0 = com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(r0)
            r3.WakelockPlusApiCodec = r0
        L7b:
            boolean r3 = r0.IsEnabledMessageCompanion
            if (r3 != 0) goto L90
            com.tencent.cloud.ai.network.okhttp3.d r3 = r4.Messages_gKt
            if (r3 != 0) goto L8b
            com.tencent.cloud.ai.network.okhttp3.o r3 = r4.IsEnabledMessage
            com.tencent.cloud.ai.network.okhttp3.d r3 = com.tencent.cloud.ai.network.okhttp3.d.ColorUtilsCompanion(r3)
            r4.Messages_gKt = r3
        L8b:
            boolean r3 = r3.IsEnabledMessageCompanion
            if (r3 != 0) goto L90
            r2 = 1
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.cache.c.IsEnabledMessage(com.tencent.cloud.ai.network.okhttp3.Response, com.tencent.cloud.ai.network.okhttp3.Request):boolean");
    }
}
