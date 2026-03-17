package kotlinx.serialization.modules;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001JN\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032%\u0010\t\u001a!\u0012\u0013\u0012\u0011\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\b\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0005H&¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\r\u001a\u00020\n\"\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJM\u0010\u0012\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u0001\"\b\b\u0001\u0010\u0010*\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H&¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0012\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032#\u0010\t\u001a\u001f\u0012\u000b\u0012\t\u0018\u00010\u0014¢\u0006\u0002\b\b\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00150\u0005H'¢\u0006\u0004\b\u0012\u0010\fJH\u0010\r\u001a\u00020\n\"\b\b\u0000\u0010\u000f*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u001f\u0010\t\u001a\u001b\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\b\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00160\u0005H'¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lkotlinx/serialization/modules/SerializersModuleCollector;", "", "T", "Lkotlin/reflect/KClass;", "p0", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "p1", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "Base", "Sub", "p2", "ColorUtils", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "", "Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/SerializationStrategy;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public interface SerializersModuleCollector {
    @ExperimentalSerializationApi
    <Base> void ColorUtils(KClass<Base> p0, Function1<? super String, ? extends DeserializationStrategy<? extends Base>> p1);

    <Base, Sub extends Base> void ColorUtils(KClass<Base> p0, KClass<Sub> p1, KSerializer<Sub> p2);

    <T> void ColorUtilsCompanion(KClass<T> p0, Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> p1);

    @ExperimentalSerializationApi
    <Base> void IsEnabledMessage(KClass<Base> p0, Function1<? super Base, ? extends SerializationStrategy<? super Base>> p1);

    <T> void IsEnabledMessage(KClass<T> p0, KSerializer<T> p1);

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static <T> void IsEnabledMessage(SerializersModuleCollector serializersModuleCollector, KClass<T> kClass, final KSerializer<T> kSerializer) {
            Intrinsics.checkNotNullParameter(kClass, "");
            Intrinsics.checkNotNullParameter(kSerializer, "");
            serializersModuleCollector.ColorUtilsCompanion(kClass, new Function1<List<? extends KSerializer<?>>, KSerializer<?>>() { // from class: kotlinx.serialization.modules.SerializersModuleCollector$contextual$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final KSerializer<?> invoke(List<? extends KSerializer<?>> list) {
                    Intrinsics.checkNotNullParameter(list, "");
                    return kSerializer;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
    }
}
