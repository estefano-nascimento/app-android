package io.reactivex.internal.util;

import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public enum ArrayListSupplier implements Callable<List<Object>>, Function<Object, List<Object>> {
    INSTANCE;

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<Object> call() throws Exception {
        return new ArrayList();
    }

    public static <T, O> Function<O, List<T>> IsEnabledMessage() {
        return INSTANCE;
    }

    public static <T> Callable<List<T>> ColorUtilsCompanion() {
        return INSTANCE;
    }
}
