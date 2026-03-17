package br.com.topaz.y0;

import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class f implements br.com.topaz.u0.c {
    private String a;

    @Override // br.com.topaz.u0.c
    public String getFileName() {
        return "NKQWSOFIOKDUXCS";
    }

    @Override // br.com.topaz.u0.c
    public String b() {
        return "sus";
    }

    @Override // br.com.topaz.u0.c
    public String a() {
        return this.a;
    }

    public f(String str, String str2, EditText editText, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(editText.getId());
        sb.append("|");
        sb.append(str2);
        sb.append("|");
        sb.append((Object) editText.getHint());
        sb.append("|");
        sb.append(i);
        sb.append("|");
        sb.append(i2);
        sb.append("|");
        sb.append(editText.hasFocus());
        sb.append("|");
        sb.append(System.currentTimeMillis());
        this.a = sb.toString();
    }

    public f() {
    }
}
