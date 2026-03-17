package com.tencent.could.huiyansdk.permission;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes10.dex */
public class b implements DialogInterface.OnClickListener {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.a.a();
        ((com.tencent.could.huiyansdk.fragments.a) this.a.b).a();
        this.a.b();
    }
}
