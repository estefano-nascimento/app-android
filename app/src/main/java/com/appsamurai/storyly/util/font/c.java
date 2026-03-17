package com.appsamurai.storyly.util.font;

import com.android.volley.Response;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements Response.Listener {
    public final /* synthetic */ CancellableContinuation<byte[]> a;

    @Override // com.android.volley.Response.Listener
    public final void onResponse(Object obj) {
        CancellableContinuation<byte[]> cancellableContinuation = this.a;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m1872constructorimpl((byte[]) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(CancellableContinuation<? super byte[]> cancellableContinuation) {
        this.a = cancellableContinuation;
    }
}
