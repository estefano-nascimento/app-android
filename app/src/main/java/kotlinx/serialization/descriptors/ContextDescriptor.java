package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.Typography;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0002\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001cR\u0014\u0010\u0014\u001a\u00020\u000b8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\b8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u001dR\u0014\u0010\u0018\u001a\u00020\b8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0018\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001e\u001a\u00020!8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010\"R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u001a\u0010&\u001a\u00020\u00128\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b\u0014\u0010\u001b"}, d2 = {"Lkotlinx/serialization/descriptors/ContextDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "Lkotlin/reflect/KClass;", "p1", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KClass;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "hashCode", "()I", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "()Ljava/util/List;", "()Z", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ToggleMessage", "Ljava/lang/String;", "ToggleMessageCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ContextDescriptor implements SerialDescriptor {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SerialDescriptor ToggleMessage;
    public final KClass<?> IsEnabledMessageCompanion;

    public ContextDescriptor(SerialDescriptor serialDescriptor, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        this.ToggleMessage = serialDescriptor;
        this.IsEnabledMessageCompanion = kClass;
        StringBuilder sb = new StringBuilder();
        sb.append(serialDescriptor.getToggleMessageCompanion());
        sb.append(Typography.less);
        sb.append(kClass.getSimpleName());
        sb.append(Typography.greater);
        this.ToggleMessageCompanion = sb.toString();
    }

    public final boolean equals(Object p0) {
        ContextDescriptor contextDescriptor = p0 instanceof ContextDescriptor ? (ContextDescriptor) p0 : null;
        return contextDescriptor != null && Intrinsics.areEqual(this.ToggleMessage, contextDescriptor.ToggleMessage) && Intrinsics.areEqual(contextDescriptor.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return (this.IsEnabledMessageCompanion.hashCode() * 31) + this.ToggleMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextDescriptor(kClass: ");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", original: ");
        sb.append(this.ToggleMessage);
        sb.append(')');
        return sb.toString();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return this.ToggleMessage.WakelockPlusApiCompanion();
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

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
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
