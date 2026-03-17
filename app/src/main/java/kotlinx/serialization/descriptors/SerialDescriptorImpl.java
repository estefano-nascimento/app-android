package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.CachedNames;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptorKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0015\u0010\u0019\u001a\u00020\u00078CX\u0082\u0084\u0002¢\u0006\u0006\n\u0004\b\u001d\u0010!R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\t8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010$R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t0%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\u00020\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010,\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\"\u00101R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00103\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b.\u00105\u001a\u0004\b\u0019\u0010 R \u0010:\u001a\b\u0012\u0004\u0012\u00020\u0003068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b*\u00109R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010'"}, d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptorImpl;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "", "p0", "Lkotlinx/serialization/descriptors/SerialKind;", "p1", "", "p2", "", "p3", "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "p4", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialKind;ILjava/util/List;Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "hashCode", "()I", "FlutterError", "(I)Z", "toString", "()Ljava/lang/String;", "Lkotlin/Lazy;", "IsEnabledMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "", "[Ljava/util/List;", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "[Ljava/lang/String;", "", "ToggleMessageCompanion", "[Z", "WakelockPlusApiCompanion", "I", "Messages_gKt", "WakelockPlusApi", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "", "ToggleMessage", "Ljava/util/Map;", "Ljava/lang/String;", "", "ArtificialStackFrames", "Ljava/util/Set;", "()Ljava/util/Set;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialDescriptorImpl implements SerialDescriptor, CachedNames {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Set<String> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final SerialDescriptor[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final String[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<Annotation>[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<Annotation> FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Map<String, Integer> WakelockPlusApi;
    private final boolean[] ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SerialKind WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final SerialDescriptor[] ArtificialStackFrames;

    public SerialDescriptorImpl(String str, SerialKind serialKind, int i, List<? extends SerialDescriptor> list, ClassSerialDescriptorBuilder classSerialDescriptorBuilder) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(serialKind, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(classSerialDescriptorBuilder, "");
        this.ToggleMessage = str;
        this.WakelockPlusApiCompanion = serialKind;
        this.Messages_gKt = i;
        this.FlutterError = classSerialDescriptorBuilder.FlutterError;
        this.WakelockPlusApiCodec = CollectionsKt.toHashSet(classSerialDescriptorBuilder.IsEnabledMessageCompanion);
        Object[] array = classSerialDescriptorBuilder.IsEnabledMessageCompanion.toArray(new String[0]);
        Intrinsics.checkNotNull(array, "");
        String[] strArr = (String[]) array;
        this.IsEnabledMessageCompanion = strArr;
        this.ColorUtilsCompanion = Platform_commonKt.ColorUtils(classSerialDescriptorBuilder.IsEnabledMessage);
        Object[] array2 = classSerialDescriptorBuilder.ColorUtilsCompanion.toArray(new List[0]);
        Intrinsics.checkNotNull(array2, "");
        this.ColorUtils = (List[]) array2;
        this.ToggleMessageCompanion = CollectionsKt.toBooleanArray(classSerialDescriptorBuilder.ColorUtils);
        Iterable<IndexedValue> iterableWithIndex = ArraysKt.withIndex(strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10));
        for (IndexedValue indexedValue : iterableWithIndex) {
            arrayList.add(TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex())));
        }
        this.WakelockPlusApi = MapsKt.toMap(arrayList);
        this.ArtificialStackFrames = Platform_commonKt.ColorUtils(list);
        this.IsEnabledMessage = LazyKt.lazy(new Function0<Integer>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl$_hashCode$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                SerialDescriptorImpl serialDescriptorImpl = this.ColorUtils;
                return Integer.valueOf(PluginGeneratedSerialDescriptorKt.IsEnabledMessageCompanion(serialDescriptorImpl, serialDescriptorImpl.ArtificialStackFrames));
            }

            {
                super(0);
            }
        });
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: ColorUtils */
    public final boolean getColorUtils() {
        return SerialDescriptor.DefaultImpls.ColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return SerialDescriptor.DefaultImpls.IsEnabledMessage();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Integer num = this.WakelockPlusApi.get(p0);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final boolean equals(Object p0) {
        SerialDescriptorImpl serialDescriptorImpl = this;
        if (serialDescriptorImpl == p0) {
            return true;
        }
        if (p0 instanceof SerialDescriptorImpl) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) p0;
            if (Intrinsics.areEqual(serialDescriptorImpl.getWakelockPlusApiCompanionExternalSyntheticLambda1(), serialDescriptor.getWakelockPlusApiCompanionExternalSyntheticLambda1()) && Arrays.equals(this.ArtificialStackFrames, ((SerialDescriptorImpl) p0).ArtificialStackFrames) && serialDescriptorImpl.getToggleMessageCompanion() == serialDescriptor.getToggleMessageCompanion()) {
                int messages_gKt = serialDescriptorImpl.getToggleMessageCompanion();
                for (int i = 0; i < messages_gKt; i++) {
                    if (Intrinsics.areEqual(serialDescriptorImpl.ColorUtilsCompanion(i).getWakelockPlusApiCompanionExternalSyntheticLambda1(), serialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanionExternalSyntheticLambda1()) && Intrinsics.areEqual(serialDescriptorImpl.ColorUtilsCompanion(i).getIsEnabledMessageCompanion(), serialDescriptor.ColorUtilsCompanion(i).getIsEnabledMessageCompanion())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Number) this.IsEnabledMessage.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String IsEnabledMessage(int p0) {
        return this.IsEnabledMessageCompanion[p0];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtils(int p0) {
        return this.ColorUtils[p0];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor ColorUtilsCompanion(int p0) {
        return this.ColorUtilsCompanion[p0];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean FlutterError(int p0) {
        return this.ToggleMessageCompanion[p0];
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ToggleMessage);
        sb.append('(');
        return CollectionsKt.joinToString$default(RangesKt.until(0, this.Messages_gKt), ", ", sb.toString(), ")", 0, null, new Function1<Integer, CharSequence>() { // from class: kotlinx.serialization.descriptors.SerialDescriptorImpl.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ CharSequence invoke(Integer num) {
                return IsEnabledMessageCompanion(num.intValue());
            }

            public final CharSequence IsEnabledMessageCompanion(int i) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(SerialDescriptorImpl.this.IsEnabledMessageCompanion[i]);
                sb2.append(": ");
                sb2.append(SerialDescriptorImpl.this.ColorUtilsCompanion[i].getWakelockPlusApiCompanionExternalSyntheticLambda1());
                return sb2.toString();
            }

            {
                super(1);
            }
        }, 24, null);
    }

    @Override // kotlinx.serialization.internal.CachedNames
    public final Set<String> ToggleMessageCompanion() {
        return this.WakelockPlusApiCodec;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.ToggleMessage;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final SerialKind getIsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.Messages_gKt;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtilsCompanion() {
        return this.FlutterError;
    }
}
