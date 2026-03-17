package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/internal/TaggedEncoder;", "", "<init>", "()V", "p0", "p1", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class NamedValueEncoder extends TaggedEncoder<String> {
    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ String ColorUtils(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        String strColorUtilsCompanion = ColorUtilsCompanion(serialDescriptor, i);
        Intrinsics.checkNotNullParameter(strColorUtilsCompanion, "");
        String strAb_ = ab_();
        return IsEnabledMessage(strAb_ != null ? strAb_ : "", strColorUtilsCompanion);
    }

    protected String ColorUtilsCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.IsEnabledMessage(p1);
    }

    protected String IsEnabledMessage(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0.length() == 0) {
            return p1;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append('.');
        sb.append(p1);
        return sb.toString();
    }
}
