package com.appsamurai.storyly.util.formatter;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final String a;
    public final long b;
    public final Lazy c = LazyKt.lazy(new a());

    public static final class a extends Lambda implements Function0<Set<? extends b>> {
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends b> invoke() {
            String str = c.this.a;
            if (str == null) {
                return null;
            }
            b[] bVarArrValues = b.values();
            ArrayList arrayList = new ArrayList();
            for (b bVar : bVarArrValues) {
                Intrinsics.checkNotNullParameter(str, "");
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) bVar.a, false, 2, (Object) null)) {
                    arrayList.add(bVar);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }

        public a() {
            super(0);
        }
    }

    public c(String str, long j) {
        this.a = str;
        this.b = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0138 A[PHI: r13
      0x0138: PHI (r13v9 long) = (r13v8 long), (r13v10 long) binds: [B:28:0x0121, B:30:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a() {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.util.formatter.c.a():java.lang.String");
    }
}
