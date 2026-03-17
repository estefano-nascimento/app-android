package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00148WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lkotlinx/serialization/PolymorphicSerializer;", "", "T", "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "Lkotlin/reflect/KClass;", "p0", "<init>", "(Lkotlin/reflect/KClass;)V", "", "toString", "()Ljava/lang/String;", "", "", "FlutterError", "Ljava/util/List;", "IsEnabledMessage", "Lkotlin/reflect/KClass;", "ColorUtils", "()Lkotlin/reflect/KClass;", "ColorUtilsCompanion", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PolymorphicSerializer<T> extends AbstractPolymorphicSerializer<T> {
    private List<? extends Annotation> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final KClass<T> ColorUtilsCompanion;
    private final Lazy IsEnabledMessageCompanion;

    public PolymorphicSerializer(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        this.ColorUtilsCompanion = kClass;
        this.FlutterError = CollectionsKt.emptyList();
        this.IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<SerialDescriptor>(this) { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2
            final /* synthetic */ PolymorphicSerializer<T> ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final SerialDescriptor invoke() {
                final PolymorphicSerializer<T> polymorphicSerializer = this.ColorUtilsCompanion;
                return ContextAwareKt.ColorUtils(SerialDescriptorsKt.ColorUtils("kotlinx.serialization.Polymorphic", PolymorphicKind.OPEN.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                        FlutterError(classSerialDescriptorBuilder);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                        Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
                        ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "type", BuiltinSerializersKt.ColorUtils(StringCompanionObject.INSTANCE).getIsEnabledMessageCompanion());
                        StringBuilder sb = new StringBuilder("kotlinx.serialization.Polymorphic<");
                        sb.append(polymorphicSerializer.ColorUtilsCompanion.getSimpleName());
                        sb.append(Typography.greater);
                        ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "value", SerialDescriptorsKt.ColorUtils(sb.toString(), SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorsKt$buildSerialDescriptor$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                                IsEnabledMessageCompanion(classSerialDescriptorBuilder2);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                                Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder2, "");
                            }
                        }));
                        List<? extends Annotation> list = ((PolymorphicSerializer) polymorphicSerializer).FlutterError;
                        Intrinsics.checkNotNullParameter(list, "");
                        classSerialDescriptorBuilder.FlutterError = list;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }), (KClass<?>) this.ColorUtilsCompanion.ColorUtilsCompanion);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ColorUtilsCompanion = this;
            }
        });
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getIsEnabledMessageCompanion() {
        return (SerialDescriptor) this.IsEnabledMessageCompanion.getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("kotlinx.serialization.PolymorphicSerializer(baseClass: ");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    public final KClass<T> ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
