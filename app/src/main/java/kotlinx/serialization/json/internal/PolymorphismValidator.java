package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.modules.SerializersModuleCollector;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JN\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n2%\u0010\u0005\u001a!\u0012\u0013\u0012\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f¢\u0006\u0002\b\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0015\u001a\u00020\u000f\"\b\b\u0000\u0010\u0012*\u00020\b\"\b\b\u0001\u0010\u0013*\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016JL\u0010\u0015\u001a\u00020\u000f\"\b\b\u0000\u0010\u0012*\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n2#\u0010\u0005\u001a\u001f\u0012\u000b\u0012\t\u0018\u00010\u0004¢\u0006\u0002\b\u000e\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00170\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0011JH\u0010\u0019\u001a\u00020\u000f\"\b\b\u0000\u0010\u0012*\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u001f\u0010\u0005\u001a\u001b\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00180\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b"}, d2 = {"Lkotlinx/serialization/json/internal/PolymorphismValidator;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "", "p0", "", "p1", "<init>", "(ZLjava/lang/String;)V", "", "T", "Lkotlin/reflect/KClass;", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "p2", "ColorUtils", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/SerializationStrategy;", "IsEnabledMessage", "Ljava/lang/String;", "Z", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PolymorphismValidator implements SerializersModuleCollector {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    public PolymorphismValidator(boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = z;
        this.ColorUtilsCompanion = str;
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void IsEnabledMessage(KClass<T> kClass, KSerializer<T> kSerializer) {
        SerializersModuleCollector.DefaultImpls.IsEnabledMessage(this, kClass, kSerializer);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base, Sub extends Base> void ColorUtils(KClass<Base> p0, KClass<Sub> p1, KSerializer<Sub> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        SerialDescriptor isEnabledMessageCompanion = p2.getColorUtilsCompanion();
        SerialKind wakelockPlusApiCompanion = isEnabledMessageCompanion.getWakelockPlusApiCompanion();
        if ((wakelockPlusApiCompanion instanceof PolymorphicKind) || Intrinsics.areEqual(wakelockPlusApiCompanion, SerialKind.CONTEXTUAL.INSTANCE)) {
            StringBuilder sb = new StringBuilder("Serializer for ");
            sb.append(p1.getSimpleName());
            sb.append(" can't be registered as a subclass for polymorphic serialization because its kind ");
            sb.append(wakelockPlusApiCompanion);
            sb.append(" is not concrete. To work with multiple hierarchies, register it as a base class.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.FlutterError || (!Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.LIST.INSTANCE) && !Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.MAP.INSTANCE) && !(wakelockPlusApiCompanion instanceof PrimitiveKind) && !(wakelockPlusApiCompanion instanceof SerialKind.ENUM))) {
            if (this.FlutterError) {
                return;
            }
            int messages_gKt = isEnabledMessageCompanion.getMessages_gKt();
            for (int i = 0; i < messages_gKt; i++) {
                String strIsEnabledMessage = isEnabledMessageCompanion.IsEnabledMessage(i);
                if (Intrinsics.areEqual(strIsEnabledMessage, this.ColorUtilsCompanion)) {
                    StringBuilder sb2 = new StringBuilder("Polymorphic serializer for ");
                    sb2.append(p1);
                    sb2.append(" has property '");
                    sb2.append(strIsEnabledMessage);
                    sb2.append("' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                    throw new IllegalArgumentException(sb2.toString());
                }
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder("Serializer for ");
        sb3.append(p1.getSimpleName());
        sb3.append(" of kind ");
        sb3.append(wakelockPlusApiCompanion);
        sb3.append(" cannot be serialized polymorphically with class discriminator.");
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base> void IsEnabledMessage(KClass<Base> p0, Function1<? super Base, ? extends SerializationStrategy<? super Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base> void ColorUtils(KClass<Base> p0, Function1<? super String, ? extends DeserializationStrategy<? extends Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void ColorUtilsCompanion(KClass<T> p0, Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }
}
