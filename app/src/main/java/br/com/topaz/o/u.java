package br.com.topaz.o;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class u implements t {
    private SharedPreferences a;

    @Override // br.com.topaz.o.t
    public void b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    @Override // br.com.topaz.o.t
    public String a(String str, String str2) {
        return this.a.getString(str, str2);
    }

    public u(Context context, br.com.topaz.f1.u uVar) {
        this.a = context.getSharedPreferences(uVar.a(51), 0);
    }
}
