package com.tencent.could.huiyansdk.view;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.dynatrace.android.callback.Callback;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.utils.CommonUtils;

/* JADX INFO: loaded from: classes10.dex */
public class b extends Dialog {
    public TextView a;
    public int b;
    public String c;

    public b(Context context, int i) {
        super(context, i);
        a(context);
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.txy_huiyan_dialog_error_info, (ViewGroup) null);
        setContentView(viewInflate);
        this.a = (TextView) viewInflate.findViewById(R.id.txy_error_msg_text);
        findViewById(R.id.txy_auth_dialog_ok_btn).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.could.huiyansdk.view.b$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.m1302instrumented$0$a$LandroidcontentContextV(this.f$0, view);
            }
        });
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    private /* synthetic */ void a(View view) {
        dismiss();
        CommonUtils.sendErrorAndExitAuth(this.b, this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Landroid-content-Context--V, reason: not valid java name */
    public static /* synthetic */ void m1302instrumented$0$a$LandroidcontentContextV(b bVar, View view) {
        Callback.onClick_enter(view);
        try {
            bVar.a(view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
