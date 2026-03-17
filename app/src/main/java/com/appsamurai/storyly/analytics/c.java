package com.appsamurai.storyly.analytics;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final /* synthetic */ KProperty<Object>[] g = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(c.class, "isVisibleToUser", "isVisibleToUser$storyly_release()Z", 0))};
    public final ReadWriteProperty a;
    public final Lazy b;
    public final Lazy c;
    public View d;
    public Function0<Boolean> e;
    public Function0<Unit> f;

    /* JADX INFO: renamed from: com.appsamurai.storyly.analytics.c$c, reason: collision with other inner class name */
    public static final class C0142c extends ObservableProperty<Boolean> {
        public final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0142c(Object obj, c cVar) {
            super(obj);
            this.a = cVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, Boolean bool, Boolean bool2) {
            Function0<Unit> function0;
            Intrinsics.checkNotNullParameter(kProperty, "");
            boolean zBooleanValue = bool2.booleanValue();
            if (bool.booleanValue() || !zBooleanValue || (function0 = this.a.f) == null) {
                return;
            }
            function0.invoke();
        }
    }

    public c() {
        Delegates delegates = Delegates.INSTANCE;
        this.a = new C0142c(Boolean.FALSE, this);
        this.b = LazyKt.lazy(a.a);
        this.c = LazyKt.lazy(new b());
    }

    public final Handler a() {
        return (Handler) this.b.getValue();
    }

    public final void b(boolean z) {
        this.a.setValue(this, g[0], Boolean.valueOf(z));
    }

    public final boolean c() {
        return ((Boolean) this.a.getValue(this, g[0])).booleanValue();
    }

    public final void d() {
        a().removeCallbacks(b());
        a().postDelayed(b(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public final void e() {
        a().removeCallbacks(b());
        if (c()) {
            b(false);
        }
    }

    public final Runnable b() {
        return (Runnable) this.c.getValue();
    }

    public final void a(boolean z) {
        a().removeCallbacks(b());
        if (z) {
            a().postDelayed(b(), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        } else if (c()) {
            b(false);
        }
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

    public static final class b extends Lambda implements Function0<d> {
        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d(c.this);
        }

        public b() {
            super(0);
        }
    }

    public final void a(View view) {
        this.d = view;
    }
}
