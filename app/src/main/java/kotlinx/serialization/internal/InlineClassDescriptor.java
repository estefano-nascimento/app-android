package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\t8\u0017X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/serialization/internal/InlineClassDescriptor;", "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "", "p0", "Lkotlinx/serialization/internal/GeneratedSerializer;", "p1", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/GeneratedSerializer;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtilsCompanion", "Z", "ColorUtils", "()Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InlineClassDescriptor extends PluginGeneratedSerialDescriptor {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InlineClassDescriptor(String str, GeneratedSerializer<?> generatedSerializer) {
        super(str, generatedSerializer, 1);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(generatedSerializer, "");
        this.ColorUtils = true;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor
    public final boolean equals(Object p0) {
        InlineClassDescriptor inlineClassDescriptor = this;
        if (inlineClassDescriptor == p0) {
            return true;
        }
        if (p0 instanceof InlineClassDescriptor) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) p0;
            if (Intrinsics.areEqual(inlineClassDescriptor.getWakelockPlusApiCompanionExternalSyntheticLambda1(), serialDescriptor.getWakelockPlusApiCompanionExternalSyntheticLambda1())) {
                InlineClassDescriptor inlineClassDescriptor2 = (InlineClassDescriptor) p0;
                if (inlineClassDescriptor2.ColorUtils && Arrays.equals((SerialDescriptor[]) this.IsEnabledMessage.getValue(), (SerialDescriptor[]) inlineClassDescriptor2.IsEnabledMessage.getValue()) && inlineClassDescriptor.getToggleMessageCompanion() == serialDescriptor.getToggleMessageCompanion()) {
                    int toggleMessageCompanion = inlineClassDescriptor.getToggleMessageCompanion();
                    for (int i = 0; i < toggleMessageCompanion; i++) {
                        if (Intrinsics.areEqual(inlineClassDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanionExternalSyntheticLambda1(), serialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanionExternalSyntheticLambda1()) && Intrinsics.areEqual(inlineClassDescriptor.ColorUtilsCompanion(i).getIsEnabledMessageCompanion(), serialDescriptor.ColorUtilsCompanion(i).getIsEnabledMessageCompanion())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.internal.PluginGeneratedSerialDescriptor, kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }
}
