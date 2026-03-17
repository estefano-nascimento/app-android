package com.appsamurai.storyly.data.managers.processing;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public List<c> a = new ArrayList();
    public c b;

    public final c a() {
        c cVar = (c) CollectionsKt.firstOrNull((List) this.a);
        if (cVar == null) {
            cVar = null;
        } else {
            d dVar = d.Processing;
            Intrinsics.checkNotNullParameter(dVar, "");
            cVar.a = dVar;
            Function0<Unit> function0 = cVar.c;
            if (function0 != null) {
                function0.invoke();
            }
        }
        this.b = cVar;
        return cVar;
    }

    public final void a(f fVar) {
        if (fVar == null) {
            fVar = null;
        } else {
            CollectionsKt.removeAll((List) this.a, (Function1) new a(fVar));
        }
        if (fVar == null) {
            CollectionsKt.removeAll((List) this.a, (Function1) b.a);
        }
    }

    public final void a(c cVar) {
        while (true) {
            c cVar2 = cVar == null ? null : cVar.e;
            if (cVar2 == null) {
                return;
            }
            this.a.remove(cVar2);
            cVar = cVar2.e;
        }
    }

    public static final class b extends Lambda implements Function1<c, Boolean> {
        public static final b a = new b();

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(c cVar) {
            c cVar2 = cVar;
            Intrinsics.checkNotNullParameter(cVar2, "");
            return Boolean.valueOf(cVar2.a == d.InQueue);
        }

        public b() {
            super(1);
        }
    }

    public static final class a extends Lambda implements Function1<c, Boolean> {
        public final /* synthetic */ f a;

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(c cVar) {
            c cVar2 = cVar;
            Intrinsics.checkNotNullParameter(cVar2, "");
            return Boolean.valueOf(cVar2.b == this.a && cVar2.a == d.InQueue);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(f fVar) {
            super(1);
            this.a = fVar;
        }
    }
}
