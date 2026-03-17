package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.SerialDescriptorForNullable;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0003\u0010\u0006\"\u001b\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u00018G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "ColorUtils", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KClass;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KClass;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlin/reflect/KClass;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ContextAwareKt {
    private static KClass<?> ColorUtilsCompanion(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        if (serialDescriptor instanceof ContextDescriptor) {
            return ((ContextDescriptor) serialDescriptor).IsEnabledMessageCompanion;
        }
        if (serialDescriptor instanceof SerialDescriptorForNullable) {
            return ColorUtilsCompanion(((SerialDescriptorForNullable) serialDescriptor).ToggleMessage);
        }
        return null;
    }

    @ExperimentalSerializationApi
    public static final SerialDescriptor ColorUtils(SerializersModule serializersModule, SerialDescriptor serialDescriptor) {
        KSerializer kSerializerFlutterError;
        Intrinsics.checkNotNullParameter(serializersModule, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        KClass<?> kClassColorUtilsCompanion = ColorUtilsCompanion(serialDescriptor);
        if (kClassColorUtilsCompanion == null || (kSerializerFlutterError = serializersModule.FlutterError(kClassColorUtilsCompanion, CollectionsKt.emptyList())) == null) {
            return null;
        }
        return kSerializerFlutterError.getIsEnabledMessage();
    }

    public static final SerialDescriptor ColorUtils(SerialDescriptor serialDescriptor, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        return new ContextDescriptor(serialDescriptor, kClass);
    }
}
