package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u001d\u0010'\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001f\u0010)R\u001a\u0010#\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"R\u001d\u0010!\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b&\u0010)R\u001d\u0010,\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R\u001d\u0010*\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b*\u0010)R\u001a\u00100\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\b-\u0010/R\u001d\u0010-\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b0\u0010)R\u001d\u0010+\u001a\u00020\r8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b,\u0010\u001bR\u001a\u00102\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u0010)\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputEventData;", "", "Landroidx/compose/ui/input/pointer/PointerId;", "p0", "", "p1", "Landroidx/compose/ui/geometry/Offset;", "p2", "p3", "", "p4", "", "p5", "Landroidx/compose/ui/input/pointer/PointerType;", "p6", "p7", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "p8", "p9", "p10", "<init>", "(JJJJZFIZLjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtilsCompanion", "()Z", "ColorUtils", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessageCompanion", "IsEnabledMessage", "J", "()J", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", CoreConstants.Wrapper.Type.FLUTTER, "()F", "WakelockPlusApi", "I", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PointerInputEventData {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<HistoricalChange> IsEnabledMessageCompanion;
    private final long ColorUtilsCompanion;
    private final boolean FlutterError;
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long Messages_gKt;
    private final long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    private PointerInputEventData(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List<HistoricalChange> list, long j5, long j6) {
        this.IsEnabledMessage = j;
        this.WakelockPlusApiCodec = j2;
        this.ToggleMessage = j3;
        this.WakelockPlusApiCompanion = j4;
        this.FlutterError = z;
        this.WakelockPlusApi = f;
        this.ToggleMessageCompanion = i;
        this.ColorUtils = z2;
        this.IsEnabledMessageCompanion = list;
        this.Messages_gKt = j5;
        this.ColorUtilsCompanion = j6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputEventData(IsEnabledMessage=");
        sb.append((Object) PointerId.ColorUtils(this.IsEnabledMessage));
        sb.append(", WakelockPlusApiCodec=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", ToggleMessage=");
        sb.append((Object) Offset.ArtificialStackFrames(this.ToggleMessage));
        sb.append(", WakelockPlusApiCompanion=");
        sb.append((Object) Offset.ArtificialStackFrames(this.WakelockPlusApiCompanion));
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", WakelockPlusApi=");
        sb.append(this.WakelockPlusApi);
        sb.append(", ToggleMessageCompanion=");
        sb.append((Object) PointerType.IsEnabledMessageCompanion(this.ToggleMessageCompanion));
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", Messages_gKt=");
        sb.append((Object) Offset.ArtificialStackFrames(this.Messages_gKt));
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) Offset.ArtificialStackFrames(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((((((((PointerId.IsEnabledMessage(this.IsEnabledMessage) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCodec)) * 31) + Offset.WakelockPlusApi(this.ToggleMessage)) * 31) + Offset.WakelockPlusApi(this.WakelockPlusApiCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + Float.floatToIntBits(this.WakelockPlusApi)) * 31) + PointerType.FlutterError(this.ToggleMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + Offset.WakelockPlusApi(this.Messages_gKt)) * 31) + Offset.WakelockPlusApi(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final long getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final long getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final float getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final long getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final long getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final List<HistoricalChange> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) p0;
        return PointerId.ColorUtils(this.IsEnabledMessage, pointerInputEventData.IsEnabledMessage) && this.WakelockPlusApiCodec == pointerInputEventData.WakelockPlusApiCodec && Offset.FlutterError(this.ToggleMessage, pointerInputEventData.ToggleMessage) && Offset.FlutterError(this.WakelockPlusApiCompanion, pointerInputEventData.WakelockPlusApiCompanion) && this.FlutterError == pointerInputEventData.FlutterError && Float.compare(this.WakelockPlusApi, pointerInputEventData.WakelockPlusApi) == 0 && PointerType.ColorUtils(this.ToggleMessageCompanion, pointerInputEventData.ToggleMessageCompanion) && this.ColorUtils == pointerInputEventData.ColorUtils && Intrinsics.areEqual(this.IsEnabledMessageCompanion, pointerInputEventData.IsEnabledMessageCompanion) && Offset.FlutterError(this.Messages_gKt, pointerInputEventData.Messages_gKt) && Offset.FlutterError(this.ColorUtilsCompanion, pointerInputEventData.ColorUtilsCompanion);
    }

    public /* synthetic */ PointerInputEventData(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List list, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, z, f, i, z2, list, j5, j6);
    }
}
