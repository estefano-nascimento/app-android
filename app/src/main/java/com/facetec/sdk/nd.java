package com.facetec.sdk;

import com.facetec.sdk.mm;
import com.facetec.sdk.mw;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public abstract class nd {
    public static nd d;

    public abstract nl a(mk mkVar, lz lzVar, nu nuVar, nc ncVar);

    @Nullable
    public abstract IOException a(md mdVar, @Nullable IOException iOException);

    public abstract void b(mj mjVar, SSLSocket sSLSocket, boolean z);

    public abstract nr c(mk mkVar);

    public abstract void c(mm.b bVar, String str);

    public abstract void c(mm.b bVar, String str, String str2);

    public abstract boolean c(mk mkVar, nl nlVar);

    public abstract int d(mw.c cVar);

    public abstract void d(mk mkVar, nl nlVar);

    public abstract Socket e(mk mkVar, lz lzVar, nu nuVar);

    public abstract boolean e(lz lzVar, lz lzVar2);
}
