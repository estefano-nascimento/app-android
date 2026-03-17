package com.google.android.recaptcha.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcz {
    private List zza = CollectionsKt.emptyList();

    public final void sss(int[] iArr) {
        zzb(iArr);
    }

    public final int zza(int[] iArr) {
        Iterator it = CollectionsKt.plus((Collection) this.zza, (Iterable) ArraysKt.toList(iArr)).iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Integer.valueOf(((Number) next).intValue() ^ ((Number) it.next()).intValue());
        }
        return ((Number) next).intValue();
    }

    public final void zzb(int[] iArr) {
        this.zza = ArraysKt.toList(iArr);
    }
}
