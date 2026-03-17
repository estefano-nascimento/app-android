package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"kotlinx/serialization/SerializersKt__SerializersJvmKt", "kotlinx/serialization/SerializersKt__SerializersKt"}, k = 4, mv = {1, 7, 1}, xi = 48)
public final class SerializersKt {
    @InternalSerializationApi
    public static final <T> KSerializer<T> ColorUtils(KClass<T> kClass) {
        return SerializersKt__SerializersKt.ColorUtils(kClass);
    }

    public static final KSerializer<? extends Object> ColorUtils(KClass<Object> kClass, List<? extends KType> list, List<? extends KSerializer<Object>> list2) {
        return SerializersKt__SerializersKt.ColorUtils(kClass, list, list2);
    }

    public static final KSerializer<Object> ColorUtilsCompanion(SerializersModule serializersModule, KType kType) {
        return SerializersKt__SerializersKt.ColorUtilsCompanion(serializersModule, kType);
    }

    public static final List<KSerializer<Object>> IsEnabledMessage(SerializersModule serializersModule, List<? extends KType> list, boolean z) {
        return SerializersKt__SerializersKt.IsEnabledMessage(serializersModule, list, z);
    }

    @InternalSerializationApi
    public static final <T> KSerializer<T> IsEnabledMessage(KClass<T> kClass) {
        return SerializersKt__SerializersKt.IsEnabledMessage(kClass);
    }

    public static final KSerializer<Object> IsEnabledMessageCompanion(KType kType) {
        return SerializersKt__SerializersKt.IsEnabledMessageCompanion(kType);
    }

    public static final KSerializer<Object> IsEnabledMessageCompanion(SerializersModule serializersModule, KType kType) {
        return SerializersKt__SerializersKt.IsEnabledMessageCompanion(serializersModule, kType);
    }
}
