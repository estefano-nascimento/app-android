package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.ElementMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/serialization/json/internal/JsonElementMarker;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "Lkotlinx/serialization/internal/ElementMarker;", "ColorUtils", "Lkotlinx/serialization/internal/ElementMarker;", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonElementMarker {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final ElementMarker FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    public JsonElementMarker(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        this.FlutterError = new ElementMarker(serialDescriptor, new JsonElementMarker$origin$1(this));
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(JsonElementMarker jsonElementMarker, SerialDescriptor serialDescriptor, int i) {
        boolean z = !serialDescriptor.FlutterError(i) && serialDescriptor.ColorUtilsCompanion(i).WakelockPlusApiCompanion();
        jsonElementMarker.ColorUtilsCompanion = z;
        return z;
    }
}
