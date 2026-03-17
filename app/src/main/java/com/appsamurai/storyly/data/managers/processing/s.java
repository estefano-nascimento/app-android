package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.data.i0;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class s<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t, T t2) {
        return ComparisonsKt.compareValues(Integer.valueOf(((i0) t).A), Integer.valueOf(((i0) t2).A));
    }
}
