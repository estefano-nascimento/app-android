package com.tencent.could.huiyansdk.api;

import com.tencent.could.component.common.ai.callback.CrashListener;

/* JADX INFO: loaded from: classes10.dex */
public class h implements CrashListener {
    public final /* synthetic */ j a;

    public h(j jVar) {
        this.a = jVar;
    }

    @Override // com.tencent.could.component.common.ai.callback.CrashListener
    public void onCrash(String str) {
        b bVar = this.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("CrashStage", "UncatchCrash", str);
        }
        b bVar2 = this.a.g;
        if (bVar2 != null) {
            bVar2.updateOperateInfo("Crash", 1, 1L, str);
        }
    }
}
