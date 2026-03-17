package com.tencent.cloud.ai.network.okio;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes10.dex */
public class m implements v {
    public final /* synthetic */ x ColorUtilsCompanion;
    public final /* synthetic */ OutputStream IsEnabledMessageCompanion;

    public m(x xVar, OutputStream outputStream) {
        this.ColorUtilsCompanion = xVar;
        this.IsEnabledMessageCompanion = outputStream;
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final void FlutterError(e eVar, long j) throws IOException {
        y.IsEnabledMessage(eVar.IsEnabledMessage, 0L, j);
        while (j > 0) {
            this.ColorUtilsCompanion.O_();
            s sVar = eVar.ColorUtils;
            int iMin = (int) Math.min(j, sVar.ColorUtils - sVar.FlutterError);
            this.IsEnabledMessageCompanion.write(sVar.IsEnabledMessageCompanion, sVar.FlutterError, iMin);
            int i = sVar.FlutterError + iMin;
            sVar.FlutterError = i;
            long j2 = iMin;
            j -= j2;
            eVar.IsEnabledMessage -= j2;
            if (i == sVar.ColorUtils) {
                eVar.ColorUtils = sVar.IsEnabledMessage();
                t.ColorUtils(sVar);
            }
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.IsEnabledMessageCompanion.close();
    }

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
    public void flush() throws IOException {
        this.IsEnabledMessageCompanion.flush();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("sink(");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final x IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }
}
