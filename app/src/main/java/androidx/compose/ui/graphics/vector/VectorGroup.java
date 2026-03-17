package androidx.compose.ui.graphics.vector;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0012\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002By\b\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0007¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\"\u0010%R\u001a\u0010\u001f\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010&\u001a\u0004\b#\u0010'R\u001a\u0010 \u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\u001d\u0010'R\u001a\u0010(\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b\u001f\u0010'R\u001a\u0010+\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010'R\u001a\u0010*\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010'R\u001a\u0010)\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010'R\u001a\u0010,\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b(\u0010'"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorGroup;", "Landroidx/compose/ui/graphics/vector/VectorNode;", "", "", "p0", "", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "p8", "p9", "<init>", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "iterator", "()Ljava/util/Iterator;", "ColorUtils", "Ljava/util/List;", "IsEnabledMessageCompanion", "IsEnabledMessage", "()Ljava/util/List;", "ColorUtilsCompanion", "FlutterError", "Ljava/lang/String;", "()Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ToggleMessageCompanion", "WakelockPlusApi", "Messages_gKt", "ToggleMessage", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VectorGroup extends VectorNode implements Iterable<VectorNode>, KMappedMarker {
    final List<VectorNode> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<PathNode> ColorUtilsCompanion;
    private final float Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float WakelockPlusApi;
    private final float ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final float ToggleMessage;
    private final float WakelockPlusApiCompanion;

    public /* synthetic */ VectorGroup(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 1.0f : f4, (i & 32) == 0 ? f5 : 1.0f, (i & 64) != 0 ? 0.0f : f6, (i & 128) == 0 ? f7 : 0.0f, (i & 256) != 0 ? VectorKt.FlutterError() : list, (i & 512) != 0 ? CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VectorGroup(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends PathNode> list, List<? extends VectorNode> list2) {
        super(null);
        this.FlutterError = str;
        this.ToggleMessageCompanion = f;
        this.IsEnabledMessageCompanion = f2;
        this.IsEnabledMessage = f3;
        this.ToggleMessage = f4;
        this.Messages_gKt = f5;
        this.WakelockPlusApi = f6;
        this.WakelockPlusApiCompanion = f7;
        this.ColorUtilsCompanion = list;
        this.ColorUtils = list2;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.VectorGroup$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorGroup$iterator$1;", "", "Landroidx/compose/ui/graphics/vector/VectorNode;", "", "hasNext", "()Z", "ColorUtilsCompanion", "Ljava/util/Iterator;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<VectorNode>, KMappedMarker {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Iterator<VectorNode> IsEnabledMessage;

        AnonymousClass1(VectorGroup vectorGroup) {
            this.IsEnabledMessage = vectorGroup.ColorUtils.iterator();
        }

        @Override // java.util.Iterator
        public final /* bridge */ /* synthetic */ VectorNode next() {
            return this.IsEnabledMessage.next();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.IsEnabledMessage.hasNext();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<VectorNode> iterator() {
        return new AnonymousClass1(this);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 != null && (p0 instanceof VectorGroup)) {
            VectorGroup vectorGroup = (VectorGroup) p0;
            return Intrinsics.areEqual(this.FlutterError, vectorGroup.FlutterError) && this.ToggleMessageCompanion == vectorGroup.ToggleMessageCompanion && this.IsEnabledMessageCompanion == vectorGroup.IsEnabledMessageCompanion && this.IsEnabledMessage == vectorGroup.IsEnabledMessage && this.ToggleMessage == vectorGroup.ToggleMessage && this.Messages_gKt == vectorGroup.Messages_gKt && this.WakelockPlusApi == vectorGroup.WakelockPlusApi && this.WakelockPlusApiCompanion == vectorGroup.WakelockPlusApiCompanion && Intrinsics.areEqual(this.ColorUtilsCompanion, vectorGroup.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, vectorGroup.ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.ToggleMessageCompanion);
        int iFloatToIntBits2 = Float.floatToIntBits(this.IsEnabledMessageCompanion);
        int iFloatToIntBits3 = Float.floatToIntBits(this.IsEnabledMessage);
        int iFloatToIntBits4 = Float.floatToIntBits(this.ToggleMessage);
        int iFloatToIntBits5 = Float.floatToIntBits(this.Messages_gKt);
        int iFloatToIntBits6 = Float.floatToIntBits(this.WakelockPlusApi);
        int iFloatToIntBits7 = Float.floatToIntBits(this.WakelockPlusApiCompanion);
        return (((((((((((((((((iHashCode * 31) + iFloatToIntBits) * 31) + iFloatToIntBits2) * 31) + iFloatToIntBits3) * 31) + iFloatToIntBits4) * 31) + iFloatToIntBits5) * 31) + iFloatToIntBits6) * 31) + iFloatToIntBits7) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final float getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final float getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final float getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final float getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }

    public final List<PathNode> IsEnabledMessage() {
        return this.ColorUtilsCompanion;
    }

    public VectorGroup() {
        this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
