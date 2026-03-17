package com.appsamurai.storyly.data.managers.product.feed;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final List<c> a;
    public final Set<String> b;
    public final Lazy c;
    public final Lazy d;

    public static final class a extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (g.this.a.size() != 1) {
                z = false;
                break;
            }
            List<c> list = g.this.a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((c) it.next()).b != f.Products) {
                        z = false;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }

        public a() {
            super(0);
        }
    }

    public static final class b extends Lambda implements Function0<Boolean> {
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object next;
            Iterator<T> it = g.this.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((c) next).b == f.SalesPrice) {
                    break;
                }
            }
            return Boolean.valueOf(next != null);
        }

        public b() {
            super(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(List<? extends c> list, Set<String> set) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(set, "");
        this.a = list;
        this.b = set;
        this.c = LazyKt.lazy(new b());
        this.d = LazyKt.lazy(new a());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductPlaceholder(fields=");
        sb.append(this.a);
        sb.append(", nonMatchingProducts=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.a, gVar.a) && Intrinsics.areEqual(this.b, gVar.b);
    }
}
