package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\u0006\u0010\u000bJ\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\u0011R\u0014\u0010\f\u001a\u00020\u00028\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u000e8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u000e8WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00168\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0017R\u001a\u0010\u0015\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\f\u0010\u0019"}, d2 = {"Lkotlinx/serialization/descriptors/WrappedSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "p0", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "", "FlutterError", "(I)Z", "()Ljava/util/List;", "()I", "()Z", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "Ljava/lang/String;", "()Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WrappedSerialDescriptor implements SerialDescriptor {
    private final /* synthetic */ SerialDescriptor FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return this.FlutterError.WakelockPlusApiCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean ColorUtils() {
        return this.FlutterError.ColorUtils();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final boolean FlutterError(int p0) {
        return this.FlutterError.FlutterError(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final SerialKind getIsEnabledMessageCompanion() {
        return this.FlutterError.getIsEnabledMessageCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError */
    public final int getColorUtilsCompanion() {
        return this.FlutterError.getColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final String IsEnabledMessage(int p0) {
        return this.FlutterError.IsEnabledMessage(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final int ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.FlutterError.ColorUtils(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        return this.FlutterError.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    @ExperimentalSerializationApi
    public final List<Annotation> ColorUtils(int p0) {
        return this.FlutterError.ColorUtils(p0);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtilsCompanion() {
        return this.FlutterError.ColorUtilsCompanion();
    }
}
