package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.tencent.cloud.ai.network.okhttp3.internal.http2.f;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class l extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ q ColorUtils;
    public final /* synthetic */ f.g IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f.g gVar, String str, Object[] objArr, q qVar) {
        super(str, objArr);
        this.IsEnabledMessage = gVar;
        this.ColorUtils = qVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        try {
            f.this.ColorUtilsCompanion.IsEnabledMessageCompanion(this.ColorUtils);
        } catch (IOException e) {
            com.tencent.cloud.ai.network.okhttp3.internal.platform.c cVar = com.tencent.cloud.ai.network.okhttp3.internal.platform.c.ToggleMessage;
            StringBuilder sb = new StringBuilder("Http2Connection.Listener failure for ");
            sb.append(f.this.ToggleMessage);
            cVar.IsEnabledMessage(4, sb.toString(), e);
            try {
                this.ColorUtils.ColorUtils(b.PROTOCOL_ERROR, e);
            } catch (IOException unused) {
            }
        }
    }
}
