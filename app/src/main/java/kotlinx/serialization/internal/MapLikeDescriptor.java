package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\f8\u0017X\u0096D¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0014\u0010\u0014\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010 R\u001a\u0010\u0018\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\u0014\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001e\u0082\u0001\u0002\"#"}, d2 = {"Lkotlinx/serialization/internal/MapLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "hashCode", "()I", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "Ljava/lang/String;", "Lkotlinx/serialization/internal/HashMapClassDesc;", "Lkotlinx/serialization/internal/LinkedHashMapClassDesc;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class MapLikeDescriptor implements SerialDescriptor {
    private final SerialDescriptor ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SerialDescriptor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    private MapLikeDescriptor(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.FlutterError = str;
        this.ColorUtils = serialDescriptor;
        this.IsEnabledMessageCompanion = serialDescriptor2;
        this.ColorUtilsCompanion = 2;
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

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final SerialKind getIsEnabledMessageCompanion() {
        return StructureKind.MAP.INSTANCE;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String IsEnabledMessage(int p0) {
        return String.valueOf(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Integer intOrNull = StringsKt.toIntOrNull(p0);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append(" is not a valid map index");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean FlutterError(int p0) {
        if (p0 >= 0) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Illegal index ");
        sb.append(p0);
        sb.append(", ");
        sb.append(this.FlutterError);
        sb.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtils(int p0) {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("Illegal index ");
            sb.append(p0);
            sb.append(", ");
            sb.append(this.FlutterError);
            sb.append(" expects only non-negative indices");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        return CollectionsKt.emptyList();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("Illegal index ");
            sb.append(p0);
            sb.append(", ");
            sb.append(this.FlutterError);
            sb.append(" expects only non-negative indices");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i = p0 % 2;
        if (i == 0) {
            return this.ColorUtils;
        }
        if (i == 1) {
            return this.IsEnabledMessageCompanion;
        }
        throw new IllegalStateException("Unreached".toString());
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof MapLikeDescriptor)) {
            return false;
        }
        MapLikeDescriptor mapLikeDescriptor = (MapLikeDescriptor) p0;
        return Intrinsics.areEqual(this.FlutterError, mapLikeDescriptor.FlutterError) && Intrinsics.areEqual(this.ColorUtils, mapLikeDescriptor.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, mapLikeDescriptor.IsEnabledMessageCompanion);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.FlutterError);
        sb.append('(');
        sb.append(this.ColorUtils);
        sb.append(", ");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        return (((iHashCode * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ MapLikeDescriptor(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, serialDescriptor, serialDescriptor2);
    }
}
