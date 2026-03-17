package kotlinx.serialization.json.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\t\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ;\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eR<\u0010\t\u001a*\u0012\u0004\u0012\u00020\u0005\u0012 \u0012\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u000fj\b\u0012\u0004\u0012\u00020\u0001`\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/serialization/json/internal/DescriptorSchemaCache;", "", "<init>", "()V", "T", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "p1", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;)Ljava/lang/Object;", "Lkotlin/Function0;", "p2", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "Lkotlinx/serialization/json/internal/DescriptorData;", "IsEnabledMessage", "Ljava/util/Map;", "Key"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DescriptorSchemaCache {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<SerialDescriptor, Map<Key<Object>, Object>> ColorUtilsCompanion = CreateMapForCacheKt.ColorUtilsCompanion(1);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "", "T", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Key<T> {
    }

    public final <T> T FlutterError(SerialDescriptor p0, Key<T> p1, Function0<? extends T> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        T t = (T) ColorUtilsCompanion(p0, p1);
        if (t != null) {
            return t;
        }
        T tInvoke = p2.invoke();
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(tInvoke, "");
        Map<SerialDescriptor, Map<Key<Object>, Object>> map = this.ColorUtilsCompanion;
        Map<Key<Object>, Object> mapColorUtilsCompanion = map.get(p0);
        if (mapColorUtilsCompanion == null) {
            mapColorUtilsCompanion = CreateMapForCacheKt.ColorUtilsCompanion(1);
            map.put(p0, mapColorUtilsCompanion);
        }
        mapColorUtilsCompanion.put(p1, tInvoke);
        return tInvoke;
    }

    public final <T> T ColorUtilsCompanion(SerialDescriptor p0, Key<T> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Map<Key<Object>, Object> map = this.ColorUtilsCompanion.get(p0);
        Object obj = map != null ? map.get(p1) : null;
        if (obj == null) {
            return null;
        }
        return (T) obj;
    }
}
