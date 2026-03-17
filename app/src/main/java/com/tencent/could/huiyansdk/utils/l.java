package com.tencent.could.huiyansdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.k;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;

/* JADX INFO: loaded from: classes10.dex */
public class l extends Handler {
    public final /* synthetic */ com.tencent.could.huiyansdk.api.g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(n nVar, Looper looper, com.tencent.could.huiyansdk.api.g gVar) {
        super(looper);
        this.a = gVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            com.tencent.could.huiyansdk.api.a.a();
            e.a.a.a(2, "a", "do resume");
            YtSDKKitFramework.getInstance().doResume();
            k kVar = k.b.a;
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("timeout resume: ");
            sb.append(kVar.d);
            eVar.a(1, "TimeOutHelper", sb.toString());
            kVar.a(kVar.d);
            com.tencent.could.huiyansdk.api.g gVar = this.a;
            if (gVar != null) {
                gVar.onEndTransition();
            }
        }
    }
}
