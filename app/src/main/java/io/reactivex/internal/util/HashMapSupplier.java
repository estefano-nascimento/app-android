package io.reactivex.internal.util;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public enum HashMapSupplier implements Callable<Map<Object, Object>> {
    INSTANCE;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Map<Object, Object> call() throws Exception {
        return new HashMap();
    }

    public static <K, V> Callable<Map<K, V>> ColorUtils() {
        return INSTANCE;
    }
}
