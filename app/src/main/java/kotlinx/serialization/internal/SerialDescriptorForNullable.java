package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\r\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\n8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00078WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u00078WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00018\u0001X\u0081\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u001a\u0010\u001d\u001a\u00020\u00118\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b\u0013\u0010\u001aR \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110$8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010'"}, d2 = {"Lkotlinx/serialization/internal/SerialDescriptorForNullable;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "p0", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "hashCode", "()I", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "()Ljava/util/List;", "()Z", "WakelockPlusApiCompanion", "Lkotlinx/serialization/descriptors/SerialKind;", "IsEnabledMessageCompanion", "()Lkotlinx/serialization/descriptors/SerialKind;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ToggleMessage", "Ljava/lang/String;", "", "Ljava/util/Set;", "ToggleMessageCompanion", "()Ljava/util/Set;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialDescriptorForNullable implements SerialDescriptor, CachedNames {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Set<String> ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final SerialDescriptor ToggleMessage;

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return true;
    }

    public SerialDescriptorForNullable(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        this.ToggleMessage = serialDescriptor;
        StringBuilder sb = new StringBuilder();
        sb.append(serialDescriptor.getWakelockPlusApiCompanion());
        sb.append('?');
        this.WakelockPlusApiCompanion = sb.toString();
        this.ToggleMessageCompanion = Platform_commonKt.IsEnabledMessageCompanion(serialDescriptor);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof SerialDescriptorForNullable) && Intrinsics.areEqual(this.ToggleMessage, ((SerialDescriptorForNullable) p0).ToggleMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ToggleMessage);
        sb.append('?');
        return sb.toString();
    }

    public final int hashCode() {
        return this.ToggleMessage.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: ColorUtils */
    public final boolean getColorUtils() {
        return this.ToggleMessage.getColorUtils();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final boolean FlutterError(int p0) {
        return this.ToggleMessage.FlutterError(p0);
    }

    @Override // kotlinx.serialization.internal.CachedNames
    public final Set<String> ToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final SerialKind getIsEnabledMessageCompanion() {
        return this.ToggleMessage.getIsEnabledMessageCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessage.getToggleMessageCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final String IsEnabledMessage(int p0) {
        return this.ToggleMessage.IsEnabledMessage(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final int ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.ToggleMessage.ColorUtils(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        return this.ToggleMessage.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final List<Annotation> ColorUtils(int p0) {
        return this.ToggleMessage.ColorUtils(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtilsCompanion() {
        return this.ToggleMessage.ColorUtilsCompanion();
    }
}
