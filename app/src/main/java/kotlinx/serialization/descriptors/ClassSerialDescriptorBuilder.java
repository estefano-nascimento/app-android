package kotlinx.serialization.descriptors;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\tR \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\n8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "FlutterError", "Ljava/util/List;", "", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtils", "IsEnabledMessageCompanion", "", "Messages_gKt", "Ljava/lang/String;", "", "ToggleMessage", "Ljava/util/Set;", "WakelockPlusApi"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ClassSerialDescriptorBuilder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final List<String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final List<SerialDescriptor> IsEnabledMessage;
    public List<? extends Annotation> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final List<List<Annotation>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final List<Boolean> ColorUtils;
    private final String Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Set<String> WakelockPlusApi;

    public ClassSerialDescriptorBuilder(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.Messages_gKt = str;
        this.FlutterError = CollectionsKt.emptyList();
        this.IsEnabledMessageCompanion = new ArrayList();
        this.WakelockPlusApi = new HashSet();
        this.IsEnabledMessage = new ArrayList();
        this.ColorUtilsCompanion = new ArrayList();
        this.ColorUtils = new ArrayList();
    }

    public static /* synthetic */ void ColorUtils(ClassSerialDescriptorBuilder classSerialDescriptorBuilder, String str, SerialDescriptor serialDescriptor) {
        List<Annotation> listEmptyList = CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(listEmptyList, "");
        if (!classSerialDescriptorBuilder.WakelockPlusApi.add(str)) {
            StringBuilder sb = new StringBuilder("Element with name '");
            sb.append(str);
            sb.append("' is already registered");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        classSerialDescriptorBuilder.IsEnabledMessageCompanion.add(str);
        classSerialDescriptorBuilder.IsEnabledMessage.add(serialDescriptor);
        classSerialDescriptorBuilder.ColorUtilsCompanion.add(listEmptyList);
        classSerialDescriptorBuilder.ColorUtils.add(Boolean.FALSE);
    }
}
