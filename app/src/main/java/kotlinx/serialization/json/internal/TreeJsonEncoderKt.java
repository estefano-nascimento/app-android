package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TreeJsonEncoderKt {
    public static final /* synthetic */ boolean FlutterError(SerialDescriptor serialDescriptor) {
        return (serialDescriptor.getIsEnabledMessageCompanion() instanceof PrimitiveKind) || serialDescriptor.getIsEnabledMessageCompanion() == SerialKind.ENUM.INSTANCE;
    }
}
