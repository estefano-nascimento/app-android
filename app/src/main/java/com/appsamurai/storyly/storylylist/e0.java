package com.appsamurai.storyly.storylylist;

import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 {
    public final ExoPlayer a;
    public Function2<? super Long, ? super Long, Unit> b;
    public boolean c;
    public final Lazy d;
    public final Lazy e;

    public e0(ExoPlayer exoPlayer) {
        Intrinsics.checkNotNullParameter(exoPlayer, "");
        this.a = exoPlayer;
        this.d = LazyKt.lazy(a.a);
        this.e = LazyKt.lazy(new b());
    }

    public final Handler a() {
        return (Handler) this.d.getValue();
    }

    public final Runnable b() {
        return (Runnable) this.e.getValue();
    }

    public static final class a extends Lambda implements Function0<Handler> {
        public static final a a = new a();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<f0> {
        @Override // kotlin.jvm.functions.Function0
        public final f0 invoke() {
            return new f0(e0.this);
        }

        public b() {
            super(0);
        }
    }
}
