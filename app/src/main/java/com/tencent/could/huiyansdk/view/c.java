package com.tencent.could.huiyansdk.view;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.dynatrace.android.callback.Callback;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.entity.HuiYanSdkConfig;
import com.tencent.could.huiyansdk.manager.e;

/* JADX INFO: loaded from: classes10.dex */
public class c extends Dialog {
    public d a;
    public Button b;

    public class a implements CompoundButton.OnCheckedChangeListener {
        public a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            Button button = c.this.b;
            if (button == null) {
                return;
            }
            if (z) {
                button.setEnabled(true);
            } else {
                button.setEnabled(false);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                e.a.a.a(1, "OcrConfirmDialog", "confirmBtn selected!");
                Context context = c.this.getContext();
                if (context != null) {
                    context.getSharedPreferences("txy_comoon_share_data", 0).edit().putBoolean("overseas_pro_confirm", true).apply();
                }
                c.this.dismiss();
                d dVar = c.this.a;
                if (dVar != null) {
                    e.a.a.a(1, "AuthingFragment", "Have Confirm info!");
                    com.tencent.could.huiyansdk.fragments.b.this.a.l();
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.view.c$c, reason: collision with other inner class name */
    public class ViewOnClickListenerC0262c implements View.OnClickListener {
        public final /* synthetic */ Context a;

        public ViewOnClickListenerC0262c(c cVar, Context context) {
            this.a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                this.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.tencentcloud.com/document/product/1061/46725?lang=en")));
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public interface d {
    }

    public c(Context context, d dVar) {
        super(context);
        this.a = dVar;
        b(context);
    }

    public final boolean a(Context context) {
        if (context != null) {
            return context.getSharedPreferences("txy_comoon_share_data", 0).getBoolean("overseas_pro_confirm", false);
        }
        return false;
    }

    public final void b(Context context) {
        setContentView(LayoutInflater.from(context).inflate(R.layout.txy_huiyan_dialog_huiyan_confirm_layout, (ViewGroup) null));
        setCanceledOnTouchOutside(false);
        Button button = (Button) findViewById(R.id.txy_ocr_dialog_confirm_button);
        this.b = button;
        button.setEnabled(false);
        CheckBox checkBox = (CheckBox) findViewById(R.id.txy_ocr_dialog_confirm_checked_box);
        checkBox.setChecked(false);
        checkBox.setOnCheckedChangeListener(new a());
        this.b.setOnClickListener(new b());
        TextView textView = (TextView) findViewById(R.id.txy_ocr_dialog_confirm_tv);
        HuiYanSdkConfig huiYanSdkConfigB = j.a.a.b();
        if (huiYanSdkConfigB == null || huiYanSdkConfigB.getPolicyDialogResId() == -1) {
            return;
        }
        String string = context.getString(huiYanSdkConfigB.getPolicyDialogResId());
        if (Build.VERSION.SDK_INT >= 24) {
            textView.setText(Html.fromHtml(string, 0));
        } else {
            textView.setText(Html.fromHtml(string));
        }
        textView.setOnClickListener(new ViewOnClickListenerC0262c(this, context));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        e.a.a.a(1, "OcrConfirmDialog", "use cancel!");
        d dVar = this.a;
        if (dVar != null) {
            e.a.a.a(1, "AuthingFragment", "Confirm user cancel!");
            com.tencent.could.huiyansdk.fragments.b.this.a.a(true);
        }
    }
}
