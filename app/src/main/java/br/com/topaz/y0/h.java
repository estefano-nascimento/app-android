package br.com.topaz.y0;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class h implements TextWatcher {
    private final String a;
    private final String b;
    private final EditText c;
    private final br.com.topaz.u0.a d;
    private boolean e;

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (a(charSequence)) {
            return;
        }
        this.d.a(new f(this.a, this.b, this.c, charSequence.length(), i3));
    }

    public void a() {
        this.e = true;
    }

    private boolean a(CharSequence charSequence) {
        return charSequence == null || this.c == null || this.e;
    }

    public h(String str, String str2, EditText editText, br.com.topaz.u0.a aVar) {
        this.a = str;
        this.b = str2;
        this.c = editText;
        this.d = aVar;
    }
}
