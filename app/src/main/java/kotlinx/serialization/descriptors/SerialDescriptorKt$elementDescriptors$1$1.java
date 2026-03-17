package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptorKt$elementDescriptors$1$1;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "hasNext", "()Z", "", "IsEnabledMessage", "I", "ColorUtils"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialDescriptorKt$elementDescriptors$1$1 implements Iterator<SerialDescriptor>, KMappedMarker {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;
    final /* synthetic */ SerialDescriptor IsEnabledMessageCompanion;

    SerialDescriptorKt$elementDescriptors$1$1(SerialDescriptor serialDescriptor) {
        this.IsEnabledMessageCompanion = serialDescriptor;
        this.ColorUtils = serialDescriptor.FlutterError();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ SerialDescriptor next() {
        SerialDescriptor serialDescriptor = this.IsEnabledMessageCompanion;
        int iFlutterError = serialDescriptor.FlutterError();
        int i = this.ColorUtils;
        this.ColorUtils = i - 1;
        return serialDescriptor.ColorUtilsCompanion(iFlutterError - i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ColorUtils > 0;
    }
}
