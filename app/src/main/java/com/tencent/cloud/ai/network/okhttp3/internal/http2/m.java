package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.tencent.cloud.ai.network.okhttp3.internal.http2.d;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.f;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class m extends com.tencent.cloud.ai.network.okhttp3.internal.b {
    public final /* synthetic */ f.g ColorUtils;
    public final /* synthetic */ boolean ColorUtilsCompanion = false;
    public final /* synthetic */ u IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f.g gVar, String str, Object[] objArr, u uVar) {
        super(str, objArr);
        this.ColorUtils = gVar;
        this.IsEnabledMessage = uVar;
    }

    @Override // com.tencent.cloud.ai.network.okhttp3.internal.b
    public final void FlutterError() {
        q[] qVarArr;
        long j;
        f.g gVar = this.ColorUtils;
        boolean z = this.ColorUtilsCompanion;
        u uVar = this.IsEnabledMessage;
        synchronized (f.this.ICustomTabsServiceDefault) {
            synchronized (f.this) {
                u uVar2 = f.this.ICustomTabsCallbackStubProxy;
                int i = (uVar2.FlutterError & 128) != 0 ? uVar2.IsEnabledMessage[7] : 65535;
                if (z) {
                    u uVar3 = f.this.ICustomTabsCallbackStubProxy;
                    uVar3.FlutterError = 0;
                    Arrays.fill(uVar3.IsEnabledMessage, 0);
                }
                u uVar4 = f.this.ICustomTabsCallbackStubProxy;
                for (int i2 = 0; i2 < 10; i2++) {
                    if (((1 << i2) & uVar.FlutterError) != 0) {
                        uVar4.IsEnabledMessageCompanion(i2, uVar.IsEnabledMessage[i2]);
                    }
                }
                u uVar5 = f.this.ICustomTabsCallbackStubProxy;
                int i3 = (uVar5.FlutterError & 128) != 0 ? uVar5.IsEnabledMessage[7] : 65535;
                qVarArr = null;
                if (i3 != -1 && i3 != i) {
                    j = i3 - i;
                    if (!f.this.FlutterError.isEmpty()) {
                        qVarArr = (q[]) f.this.FlutterError.values().toArray(new q[f.this.FlutterError.size()]);
                    }
                }
                j = 0;
            }
            try {
                r rVar = f.this.ICustomTabsServiceDefault;
                u uVar6 = f.this.ICustomTabsCallbackStubProxy;
                synchronized (rVar) {
                    if (rVar.WakelockPlusApi) {
                        throw new IOException("closed");
                    }
                    int i4 = rVar.IsEnabledMessage;
                    if ((uVar6.FlutterError & 32) != 0) {
                        i4 = uVar6.IsEnabledMessage[5];
                    }
                    rVar.IsEnabledMessage = i4;
                    if ((uVar6.FlutterError & 2) != 0 && uVar6.IsEnabledMessage[1] != -1) {
                        d.b bVar = rVar.ToggleMessageCompanion;
                        int iMin = Math.min((uVar6.FlutterError & 2) != 0 ? uVar6.IsEnabledMessage[1] : -1, 16384);
                        int i5 = bVar.IsEnabledMessage;
                        if (i5 != iMin) {
                            if (iMin < i5) {
                                bVar.ColorUtils = Math.min(bVar.ColorUtils, iMin);
                            }
                            bVar.ColorUtilsCompanion = true;
                            bVar.IsEnabledMessage = iMin;
                            int i6 = bVar.ToggleMessage;
                            if (iMin < i6) {
                                if (iMin == 0) {
                                    bVar.IsEnabledMessageCompanion();
                                } else {
                                    bVar.IsEnabledMessageCompanion(i6 - iMin);
                                }
                            }
                        }
                    }
                    rVar.IsEnabledMessage(0, 0, (byte) 4, (byte) 1);
                    rVar.ColorUtils.flush();
                }
            } catch (IOException e) {
                f fVar = f.this;
                b bVar2 = b.PROTOCOL_ERROR;
                fVar.ColorUtilsCompanion(bVar2, bVar2, e);
            }
        }
        if (qVarArr != null) {
            for (q qVar : qVarArr) {
                synchronized (qVar) {
                    qVar.ColorUtilsCompanion += j;
                    if (j > 0) {
                        qVar.notifyAll();
                    }
                }
            }
        }
        f.IsEnabledMessage.execute(new n(gVar, "OkHttp %s settings", f.this.ToggleMessage));
    }
}
