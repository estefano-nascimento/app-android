package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerType;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001Bw\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001d\u001a\u00020 2\u0006\u0010\u0003\u001a\u00020 8\u0006@BX\u0087\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010!\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0019\u0010&\u001a\u00020\u00068\u0001@\u0000X\u0081\fø\u0001\u0000¢\u0006\u0006\n\u0004\b&\u0010$R\u001d\u0010#\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b&\u0010%R\u001a\u0010*\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u001a\u0010-\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b#\u0010,R\u001d\u0010.\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b!\u0010%R\u001a\u0010'\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\b-\u0010)R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010$R\u001d\u00101\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b*\u0010%R\u001d\u00105\u001a\u00020\u00108\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b'\u00104R\u001a\u00100\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b/\u0010%\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "Landroidx/compose/ui/input/pointer/PointerId;", "p0", "", "p1", "Landroidx/compose/ui/geometry/Offset;", "p2", "", "p3", "", "p4", "p5", "p6", "p7", "p8", "Landroidx/compose/ui/input/pointer/PointerType;", "p9", "", "Landroidx/compose/ui/input/pointer/HistoricalChange;", "p10", "p11", "p12", "<init>", "(JJJZFJJZZILjava/util/List;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJJZFJJZZIJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/pointer/ConsumedData;", "ColorUtils", "Landroidx/compose/ui/input/pointer/ConsumedData;", "IsEnabledMessage", "J", "()J", "FlutterError", "WakelockPlusApi", "Z", "()Z", "ToggleMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "I", "()I", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PointerInputChange {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public ConsumedData ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public List<HistoricalChange> IsEnabledMessageCompanion;
    public long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessage;
    private final long Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final float ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanioncodec2;

    private PointerInputChange(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.ColorUtils = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j2;
        this.IsEnabledMessage = j3;
        this.ToggleMessageCompanion = z;
        this.ToggleMessage = f;
        this.Messages_gKt = j4;
        this.WakelockPlusApiCompanion = j5;
        this.WakelockPlusApi = z2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i;
        this.WakelockPlusApiCompanioncodec2 = j6;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.FlutterError = Offset.Companion.IsEnabledMessageCompanion();
        this.ColorUtilsCompanion = new ConsumedData(z3, z3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PointerInputChange(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int iIsEnabledMessageCompanion;
        long jIsEnabledMessageCompanion;
        if ((i2 & 512) != 0) {
            PointerType.Companion companion = PointerType.INSTANCE;
            iIsEnabledMessageCompanion = PointerType.Companion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessageCompanion = i;
        }
        if ((i2 & 1024) != 0) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
        } else {
            jIsEnabledMessageCompanion = j6;
        }
        this(j, j2, j3, z, f, j4, j5, z2, z3, iIsEnabledMessageCompanion, jIsEnabledMessageCompanion, null);
    }

    private PointerInputChange(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List<HistoricalChange> list, long j6, long j7) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6, null);
        this.IsEnabledMessageCompanion = list;
        this.FlutterError = j7;
    }

    public static /* synthetic */ PointerInputChange IsEnabledMessageCompanion(PointerInputChange pointerInputChange, long j, long j2, List list) {
        boolean z = false;
        PointerInputChange pointerInputChange2 = new PointerInputChange(pointerInputChange.ColorUtils, pointerInputChange.WakelockPlusApiCompanionExternalSyntheticLambda1, j, pointerInputChange.ToggleMessageCompanion, pointerInputChange.ToggleMessage, pointerInputChange.Messages_gKt, j2, pointerInputChange.WakelockPlusApi, z, pointerInputChange.WakelockPlusApiCompanionExternalSyntheticLambda0, list, pointerInputChange.WakelockPlusApiCompanioncodec2, pointerInputChange.FlutterError, null);
        pointerInputChange2.ColorUtilsCompanion = pointerInputChange.ColorUtilsCompanion;
        return pointerInputChange2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PointerInputChange(id=");
        sb.append((Object) PointerId.ColorUtils(this.ColorUtils));
        sb.append(", uptimeMillis=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", position=");
        sb.append((Object) Offset.ArtificialStackFrames(this.IsEnabledMessage));
        sb.append(", pressed=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", pressure=");
        sb.append(this.ToggleMessage);
        sb.append(", previousUptimeMillis=");
        sb.append(this.Messages_gKt);
        sb.append(", previousPosition=");
        sb.append((Object) Offset.ArtificialStackFrames(this.WakelockPlusApiCompanion));
        sb.append(", previousPressed=");
        sb.append(this.WakelockPlusApi);
        sb.append(", isConsumed=");
        sb.append(this.ColorUtilsCompanion.ColorUtils || this.ColorUtilsCompanion.IsEnabledMessageCompanion);
        sb.append(", type=");
        sb.append((Object) PointerType.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
        sb.append(", historical=");
        List<HistoricalChange> listEmptyList = this.IsEnabledMessageCompanion;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        sb.append(listEmptyList);
        sb.append(",scrollDelta=");
        sb.append((Object) Offset.ArtificialStackFrames(this.WakelockPlusApiCompanioncodec2));
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final long getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final long getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final boolean getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ PointerInputChange(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List list, long j6, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, (List<HistoricalChange>) list, j6, j7);
    }

    public /* synthetic */ PointerInputChange(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6);
    }
}
