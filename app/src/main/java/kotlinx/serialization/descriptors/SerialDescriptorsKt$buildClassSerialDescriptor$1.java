package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SerialDescriptorsKt$buildClassSerialDescriptor$1 extends Lambda implements Function1<ClassSerialDescriptorBuilder, Unit> {
    public static final SerialDescriptorsKt$buildClassSerialDescriptor$1 IsEnabledMessageCompanion = new SerialDescriptorsKt$buildClassSerialDescriptor$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        IsEnabledMessageCompanion(classSerialDescriptorBuilder);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
    }

    SerialDescriptorsKt$buildClassSerialDescriptor$1() {
        super(1);
    }
}
