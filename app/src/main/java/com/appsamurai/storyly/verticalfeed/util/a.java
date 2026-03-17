package com.appsamurai.storyly.verticalfeed.util;

import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.verticalfeed.util.b;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static final /* synthetic */ KProperty<Object>[] i = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "storylyItem", "getStorylyItem$storyly_release()Lcom/appsamurai/storyly/data/StorylyItem;", 0))};
    public com.appsamurai.storyly.verticalfeed.util.b a;
    public C0219a b;
    public final ReadWriteProperty c;
    public Function1<? super Boolean, Unit> d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public Function0<Unit> g;
    public Function0<Unit> h;

    public final class b extends C0219a {
        public final /* synthetic */ a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(aVar);
            Intrinsics.checkNotNullParameter(aVar, "");
            this.b = aVar;
        }

        @Override // com.appsamurai.storyly.verticalfeed.util.a.C0219a
        public final void a(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(pair, "");
            Function0<Unit> function0 = this.b.g;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }

        @Override // com.appsamurai.storyly.verticalfeed.util.a.C0219a
        public final void b(Pair<Float, Float> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            Intrinsics.checkNotNullParameter(pair, "");
            Function0<Unit> function0 = this.b.g;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
        }
    }

    public static final class c extends ObservableProperty<m0> {
        public final /* synthetic */ a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, a aVar) {
            super(null);
            this.a = aVar;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, m0 m0Var, m0 m0Var2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            if (m0Var2 != null) {
                a aVar = this.a;
                aVar.b = new b(aVar);
                a aVar2 = this.a;
                com.appsamurai.storyly.verticalfeed.util.b bVar = new com.appsamurai.storyly.verticalfeed.util.b();
                C0219a c0219a = this.a.b;
                C0219a c0219a2 = null;
                if (c0219a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0219a = null;
                }
                bVar.a = new d(c0219a);
                C0219a c0219a3 = this.a.b;
                if (c0219a3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0219a3 = null;
                }
                bVar.b = new e(c0219a3);
                C0219a c0219a4 = this.a.b;
                if (c0219a4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0219a4 = null;
                }
                bVar.e = new f(c0219a4);
                C0219a c0219a5 = this.a.b;
                if (c0219a5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    c0219a5 = null;
                }
                bVar.c = new g(c0219a5);
                C0219a c0219a6 = this.a.b;
                if (c0219a6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    c0219a2 = c0219a6;
                }
                bVar.d = new h(c0219a2);
                Unit unit = Unit.INSTANCE;
                aVar2.a = bVar;
            }
        }
    }

    public a() {
        new Pair(0, 0);
        Delegates delegates = Delegates.INSTANCE;
        this.c = new c(null, this);
    }

    public final void a() {
        com.appsamurai.storyly.verticalfeed.util.b bVar = this.a;
        if (bVar != null) {
            bVar.a().removeCallbacksAndMessages(null);
            bVar.i = null;
            bVar.f = null;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.verticalfeed.util.a$a, reason: collision with other inner class name */
    public class C0219a {
        public final /* synthetic */ a a;

        public C0219a(a aVar) {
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

    public final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Pair<? extends Float, ? extends Float>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Float, ? extends Float> pair) {
            Pair<? extends Float, ? extends Float> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "");
            ((C0219a) this.receiver).a(pair2);
            return Unit.INSTANCE;
        }

        public d(Object obj) {
            super(1, obj, C0219a.class, "onClick", "onClick(Lkotlin/Pair;)V", 0);
        }
    }

    public final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<Pair<? extends Float, ? extends Float>, Unit> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Float, ? extends Float> pair) {
            Pair<? extends Float, ? extends Float> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "");
            ((C0219a) this.receiver).b(pair2);
            return Unit.INSTANCE;
        }

        public e(Object obj) {
            super(1, obj, C0219a.class, "onDoubleClick", "onDoubleClick(Lkotlin/Pair;)V", 0);
        }
    }

    public final /* synthetic */ class f extends FunctionReferenceImpl implements Function4<b.a, Pair<? extends Float, ? extends Float>, Pair<? extends Float, ? extends Float>, Float, Unit> {
        @Override // kotlin.jvm.functions.Function4
        public final Unit invoke(b.a aVar, Pair<? extends Float, ? extends Float> pair, Pair<? extends Float, ? extends Float> pair2, Float f) {
            b.a aVar2 = aVar;
            Pair<? extends Float, ? extends Float> pair3 = pair;
            Pair<? extends Float, ? extends Float> pair4 = pair2;
            Intrinsics.checkNotNullParameter(aVar2, "");
            Intrinsics.checkNotNullParameter(pair3, "");
            Intrinsics.checkNotNullParameter(pair4, "");
            C0219a c0219a = (C0219a) this.receiver;
            Intrinsics.checkNotNullParameter(aVar2, "");
            Intrinsics.checkNotNullParameter(pair3, "");
            Intrinsics.checkNotNullParameter(pair4, "");
            int iOrdinal = aVar2.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3) {
                Function0<Unit> function0 = c0219a.a.h;
                if (function0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    function0 = null;
                }
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public f(Object obj) {
            super(4, obj, C0219a.class, "onSwipe", "onSwipe(Lcom/appsamurai/storyly/verticalfeed/util/ReelsTouchHandler$Action;Lkotlin/Pair;Lkotlin/Pair;F)V", 0);
        }
    }

    public final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            C0219a c0219a = (C0219a) this.receiver;
            Function0<Unit> function0 = c0219a.a.e;
            Function1<? super Boolean, Unit> function1 = null;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
            Function1<? super Boolean, Unit> function12 = c0219a.a.d;
            if (function12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function1 = function12;
            }
            function1.invoke(Boolean.FALSE);
            return Unit.INSTANCE;
        }

        public g(Object obj) {
            super(0, obj, C0219a.class, "onLongPress", "onLongPress()V", 0);
        }
    }

    public final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            C0219a c0219a = (C0219a) this.receiver;
            Function0<Unit> function0 = c0219a.a.f;
            Function1<? super Boolean, Unit> function1 = null;
            if (function0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                function0 = null;
            }
            function0.invoke();
            Function1<? super Boolean, Unit> function12 = c0219a.a.d;
            if (function12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                function1 = function12;
            }
            function1.invoke(Boolean.TRUE);
            return Unit.INSTANCE;
        }

        public h(Object obj) {
            super(0, obj, C0219a.class, "onTouchUp", "onTouchUp()V", 0);
        }
    }
}
