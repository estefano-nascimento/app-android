package kotlinx.serialization.descriptors;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\"\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "ColorUtils", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/Iterable;", "FlutterError", "", "IsEnabledMessage"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SerialDescriptorKt {
    public static final Iterable<SerialDescriptor> ColorUtils(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return new SerialDescriptorKt$special$$inlined$Iterable$1(serialDescriptor);
    }

    public static final Iterable<String> FlutterError(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return new SerialDescriptorKt$special$$inlined$Iterable$2(serialDescriptor);
    }
}
