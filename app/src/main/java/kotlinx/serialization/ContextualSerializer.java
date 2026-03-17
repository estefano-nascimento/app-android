package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00158\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lkotlinx/serialization/ContextualSerializer;", "", "T", "Lkotlinx/serialization/KSerializer;", "Lkotlin/reflect/KClass;", "p0", "p1", "", "p2", "<init>", "(Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/Decoder;", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/Encoder;", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlinx/serialization/modules/SerializersModule;", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "FlutterError", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/KSerializer;", "ColorUtils", "Lkotlin/reflect/KClass;", "IsEnabledMessage", "", "ColorUtilsCompanion", "Ljava/util/List;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public final class ContextualSerializer<T> implements KSerializer<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KClass<T> IsEnabledMessage;
    private final List<KSerializer<?>> ColorUtilsCompanion;
    private final SerialDescriptor FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final KSerializer<T> ColorUtils;

    public ContextualSerializer(KClass<T> kClass, KSerializer<?>[] kSerializerArr) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(kSerializerArr, "");
        this.IsEnabledMessage = kClass;
        this.ColorUtils = null;
        this.ColorUtilsCompanion = ArraysKt.asList(kSerializerArr);
        this.FlutterError = ContextAwareKt.ColorUtils(SerialDescriptorsKt.ColorUtils("kotlinx.serialization.ContextualSerializer", SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>(this) { // from class: kotlinx.serialization.ContextualSerializer$descriptor$1
            final /* synthetic */ ContextualSerializer<T> IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                IsEnabledMessage(classSerialDescriptorBuilder);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                SerialDescriptor flutterError;
                Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
                KSerializer kSerializer = ((ContextualSerializer) this.IsEnabledMessage).ColorUtils;
                List<Annotation> listColorUtilsCompanion = (kSerializer == null || (flutterError = kSerializer.getFlutterError()) == null) ? null : flutterError.ColorUtilsCompanion();
                if (listColorUtilsCompanion == null) {
                    listColorUtilsCompanion = CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullParameter(listColorUtilsCompanion, "");
                classSerialDescriptorBuilder.FlutterError = listColorUtilsCompanion;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.IsEnabledMessage = this;
            }
        }), (KClass<?>) kClass);
    }

    private final KSerializer<T> IsEnabledMessageCompanion(SerializersModule p0) {
        KSerializer<T> kSerializerFlutterError = p0.FlutterError(this.IsEnabledMessage, this.ColorUtilsCompanion);
        if (kSerializerFlutterError != null || (kSerializerFlutterError = this.ColorUtils) != null) {
            return kSerializerFlutterError;
        }
        Platform_commonKt.ColorUtils((KClass<?>) this.IsEnabledMessage);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        p0.FlutterError(IsEnabledMessageCompanion(p0.getIsEnabledMessage()), p1);
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final T deserialize(Decoder p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return (T) p0.ColorUtils(IsEnabledMessageCompanion(p0.getToggleMessage()));
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor, reason: from getter */
    public final SerialDescriptor getFlutterError() {
        return this.FlutterError;
    }
}
