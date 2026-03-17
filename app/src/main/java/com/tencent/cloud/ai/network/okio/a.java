package com.tencent.cloud.ai.network.okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class a implements v {
    public final /* synthetic */ v ColorUtilsCompanion;
    public final /* synthetic */ c IsEnabledMessage;

    public a(c cVar, v vVar) {
        this.IsEnabledMessage = cVar;
        this.ColorUtilsCompanion = vVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final void FlutterError(e eVar, long j) throws IOException {
        c cVar;
        y.IsEnabledMessage(eVar.IsEnabledMessage, 0L, j);
        do {
            long j2 = 0;
            if (j <= 0) {
                return;
            }
            s sVar = eVar.ColorUtils;
            while (true) {
                if (j2 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    break;
                }
                j2 += (long) (sVar.ColorUtils - sVar.FlutterError);
                if (j2 >= j) {
                    j2 = j;
                    break;
                }
                sVar = sVar.Messages_gKt;
            }
            this.IsEnabledMessage.ColorUtilsCompanion();
            try {
                this.ColorUtilsCompanion.FlutterError(eVar, j2);
                j -= j2;
            } catch (IOException e) {
                if (!cVar.IsEnabledMessageCompanion()) {
                    throw e;
                }
                throw cVar.ColorUtilsCompanion(e);
            } finally {
                this.IsEnabledMessage.IsEnabledMessageCompanion();
            }
        } while (!cVar.IsEnabledMessageCompanion());
        throw cVar.ColorUtilsCompanion(null);
    }

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c cVar;
        this.IsEnabledMessage.ColorUtilsCompanion();
        try {
            this.ColorUtilsCompanion.close();
            if (cVar.IsEnabledMessageCompanion()) {
                throw cVar.ColorUtilsCompanion(null);
            }
        } catch (IOException e) {
            if (!cVar.IsEnabledMessageCompanion()) {
                throw e;
            }
            throw cVar.ColorUtilsCompanion(e);
        } finally {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.v, java.io.Flushable
    public void flush() throws IOException {
        c cVar;
        this.IsEnabledMessage.ColorUtilsCompanion();
        try {
            this.ColorUtilsCompanion.flush();
            if (cVar.IsEnabledMessageCompanion()) {
                throw cVar.ColorUtilsCompanion(null);
            }
        } catch (IOException e) {
            if (!cVar.IsEnabledMessageCompanion()) {
                throw e;
            }
            throw cVar.ColorUtilsCompanion(e);
        } finally {
            this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AsyncTimeout.sink(");
        sb.append(this.ColorUtilsCompanion);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.tencent.cloud.ai.network.okio.v
    public final x IsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
