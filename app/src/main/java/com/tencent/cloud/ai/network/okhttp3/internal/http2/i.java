package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class i extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ f ColorUtilsCompanion;
    public final /* synthetic */ List FlutterError;
    public final /* synthetic */ boolean IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, String str, Object[] objArr, int i, List list, boolean z) {
        super(str, objArr);
        this.ColorUtilsCompanion = fVar;
        this.ColorUtils = i;
        this.FlutterError = list;
        this.IsEnabledMessage = z;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        f fVar = this.ColorUtilsCompanion;
        t tVar = fVar.WakelockPlusApiCompanionExternalSyntheticLambda1;
        try {
            fVar.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.ColorUtils, b.CANCEL);
            synchronized (this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion.ICustomTabsServiceStub.remove(Integer.valueOf(this.ColorUtils));
            }
        } catch (IOException unused) {
        }
    }
}
