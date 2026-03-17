package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "p0", "", "IsEnabledMessageCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;[Lkotlinx/serialization/descriptors/SerialDescriptor;)I"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PluginGeneratedSerialDescriptorKt {
    public static final int IsEnabledMessageCompanion(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(serialDescriptorArr, "");
        int iHashCode = serialDescriptor.getFlutterError().hashCode();
        int iHashCode2 = Arrays.hashCode(serialDescriptorArr);
        Iterable<SerialDescriptor> iterableColorUtils = SerialDescriptorKt.ColorUtils(serialDescriptor);
        Iterator<SerialDescriptor> it = iterableColorUtils.iterator();
        int iHashCode3 = 1;
        int i = 1;
        while (true) {
            int iHashCode4 = 0;
            if (!it.hasNext()) {
                break;
            }
            String flutterError = it.next().getFlutterError();
            if (flutterError != null) {
                iHashCode4 = flutterError.hashCode();
            }
            i = (i * 31) + iHashCode4;
        }
        Iterator<SerialDescriptor> it2 = iterableColorUtils.iterator();
        while (it2.hasNext()) {
            SerialKind isEnabledMessageCompanion = it2.next().getIsEnabledMessageCompanion();
            iHashCode3 = (iHashCode3 * 31) + (isEnabledMessageCompanion != null ? isEnabledMessageCompanion.hashCode() : 0);
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + i) * 31) + iHashCode3;
    }
}
