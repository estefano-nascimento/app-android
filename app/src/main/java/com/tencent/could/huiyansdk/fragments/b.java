package com.tencent.could.huiyansdk.fragments;

import androidx.fragment.app.FragmentActivity;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.view.c;

/* JADX INFO: loaded from: classes10.dex */
public class b implements Runnable {
    public final /* synthetic */ AuthingFragment a;

    public class a implements c.d {
        public a() {
        }
    }

    public b(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        FragmentActivity activity = this.a.getActivity();
        if (activity == null) {
            e.a.a.a(1, "AuthingFragment", "activity is null!");
            this.a.l();
            return;
        }
        com.tencent.could.huiyansdk.view.c cVar = new com.tencent.could.huiyansdk.view.c(activity, new a());
        if (!cVar.a(activity)) {
            HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.updateOperateInfo("ShowPrivacyDialog", 1, 1L, "");
            }
            cVar.show();
            return;
        }
        e.a.a.a(1, "OcrConfirmDialog", "checkIsConfirmed success!");
        if (cVar.isShowing()) {
            cVar.dismiss();
        }
        c.d dVar = cVar.a;
        if (dVar != null) {
            e.a.a.a(1, "AuthingFragment", "Have Confirm info!");
            b.this.a.l();
        }
    }
}
