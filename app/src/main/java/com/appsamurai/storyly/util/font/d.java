package com.appsamurai.storyly.util.font;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Response.ErrorListener {
    public final /* synthetic */ CancellableContinuation<byte[]> a;

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("cannot download font ", volleyError.getLocalizedMessage()));
        CancellableContinuation<byte[]> cancellableContinuation = this.a;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(CancellableContinuation<? super byte[]> cancellableContinuation) {
        this.a = cancellableContinuation;
    }
}
