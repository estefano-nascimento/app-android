package com.tencent.could.huiyansdk.fragments;

import com.tencent.could.huiyansdk.R;

/* JADX INFO: loaded from: classes10.dex */
public class c implements com.tencent.could.huiyansdk.callback.c {
    public final /* synthetic */ AuthingFragment a;

    public c(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(this.a.getResString(R.string.txy_count_down_txt));
        this.a.e.setText(sb.toString());
    }

    public void a(final int i) {
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.c$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(i);
            }
        });
    }
}
