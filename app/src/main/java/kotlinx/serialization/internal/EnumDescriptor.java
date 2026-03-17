package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00138CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0014\u001a\u00020\u00178\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a"}, d2 = {"Lkotlinx/serialization/internal/EnumDescriptor;", "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;I)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "hashCode", "()I", "toString", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "ColorUtils", "Lkotlinx/serialization/descriptors/SerialKind;", "FlutterError", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SerialKind IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnumDescriptor(final String str, final int i) {
        super(str, null, i, 2, null);
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = SerialKind.ENUM.INSTANCE;
        this.ColorUtils = LazyKt.lazy(new Function0<SerialDescriptor[]>() { // from class: kotlinx.serialization.internal.EnumDescriptor$elementDescriptors$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final SerialDescriptor[] invoke() {
                int i2 = i;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append('.');
                    sb.append(this.ColorUtils[i3]);
                    serialDescriptorArr[i3] = SerialDescriptorsKt.ColorUtils(sb.toString(), StructureKind.OBJECT.INSTANCE, new SerialDescriptor[0], new Function1<ClassSerialDescriptorBuilder, Unit>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorsKt$buildSerialDescriptor$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                            IsEnabledMessageCompanion(classSerialDescriptorBuilder2);
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessageCompanion(ClassSerialDescriptorBuilder classSerialDescriptorBuilder2) {
                            Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder2, "");
                        }
                    });
                }
                return serialDescriptorArr;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        return ((SerialDescriptor[]) this.ColorUtils.getValue())[p0];
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) p0;
        return serialDescriptor.getWakelockPlusApiCompanion() == SerialKind.ENUM.INSTANCE && Intrinsics.areEqual(getWakelockPlusApiCompanionExternalSyntheticLambda1(), serialDescriptor.getWakelockPlusApiCompanionExternalSyntheticLambda1()) && Intrinsics.areEqual(Platform_commonKt.IsEnabledMessageCompanion(this), Platform_commonKt.IsEnabledMessageCompanion(serialDescriptor));
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append('(');
        return CollectionsKt.joinToString$default(SerialDescriptorKt.FlutterError(this), ", ", sb.toString(), ")", 0, null, null, 56, null);
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public final int hashCode() {
        int iHashCode = getWakelockPlusApiCompanionExternalSyntheticLambda1().hashCode();
        Iterator<String> it = SerialDescriptorKt.FlutterError(this).iterator();
        int iHashCode2 = 1;
        while (it.hasNext()) {
            String next = it.next();
            iHashCode2 = (iHashCode2 * 31) + (next != null ? next.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final SerialKind getWakelockPlusApiCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
