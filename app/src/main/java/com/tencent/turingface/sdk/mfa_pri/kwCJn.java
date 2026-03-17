package com.tencent.turingface.sdk.mfa_pri;

import com.tencent.turingface.sdk.mfa_pri.kWj12;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class kwCJn implements kWj12.ShGzN {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ Object c;

    public kwCJn(AtomicBoolean atomicBoolean, AtomicReference atomicReference, Object obj) {
        this.a = atomicBoolean;
        this.b = atomicReference;
        this.c = obj;
    }

    public void a(y8N3A y8n3a) {
        if (this.a.get()) {
            return;
        }
        this.b.set(y8n3a);
        synchronized (this.c) {
            this.c.notify();
        }
    }
}
