package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Lkotlinx/serialization/internal/PrimitiveArrayDescriptor;", "Lkotlinx/serialization/internal/ListLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PrimitiveArrayDescriptor extends ListLikeDescriptor {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimitiveArrayDescriptor(SerialDescriptor serialDescriptor) {
        super(serialDescriptor, null);
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        StringBuilder sb = new StringBuilder();
        sb.append(serialDescriptor.getColorUtilsCompanion());
        sb.append("Array");
        this.ColorUtilsCompanion = sb.toString();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
