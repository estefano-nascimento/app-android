package com.tencent.cloud.ai.network.okio;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class b implements w {
    public final /* synthetic */ c ColorUtils;
    public final /* synthetic */ w IsEnabledMessage;

    public b(c cVar, w wVar) {
        this.ColorUtils = cVar;
        this.IsEnabledMessage = wVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final long ColorUtilsCompanion(e eVar, long j) throws IOException {
        c cVar;
        this.ColorUtils.ColorUtilsCompanion();
        try {
            long jColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(eVar, j);
            if (cVar.IsEnabledMessageCompanion()) {
                throw cVar.ColorUtilsCompanion(null);
            }
            return jColorUtilsCompanion;
        } catch (IOException e) {
            if (cVar.IsEnabledMessageCompanion()) {
                throw cVar.ColorUtilsCompanion(e);
            }
            throw e;
        } finally {
            this.ColorUtils.IsEnabledMessageCompanion();
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c cVar;
        try {
            this.IsEnabledMessage.close();
            if (cVar.IsEnabledMessageCompanion()) {
                throw cVar.ColorUtilsCompanion(null);
            }
        } catch (IOException e) {
            if (!cVar.IsEnabledMessageCompanion()) {
                throw e;
            }
            throw cVar.ColorUtilsCompanion(e);
        } finally {
            this.ColorUtils.IsEnabledMessageCompanion();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AsyncTimeout.source(");
        sb.append(this.IsEnabledMessage);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.ColorUtils;
    }
}
