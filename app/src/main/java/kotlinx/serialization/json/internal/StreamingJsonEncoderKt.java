package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0004*\u00020\u00018AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005"}, d2 = {"", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "IsEnabledMessageCompanion", "Ljava/util/Set;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "IsEnabledMessage"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StreamingJsonEncoderKt {
    private static final Set<SerialDescriptor> IsEnabledMessageCompanion = SetsKt.setOf((Object[]) new SerialDescriptor[]{BuiltinSerializersKt.IsEnabledMessage(UInt.INSTANCE).getIsEnabledMessageCompanion(), BuiltinSerializersKt.ColorUtils(ULong.INSTANCE).getIsEnabledMessageCompanion(), BuiltinSerializersKt.ColorUtils(UByte.INSTANCE).getIsEnabledMessageCompanion(), BuiltinSerializersKt.FlutterError(UShort.INSTANCE).getIsEnabledMessageCompanion()});

    public static final boolean IsEnabledMessageCompanion(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return serialDescriptor.getColorUtils() && IsEnabledMessageCompanion.contains(serialDescriptor);
    }
}
