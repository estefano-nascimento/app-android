package com.tencent.cloud.ai.network.okhttp3.internal.cache;

import com.tencent.cloud.ai.network.okio.e;
import com.tencent.cloud.ai.network.okio.f;
import com.tencent.cloud.ai.network.okio.g;
import com.tencent.cloud.ai.network.okio.w;
import com.tencent.cloud.ai.network.okio.x;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class a implements w {
    public boolean ColorUtils;
    public final /* synthetic */ g ColorUtilsCompanion;
    public final /* synthetic */ b FlutterError;
    public final /* synthetic */ f IsEnabledMessageCompanion;

    public a(g gVar, b bVar, f fVar) {
        this.ColorUtilsCompanion = gVar;
        this.FlutterError = bVar;
        this.IsEnabledMessageCompanion = fVar;
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final long ColorUtilsCompanion(e eVar, long j) throws IOException {
        try {
            long jColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(eVar, j);
            if (jColorUtilsCompanion != -1) {
                eVar.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.ColorUtils(), eVar.IsEnabledMessage - jColorUtilsCompanion, jColorUtilsCompanion);
                this.IsEnabledMessageCompanion.ToggleMessageCompanion();
                return jColorUtilsCompanion;
            }
            if (!this.ColorUtils) {
                this.ColorUtils = true;
                this.IsEnabledMessageCompanion.close();
            }
            return -1L;
        } catch (IOException e) {
            if (!this.ColorUtils) {
                this.ColorUtils = true;
            }
            throw e;
        }
    }

    @Override // com.tencent.cloud.ai.network.okio.w
    public final x IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // com.tencent.cloud.ai.network.okio.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.ColorUtils && !com.tencent.cloud.ai.network.okhttp3.internal.c.FlutterError(this, TimeUnit.MILLISECONDS)) {
            this.ColorUtils = true;
        }
        this.ColorUtilsCompanion.close();
    }
}
