package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class g extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ f ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, String str, Object... objArr) {
        super(str, objArr);
        this.ColorUtils = fVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        f fVar = this.ColorUtils;
        try {
            fVar.ICustomTabsServiceDefault.IsEnabledMessage(false, 2, 0);
        } catch (IOException e) {
            b bVar = b.PROTOCOL_ERROR;
            fVar.ColorUtilsCompanion(bVar, bVar, e);
        }
    }
}
