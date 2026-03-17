package io.ktor.client.utils;

import io.ktor.util.PlatformUtils;
import io.ktor.util.collections.ConcurrentList;
import io.ktor.util.collections.ConcurrentMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\u001a\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0000\u0010\u0005*\u00020\u0004\"\b\b\u0001\u0010\u0000*\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"V", "", "sharedList", "()Ljava/util/List;", "", "K", "", "sharedMap", "()Ljava/util/Map;"}, k = 2, mv = {1, 4, 1})
public final class SharedCollectionsKt {
    public static final <K, V> Map<K, V> sharedMap() {
        if (PlatformUtils.INSTANCE.getIS_NATIVE()) {
            return new ConcurrentMap(null, 0, 3, 0 == true ? 1 : 0);
        }
        return new LinkedHashMap();
    }

    public static final <V> List<V> sharedList() {
        if (PlatformUtils.INSTANCE.getIS_NATIVE()) {
            return new ConcurrentList();
        }
        return new ArrayList();
    }
}
