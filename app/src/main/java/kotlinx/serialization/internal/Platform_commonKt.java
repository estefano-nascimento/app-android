package kotlinx.serialization.internal;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u0007\u001a\u00020\u000e*\u0006\u0012\u0002\b\u00030\nH\u0000¢\u0006\u0004\b\u0007\u0010\u000f\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Set;", "", "", "ColorUtils", "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClass;", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "FlutterError"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class Platform_commonKt {
    private static final SerialDescriptor[] ColorUtilsCompanion = new SerialDescriptor[0];

    public static final Set<String> IsEnabledMessageCompanion(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        if (serialDescriptor instanceof CachedNames) {
            return ((CachedNames) serialDescriptor).ToggleMessageCompanion();
        }
        HashSet hashSet = new HashSet(serialDescriptor.getToggleMessageCompanion());
        int toggleMessageCompanion = serialDescriptor.getToggleMessageCompanion();
        for (int i = 0; i < toggleMessageCompanion; i++) {
            hashSet.add(serialDescriptor.IsEnabledMessage(i));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] ColorUtils(List<? extends SerialDescriptor> list) {
        List<? extends SerialDescriptor> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new SerialDescriptor[0]);
            Intrinsics.checkNotNull(array, "");
            SerialDescriptor[] serialDescriptorArr = (SerialDescriptor[]) array;
            if (serialDescriptorArr != null) {
                return serialDescriptorArr;
            }
        }
        return ColorUtilsCompanion;
    }

    public static final Void ColorUtils(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        StringBuilder sb = new StringBuilder("Serializer for class '");
        sb.append(kClass.getSimpleName());
        sb.append("' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
        throw new SerializationException(sb.toString());
    }

    public static final KClass<Object> ColorUtilsCompanion(KType kType) {
        Intrinsics.checkNotNullParameter(kType, "");
        KClassifier classifier = kType.getClassifier();
        if (classifier instanceof KClass) {
            return (KClass) classifier;
        }
        if (classifier instanceof KTypeParameter) {
            StringBuilder sb = new StringBuilder("Captured type paramerer ");
            sb.append(classifier);
            sb.append(" from generic non-reified function. Such functionality cannot be supported as ");
            sb.append(classifier);
            sb.append(" is erased, either specify serializer explicitly or make calling function inline with reified ");
            sb.append(classifier);
            throw new IllegalStateException(sb.toString().toString());
        }
        StringBuilder sb2 = new StringBuilder("Only KClass supported as classifier, got ");
        sb2.append(classifier);
        throw new IllegalStateException(sb2.toString().toString());
    }
}
