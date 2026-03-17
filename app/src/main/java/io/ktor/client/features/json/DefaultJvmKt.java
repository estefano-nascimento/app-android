package io.ktor.client.features.json;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lio/ktor/client/features/json/JsonSerializer;", "defaultSerializer", "()Lio/ktor/client/features/json/JsonSerializer;"}, k = 2, mv = {1, 4, 1})
public final class DefaultJvmKt {
    public static final JsonSerializer defaultSerializer() {
        Object obj;
        ServiceLoader serviceLoaderLoad = ServiceLoader.load(JsonSerializer.class);
        Intrinsics.checkNotNullExpressionValue(serviceLoaderLoad, "");
        List list = CollectionsKt.toList(serviceLoaderLoad);
        if (list.isEmpty()) {
            throw new IllegalStateException("Fail to find serializer. Consider to add one of the following dependencies: \n - ktor-client-gson\n - ktor-client-json\n - ktor-client-serialization".toString());
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                do {
                    Object next2 = it.next();
                    if (str.compareTo(str) < 0) {
                        next = next2;
                        str = str;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Intrinsics.checkNotNull(obj);
        return (JsonSerializer) obj;
    }
}
