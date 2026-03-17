package kotlinx.serialization.descriptors;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptorKt$elementNames$1$1;", "", "", "", "hasNext", "()Z", "", "ColorUtilsCompanion", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialDescriptorKt$elementNames$1$1 implements Iterator<String>, KMappedMarker {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    final /* synthetic */ SerialDescriptor IsEnabledMessage;

    SerialDescriptorKt$elementNames$1$1(SerialDescriptor serialDescriptor) {
        this.IsEnabledMessage = serialDescriptor;
        this.IsEnabledMessageCompanion = serialDescriptor.FlutterError();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        SerialDescriptor serialDescriptor = this.IsEnabledMessage;
        int iFlutterError = serialDescriptor.FlutterError();
        int i = this.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = i - 1;
        return serialDescriptor.IsEnabledMessage(iFlutterError - i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.IsEnabledMessageCompanion > 0;
    }
}
