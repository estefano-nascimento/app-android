package com.appsamurai.storyly.storylypresenter;

import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.StoryType;
import com.appsamurai.storyly.storylypresenter.a;
import com.appsamurai.storyly.storylypresenter.o1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] s = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public Pair<Integer, Integer> a = new Pair<>(0, 0);
    public final ReadWriteProperty b;
    public C0170a c;
    public o1 d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public Function1<? super Float, Unit> h;
    public Function1<? super Pair<Float, Float>, Unit> i;
    public Function1<? super Boolean, Unit> j;
    public Function0<Unit> k;
    public Function1<? super Long, Unit> l;
    public Function0<Unit> m;
    public Function1<? super Boolean, Unit> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function0<Unit> f66o;
    public Function0<Unit> p;
    public Function0<Unit> q;
    public Function0<Boolean> r;

    public final class b extends C0170a {
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(aVar);
            Intrinsics.checkNotNullParameter(aVar, "");
            this.b = aVar;
        }

        @Override // com.appsamurai.storyly.storylypresenter.a.C0170a
        public final void a(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(pair, "");
            if (this.b.d().invoke().booleanValue()) {
                if (pair.getFirst().floatValue() <= this.b.a.getFirst().floatValue() * 0.25f) {
                    this.b.c().invoke();
                    return;
                } else {
                    this.b.a().invoke(Boolean.TRUE);
                    return;
                }
            }
            if (pair.getFirst().floatValue() < this.b.a.getFirst().floatValue() * 0.75f) {
                this.b.a().invoke(Boolean.TRUE);
            } else {
                this.b.c().invoke();
            }
        }
    }

    public static final class e extends ObservableProperty<com.appsamurai.storyly.data.m0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, com.appsamurai.storyly.data.m0 m0Var, com.appsamurai.storyly.data.m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.data.m0 m0Var3 = m0Var2;
            if (m0Var3 != null) {
                a aVar = this.a;
                aVar.c = d.$EnumSwitchMapping$0[m0Var3.j.ordinal()] == 1 ? new c(aVar) : new b(aVar);
                a aVar2 = this.a;
                o1 o1Var = new o1();
                C0170a c0170a = this.a.c;
                C0170a c0170a2 = null;
                if (c0170a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0170a = null;
                }
                o1Var.a = new f(c0170a);
                C0170a c0170a3 = this.a.c;
                if (c0170a3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0170a3 = null;
                }
                o1Var.b = new g(c0170a3);
                C0170a c0170a4 = this.a.c;
                if (c0170a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0170a4 = null;
                }
                o1Var.e = new h(c0170a4);
                C0170a c0170a5 = this.a.c;
                if (c0170a5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0170a5 = null;
                }
                o1Var.c = new i(c0170a5);
                C0170a c0170a6 = this.a.c;
                if (c0170a6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    c0170a2 = c0170a6;
                }
                o1Var.d = new j(c0170a2);
                Unit unit = Unit.INSTANCE;
                aVar2.d = o1Var;
            }
        }
    }

    public a() {
        Delegates delegates = Delegates.INSTANCE;
        this.b = new e(null, this);
    }

    public final Function1<Boolean, Unit> a() {
        Function1 function1 = this.j;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Boolean, Unit> b() {
        Function1 function1 = this.n;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> c() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Boolean> d() {
        Function0<Boolean> function0 = this.r;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void e() {
        o1 o1Var = this.d;
        if (o1Var != null) {
            o1Var.a().removeCallbacksAndMessages(null);
            o1Var.i = null;
            o1Var.f = null;
        }
    }

    public final class c extends C0170a {
        public final Lazy b;
        public final /* synthetic */ a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(aVar);
            Intrinsics.checkNotNullParameter(aVar, "");
            this.c = aVar;
            this.b = LazyKt.lazy(C0171a.a);
        }

        @Override // com.appsamurai.storyly.storylypresenter.a.C0170a
        public final void a(final Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(pair, "");
            Handler handler = (Handler) this.b.getValue();
            final a aVar = this.c;
            handler.postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.a$c$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    a.c.a(pair, aVar);
                }
            }, 350L);
        }

        @Override // com.appsamurai.storyly.storylypresenter.a.C0170a
        public final void b(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(pair, "");
            Function1<? super Long, Unit> function1 = null;
            ((Handler) this.b.getValue()).removeCallbacksAndMessages(null);
            this.c.b().invoke(Boolean.TRUE);
            if (pair.getFirst().floatValue() < this.c.a.getFirst().intValue() / 2) {
                Function1<? super Long, Unit> function12 = this.c.l;
                if (function12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    function1 = function12;
                }
                function1.invoke(Long.valueOf(this.c.d().invoke().booleanValue() ? -10000L : 10000L));
                return;
            }
            Function1<? super Long, Unit> function13 = this.c.l;
            if (function13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function1 = function13;
            }
            function1.invoke(Long.valueOf(this.c.d().invoke().booleanValue() ? 10000L : -10000L));
        }

        public static final void a(Pair pair, a aVar) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(aVar, "");
            if (((Number) pair.getFirst()).floatValue() < aVar.a.getFirst().intValue() / 4) {
                if (aVar.d().invoke().booleanValue()) {
                    aVar.c().invoke();
                    return;
                } else {
                    aVar.a().invoke(Boolean.TRUE);
                    return;
                }
            }
            if (((Number) pair.getFirst()).floatValue() > (aVar.a.getFirst().intValue() * 3) / 4) {
                if (aVar.d().invoke().booleanValue()) {
                    aVar.a().invoke(Boolean.TRUE);
                    return;
                } else {
                    aVar.c().invoke();
                    return;
                }
            }
            Function0<Unit> function0 = aVar.m;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.a$c$a, reason: collision with other inner class name */
        public static final class C0171a extends Lambda implements Function0<Handler> {
            public static final C0171a a = new C0171a();

            @Override // kotlin.jvm.functions.Function0
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }

            public C0171a() {
                super(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylypresenter.a$a, reason: collision with other inner class name */
    public class C0170a {
        public final /* synthetic */ a a;

        public C0170a(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "");
            this.a = aVar;
        }

        public void b(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
        }

        public void a(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
        }
    }

    public final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryType.values().length];
            iArr[StoryType.LongVideo.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Pair<? extends Float, ? extends Float>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Float, ? extends Float> pair) {
            Pair<? extends Float, ? extends Float> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "");
            ((C0170a) this.receiver).a(pair2);
            return Unit.INSTANCE;
        }

        public f(Object obj) {
            super(1, obj, C0170a.class, "onClick", "onClick(Lkotlin/Pair;)V", 0);
        }
    }

    public final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<Pair<? extends Float, ? extends Float>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Float, ? extends Float> pair) {
            Pair<? extends Float, ? extends Float> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "");
            ((C0170a) this.receiver).b(pair2);
            return Unit.INSTANCE;
        }

        public g(Object obj) {
            super(1, obj, C0170a.class, "onDoubleClick", "onDoubleClick(Lkotlin/Pair;)V", 0);
        }
    }

    public final /* synthetic */ class h extends FunctionReferenceImpl implements Function4<o1.a, Pair<? extends Float, ? extends Float>, Pair<? extends Float, ? extends Float>, Float, Unit> {
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(o1.a aVar, Pair<? extends Float, ? extends Float> pair, Pair<? extends Float, ? extends Float> pair2, Float f) {
            o1.a aVar2 = aVar;
            Pair<? extends Float, ? extends Float> pair3 = pair;
            Pair<? extends Float, ? extends Float> pair4 = pair2;
            float fFloatValue = f.floatValue();
            Intrinsics.checkNotNullParameter(aVar2, "");
            Intrinsics.checkNotNullParameter(pair3, "");
            Intrinsics.checkNotNullParameter(pair4, "");
            C0170a c0170a = (C0170a) this.receiver;
            Intrinsics.checkNotNullParameter(aVar2, "");
            Intrinsics.checkNotNullParameter(pair3, "");
            Intrinsics.checkNotNullParameter(pair4, "");
            int iOrdinal = aVar2.ordinal();
            Function0<Unit> function0 = null;
            Function0<Unit> function02 = null;
            Function0<Unit> function03 = null;
            Function1<? super Float, Unit> function1 = null;
            Function1<? super Pair<Float, Float>, Unit> function12 = null;
            if (iOrdinal == 2 || iOrdinal == 3) {
                Function0<Unit> function04 = c0170a.a.e;
                if (function04 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    function0 = function04;
                }
                function0.invoke();
            } else if (iOrdinal == 4) {
                Function1<? super Pair<Float, Float>, Unit> function13 = c0170a.a.i;
                if (function13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    function12 = function13;
                }
                function12.invoke(pair3);
            } else if (iOrdinal == 5) {
                if (!Float.isNaN(fFloatValue)) {
                    Function1<? super Float, Unit> function14 = c0170a.a.h;
                    if (function14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        function1 = function14;
                    }
                    function1.invoke(Float.valueOf(pair4.getSecond().floatValue() - pair3.getSecond().floatValue()));
                } else if (pair4.getSecond().floatValue() - pair3.getSecond().floatValue() > 350.0f) {
                    Function0<Unit> function05 = c0170a.a.f;
                    if (function05 != null) {
                        function02 = function05;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    }
                    function02.invoke();
                } else {
                    Function0<Unit> function06 = c0170a.a.g;
                    if (function06 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        function03 = function06;
                    }
                    function03.invoke();
                }
            }
            return Unit.INSTANCE;
        }

        public h(Object obj) {
            super(4, obj, C0170a.class, "onSwipe", "onSwipe(Lcom/appsamurai/storyly/storylypresenter/TouchHandler$Action;Lkotlin/Pair;Lkotlin/Pair;F)V", 0);
        }
    }

    public final /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            C0170a c0170a = (C0170a) this.receiver;
            Function0<Unit> function0 = c0170a.a.f66o;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
            c0170a.a.b().invoke(Boolean.FALSE);
            return Unit.INSTANCE;
        }

        public i(Object obj) {
            super(0, obj, C0170a.class, "onLongPress", "onLongPress()V", 0);
        }
    }

    public final /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            C0170a c0170a = (C0170a) this.receiver;
            Function0<Unit> function0 = c0170a.a.q;
            Function0<Unit> function02 = null;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
            Function0<Unit> function03 = c0170a.a.p;
            if (function03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function02 = function03;
            }
            function02.invoke();
            c0170a.a.b().invoke(Boolean.TRUE);
            return Unit.INSTANCE;
        }

        public j(Object obj) {
            super(0, obj, C0170a.class, "onTouchUp", "onTouchUp()V", 0);
        }
    }
}
