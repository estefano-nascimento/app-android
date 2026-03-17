package io.reactivex.internal.util;

import io.reactivex.functions.BiFunction;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class MergerBiFunction<T> implements BiFunction<List<T>, List<T>, List<T>> {
    final Comparator<? super T> IsEnabledMessage;

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003b, code lost:
    
        r3 = null;
     */
    @Override // io.reactivex.functions.BiFunction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ java.lang.Object apply(java.lang.Object r6, java.lang.Object r7) throws java.lang.Exception {
        /*
            r5 = this;
            java.util.List r6 = (java.util.List) r6
            java.util.List r7 = (java.util.List) r7
            int r0 = r6.size()
            int r1 = r7.size()
            int r0 = r0 + r1
            if (r0 != 0) goto L15
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            return r6
        L15:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            java.util.Iterator r6 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
            boolean r0 = r6.hasNext()
            r2 = 0
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r6.next()
            goto L2f
        L2e:
            r0 = r2
        L2f:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r7.next()
            goto L3b
        L3a:
            r3 = r2
        L3b:
            if (r0 == 0) goto L65
            if (r3 == 0) goto L65
            java.util.Comparator<? super T> r4 = r5.IsEnabledMessage
            int r4 = r4.compare(r0, r3)
            if (r4 >= 0) goto L57
            r1.add(r0)
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r6.next()
            goto L3b
        L55:
            r0 = r2
            goto L3b
        L57:
            r1.add(r3)
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r7.next()
            goto L3b
        L65:
            if (r0 == 0) goto L78
            r1.add(r0)
        L6a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L89
            java.lang.Object r7 = r6.next()
            r1.add(r7)
            goto L6a
        L78:
            r1.add(r3)
        L7b:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L89
            java.lang.Object r6 = r7.next()
            r1.add(r6)
            goto L7b
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.MergerBiFunction.apply(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
