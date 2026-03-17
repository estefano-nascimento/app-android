package com.appsamurai.storyly.util;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final Context a;
    public final long b;
    public final long c;
    public Function1<? super Long, Unit> d;
    public Function0<Unit> e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public final Lazy j;

    public static final class a extends Lambda implements Function0<p> {
        @Override // kotlin.jvm.functions.Function0
        public final p invoke() {
            return new p(q.this, q.this.a.getMainLooper());
        }

        public a() {
            super(0);
        }
    }

    public q(Context context, long j, long j2) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
        this.b = j;
        this.c = j2;
        this.j = LazyKt.lazy(new a());
    }

    public final void a() {
        synchronized (this) {
            b().removeMessages(1);
            this.h = true;
        }
    }

    public final Handler b() {
        return (Handler) this.j.getValue();
    }

    public final long c() {
        synchronized (this) {
            if (this.i) {
                return -1L;
            }
            this.i = true;
            long jElapsedRealtime = this.f - SystemClock.elapsedRealtime();
            this.g = jElapsedRealtime;
            return jElapsedRealtime;
        }
    }

    public final long d() {
        synchronized (this) {
            if (!this.i) {
                return -1L;
            }
            this.i = false;
            this.f = this.g + SystemClock.elapsedRealtime();
            b().sendMessage(b().obtainMessage(1));
            return this.g;
        }
    }

    public final q e() {
        synchronized (this) {
            if (this.b > 0) {
                this.f = SystemClock.elapsedRealtime() + this.b;
                b().sendMessage(b().obtainMessage(1));
                return this;
            }
            Function0<Unit> function0 = this.e;
            if (function0 != null) {
                function0.invoke();
            }
            return this;
        }
    }
}
