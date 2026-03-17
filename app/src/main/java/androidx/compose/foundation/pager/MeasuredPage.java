package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u0015\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010\u0019\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b\u0019\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010$R\u001a\u0010'\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010#\u001a\u00020\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR$\u0010 \u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0017@RX\u0097\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010\u001b\u001a\u00020,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b'\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0014\u0010%\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010$R\u001a\u00101\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0016\u00100\u001a\u0004\u0018\u00010\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00102\u001a\u00020\b8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b/\u00104\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/pager/MeasuredPage;", "Landroidx/compose/foundation/pager/PageInfo;", "", "p0", "p1", "", "Landroidx/compose/ui/layout/Placeable;", "p2", "Landroidx/compose/ui/unit/IntOffset;", "p3", "", "p4", "Landroidx/compose/foundation/gestures/Orientation;", "p5", "Landroidx/compose/ui/Alignment$Horizontal;", "p6", "Landroidx/compose/ui/Alignment$Vertical;", "p7", "Landroidx/compose/ui/unit/LayoutDirection;", "p8", "", "p9", "<init>", "(IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "IsEnabledMessage", "(III)V", "ToggleMessageCompanion", "I", "FlutterError", "()I", "ColorUtilsCompanion", "Messages_gKt", "Landroidx/compose/ui/Alignment$Horizontal;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Z", "WakelockPlusApiCodec", "Ljava/lang/Object;", "ColorUtils", "()Ljava/lang/Object;", "ArtificialStackFrames", "Landroidx/compose/ui/unit/LayoutDirection;", "ToggleMessage", "", "[I", "Ljava/util/List;", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/Alignment$Vertical;", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MeasuredPage implements PageInfo {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final LayoutDirection WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final int[] ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final List<Placeable> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Alignment.Horizontal IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final long WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Object ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Alignment.Vertical WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Multi-variable type inference failed */
    private MeasuredPage(int i, int i2, List<? extends Placeable> list, long j, Object obj, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z) {
        int i3;
        this.IsEnabledMessage = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
        this.WakelockPlusApi = list;
        this.WakelockPlusApiCompanioncodec2 = j;
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion = horizontal;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = vertical;
        this.WakelockPlusApiCompanion = layoutDirection;
        this.WakelockPlusApiCodec = z;
        this.FlutterError = orientation == Orientation.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Placeable placeable = (Placeable) list.get(i4);
            if (!this.FlutterError) {
                i3 = placeable.IsEnabledMessage;
            } else {
                i3 = placeable.Messages_gKt;
            }
            iMax = Math.max(iMax, i3);
        }
        this.ColorUtilsCompanion = iMax;
        this.ToggleMessageCompanion = new int[this.WakelockPlusApi.size() * 2];
        this.ToggleMessage = Integer.MIN_VALUE;
    }

    public final void IsEnabledMessage(int p0, int p1, int p2) {
        int i;
        this.Messages_gKt = p0;
        this.ToggleMessage = this.FlutterError ? p2 : p1;
        List<Placeable> list = this.WakelockPlusApi;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Placeable placeable = list.get(i2);
            int i3 = i2 * 2;
            if (this.FlutterError) {
                int[] iArr = this.ToggleMessageCompanion;
                Alignment.Horizontal horizontal = this.IsEnabledMessageCompanion;
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalAlignment".toString());
                }
                iArr[i3] = horizontal.IsEnabledMessage(placeable.Messages_gKt, p1, this.WakelockPlusApiCompanion);
                this.ToggleMessageCompanion[i3 + 1] = p0;
                i = placeable.IsEnabledMessage;
            } else {
                int[] iArr2 = this.ToggleMessageCompanion;
                iArr2[i3] = p0;
                Alignment.Vertical vertical = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalAlignment".toString());
                }
                iArr2[i3 + 1] = vertical.FlutterError(placeable.IsEnabledMessage, p2);
                i = placeable.Messages_gKt;
            }
            p0 += i;
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Object getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.foundation.pager.PageInfo
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ MeasuredPage(int i, int i2, List list, long j, Object obj, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, list, j, obj, orientation, horizontal, vertical, layoutDirection, z);
    }
}
