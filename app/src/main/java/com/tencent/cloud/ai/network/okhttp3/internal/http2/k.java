package com.tencent.cloud.ai.network.okhttp3.internal.http2;

/* JADX INFO: loaded from: classes10.dex */
public class k extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ b ColorUtilsCompanion;
    public final /* synthetic */ f FlutterError;
    public final /* synthetic */ int IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar, String str, Object[] objArr, int i, b bVar) {
        super(str, objArr);
        this.FlutterError = fVar;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = bVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        f fVar = this.FlutterError;
        synchronized (fVar) {
            this.FlutterError.ICustomTabsServiceStub.remove(Integer.valueOf(this.IsEnabledMessage));
        }
    }
}
