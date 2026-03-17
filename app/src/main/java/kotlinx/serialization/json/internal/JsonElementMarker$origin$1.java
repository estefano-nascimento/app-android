package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
final /* synthetic */ class JsonElementMarker$origin$1 extends FunctionReferenceImpl implements Function2<SerialDescriptor, Integer, Boolean> {
    public final Boolean IsEnabledMessageCompanion(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return Boolean.valueOf(JsonElementMarker.ColorUtilsCompanion((JsonElementMarker) this.receiver, serialDescriptor, i));
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Boolean invoke(SerialDescriptor serialDescriptor, Integer num) {
        return IsEnabledMessageCompanion(serialDescriptor, num.intValue());
    }

    JsonElementMarker$origin$1(Object obj) {
        super(2, obj, JsonElementMarker.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }
}
