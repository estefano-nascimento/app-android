package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/modules/SerializersModule;", "p0", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/WriteMode;", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/json/internal/WriteMode;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class WriteModeKt {
    public static final WriteMode IsEnabledMessage(Json json, SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        SerialKind wakelockPlusApiCompanion = serialDescriptor.getWakelockPlusApiCompanion();
        if (wakelockPlusApiCompanion instanceof PolymorphicKind) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.LIST.INSTANCE)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.MAP.INSTANCE)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor serialDescriptorIsEnabledMessage = IsEnabledMessage(serialDescriptor.ColorUtilsCompanion(0), json.FlutterError);
        SerialKind wakelockPlusApiCompanion2 = serialDescriptorIsEnabledMessage.getWakelockPlusApiCompanion();
        if ((wakelockPlusApiCompanion2 instanceof PrimitiveKind) || Intrinsics.areEqual(wakelockPlusApiCompanion2, SerialKind.ENUM.INSTANCE)) {
            return WriteMode.MAP;
        }
        if (json.ColorUtils.ColorUtilsCompanion) {
            return WriteMode.LIST;
        }
        throw JsonExceptionsKt.FlutterError(serialDescriptorIsEnabledMessage);
    }

    public static final SerialDescriptor IsEnabledMessage(SerialDescriptor serialDescriptor, SerializersModule serializersModule) {
        SerialDescriptor serialDescriptorIsEnabledMessage;
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(serializersModule, "");
        if (!Intrinsics.areEqual(serialDescriptor.getWakelockPlusApiCompanion(), SerialKind.CONTEXTUAL.INSTANCE)) {
            return serialDescriptor.getColorUtils() ? IsEnabledMessage(serialDescriptor.ColorUtilsCompanion(0), serializersModule) : serialDescriptor;
        }
        SerialDescriptor serialDescriptorColorUtils = ContextAwareKt.ColorUtils(serializersModule, serialDescriptor);
        return (serialDescriptorColorUtils == null || (serialDescriptorIsEnabledMessage = IsEnabledMessage(serialDescriptorColorUtils, serializersModule)) == null) ? serialDescriptor : serialDescriptorIsEnabledMessage;
    }
}
