package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u0005\u001a\u00020\nH\u0004¢\u0006\u0004\b\r\u0010\f"}, d2 = {"Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/internal/TaggedDecoder;", "", "<init>", "()V", "p0", "p1", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "WakelockPlusApiCompanioncodec2"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class NamedValueDecoder extends TaggedDecoder<String> {
    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final /* synthetic */ String ArtificialStackFrames(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        String strWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(serialDescriptor, i);
        Intrinsics.checkNotNullParameter(strWakelockPlusApiCompanionExternalSyntheticLambda0, "");
        String strAa_ = aa_();
        return ColorUtils(strAa_ != null ? strAa_ : "", strWakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    protected final String WakelockPlusApiCompanioncodec2(SerialDescriptor serialDescriptor, int i) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        String strWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(serialDescriptor, i);
        Intrinsics.checkNotNullParameter(strWakelockPlusApiCompanionExternalSyntheticLambda0, "");
        String strAa_ = aa_();
        return ColorUtils(strAa_ != null ? strAa_ : "", strWakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    protected String WakelockPlusApiCompanionExternalSyntheticLambda0(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0.IsEnabledMessage(p1);
    }

    protected String ColorUtils(String p0, String p1) {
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
