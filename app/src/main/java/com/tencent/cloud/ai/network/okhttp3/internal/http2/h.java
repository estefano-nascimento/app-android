package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class h extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ List ColorUtils;
    public final /* synthetic */ f ColorUtilsCompanion;
    public final /* synthetic */ int FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f fVar, String str, Object[] objArr, int i, List list) {
        super(str, objArr);
        this.ColorUtilsCompanion = fVar;
        this.FlutterError = i;
        this.ColorUtils = list;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        f fVar = this.ColorUtilsCompanion;
        t tVar = fVar.WakelockPlusApiCompanionExternalSyntheticLambda1;
        try {
            fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.FlutterError, b.CANCEL);
            synchronized (this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion.ICustomTabsServiceStub.remove(Integer.valueOf(this.FlutterError));
            }
        } catch (IOException unused) {
        }
    }
}
