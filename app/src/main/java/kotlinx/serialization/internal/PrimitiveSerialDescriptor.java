package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u0010\u0010\u0016"}, d2 = {"Lkotlinx/serialization/internal/PrimitiveSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "p0", "Lkotlinx/serialization/descriptors/PrimitiveKind;", "p1", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/PrimitiveKind;)V", "", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "()I", "Lkotlinx/serialization/descriptors/PrimitiveKind;", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PrimitiveSerialDescriptor implements SerialDescriptor {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PrimitiveKind IsEnabledMessageCompanion;

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError */
    public final int getColorUtilsCompanion() {
        return 0;
    }

    public PrimitiveSerialDescriptor(String str, PrimitiveKind primitiveKind) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(primitiveKind, "");
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = primitiveKind;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean ColorUtils() {
        return SerialDescriptor.DefaultImpls.ColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtilsCompanion() {
        return SerialDescriptor.DefaultImpls.FlutterError();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return SerialDescriptor.DefaultImpls.IsEnabledMessage();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimitiveDescriptor(");
        sb.append(this.ColorUtils);
        sb.append(')');
        return sb.toString();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtils(int p0) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String IsEnabledMessage(int p0) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final /* bridge */ /* synthetic */ SerialKind getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean FlutterError(int p0) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }
}
