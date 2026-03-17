package androidx.compose.ui.node;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\tJ=\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0019\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u0013H\u0004ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u000b\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u000b\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u001a\u0010\n\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u001c\u0010\u0017R\u0018\u0010\f\u001a\u0004\u0018\u00010\u001d8\u0002@CX\u0082\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00070 8\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010\n\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010*R\u0014\u0010\u001e\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010*R\u0014\u0010(\u001a\u00020+8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u0010#\u001a\u00020+8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010-R\u0014\u0010\u0018\u001a\u00020/8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u00100R\u0014\u0010\u001a\u001a\u0002018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u00102R\u001a\u00105\u001a\u0002038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u00104\u001a\u0004\b5\u00106R\u0014\u00109\u001a\u00020\u001d8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R$\u0010:\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u0007\u0018\u00010 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0016\u0010=\u001a\u0004\u0018\u00010;8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010<R\u001f\u0010>\u001a\u00020\r8\u0017@\u0017X\u0097\fø\u0001\u0001¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/node/LookaheadDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/node/NodeCoordinator;", "p0", "<init>", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "", "ColorUtilsCompanion", "(I)I", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/IntOffset;", "", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "p2", "FlutterError", "(JFLkotlin/jvm/functions/Function1;)V", "()V", "WakelockPlusApi", "(J)V", "ToggleMessage", "(Landroidx/compose/ui/node/LookaheadDelegate;)J", "ICustomTabsService", "Landroidx/compose/ui/layout/MeasureResult;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/layout/MeasureResult;", "", "Landroidx/compose/ui/layout/AlignmentLine;", "Ljava/util/Map;", "ToggleMessageCompanion", "()Ljava/util/Map;", "_BOUNDARY", "()Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "Landroidx/compose/ui/node/NodeCoordinator;", "Messages_gKt", "()Landroidx/compose/ui/node/NodeCoordinator;", "()F", "", "ICustomTabsCallback", "()Z", "q_", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "CoroutineDebuggingKt", "()Landroidx/compose/ui/layout/MeasureResult;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "", "()Ljava/lang/Object;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "J", "ICustomTabsCallbackStubProxy", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LookaheadDelegate extends LookaheadCapablePlaceable implements Measurable {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Map<AlignmentLine, Integer> ArtificialStackFrames;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final LookaheadLayoutCoordinates WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final NodeCoordinator ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final Map<AlignmentLine, Integer> IsEnabledMessage;
    public long WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    MeasureResult IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean q_() {
        return true;
    }

    public LookaheadDelegate(NodeCoordinator nodeCoordinator) {
        this.ColorUtils = nodeCoordinator;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this.WakelockPlusApiCodec = IntOffset.Companion.FlutterError();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new LookaheadLayoutCoordinates(this);
        this.IsEnabledMessage = new LinkedHashMap();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final MeasureResult CoroutineDebuggingKt() {
        MeasureResult measureResult = this.IsEnabledMessageCompanion;
        if (measureResult != null) {
            return measureResult;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public LayoutDirection getColorUtilsCompanion() {
        return this.ColorUtils.getColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public float getColorUtilsCompanion() {
        return this.ColorUtils.getColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public float getIsEnabledMessage() {
        return this.ColorUtils.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.MeasureScopeWithLayoutNode
    /* JADX INFO: renamed from: WakelockPlusApi */
    public LayoutNode getIEngagementSignalsCallback() {
        return this.ColorUtils.getIEngagementSignalsCallback();
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final void FlutterError(long p0, float p1, Function1<? super GraphicsLayerScope, Unit> p2) {
        WakelockPlusApi(p0);
        if (this.ColorUtilsCompanion) {
            return;
        }
        IsEnabledMessage();
    }

    public final void ToggleMessage(long p0) {
        long jT_ = getColorUtils();
        WakelockPlusApi(IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(p0) + IntOffset.ColorUtilsCompanion(jT_), IntOffset.ToggleMessageCompanion(p0) + IntOffset.ToggleMessageCompanion(jT_)));
    }

    protected void IsEnabledMessage() {
        MeasureResult measureResult = this.IsEnabledMessageCompanion;
        if (measureResult == null) {
            throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
        }
        measureResult.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.IntrinsicMeasurable
    /* JADX INFO: renamed from: FlutterError */
    public final Object getICustomTabsServiceDefault() {
        return this.ColorUtils.getICustomTabsServiceDefault();
    }

    public final long ColorUtils(LookaheadDelegate p0) {
        IntOffset.Companion companion = IntOffset.INSTANCE;
        long jFlutterError = IntOffset.Companion.FlutterError();
        LookaheadDelegate flutterError = this;
        while (!Intrinsics.areEqual(flutterError, p0)) {
            long j = flutterError.WakelockPlusApiCodec;
            jFlutterError = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jFlutterError) + IntOffset.ColorUtilsCompanion(j), IntOffset.ToggleMessageCompanion(jFlutterError) + IntOffset.ToggleMessageCompanion(j));
            NodeCoordinator nodeCoordinator = flutterError.ColorUtils.WakelockPlusApiCodec;
            Intrinsics.checkNotNull(nodeCoordinator);
            flutterError = nodeCoordinator.getFlutterError();
            Intrinsics.checkNotNull(flutterError);
        }
        return jFlutterError;
    }

    public static final /* synthetic */ void IsEnabledMessage(LookaheadDelegate lookaheadDelegate, MeasureResult measureResult) {
        Unit unit;
        Map<AlignmentLine, Integer> map;
        if (measureResult != null) {
            lookaheadDelegate.WakelockPlusApiCompanion(IntSizeKt.FlutterError(measureResult.getIsEnabledMessageCompanion(), measureResult.getFlutterError()));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            IntSize.Companion companion = IntSize.INSTANCE;
            lookaheadDelegate.WakelockPlusApiCompanion(IntSize.Companion.IsEnabledMessage());
        }
        if (!Intrinsics.areEqual(lookaheadDelegate.IsEnabledMessageCompanion, measureResult) && measureResult != null && ((((map = lookaheadDelegate.ArtificialStackFrames) != null && !map.isEmpty()) || (!measureResult.Messages_gKt().isEmpty())) && !Intrinsics.areEqual(measureResult.Messages_gKt(), lookaheadDelegate.ArtificialStackFrames))) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = lookaheadDelegate.ColorUtils.getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCodec;
            Intrinsics.checkNotNull(lookaheadPassDelegate);
            lookaheadPassDelegate.getColorUtilsCompanion().IsEnabledMessage();
            LinkedHashMap linkedHashMap = lookaheadDelegate.ArtificialStackFrames;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                lookaheadDelegate.ArtificialStackFrames = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(measureResult.Messages_gKt());
        }
        lookaheadDelegate.IsEnabledMessageCompanion = measureResult;
    }

    private final void WakelockPlusApi(long p0) {
        if (IntOffset.IsEnabledMessageCompanion(this.WakelockPlusApiCodec, p0)) {
            return;
        }
        this.WakelockPlusApiCodec = p0;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = getIEngagementSignalsCallback().getICustomTabsCallback().WakelockPlusApiCodec;
        if (lookaheadPassDelegate != null) {
            lookaheadPassDelegate.WakelockPlusApiCodec();
        }
        IsEnabledMessageCompanion(this.ColorUtils);
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final LookaheadCapablePlaceable _BOUNDARY() {
        NodeCoordinator nodeCoordinator = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        return nodeCoordinator != null ? nodeCoordinator.getFlutterError() : null;
    }

    public int ColorUtilsCompanion(int p0) {
        NodeCoordinator nodeCoordinator = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        return flutterError.ColorUtilsCompanion(p0);
    }

    public int ColorUtils(int p0) {
        NodeCoordinator nodeCoordinator = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        return flutterError.ColorUtils(p0);
    }

    public int IsEnabledMessage(int p0) {
        NodeCoordinator nodeCoordinator = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        return flutterError.IsEnabledMessage(p0);
    }

    public int IsEnabledMessageCompanion(int p0) {
        NodeCoordinator nodeCoordinator = this.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Intrinsics.checkNotNull(nodeCoordinator);
        LookaheadDelegate flutterError = nodeCoordinator.getFlutterError();
        Intrinsics.checkNotNull(flutterError);
        return flutterError.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final void ICustomTabsService() {
        WakelockPlusApi(this.WakelockPlusApiCodec);
        if (this.ColorUtilsCompanion) {
            return;
        }
        IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from getter */
    public final long getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final LookaheadLayoutCoordinates getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    @Override // androidx.compose.ui.node.LookaheadCapablePlaceable
    public final boolean ICustomTabsCallback() {
        return this.IsEnabledMessageCompanion != null;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final NodeCoordinator getColorUtils() {
        return this.ColorUtils;
    }

    protected final Map<AlignmentLine, Integer> ToggleMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
