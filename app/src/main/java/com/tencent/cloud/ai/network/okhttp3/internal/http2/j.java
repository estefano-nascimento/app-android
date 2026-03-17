package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class j extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ int ColorUtils;
    public final /* synthetic */ com.tencent.cloud.ai.network.okio.e ColorUtilsCompanion;
    public final /* synthetic */ boolean FlutterError;
    public final /* synthetic */ int IsEnabledMessage;
    public final /* synthetic */ f ToggleMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f fVar, String str, Object[] objArr, int i, com.tencent.cloud.ai.network.okio.e eVar, int i2, boolean z) {
        super(str, objArr);
        this.ToggleMessage = fVar;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = eVar;
        this.ColorUtils = i2;
        this.FlutterError = z;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        try {
            this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils);
            this.ToggleMessage.ICustomTabsServiceDefault.IsEnabledMessageCompanion(this.IsEnabledMessage, b.CANCEL);
            synchronized (this.ToggleMessage) {
                this.ToggleMessage.ICustomTabsServiceStub.remove(Integer.valueOf(this.IsEnabledMessage));
            }
        } catch (IOException unused) {
        }
    }
}
