package com.tencent.could.huiyansdk.fragments;

import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.permission.c;
import com.tencent.could.huiyansdk.utils.CommonUtils;

/* JADX INFO: loaded from: classes10.dex */
public class a implements com.tencent.could.huiyansdk.permission.a {
    public final /* synthetic */ AuthingFragment a;

    public a(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    public void a() {
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "OpenCheckPageError", "");
        }
        e.a.a.a(2, "AuthingFragment", "permission forbid!");
        c.a.a.b();
        CommonUtils.sendErrorAndExitAuth(224, this.a.getResString(R.string.txy_permission_loss_check_error));
    }

    public void b() {
        com.tencent.could.huiyansdk.api.b bVar = j.a.a.g;
        if (bVar != null) {
            bVar.onBuriedPointCallBack("AuthCheckStage", "EnterAuthCheckPage", "");
        }
        c.a.a.b();
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB == null || !huiYanSdkConfigB.isShowPrivacyPolicyDialog()) {
            this.a.l();
            return;
        }
        this.a.y = false;
        AuthingFragment authingFragment = this.a;
        authingFragment.runOnUiThread(new b(authingFragment));
    }
}
