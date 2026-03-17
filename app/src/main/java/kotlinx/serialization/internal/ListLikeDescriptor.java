package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b1\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0002\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\f\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0016\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\t8\u0017X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\f\u001a\u00020\u001d8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001e\u0082\u0001\u0005\u001f !\"#"}, d2 = {"Lkotlinx/serialization/internal/ListLikeDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "<init>", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "hashCode", "()I", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "I", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "Lkotlinx/serialization/internal/ArrayClassDesc;", "Lkotlinx/serialization/internal/ArrayListClassDesc;", "Lkotlinx/serialization/internal/HashSetClassDesc;", "Lkotlinx/serialization/internal/LinkedHashSetClassDesc;", "Lkotlinx/serialization/internal/PrimitiveArrayDescriptor;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public abstract class ListLikeDescriptor implements SerialDescriptor {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SerialDescriptor FlutterError;

    private ListLikeDescriptor(SerialDescriptor serialDescriptor) {
        this.FlutterError = serialDescriptor;
        this.ColorUtilsCompanion = 1;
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
        return StructureKind.LIST.INSTANCE;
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
        sb.append(" is not a valid list index");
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
        sb.append(getFlutterError());
        sb.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtils(int p0) {
        if (p0 < 0) {
            StringBuilder sb = new StringBuilder("Illegal index ");
            sb.append(p0);
            sb.append(", ");
            sb.append(getFlutterError());
            sb.append(" expects only non-negative indices");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        return CollectionsKt.emptyList();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        if (p0 >= 0) {
            return this.FlutterError;
        }
        StringBuilder sb = new StringBuilder("Illegal index ");
        sb.append(p0);
        sb.append(", ");
        sb.append(getFlutterError());
        sb.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ListLikeDescriptor)) {
            return false;
        }
        ListLikeDescriptor listLikeDescriptor = (ListLikeDescriptor) p0;
        return Intrinsics.areEqual(this.FlutterError, listLikeDescriptor.FlutterError) && Intrinsics.areEqual(getFlutterError(), listLikeDescriptor.getFlutterError());
    }

    public int hashCode() {
        return (this.FlutterError.hashCode() * 31) + getFlutterError().hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getFlutterError());
        sb.append('(');
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ ListLikeDescriptor(SerialDescriptor serialDescriptor, DefaultConstructorMarker defaultConstructorMarker) {
        this(serialDescriptor);
    }
}
