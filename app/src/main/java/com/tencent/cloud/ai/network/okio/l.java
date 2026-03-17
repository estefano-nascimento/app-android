package com.tencent.cloud.ai.network.okio;

import com.dynatrace.android.agent.Global;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements w {
    public final Inflater ColorUtils;
    public int ColorUtilsCompanion;
    public final g FlutterError;
    public boolean IsEnabledMessage;

    public l(g gVar, Inflater inflater) {
        this.FlutterError = gVar;
        this.ColorUtils = inflater;
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.FlutterError.IsEnabledMessage();
    }

    private void ColorUtils() {
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            return;
        }
        int remaining = i - this.ColorUtils.getRemaining();
        this.ColorUtilsCompanion -= remaining;
        this.FlutterError.IsEnabledMessage(remaining);
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final long ColorUtilsCompanion(e eVar, long j) throws IOException {
        boolean z;
        if (j < 0) {
            StringBuilder sb = new StringBuilder("byteCount < 0: ");
            sb.append(j);
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.IsEnabledMessage) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            if (this.ColorUtils.needsInput()) {
                ColorUtils();
                if (this.ColorUtils.getRemaining() != 0) {
                    throw new IllegalStateException(Global.QUESTION);
                }
                if (this.FlutterError.WakelockPlusApiCompanion()) {
                    z = true;
                } else {
                    s sVar = this.FlutterError.ColorUtils().ColorUtils;
                    int i = sVar.ColorUtils;
                    int i2 = sVar.FlutterError;
                    int i3 = i - i2;
                    this.ColorUtilsCompanion = i3;
                    this.ColorUtils.setInput(sVar.IsEnabledMessageCompanion, i2, i3);
                    z = false;
                }
            } else {
                z = false;
            }
            try {
                s sVarColorUtils = eVar.ColorUtils(1);
                int iInflate = this.ColorUtils.inflate(sVarColorUtils.IsEnabledMessageCompanion, sVarColorUtils.ColorUtils, (int) Math.min(j, 8192 - sVarColorUtils.ColorUtils));
                if (iInflate > 0) {
                    sVarColorUtils.ColorUtils += iInflate;
                    long j2 = iInflate;
                    eVar.IsEnabledMessage += j2;
                    return j2;
                }
                if (!this.ColorUtils.finished() && !this.ColorUtils.needsDictionary()) {
                }
                ColorUtils();
                if (sVarColorUtils.FlutterError != sVarColorUtils.ColorUtils) {
                    return -1L;
                }
                eVar.ColorUtils = sVarColorUtils.IsEnabledMessage();
                t.ColorUtils(sVarColorUtils);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!z);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.IsEnabledMessage) {
            return;
        }
        this.ColorUtils.end();
        this.IsEnabledMessage = true;
        this.FlutterError.close();
    }
}
