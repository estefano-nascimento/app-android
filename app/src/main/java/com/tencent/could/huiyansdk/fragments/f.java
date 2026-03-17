package com.tencent.could.huiyansdk.fragments;

import android.content.Context;
import android.graphics.Paint;
import android.widget.TextView;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.enums.HuiYanAuthTipsEvent;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.view.LoadingFrontAnimatorView;

/* JADX INFO: loaded from: classes10.dex */
public class f implements com.tencent.could.huiyansdk.callback.b {
    public final /* synthetic */ AuthingFragment a;

    public f(AuthingFragment authingFragment) {
        this.a = authingFragment;
    }

    public void a(Context context, int i, final HuiYanAuthTipsEvent huiYanAuthTipsEvent) {
        if (context == null) {
            e.a.a.a(2, "AuthingFragment", "context is null!");
            return;
        }
        if (this.a.t) {
            return;
        }
        if (-1 == i) {
            AuthingFragment authingFragment = this.a;
            int i2 = authingFragment.w;
            if (i2 < 20) {
                authingFragment.w = i2 + 1;
                return;
            }
            authingFragment.w = 0;
        }
        final String string = i == -1 ? "" : this.a.getContextResources().getString(i);
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.f$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(huiYanAuthTipsEvent, string);
            }
        });
    }

    public void b(final int i) {
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(i);
            }
        });
    }

    public void a(final String str, final int i) {
        this.a.runOnUiThread(new Runnable() { // from class: com.tencent.could.huiyansdk.fragments.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        TextView textView = this.a.c;
        if (textView != null) {
            textView.setTextColor(i);
            a.C0257a.a.b = str;
            this.a.c.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(HuiYanAuthTipsEvent huiYanAuthTipsEvent, String str) {
        if (this.a.d == null) {
            return;
        }
        j.a.a.a(huiYanAuthTipsEvent, true);
        this.a.p.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        Paint paint;
        AuthingFragment authingFragment = this.a;
        if (authingFragment.i == null || authingFragment.f234x) {
            return;
        }
        LoadingFrontAnimatorView loadingFrontAnimatorView = this.a.i;
        if (i == loadingFrontAnimatorView.g || (paint = loadingFrontAnimatorView.j) == null) {
            return;
        }
        loadingFrontAnimatorView.g = i;
        paint.setColor(i);
        loadingFrontAnimatorView.invalidate();
    }
}
