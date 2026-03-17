package kotlinx.serialization;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Typography;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "IsEnabledMessage", "()Lkotlinx/serialization/descriptors/SerialDescriptor;"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SealedClassSerializer$descriptor$2 extends Lambda implements Function0<SerialDescriptor> {
    final /* synthetic */ String $ColorUtils;
    final /* synthetic */ KSerializer<? extends T>[] $IsEnabledMessage;
    final /* synthetic */ SealedClassSerializer<T> ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final SerialDescriptor invoke() {
        final SealedClassSerializer<T> sealedClassSerializer = this.ColorUtilsCompanion;
        final KSerializer<? extends T>[] kSerializerArr = this.$IsEnabledMessage;
        return SerialDescriptorsKt.ColorUtils(this.$ColorUtils, PolymorphicKind.SEALED.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.serialization.SealedClassSerializer$descriptor$2.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                FlutterError(classSerialDescriptorBuilder);
                return Unit.INSTANCE;
            }

            public final void FlutterError(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
                Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
                ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "type", BuiltinSerializersKt.ColorUtils(StringCompanionObject.INSTANCE).getIsEnabledMessageCompanion());
                StringBuilder sb = new StringBuilder("kotlinx.serialization.Sealed<");
                sb.append(sealedClassSerializer.IsEnabledMessageCompanion.getSimpleName());
                sb.append(Typography.greater);
                final KSerializer<? extends T>[] kSerializerArr2 = kSerializerArr;
                ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder, "value", SerialDescriptorsKt.ColorUtils(sb.toString(), SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.serialization.SealedClassSerializer$descriptor$2$1$elementDescriptor$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                        ColorUtils(classSerialDescriptorBuilder2);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                        Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder2, "");
                        Iterator it = ArraysKt.distinct(kSerializerArr2).iterator();
                        while (it.hasNext()) {
                            SerialDescriptor isEnabledMessageCompanion = ((KSerializer) it.next()).getIsEnabledMessageCompanion();
                            ClassSerialDescriptorBuilder.ColorUtils(classSerialDescriptorBuilder2, isEnabledMessageCompanion.getWakelockPlusApiCompanionExternalSyntheticLambda1(), isEnabledMessageCompanion);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                }));
                List<? extends Annotation> list = ((SealedClassSerializer) sealedClassSerializer).FlutterError;
                Intrinsics.checkNotNullParameter(list, "");
                classSerialDescriptorBuilder.FlutterError = list;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }
}
