package kotlinx.serialization.internal;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00042\b\b\u0002\u00107\u001a\u000208J\u0014\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0!H\u0002J\u0013\u0010:\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010<H\u0096\u0002J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010>\u001a\u00020\bH\u0016J\u0010\u0010?\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\bH\u0016J\u0010\u0010@\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0004H\u0016J\u0010\u0010A\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\bH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\u0010\u0010C\u001a\u0002082\u0006\u0010>\u001a\u00020\bH\u0016J\u000e\u0010D\u001a\u0002052\u0006\u0010E\u001a\u00020\u0012J\u000e\u0010F\u001a\u0002052\u0006\u0010G\u001a\u00020\u0012J\b\u0010H\u001a\u00020\u0004H\u0016R\u001b\u0010\n\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R%\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u001e\u0010(\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u001c0\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R!\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010\u00168@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u000e\u001a\u0004\b1\u00102¨\u0006I"}, d2 = {"Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "serialName", "", "generatedSerializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "elementsCount", "", "(Ljava/lang/String;Lkotlinx/serialization/internal/GeneratedSerializer;I)V", "_hashCode", "get_hashCode", "()I", "_hashCode$delegate", "Lkotlin/Lazy;", "added", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "getChildSerializers", "()[Lkotlinx/serialization/KSerializer;", "childSerializers$delegate", "classAnnotations", "", "getElementsCount", "elementsOptionality", "", "indices", "", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "names", "[Ljava/lang/String;", "propertiesAnnotations", "[Ljava/util/List;", "getSerialName", "()Ljava/lang/String;", "serialNames", "", "getSerialNames", "()Ljava/util/Set;", "typeParameterDescriptors", "getTypeParameterDescriptors$kotlinx_serialization_core", "()[Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeParameterDescriptors$delegate", "addElement", "", "name", "isOptional", "", "buildIndices", "equals", "other", "", "getElementAnnotations", FirebaseAnalytics.Param.INDEX, "getElementDescriptor", "getElementIndex", "getElementName", "hashCode", "isElementOptional", "pushAnnotation", "annotation", "pushClassAnnotation", "a", "toString", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PluginGeneratedSerialDescriptor implements SerialDescriptor, CachedNames {
    final String[] ColorUtils;
    private final Lazy ColorUtilsCompanion;
    private final Lazy FlutterError;
    final Lazy IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private final GeneratedSerializer<?> Messages_gKt;
    private Map<String, Integer> ToggleMessage;
    private final int ToggleMessageCompanion;
    private List<Annotation> WakelockPlusApi;
    private final boolean[] WakelockPlusApiCompanion;
    private final List<Annotation>[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;

    public PluginGeneratedSerialDescriptor(String str, GeneratedSerializer<?> generatedSerializer, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = str;
        this.Messages_gKt = generatedSerializer;
        this.ToggleMessageCompanion = i;
        this.IsEnabledMessageCompanion = -1;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.ColorUtils = strArr;
        int i3 = this.ToggleMessageCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new List[i3];
        this.WakelockPlusApiCompanion = new boolean[i3];
        this.ToggleMessage = MapsKt.emptyMap();
        this.FlutterError = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<KSerializer<?>[]>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$childSerializers$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final KSerializer<?>[] invoke() {
                KSerializer<?>[] kSerializerArrChildSerializers;
                GeneratedSerializer generatedSerializer2 = this.ColorUtilsCompanion.Messages_gKt;
                return (generatedSerializer2 == null || (kSerializerArrChildSerializers = generatedSerializer2.childSerializers()) == null) ? PluginHelperInterfacesKt.ColorUtils : kSerializerArrChildSerializers;
            }

            {
                super(0);
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<SerialDescriptor[]>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$typeParameterDescriptors$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final SerialDescriptor[] invoke() {
                ArrayList arrayList;
                KSerializer<?>[] kSerializerArrTypeParametersSerializers;
                GeneratedSerializer generatedSerializer2 = this.ColorUtilsCompanion.Messages_gKt;
                if (generatedSerializer2 == null || (kSerializerArrTypeParametersSerializers = generatedSerializer2.typeParametersSerializers()) == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                    for (KSerializer<?> kSerializer : kSerializerArrTypeParametersSerializers) {
                        arrayList2.add(kSerializer.getColorUtilsCompanion());
                    }
                    arrayList = arrayList2;
                }
                return Platform_commonKt.ColorUtils(arrayList);
            }

            {
                super(0);
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<Integer>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$_hashCode$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this.FlutterError;
                return Integer.valueOf(PluginGeneratedSerialDescriptorKt.IsEnabledMessageCompanion(pluginGeneratedSerialDescriptor, (SerialDescriptor[]) pluginGeneratedSerialDescriptor.IsEnabledMessage.getValue()));
            }

            {
                super(0);
            }
        });
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: ColorUtils */
    public boolean getColorUtils() {
        return SerialDescriptor.DefaultImpls.ColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean WakelockPlusApiCompanion() {
        return SerialDescriptor.DefaultImpls.IsEnabledMessage();
    }

    public /* synthetic */ PluginGeneratedSerialDescriptor(String str, GeneratedSerializer generatedSerializer, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : generatedSerializer, i);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public SerialKind getWakelockPlusApiCompanion() {
        return StructureKind.CLASS.INSTANCE;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtilsCompanion() {
        List<Annotation> list = this.WakelockPlusApi;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // kotlinx.serialization.internal.CachedNames
    public final Set<String> ToggleMessageCompanion() {
        return this.ToggleMessage.keySet();
    }

    public final void ColorUtils(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        String[] strArr = this.ColorUtils;
        int i = this.IsEnabledMessageCompanion + 1;
        this.IsEnabledMessageCompanion = i;
        strArr[i] = str;
        this.WakelockPlusApiCompanion[i] = z;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0[i] = null;
        if (i == this.ToggleMessageCompanion - 1) {
            this.ToggleMessage = ToggleMessage();
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor ColorUtilsCompanion(int i) {
        return ((KSerializer[]) this.FlutterError.getValue())[i].getColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int ColorUtils(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Integer num = this.ToggleMessage.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    private final Map<String, Integer> ToggleMessage() {
        HashMap map = new HashMap();
        int length = this.ColorUtils.length;
        for (int i = 0; i < length; i++) {
            map.put(this.ColorUtils[i], Integer.valueOf(i));
        }
        return map;
    }

    public boolean equals(Object other) {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = this;
        if (pluginGeneratedSerialDescriptor == other) {
            return true;
        }
        if (other instanceof PluginGeneratedSerialDescriptor) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) other;
            if (Intrinsics.areEqual(pluginGeneratedSerialDescriptor.getWakelockPlusApiCompanion(), serialDescriptor.getWakelockPlusApiCompanion()) && Arrays.equals((SerialDescriptor[]) this.IsEnabledMessage.getValue(), (SerialDescriptor[]) ((PluginGeneratedSerialDescriptor) other).IsEnabledMessage.getValue()) && pluginGeneratedSerialDescriptor.getMessages_gKt() == serialDescriptor.getMessages_gKt()) {
                int toggleMessageCompanion = pluginGeneratedSerialDescriptor.getMessages_gKt();
                for (int i = 0; i < toggleMessageCompanion; i++) {
                    if (Intrinsics.areEqual(pluginGeneratedSerialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanion(), serialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanion()) && Intrinsics.areEqual(pluginGeneratedSerialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanion(), serialDescriptor.ColorUtilsCompanion(i).getWakelockPlusApiCompanion())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Number) this.ColorUtilsCompanion.getValue()).intValue();
    }

    /* JADX INFO: renamed from: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor$toString$1 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "FlutterError", "(I)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<Integer, CharSequence> {
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ CharSequence invoke(Integer num) {
            return FlutterError(num.intValue());
        }

        public final CharSequence FlutterError(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(PluginGeneratedSerialDescriptor.this.ColorUtils[i]);
            sb.append(": ");
            sb.append(PluginGeneratedSerialDescriptor.this.ColorUtilsCompanion(i).getWakelockPlusApiCompanion());
            return sb.toString();
        }

        AnonymousClass1() {
            super(1);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append('(');
        return CollectionsKt.joinToString$default(RangesKt.until(0, this.ToggleMessageCompanion), ", ", sb.toString(), ")", 0, null, new Function1<Integer, CharSequence>() { // from class: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ CharSequence invoke(Integer num) {
                return FlutterError(num.intValue());
            }

            public final CharSequence FlutterError(int i) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(PluginGeneratedSerialDescriptor.this.ColorUtils[i]);
                sb2.append(": ");
                sb2.append(PluginGeneratedSerialDescriptor.this.ColorUtilsCompanion(i).getWakelockPlusApiCompanion());
                return sb2.toString();
            }

            AnonymousClass1() {
                super(1);
            }
        }, 24, null);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean FlutterError(int i) {
        return this.WakelockPlusApiCompanion[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List<Annotation> ColorUtils(int i) {
        List<Annotation> list = this.WakelockPlusApiCompanionExternalSyntheticLambda0[i];
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String IsEnabledMessage(int i) {
        return this.ColorUtils[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getMessages_gKt() {
        return this.ToggleMessageCompanion;
    }
}
