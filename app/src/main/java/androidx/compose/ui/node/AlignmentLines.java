package androidx.compose.ui.node;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\bJ\u001e\u0010\u000b\u001a\u00020\r*\u00020\f2\u0006\u0010\u0003\u001a\u00020\rH$ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH$¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\u0016\u0010\n\u001a\u00020\u00188\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u0011\u001a\u00020\u00188\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u00188AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u00188\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00188\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00188\u0000@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R$\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u001f*\u00020\f8%X¤\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010 \u0082\u0001\u0002\"#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/AlignmentLines;", "", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "p0", "<init>", "(Landroidx/compose/ui/node/AlignmentLinesOwner;)V", "", "IsEnabledMessage", "()V", "ColorUtils", "ColorUtilsCompanion", "FlutterError", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/geometry/Offset;", "(Landroidx/compose/ui/node/NodeCoordinator;J)J", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/layout/AlignmentLine;)I", "", "Ljava/util/Map;", "ToggleMessage", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", "Z", "WakelockPlusApi", "()Z", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "", "(Landroidx/compose/ui/node/NodeCoordinator;)Ljava/util/Map;", "ArtificialStackFrames", "Landroidx/compose/ui/node/LayoutNodeAlignmentLines;", "Landroidx/compose/ui/node/LookaheadAlignmentLines;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AlignmentLines {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    AlignmentLinesOwner WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Map<AlignmentLine, Integer> ColorUtils;
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final AlignmentLinesOwner IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    boolean ToggleMessage;

    protected abstract long FlutterError(NodeCoordinator nodeCoordinator, long j);

    protected abstract Map<AlignmentLine, Integer> FlutterError(NodeCoordinator nodeCoordinator);

    protected abstract int IsEnabledMessageCompanion(NodeCoordinator nodeCoordinator, AlignmentLine alignmentLine);

    private AlignmentLines(AlignmentLinesOwner alignmentLinesOwner) {
        this.IsEnabledMessage = alignmentLinesOwner;
        this.ColorUtilsCompanion = true;
        this.ColorUtils = new HashMap();
    }

    public final void ColorUtilsCompanion() {
        AlignmentLinesOwner alignmentLinesOwner;
        AlignmentLines colorUtilsCompanion;
        AlignmentLines colorUtilsCompanion2;
        if (WakelockPlusApi()) {
            alignmentLinesOwner = this.IsEnabledMessage;
        } else {
            AlignmentLinesOwner alignmentLinesOwnerColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
            if (alignmentLinesOwnerColorUtilsCompanion == null) {
                return;
            }
            alignmentLinesOwner = alignmentLinesOwnerColorUtilsCompanion.getColorUtilsCompanion().WakelockPlusApiCompanion;
            if (alignmentLinesOwner == null || !alignmentLinesOwner.getColorUtilsCompanion().WakelockPlusApi()) {
                AlignmentLinesOwner alignmentLinesOwner2 = this.WakelockPlusApiCompanion;
                if (alignmentLinesOwner2 == null || alignmentLinesOwner2.getColorUtilsCompanion().WakelockPlusApi()) {
                    return;
                }
                AlignmentLinesOwner alignmentLinesOwnerColorUtilsCompanion2 = alignmentLinesOwner2.ColorUtilsCompanion();
                if (alignmentLinesOwnerColorUtilsCompanion2 != null && (colorUtilsCompanion2 = alignmentLinesOwnerColorUtilsCompanion2.getColorUtilsCompanion()) != null) {
                    colorUtilsCompanion2.ColorUtilsCompanion();
                }
                AlignmentLinesOwner alignmentLinesOwnerColorUtilsCompanion3 = alignmentLinesOwner2.ColorUtilsCompanion();
                alignmentLinesOwner = (alignmentLinesOwnerColorUtilsCompanion3 == null || (colorUtilsCompanion = alignmentLinesOwnerColorUtilsCompanion3.getColorUtilsCompanion()) == null) ? null : colorUtilsCompanion.WakelockPlusApiCompanion;
            }
        }
        this.WakelockPlusApiCompanion = alignmentLinesOwner;
    }

    public final void ColorUtils() {
        this.ColorUtils.clear();
        this.IsEnabledMessage.ColorUtilsCompanion(new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.AlignmentLines$recalculate$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(AlignmentLinesOwner alignmentLinesOwner) {
                IsEnabledMessage(alignmentLinesOwner);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(AlignmentLinesOwner alignmentLinesOwner) {
                if (alignmentLinesOwner.getToggleMessage()) {
                    if (alignmentLinesOwner.getColorUtilsCompanion().ColorUtilsCompanion) {
                        alignmentLinesOwner.ToggleMessageCompanion();
                    }
                    Map map = alignmentLinesOwner.getColorUtilsCompanion().ColorUtils;
                    AlignmentLines alignmentLines = this.ColorUtils;
                    for (Map.Entry entry : map.entrySet()) {
                        AlignmentLines.FlutterError(alignmentLines, (AlignmentLine) entry.getKey(), ((Number) entry.getValue()).intValue(), alignmentLinesOwner.ColorUtils());
                    }
                    NodeCoordinator nodeCoordinator = alignmentLinesOwner.ColorUtils().WakelockPlusApiCodec;
                    Intrinsics.checkNotNull(nodeCoordinator);
                    while (!Intrinsics.areEqual(nodeCoordinator, this.ColorUtils.getIsEnabledMessage().ColorUtils())) {
                        Set<AlignmentLine> setKeySet = this.ColorUtils.FlutterError(nodeCoordinator).keySet();
                        AlignmentLines alignmentLines2 = this.ColorUtils;
                        for (AlignmentLine alignmentLine : setKeySet) {
                            AlignmentLines.FlutterError(alignmentLines2, alignmentLine, alignmentLines2.IsEnabledMessageCompanion(nodeCoordinator, alignmentLine), nodeCoordinator);
                        }
                        nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
                        Intrinsics.checkNotNull(nodeCoordinator);
                    }
                }
            }

            {
                super(1);
            }
        });
        this.ColorUtils.putAll(FlutterError(this.IsEnabledMessage.ColorUtils()));
        this.ColorUtilsCompanion = false;
    }

    public final void IsEnabledMessage() {
        AlignmentLines colorUtilsCompanion = this;
        while (true) {
            colorUtilsCompanion.ColorUtilsCompanion = true;
            AlignmentLinesOwner alignmentLinesOwnerColorUtilsCompanion = colorUtilsCompanion.IsEnabledMessage.ColorUtilsCompanion();
            if (alignmentLinesOwnerColorUtilsCompanion == null) {
                return;
            }
            if (colorUtilsCompanion.Messages_gKt) {
                alignmentLinesOwnerColorUtilsCompanion.WakelockPlusApiCompanion();
            } else if (colorUtilsCompanion.IsEnabledMessageCompanion || colorUtilsCompanion.ToggleMessageCompanion) {
                alignmentLinesOwnerColorUtilsCompanion.Messages_gKt();
            }
            if (colorUtilsCompanion.ToggleMessage) {
                colorUtilsCompanion.IsEnabledMessage.WakelockPlusApiCompanion();
            }
            if (colorUtilsCompanion.WakelockPlusApi) {
                colorUtilsCompanion.IsEnabledMessage.Messages_gKt();
            }
            colorUtilsCompanion = alignmentLinesOwnerColorUtilsCompanion.getColorUtilsCompanion();
        }
    }

    public static final /* synthetic */ void FlutterError(AlignmentLines alignmentLines, AlignmentLine alignmentLine, int i, NodeCoordinator nodeCoordinator) {
        int iRoundToInt;
        float f = i;
        long jColorUtils = OffsetKt.ColorUtils(f, f);
        while (true) {
            jColorUtils = alignmentLines.FlutterError(nodeCoordinator, jColorUtils);
            nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator);
            if (Intrinsics.areEqual(nodeCoordinator, alignmentLines.IsEnabledMessage.ColorUtils())) {
                break;
            } else if (alignmentLines.FlutterError(nodeCoordinator).containsKey(alignmentLine)) {
                float fIsEnabledMessageCompanion = alignmentLines.IsEnabledMessageCompanion(nodeCoordinator, alignmentLine);
                jColorUtils = OffsetKt.ColorUtils(fIsEnabledMessageCompanion, fIsEnabledMessageCompanion);
            }
        }
        if (alignmentLine instanceof HorizontalAlignmentLine) {
            iRoundToInt = MathKt.roundToInt(Offset.Messages_gKt(jColorUtils));
        } else {
            iRoundToInt = MathKt.roundToInt(Offset.ToggleMessage(jColorUtils));
        }
        Map<AlignmentLine, Integer> map = alignmentLines.ColorUtils;
        if (map.containsKey(alignmentLine)) {
            iRoundToInt = AlignmentLineKt.FlutterError(alignmentLine, ((Number) MapsKt.getValue(alignmentLines.ColorUtils, alignmentLine)).intValue(), iRoundToInt);
        }
        map.put(alignmentLine, Integer.valueOf(iRoundToInt));
    }

    public final void FlutterError() {
        this.ColorUtilsCompanion = true;
        this.Messages_gKt = false;
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessageCompanion = false;
        this.ToggleMessage = false;
        this.WakelockPlusApi = false;
        this.WakelockPlusApiCompanion = null;
    }

    private boolean WakelockPlusApi() {
        return this.Messages_gKt || this.IsEnabledMessageCompanion || this.ToggleMessage || this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final AlignmentLinesOwner getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public /* synthetic */ AlignmentLines(AlignmentLinesOwner alignmentLinesOwner, DefaultConstructorMarker defaultConstructorMarker) {
        this(alignmentLinesOwner);
    }
}
