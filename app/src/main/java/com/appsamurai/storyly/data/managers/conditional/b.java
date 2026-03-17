package com.appsamurai.storyly.data.managers.conditional;

import android.content.Context;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.appsamurai.storyly.data.z;
import com.appsamurai.storyly.util.r;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public r<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> d;

    public b(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = LazyKt.lazy(new d(context));
        this.b = LazyKt.lazy(new e(context));
        this.c = LazyKt.lazy(new c(context));
        this.d = new r<>(new LinkedHashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.LinkedHashMap] */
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
    public final void a(List<i0> list) {
        Set<com.appsamurai.storyly.data.managers.conditional.d> set;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        this.d.a(new a(objectRef));
        if (list != null) {
            for (i0 i0Var : list) {
                for (m0 m0Var : i0Var.f) {
                    List<? extends List<z>> list2 = m0Var.l;
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            for (z zVar : (List) it.next()) {
                                if (!((Map) objectRef.element).containsKey(zVar.c)) {
                                    ((Map) objectRef.element).put(zVar.c, new com.appsamurai.storyly.data.managers.conditional.a(zVar.e, null, new LinkedHashSet()));
                                }
                                com.appsamurai.storyly.data.managers.conditional.a aVar = (com.appsamurai.storyly.data.managers.conditional.a) ((Map) objectRef.element).get(zVar.c);
                                if (aVar != null && (set = aVar.c) != null) {
                                    set.add(new com.appsamurai.storyly.data.managers.conditional.d(i0Var.a, m0Var.a));
                                }
                            }
                        }
                    }
                }
            }
        }
        this.d.a(objectRef.element);
        ?? r0 = (Map) objectRef.element;
        for (Map.Entry entry : r0.entrySet()) {
            String str = ((com.appsamurai.storyly.data.managers.conditional.a) entry.getValue()).a;
            if (Intrinsics.areEqual(str, "poll")) {
                com.appsamurai.storyly.data.managers.conditional.a aVar2 = (com.appsamurai.storyly.data.managers.conditional.a) entry.getValue();
                Object objA = ((com.appsamurai.storyly.data.managers.storage.e) this.a.getValue()).a((String) entry.getKey());
                Boolean bool = objA instanceof Boolean ? (Boolean) objA : null;
                aVar2.b = Intrinsics.areEqual(bool, Boolean.TRUE) ? 0 : Intrinsics.areEqual(bool, Boolean.FALSE) ? 1 : null;
            } else if (Intrinsics.areEqual(str, "quiz")) {
                com.appsamurai.storyly.data.managers.conditional.a aVar3 = (com.appsamurai.storyly.data.managers.conditional.a) entry.getValue();
                Object objA2 = ((com.appsamurai.storyly.data.managers.storage.e) this.b.getValue()).a((String) entry.getKey());
                aVar3.b = objA2 instanceof Integer ? (Integer) objA2 : null;
            } else if (Intrinsics.areEqual(str, "image_quiz")) {
                com.appsamurai.storyly.data.managers.conditional.a aVar4 = (com.appsamurai.storyly.data.managers.conditional.a) entry.getValue();
                Object objA3 = ((com.appsamurai.storyly.data.managers.storage.e) this.c.getValue()).a((String) entry.getKey());
                aVar4.b = objA3 instanceof Integer ? (Integer) objA3 : null;
            }
        }
        r<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> rVar = this.d;
        synchronized (rVar) {
            rVar.a = r0;
            Unit unit = Unit.INSTANCE;
        }
        if (this.d.a().isEmpty() || list == null) {
            return;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            Iterator<T> it3 = ((i0) it2.next()).f.iterator();
            while (it3.hasNext()) {
                a((m0) it3.next());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.LinkedHashMap] */
    public final void a(List<i0> list, String str) {
        com.appsamurai.storyly.data.managers.conditional.a aVar;
        Set<com.appsamurai.storyly.data.managers.conditional.d> set;
        Object obj;
        Object next;
        List<m0> list2;
        Intrinsics.checkNotNullParameter(list, "");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        this.d.a(new C0147b(objectRef));
        if (str == null || (aVar = (com.appsamurai.storyly.data.managers.conditional.a) ((Map) objectRef.element).get(str)) == null || (set = aVar.c) == null) {
            return;
        }
        for (com.appsamurai.storyly.data.managers.conditional.d dVar : set) {
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(dVar.a, ((i0) next).a)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            i0 i0Var = (i0) next;
            if (i0Var != null && (list2 = i0Var.f) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((m0) next2).a, dVar.b)) {
                        obj = next2;
                        break;
                    }
                }
                m0 m0Var = (m0) obj;
                if (m0Var != null) {
                    a(m0Var);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.LinkedHashMap] */
    public final boolean a(m0 m0Var) {
        boolean z;
        Integer num;
        if (m0Var == null) {
            return false;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        this.d.a(new f(objectRef));
        m0Var.r = true;
        List<? extends List<z>> list = m0Var.l;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<z> list2 = (List) it.next();
                for (z zVar : list2) {
                    int i = zVar.d.b;
                    com.appsamurai.storyly.data.managers.conditional.a aVar = (com.appsamurai.storyly.data.managers.conditional.a) ((Map) objectRef.element).get(zVar.c);
                    zVar.f = (aVar == null || (num = aVar.b) == null || i != num.intValue()) ? false : true;
                }
                if (!m0Var.r || list2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((z) it2.next()).f) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                m0Var.r = z;
            }
        }
        return m0Var.r;
    }

    public static final class a extends Lambda implements Function1<Map<String, com.appsamurai.storyly.data.managers.conditional.a>, Unit> {
        public final /* synthetic */ Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> a;

        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.Map] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, com.appsamurai.storyly.data.managers.conditional.a> map) {
            Map<String, com.appsamurai.storyly.data.managers.conditional.a> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef = this.a;
            Set<Map.Entry<String, com.appsamurai.storyly.data.managers.conditional.a>> setEntrySet = map2.entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(entry.getKey(), ((com.appsamurai.storyly.data.managers.conditional.a) entry.getValue()).a());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            objectRef.element = MapsKt.toMutableMap(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef) {
            super(1);
            this.a = objectRef;
        }
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.data.managers.conditional.b$b, reason: collision with other inner class name */
    public static final class C0147b extends Lambda implements Function1<Map<String, com.appsamurai.storyly.data.managers.conditional.a>, Unit> {
        public final /* synthetic */ Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> a;

        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.Map] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, com.appsamurai.storyly.data.managers.conditional.a> map) {
            Map<String, com.appsamurai.storyly.data.managers.conditional.a> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef = this.a;
            Set<Map.Entry<String, com.appsamurai.storyly.data.managers.conditional.a>> setEntrySet = map2.entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(entry.getKey(), ((com.appsamurai.storyly.data.managers.conditional.a) entry.getValue()).a());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            objectRef.element = MapsKt.toMutableMap(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0147b(Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef) {
            super(1);
            this.a = objectRef;
        }
    }

    public static final class c extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.e> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.e invoke() {
            return new com.appsamurai.storyly.data.managers.storage.e(this.a, "stryly-image-quiz-results", 0, 4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.e> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.e invoke() {
            return new com.appsamurai.storyly.data.managers.storage.e(this.a, "stryly-poll-results", 0, 4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<com.appsamurai.storyly.data.managers.storage.e> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.storage.e invoke() {
            return new com.appsamurai.storyly.data.managers.storage.e(this.a, "stryly-quiz-results", 0, 4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class f extends Lambda implements Function1<Map<String, com.appsamurai.storyly.data.managers.conditional.a>, Unit> {
        public final /* synthetic */ Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> a;

        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.Map] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Map<String, com.appsamurai.storyly.data.managers.conditional.a> map) {
            Map<String, com.appsamurai.storyly.data.managers.conditional.a> map2 = map;
            Intrinsics.checkNotNullParameter(map2, "");
            Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef = this.a;
            Set<Map.Entry<String, com.appsamurai.storyly.data.managers.conditional.a>> setEntrySet = map2.entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(entry.getKey(), ((com.appsamurai.storyly.data.managers.conditional.a) entry.getValue()).a());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            objectRef.element = MapsKt.toMutableMap(linkedHashMap);
            return Unit.INSTANCE;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.ObjectRef<Map<String, com.appsamurai.storyly.data.managers.conditional.a>> objectRef) {
            super(1);
            this.a = objectRef;
        }
    }
}
