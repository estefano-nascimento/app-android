package com.appsamurai.storyly.data.managers.processing;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsamurai.storyly.BaseInit;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryGroupType;
import com.appsamurai.storyly.StoryImageQuizComponent;
import com.appsamurai.storyly.StoryPollComponent;
import com.appsamurai.storyly.StoryQuizComponent;
import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.e1;
import com.appsamurai.storyly.data.f0;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.o0;
import com.appsamurai.storyly.data.q0;
import com.appsamurai.storyly.data.r0;
import com.appsamurai.storyly.data.v0;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static final /* synthetic */ KProperty<Object>[] z = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(g.class, "storylyInit", "getStorylyInit()Lcom/appsamurai/storyly/BaseInit;", 0))};
    public final Context a;
    public com.appsamurai.storyly.analytics.f b;
    public final ReadWriteProperty c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public Function1<? super String, Unit> g;
    public Function4<? super List<i0>, ? super com.appsamurai.storyly.data.managers.processing.f, ? super com.appsamurai.storyly.data.managers.network.f, ? super Long, Unit> h;
    public Function2<? super f0, ? super com.appsamurai.storyly.data.managers.processing.f, Unit> i;
    public final com.appsamurai.storyly.util.r<com.appsamurai.storyly.data.managers.processing.a> j;
    public final com.appsamurai.storyly.util.r<f0> k;
    public final com.appsamurai.storyly.util.r<f0> l;
    public final Lazy m;
    public final Lazy n;

    /* JADX INFO: renamed from: o */
    public final Lazy f48o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    /* JADX INFO: renamed from: x */
    public long f49x;
    public final Lazy y;

    public static final class d extends Lambda implements Function0<CoroutineScope> {
        @Override // kotlin.jvm.functions.Function0
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.IsEnabledMessage((CoroutineDispatcher) g.this.d.getValue());
        }

        public d() {
            super(0);
        }
    }

    public static final class r extends ObservableProperty<BaseInit> {
        public final /* synthetic */ g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Object obj, g gVar) {
            super(obj);
            this.a = gVar;
        }

        /* JADX WARN: Type inference failed for: r3v4, types: [T, java.util.LinkedHashSet] */
        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.LinkedHashMap] */
        /* JADX WARN: Type inference failed for: r4v4, types: [T, java.util.LinkedHashSet] */
        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, BaseInit baseInit, BaseInit baseInit2) {
            Intrinsics.checkNotNullParameter(kProperty, "");
            com.appsamurai.storyly.data.managers.product.c cVarC = this.a.c();
            com.appsamurai.storyly.util.r<Map<String, List<STRProductItem>>> rVar = cVarC.b;
            ?? linkedHashMap = new LinkedHashMap();
            synchronized (rVar) {
                rVar.a = linkedHashMap;
                Unit unit = Unit.INSTANCE;
            }
            com.appsamurai.storyly.util.r<Set<com.appsamurai.storyly.data.p>> rVar2 = cVarC.c;
            ?? linkedHashSet = new LinkedHashSet();
            synchronized (rVar2) {
                rVar2.a = linkedHashSet;
                Unit unit2 = Unit.INSTANCE;
            }
            com.appsamurai.storyly.util.r<Set<String>> rVar3 = cVarC.d;
            ?? linkedHashSet2 = new LinkedHashSet();
            synchronized (rVar3) {
                rVar3.a = linkedHashSet2;
                Unit unit3 = Unit.INSTANCE;
            }
            this.a.j.a((com.appsamurai.storyly.data.managers.processing.a) null);
            this.a.h();
        }
    }

    public static final class v extends Lambda implements Function0<Unit> {
        public final /* synthetic */ StoryComponent b;

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            com.appsamurai.storyly.data.managers.conditional.b bVarA = g.this.a();
            f0 f0VarA = g.this.k.a();
            List<i0> listEmptyList = f0VarA == null ? null : f0VarA.a;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            bVarA.a(listEmptyList, this.b.getId());
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(StoryComponent storyComponent) {
            super(0);
            this.b = storyComponent;
        }
    }

    public g(Context context, BaseInit baseInit, com.appsamurai.storyly.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(baseInit, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = context;
        this.b = fVar;
        Delegates delegates = Delegates.INSTANCE;
        this.c = new r(baseInit, this);
        this.d = LazyKt.lazy(e.a);
        this.e = LazyKt.lazy(new d());
        this.f = LazyKt.lazy(n.a);
        this.j = new com.appsamurai.storyly.util.r<>(null);
        this.k = new com.appsamurai.storyly.util.r<>(null);
        this.l = new com.appsamurai.storyly.util.r<>(null);
        this.m = LazyKt.lazy(new p());
        this.n = LazyKt.lazy(new b());
        this.f48o = LazyKt.lazy(x.a);
        this.p = LazyKt.lazy(m.a);
        this.q = LazyKt.lazy(l.a);
        this.r = LazyKt.lazy(new c());
        this.s = LazyKt.lazy(t.a);
        this.t = LazyKt.lazy(new f());
        this.u = LazyKt.lazy(new h());
        this.v = LazyKt.lazy(u.a);
        this.w = LazyKt.lazy(new s());
        this.y = LazyKt.lazy(C0148g.a);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion().plus(new CoroutineName("tll_thread"))), null, null, new a(null), 3, null);
    }

    public final boolean a(m0 m0Var) {
        return ((Boolean) BuildersKt.ColorUtils((CoroutineDispatcher) this.d.getValue(), new w(m0Var, null))).booleanValue();
    }

    public final CoroutineScope b() {
        return (CoroutineScope) this.e.getValue();
    }

    public final com.appsamurai.storyly.data.managers.product.c c() {
        return (com.appsamurai.storyly.data.managers.product.c) this.q.getValue();
    }

    public final com.appsamurai.storyly.data.managers.product.feed.i d() {
        return (com.appsamurai.storyly.data.managers.product.feed.i) this.p.getValue();
    }

    public final com.appsamurai.storyly.data.managers.processing.e e() {
        return (com.appsamurai.storyly.data.managers.processing.e) this.f.getValue();
    }

    public final BaseInit f() {
        return (BaseInit) this.c.getValue(this, z[0]);
    }

    public final com.appsamurai.storyly.data.managers.processing.r g() {
        return (com.appsamurai.storyly.data.managers.processing.r) this.s.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.LinkedHashMap] */
    public final void h() {
        this.k.a((f0) null);
        this.l.a((f0) null);
        g().a.a((com.appsamurai.storyly.data.managers.processing.q) null);
        com.appsamurai.storyly.util.r<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> rVar = a().d;
        ?? linkedHashMap = new LinkedHashMap();
        synchronized (rVar) {
            rVar.a = linkedHashMap;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final STRCart i() {
        return c().a.a().a;
    }

    public final List<STRProductInformation> j() {
        return (List) c().c.a(com.appsamurai.storyly.data.managers.product.b.a);
    }

    public final void k() {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(b(), null, null, new y(null), 3, null);
    }

    public final void b(STRProductItem sTRProductItem) {
        com.appsamurai.storyly.data.managers.product.c cVarC = c();
        if (sTRProductItem != null) {
            cVarC.d.a().remove(sTRProductItem.getProductId());
        }
    }

    public final f0 a(com.appsamurai.storyly.data.managers.processing.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            f0 f0VarA = ((com.appsamurai.storyly.data.managers.processing.y) this.f48o.getValue()).a(f(), aVar.a);
            if (f0VarA == null) {
                f0VarA = (f0) ((Json) this.y.getValue()).IsEnabledMessageCompanion(f0.h, aVar.a);
            }
            Map<Integer, Exception> map = f0VarA.d;
            if (map != null) {
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<Integer, Exception>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(it.next().getValue().getMessage()));
                }
                String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
                com.appsamurai.storyly.log.a.a.b(Intrinsics.stringPlus("ParseFailed StorylyGroupItems: ", strJoinToString$default));
                com.appsamurai.storyly.analytics.f fVar = this.b;
                com.appsamurai.storyly.analytics.a aVar2 = com.appsamurai.storyly.analytics.a.P;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                StringBuilder sb = new StringBuilder();
                sb.append(aVar.b.a);
                sb.append(':');
                sb.append(strJoinToString$default);
                JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb.toString());
                Unit unit = Unit.INSTANCE;
                fVar.b(aVar2, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null, null, null, null, null);
            }
            return f0VarA;
        } catch (Exception e2) {
            e2.printStackTrace();
            com.appsamurai.storyly.analytics.f fVar2 = this.b;
            com.appsamurai.storyly.analytics.a aVar3 = com.appsamurai.storyly.analytics.a.P;
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar.b.a);
            sb2.append(':');
            sb2.append((Object) e2.getLocalizedMessage());
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb2.toString());
            Unit unit2 = Unit.INSTANCE;
            fVar2.b(aVar3, null, null, null, null, (2008 & 32) != 0 ? null : new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion), null, null, null, null, null);
            return null;
        }
    }

    public final com.appsamurai.storyly.data.managers.conditional.b a() {
        return (com.appsamurai.storyly.data.managers.conditional.b) this.r.getValue();
    }

    public final void a(BaseInit baseInit) {
        Intrinsics.checkNotNullParameter(baseInit, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(b(), null, null, new q(baseInit, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(g gVar, com.appsamurai.storyly.data.managers.processing.f fVar, Function0 function0, Function0 function02, int i2) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        gVar.a(fVar, function0, null);
    }

    public final void a(com.appsamurai.storyly.data.managers.processing.f fVar, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(fVar, "");
        com.appsamurai.storyly.log.a.a.a(Intrinsics.stringPlus("Data processing requested, type: ", fVar.name()));
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(b(), null, null, new o(fVar, function0, function02, null), 3, null);
    }

    public final void a(String str) {
        Function1<? super String, Unit> function1;
        if (str != null) {
            com.appsamurai.storyly.log.a.a.b(str);
            com.appsamurai.storyly.data.managers.processing.c cVar = e().b;
            if ((cVar == null ? null : cVar.b) == com.appsamurai.storyly.data.managers.processing.f.StorylyData && (function1 = this.g) != null) {
                function1.invoke(str);
            }
        }
        com.appsamurai.storyly.data.managers.processing.e eVarE = e();
        synchronized (eVarE) {
            eVarE.a((com.appsamurai.storyly.data.managers.processing.c) CollectionsKt.firstOrNull((List) eVarE.a));
        }
        a(this, true, false, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:324:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0202 A[LOOP:7: B:379:0x01fc->B:381:0x0202, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, com.appsamurai.storyly.data.managers.processing.q, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [T, com.appsamurai.storyly.data.f0] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.appsamurai.storyly.data.managers.processing.g r20, boolean r21, boolean r22, int r23) {
        /*
            Method dump skipped, instruction units count: 1001
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.managers.processing.g.a(com.appsamurai.storyly.data.managers.processing.g, boolean, boolean, int):void");
    }

    public final void a(com.appsamurai.storyly.data.managers.processing.c cVar) {
        if (cVar == null) {
            return;
        }
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(b(), null, null, new i(cVar, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, com.appsamurai.storyly.data.f0] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.appsamurai.storyly.data.managers.processing.a] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.appsamurai.storyly.data.managers.product.feed.i] */
    public final void a(com.appsamurai.storyly.data.managers.processing.a aVar, boolean z2) {
        b1 b1Var;
        ?? r1;
        com.appsamurai.storyly.log.a aVar2 = com.appsamurai.storyly.log.a.a;
        aVar2.a(Intrinsics.stringPlus("Starting to process Storyly Data, is local: ", Boolean.valueOf(z2)));
        h();
        if (f().getStorylyId().length() == 0) {
            aVar2.a(Intrinsics.stringPlus("Cannot process storyly data storyly id is empty, is local: ", Boolean.valueOf(z2)));
            a(Intrinsics.stringPlus("Please set storylyId to a valid value. storylyId is ", f().getStorylyId()));
            return;
        }
        ?? A = a((com.appsamurai.storyly.data.managers.processing.a) aVar);
        com.appsamurai.storyly.util.font.g gVar = null;
        if (A == 0) {
            r1 = 0;
        } else {
            aVar2.a(Intrinsics.stringPlus("Successfully parsed storyly data, is local: ", Boolean.valueOf(z2)));
            com.appsamurai.storyly.util.r<com.appsamurai.storyly.data.managers.processing.a> rVar = this.j;
            synchronized (rVar) {
                rVar.a = aVar;
                Unit unit = Unit.INSTANCE;
            }
            com.appsamurai.storyly.util.r<f0> rVar2 = this.k;
            synchronized (rVar2) {
                rVar2.a = A;
                Unit unit2 = Unit.INSTANCE;
            }
            com.appsamurai.storyly.data.managers.storage.a aVar3 = (com.appsamurai.storyly.data.managers.storage.a) this.n.getValue();
            String storylyId = f().getStorylyId();
            Intrinsics.checkNotNullParameter(storylyId, "");
            e1 e1Var = A.c;
            Map<String, String> map = e1Var == null ? null : e1Var.a;
            String string = "";
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key.length() > 0 && value.length() > 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) string);
                        sb.append(key);
                        sb.append('-');
                        sb.append(value);
                        sb.append(JsonPointer.SEPARATOR);
                        string = sb.toString();
                    }
                }
            }
            aVar3.a(storylyId, string);
            d().a(A, f().getConfig().getProduct(), new j());
            c().a(A.a);
            a().a(A.a);
            k kVar = new k();
            f0 f0VarA = this.k.a();
            if (f0VarA != null && (b1Var = f0VarA.e) != null) {
                gVar = b1Var.w;
            }
            if (gVar == null) {
                kVar.invoke();
                r1 = A;
            } else {
                ((com.appsamurai.storyly.util.font.e) this.t.getValue()).a(gVar, new com.appsamurai.storyly.data.managers.processing.l(this, kVar));
                r1 = A;
            }
        }
        if (r1 == 0) {
            com.appsamurai.storyly.log.a aVar4 = com.appsamurai.storyly.log.a.a;
            StringBuilder sb2 = new StringBuilder("Data parse failed, storylyId is ");
            sb2.append(f().getStorylyId());
            sb2.append(", is local: ");
            sb2.append(z2);
            aVar4.a(sb2.toString());
            a(Intrinsics.stringPlus("Data parse failed, storylyId is ", f().getStorylyId()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Map<String, ? extends List<STRProductItem>> map) {
        Intrinsics.checkNotNullParameter(map, "");
        com.appsamurai.storyly.util.r<Map<String, List<STRProductItem>>> rVar = c().b;
        synchronized (rVar) {
            rVar.a = map;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void a(STRCart sTRCart) {
        Intrinsics.checkNotNullParameter(sTRCart, "");
        com.appsamurai.storyly.data.managers.product.c cVarC = c();
        Intrinsics.checkNotNullParameter(sTRCart, "");
        com.appsamurai.storyly.data.managers.product.a aVarA = cVarC.a.a();
        aVarA.a = sTRCart;
        Function1<? super STRCart, Unit> function1 = aVarA.b;
        if (function1 != null) {
            function1.invoke(sTRCart);
        }
    }

    public final void a(Function1<? super STRCart, Unit> function1) {
        c().a.a().b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(StoryComponent storyComponent, List<i0> list) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(storyComponent, "");
        com.appsamurai.storyly.data.managers.conditional.b bVarA = a();
        Intrinsics.checkNotNullParameter(storyComponent, "");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        bVarA.d.a(new com.appsamurai.storyly.data.managers.conditional.c(objectRef));
        if (((Map) objectRef.element).containsKey(storyComponent.getId())) {
            com.appsamurai.storyly.data.managers.conditional.a aVar = (com.appsamurai.storyly.data.managers.conditional.a) ((Map) objectRef.element).get(storyComponent.getId());
            if (aVar != null) {
                if (storyComponent instanceof StoryPollComponent) {
                    numValueOf = Integer.valueOf(((StoryPollComponent) storyComponent).getSelectedOptionIndex());
                } else if (storyComponent instanceof StoryQuizComponent) {
                    numValueOf = Integer.valueOf(((StoryQuizComponent) storyComponent).getSelectedOptionIndex());
                } else {
                    numValueOf = storyComponent instanceof StoryImageQuizComponent ? Integer.valueOf(((StoryImageQuizComponent) storyComponent).getSelectedOptionIndex()) : null;
                }
                aVar.b = numValueOf;
            }
            bVarA.d.a(objectRef.element);
            com.appsamurai.storyly.data.managers.conditional.b bVarA2 = a();
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            bVarA2.a(list, storyComponent.getId());
            a(this, com.appsamurai.storyly.data.managers.processing.f.ConditionalDataUpdate, new v(storyComponent), null, 4);
        }
    }

    public final List<i0> a(List<i0> list, int i2) {
        r0 r0Var;
        Integer num;
        ArrayList arrayList;
        int i3;
        List<i0> mutableList = list;
        Intrinsics.checkNotNullParameter(mutableList, "");
        com.appsamurai.storyly.log.a.a.a("Placing the nudge items...");
        com.appsamurai.storyly.data.managers.processing.r rVarG = g();
        Intrinsics.checkNotNullParameter(mutableList, "");
        com.appsamurai.storyly.data.managers.processing.q qVarA = rVarG.a.a();
        if (qVarA != null && !qVarA.b.isEmpty() && list.size() > 1 && (r0Var = qVarA.a) != null && (num = r0Var.c) != null) {
            int iIntValue = num.intValue();
            Integer num2 = qVarA.a.a;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                mutableList = CollectionsKt.toMutableList((Collection) list);
                if (qVarA.b.isEmpty()) {
                    arrayList = new ArrayList();
                } else {
                    r0 r0Var2 = qVarA.a;
                    Integer num3 = r0Var2 == null ? null : r0Var2.b;
                    if (num3 == null) {
                        arrayList = new ArrayList();
                    } else {
                        int iIntValue3 = num3.intValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (i0 i0Var : qVarA.b) {
                            Collections.shuffle(i0Var.f);
                            int size = i0Var.f.size() / iIntValue3;
                            int size2 = i0Var.f.size() % iIntValue3;
                            int i4 = size + (size2 > 0 ? 1 : 0);
                            if (i4 > 0) {
                                while (true) {
                                    i0 i0VarA = i0Var.a();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i0VarA.a);
                                    sb.append('-');
                                    sb.append(i3);
                                    i0VarA.t = sb.toString();
                                    int i5 = (i3 - 1) * iIntValue3;
                                    i0VarA.a(i0VarA.f.subList(i5, (i3 != i4 || size2 <= 0) ? iIntValue3 * i3 : i5 + size2));
                                    arrayList2.add(i0VarA);
                                    i3 = i3 != i4 ? i3 + 1 : 1;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                }
                Iterator it = arrayList.iterator();
                for (int i6 = i2 + iIntValue; i6 <= mutableList.size() && it.hasNext(); i6 += iIntValue2 + 1) {
                    i0 i0Var2 = (i0) it.next();
                    if (i6 == mutableList.size()) {
                        mutableList.add(i0Var2);
                    } else {
                        mutableList.add(i6, i0Var2);
                    }
                    it.remove();
                }
            }
        }
        return mutableList;
    }

    public final void a(i0 i0Var, m0 m0Var) {
        o0 o0VarA;
        List<q0> list;
        v0 v0Var;
        LinkedHashMap linkedHashMap;
        o0 o0VarA2;
        List<q0> list2;
        v0 v0Var2;
        List<STRProductItem> list3;
        com.appsamurai.storyly.data.managers.product.c cVarC = c();
        StorylyProductConfig product = f().getConfig().getProduct();
        Intrinsics.checkNotNullParameter(product, "");
        if (m0Var == null || i0Var == null) {
            return;
        }
        if (i0Var.g == StoryGroupType.AUTOMATED_SHOPPABLE) {
            String str = i0Var.l;
            if (str != null) {
                Map<String, List<STRProductItem>> feed$storyly_release = product.getFeed$storyly_release();
                if (feed$storyly_release == null || (list3 = feed$storyly_release.get(str)) == null) {
                    linkedHashMap = null;
                } else {
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj : list3) {
                        String productGroupId = ((STRProductItem) obj).getProductGroupId();
                        Object arrayList = linkedHashMap.get(productGroupId);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(productGroupId, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                }
                if (linkedHashMap == null || (o0VarA2 = m0Var.a()) == null || (list2 = o0VarA2.a) == null) {
                    return;
                }
                for (q0 q0Var : list2) {
                    if (q0Var != null && (v0Var2 = q0Var.k) != null) {
                        v0Var2.a(linkedHashMap, CollectionsKt.toList(cVarC.d.a()));
                    }
                }
                return;
            }
            return;
        }
        List<? extends List<com.appsamurai.storyly.data.n>> list4 = i0Var.p;
        if (list4 == null || list4.isEmpty() || (o0VarA = m0Var.a()) == null || (list = o0VarA.a) == null) {
            return;
        }
        for (q0 q0Var2 : list) {
            if (q0Var2 != null && (v0Var = q0Var2.k) != null) {
                v0Var.a(cVarC.b.a(), CollectionsKt.toList(cVarC.d.a()));
            }
        }
    }

    public final void a(STRProductItem sTRProductItem) {
        com.appsamurai.storyly.data.managers.product.c cVarC = c();
        if (sTRProductItem != null) {
            cVarC.d.a().add(sTRProductItem.getProductId());
        }
    }

    public final void a(List<STRProductItem> list) {
        if (list != null) {
            for (STRProductItem sTRProductItem : list) {
                com.appsamurai.storyly.data.managers.product.c cVarC = c();
                if (sTRProductItem != null) {
                    cVarC.d.a().add(sTRProductItem.getProductId());
                }
            }
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return g.this.new a(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            com.appsamurai.storyly.data.managers.storage.d dVar = (com.appsamurai.storyly.data.managers.storage.d) g.this.m.getValue();
            Map<String, ?> all = dVar.a().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "");
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                Object value = entry.getValue();
                Long l = value instanceof Long ? (Long) value : null;
                if (l != null && l.longValue() <= System.currentTimeMillis()) {
                    String key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "");
                    if (StringsKt.startsWith$default(key, "ttl", false, 2, (Object) null)) {
                        String key2 = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "");
                        String str = key2;
                        Intrinsics.checkNotNullParameter(str, "");
                        SharedPreferences sharedPreferencesA = dVar.a();
                        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, "");
                        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
                        editorEdit.remove(str);
                        editorEdit.commit();
                    }
                }
            }
            SharedPreferences sharedPreferencesA2 = dVar.a();
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesA2, "");
            SharedPreferences.Editor editorEdit2 = sharedPreferencesA2.edit();
            Intrinsics.checkExpressionValueIsNotNull(editorEdit2, "");
            editorEdit2.apply();
            editorEdit2.apply();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new a(continuation);
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }
    }

    public static final class e extends Lambda implements Function0<CoroutineDispatcher> {
        public static final e a = new e();

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineDispatcher invoke() {
            return Dispatchers.ColorUtilsCompanion().limitedParallelism(1);
        }

        public e() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.data.managers.processing.g$g */
    public static final class C0148g extends Lambda implements Function0<Json> {
        public static final C0148g a = new C0148g();

        @Override // kotlin.jvm.functions.Function0
        public final Json invoke() {
            return JsonKt.IsEnabledMessageCompanion(com.appsamurai.storyly.data.managers.processing.i.a);
        }

        public C0148g() {
            super(0);
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$processQueueItem$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class i extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ com.appsamurai.storyly.data.managers.processing.c a;
        public final /* synthetic */ g b;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return new i(this.a, this.b, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:307:0x03ad  */
        /* JADX WARN: Removed duplicated region for block: B:308:0x03b5  */
        /* JADX WARN: Removed duplicated region for block: B:310:0x03b8  */
        /* JADX WARN: Removed duplicated region for block: B:311:0x03ba  */
        /* JADX WARN: Removed duplicated region for block: B:313:0x03c8  */
        /* JADX WARN: Type inference failed for: r0v35, types: [T, com.appsamurai.storyly.data.f0] */
        /* JADX WARN: Type inference failed for: r4v5, types: [com.appsamurai.storyly.data.managers.product.feed.i] */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 1002
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.managers.processing.g.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.a, this.b, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(com.appsamurai.storyly.data.managers.processing.c cVar, g gVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.a = cVar;
            this.b = gVar;
        }
    }

    public static final class l extends Lambda implements Function0<com.appsamurai.storyly.data.managers.product.c> {
        public static final l a = new l();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.product.c invoke() {
            return new com.appsamurai.storyly.data.managers.product.c();
        }

        public l() {
            super(0);
        }
    }

    public static final class m extends Lambda implements Function0<com.appsamurai.storyly.data.managers.product.feed.i> {
        public static final m a = new m();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.product.feed.i invoke() {
            return new com.appsamurai.storyly.data.managers.product.feed.i();
        }

        public m() {
            super(0);
        }
    }

    public static final class n extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.e> {
        public static final n a = new n();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.e invoke() {
            return new com.appsamurai.storyly.data.managers.processing.e();
        }

        public n() {
            super(0);
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$refreshData$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ com.appsamurai.storyly.data.managers.processing.f b;
        public final /* synthetic */ Function0<Unit> c;
        public final /* synthetic */ Function0<Unit> d;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return g.this.new o(this.b, this.c, this.d, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.appsamurai.storyly.data.managers.processing.c cVarA;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            g gVar = g.this;
            KProperty<Object>[] kPropertyArr = g.z;
            if (gVar.f().getStorylyId().length() > 0) {
                com.appsamurai.storyly.data.managers.processing.c cVar = new com.appsamurai.storyly.data.managers.processing.c(com.appsamurai.storyly.data.managers.processing.d.InQueue, this.b, this.c, this.d, null);
                com.appsamurai.storyly.data.managers.processing.e eVarE = g.this.e();
                List listListOf = CollectionsKt.listOf(cVar);
                synchronized (eVarE) {
                    Intrinsics.checkNotNullParameter(listListOf, "");
                    Iterator it = listListOf.iterator();
                    int i = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        com.appsamurai.storyly.data.managers.processing.c cVar2 = (com.appsamurai.storyly.data.managers.processing.c) next;
                        if (i < listListOf.size() - 1) {
                            cVar2.e = (com.appsamurai.storyly.data.managers.processing.c) CollectionsKt.getOrNull(listListOf, i2);
                        }
                        int iOrdinal = cVar2.b.ordinal();
                        if (iOrdinal == 0) {
                            eVarE.a(com.appsamurai.storyly.data.managers.processing.f.StorylyLocalData);
                        } else if (iOrdinal == 1) {
                            eVarE.a((com.appsamurai.storyly.data.managers.processing.f) null);
                        } else if (iOrdinal == 2) {
                            eVarE.a(com.appsamurai.storyly.data.managers.processing.f.ProductFallbackUpdate);
                        } else if (iOrdinal == 3) {
                            eVarE.a(com.appsamurai.storyly.data.managers.processing.f.UserDataUpdate);
                        } else if (iOrdinal == 5) {
                            eVarE.a(com.appsamurai.storyly.data.managers.processing.f.ProductDataUpdate);
                        } else if (iOrdinal == 7) {
                            eVarE.a(com.appsamurai.storyly.data.managers.processing.f.ClientAutomatedShoppableUpdate);
                        }
                        eVarE.a.add(cVar2);
                        com.appsamurai.storyly.log.a aVar = com.appsamurai.storyly.log.a.a;
                        StringBuilder sb = new StringBuilder();
                        sb.append(cVar2.b.name());
                        sb.append(" request added to queue, current items in queue: ");
                        List<com.appsamurai.storyly.data.managers.processing.c> list = eVarE.a;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((com.appsamurai.storyly.data.managers.processing.c) it2.next()).b.name());
                        }
                        sb.append(arrayList);
                        aVar.a(sb.toString());
                        i = i2;
                    }
                    cVarA = eVarE.a.size() == listListOf.size() ? eVarE.a() : null;
                }
                if (cVarA != null) {
                    g.this.a(cVarA);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new o(this.b, this.c, this.d, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(com.appsamurai.storyly.data.managers.processing.f fVar, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super o> continuation) {
            super(2, continuation);
            this.b = fVar;
            this.c = function0;
            this.d = function02;
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$setStorylyInit$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BaseInit b;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return g.this.new q(this.b, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            g gVar = g.this;
            gVar.c.setValue(gVar, g.z[0], this.b);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new q(this.b, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(BaseInit baseInit, Continuation<? super q> continuation) {
            super(2, continuation);
            this.b = baseInit;
        }
    }

    public static final class t extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.r> {
        public static final t a = new t();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.r invoke() {
            return new com.appsamurai.storyly.data.managers.processing.r();
        }

        public t() {
            super(0);
        }
    }

    public static final class u extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.w> {
        public static final u a = new u();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.w invoke() {
            return new com.appsamurai.storyly.data.managers.processing.w();
        }

        public u() {
            super(0);
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$updateStoryCondition$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class w extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ m0 b;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return g.this.new w(this.b, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            g gVar = g.this;
            KProperty<Object>[] kPropertyArr = g.z;
            return Boxing.boxBoolean(gVar.a().a(this.b));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new w(this.b, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(m0 m0Var, Continuation<? super w> continuation) {
            super(2, continuation);
            this.b = m0Var;
        }
    }

    public static final class x extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.y> {
        public static final x a = new x();

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.y invoke() {
            return new com.appsamurai.storyly.data.managers.processing.y();
        }

        public x() {
            super(0);
        }
    }

    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "StorylyDataManager.kt", FlutterError = "com.appsamurai.storyly.data.managers.processing.StorylyDataManager$writeLocalData$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    public static final class y extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return g.this.new y(continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x0080  */
        /* JADX WARN: Type inference failed for: r4v3, types: [T, com.appsamurai.storyly.data.managers.processing.a] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                kotlin.ResultKt.throwOnFailure(r9)
                com.appsamurai.storyly.data.managers.processing.g r9 = com.appsamurai.storyly.data.managers.processing.g.this
                com.appsamurai.storyly.util.r<com.appsamurai.storyly.data.managers.processing.a> r9 = r9.j
                java.lang.Object r9 = r9.a()
                com.appsamurai.storyly.data.managers.processing.a r9 = (com.appsamurai.storyly.data.managers.processing.a) r9
                if (r9 == 0) goto L87
                boolean r0 = r9.d
                r1 = 1
                r0 = r0 ^ r1
                r2 = 0
                if (r0 != 0) goto L1a
                r9 = r2
            L1a:
                if (r9 == 0) goto L87
                com.appsamurai.storyly.data.managers.processing.g r0 = com.appsamurai.storyly.data.managers.processing.g.this
                kotlin.Lazy r3 = r0.u
                java.lang.Object r3 = r3.getValue()
                com.appsamurai.storyly.data.managers.processing.p r3 = (com.appsamurai.storyly.data.managers.processing.p) r3
                com.appsamurai.storyly.BaseInit r4 = r0.f()
                java.lang.String r4 = r4.getStorylyId()
                java.lang.String r5 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
                java.lang.String r5 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r5)
                java.lang.String r5 = r3.b(r4)
                java.lang.String r6 = r9.a
                boolean r5 = r3.a(r5, r6)
                if (r5 == 0) goto L80
                com.appsamurai.storyly.data.managers.processing.b r5 = r9.c
                if (r5 == 0) goto L56
                kotlin.Lazy r6 = r3.c     // Catch: java.lang.Exception -> L56
                java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L56
                kotlinx.serialization.json.Json r6 = (kotlinx.serialization.json.Json) r6     // Catch: java.lang.Exception -> L56
                com.appsamurai.storyly.data.managers.processing.b$a r7 = com.appsamurai.storyly.data.managers.processing.b.a.a     // Catch: java.lang.Exception -> L56
                java.lang.String r2 = r6.FlutterError(r7, r5)     // Catch: java.lang.Exception -> L56
            L56:
                if (r2 == 0) goto L80
                java.lang.String r4 = r3.c(r4)
                boolean r2 = r3.a(r4, r2)
                if (r2 == 0) goto L80
                com.appsamurai.storyly.log.a r2 = com.appsamurai.storyly.log.a.a
                java.lang.String r3 = "Successfully write the local data"
                r2.a(r3)
                com.appsamurai.storyly.util.r<com.appsamurai.storyly.data.managers.processing.a> r0 = r0.j
                java.lang.String r2 = r9.a
                com.appsamurai.storyly.data.managers.network.f r3 = r9.b
                com.appsamurai.storyly.data.managers.processing.b r9 = r9.c
                com.appsamurai.storyly.data.managers.processing.a r4 = new com.appsamurai.storyly.data.managers.processing.a
                r4.<init>(r2, r3, r9, r1)
                monitor-enter(r0)
                r0.a = r4     // Catch: java.lang.Throwable -> L7d
                kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7d
                monitor-exit(r0)
                goto L87
            L7d:
                r9 = move-exception
                monitor-exit(r0)
                throw r9
            L80:
                com.appsamurai.storyly.log.a r9 = com.appsamurai.storyly.log.a.a
                java.lang.String r0 = "Failed to write the local data"
                r9.b(r0)
            L87:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.data.managers.processing.g.y.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new y(continuation);
        }

        public y(Continuation<? super y> continuation) {
            super(2, continuation);
        }
    }

    public static final class b extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.a> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.a invoke() {
            return new com.appsamurai.storyly.data.managers.storage.a(g.this.a, "stryly-ab-sets");
        }

        public b() {
            super(0);
        }
    }

    public static final class c extends Lambda implements Function0<com.appsamurai.storyly.data.managers.conditional.b> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.conditional.b invoke() {
            return new com.appsamurai.storyly.data.managers.conditional.b(g.this.a);
        }

        public c() {
            super(0);
        }
    }

    public static final class f extends Lambda implements Function0<com.appsamurai.storyly.util.font.e> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.util.font.e invoke() {
            return new com.appsamurai.storyly.util.font.e(g.this.a);
        }

        public f() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.data.managers.processing.p> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.processing.p invoke() {
            g gVar = g.this;
            return new com.appsamurai.storyly.data.managers.processing.p(gVar.a, gVar.b);
        }

        public h() {
            super(0);
        }
    }

    public static final class j extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.a(g.this, com.appsamurai.storyly.data.managers.processing.f.ClientAutomatedShoppableUpdate, null, null, 6);
            return Unit.INSTANCE;
        }

        public j() {
            super(0);
        }
    }

    public static final class k extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            g.a(g.this, false, false, 3);
            return Unit.INSTANCE;
        }

        public k() {
            super(0);
        }
    }

    public static final class p extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.d> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.d invoke() {
            return new com.appsamurai.storyly.data.managers.storage.d(g.this.a, null, 2);
        }

        public p() {
            super(0);
        }
    }

    public static final class s extends Lambda implements Function0<com.appsamurai.storyly.data.managers.network.g> {
        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.network.g invoke() {
            g gVar = g.this;
            com.appsamurai.storyly.data.managers.network.g gVar2 = new com.appsamurai.storyly.data.managers.network.g(gVar.a, (CoroutineDispatcher) gVar.d.getValue());
            g gVar3 = g.this;
            gVar2.d = new com.appsamurai.storyly.data.managers.processing.m(gVar3);
            gVar2.c = new com.appsamurai.storyly.data.managers.processing.n(gVar3);
            return gVar2;
        }

        public s() {
            super(0);
        }
    }
}
