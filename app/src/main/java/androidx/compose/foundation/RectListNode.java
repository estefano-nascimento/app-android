package androidx.compose.foundation;

import android.graphics.Rect;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\f\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&¢\u0006\u0004\b\f\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R$\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0017@\u0017X\u0096\f¢\u0006\u0006\n\u0004\b\f\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/RectListNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroid/graphics/Rect;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/collection/MutableVector;", "", "ToggleMessage", "()V", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "ColorUtilsCompanion", "(Landroid/graphics/Rect;)V", "(Landroidx/compose/runtime/collection/MutableVector;)V", "Landroid/graphics/Rect;", "ColorUtils", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class RectListNode extends Modifier.Node implements GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Rect ColorUtils;
    Function1<? super LayoutCoordinates, androidx.compose.ui.geometry.Rect> IsEnabledMessageCompanion;

    public abstract MutableVector<Rect> IsEnabledMessageCompanion();

    public abstract void IsEnabledMessageCompanion(MutableVector<Rect> p0);

    public RectListNode(Function1<? super LayoutCoordinates, androidx.compose.ui.geometry.Rect> function1) {
        this.IsEnabledMessageCompanion = function1;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void ToggleMessage() {
        super.ToggleMessage();
        ColorUtilsCompanion((Rect) null);
    }

    private final void ColorUtilsCompanion(Rect p0) {
        int iIsEnabledMessage;
        MutableVector<Rect> mutableVectorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        Rect rect = this.ColorUtils;
        if (rect != null && (iIsEnabledMessage = mutableVectorIsEnabledMessageCompanion.IsEnabledMessage(rect)) >= 0) {
            mutableVectorIsEnabledMessageCompanion.IsEnabledMessage(iIsEnabledMessage);
        }
        if (p0 != null && !p0.isEmpty()) {
            mutableVectorIsEnabledMessageCompanion.FlutterError(p0);
        }
        IsEnabledMessageCompanion(mutableVectorIsEnabledMessageCompanion);
        this.ColorUtils = p0;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void IsEnabledMessage(LayoutCoordinates p0) {
        Rect rect;
        Function1<? super LayoutCoordinates, androidx.compose.ui.geometry.Rect> function1 = this.IsEnabledMessageCompanion;
        if (function1 == null) {
            androidx.compose.ui.geometry.Rect rectColorUtils = LayoutCoordinatesKt.ColorUtils(p0);
            rect = new Rect(MathKt.roundToInt(rectColorUtils.getColorUtils()), MathKt.roundToInt(rectColorUtils.getFlutterError()), MathKt.roundToInt(rectColorUtils.getIsEnabledMessageCompanion()), MathKt.roundToInt(rectColorUtils.getIsEnabledMessage()));
        } else {
            Intrinsics.checkNotNull(function1);
            androidx.compose.ui.geometry.Rect rectInvoke = function1.invoke(p0);
            LayoutCoordinates layoutCoordinatesIsEnabledMessage = LayoutCoordinatesKt.IsEnabledMessage(p0);
            long jIsEnabledMessage = layoutCoordinatesIsEnabledMessage.IsEnabledMessage(p0, OffsetKt.ColorUtils(rectInvoke.ColorUtils, rectInvoke.FlutterError));
            long jIsEnabledMessage2 = layoutCoordinatesIsEnabledMessage.IsEnabledMessage(p0, OffsetKt.ColorUtils(rectInvoke.IsEnabledMessageCompanion, rectInvoke.FlutterError));
            long jIsEnabledMessage3 = layoutCoordinatesIsEnabledMessage.IsEnabledMessage(p0, OffsetKt.ColorUtils(rectInvoke.ColorUtils, rectInvoke.IsEnabledMessage));
            long jIsEnabledMessage4 = layoutCoordinatesIsEnabledMessage.IsEnabledMessage(p0, OffsetKt.ColorUtils(rectInvoke.IsEnabledMessageCompanion, rectInvoke.IsEnabledMessage));
            rect = new Rect(MathKt.roundToInt(ComparisonsKt.minOf(Offset.ToggleMessage(jIsEnabledMessage), Offset.ToggleMessage(jIsEnabledMessage2), Offset.ToggleMessage(jIsEnabledMessage3), Offset.ToggleMessage(jIsEnabledMessage4))), MathKt.roundToInt(ComparisonsKt.minOf(Offset.Messages_gKt(jIsEnabledMessage), Offset.Messages_gKt(jIsEnabledMessage2), Offset.Messages_gKt(jIsEnabledMessage3), Offset.Messages_gKt(jIsEnabledMessage4))), MathKt.roundToInt(ComparisonsKt.maxOf(Offset.ToggleMessage(jIsEnabledMessage), Offset.ToggleMessage(jIsEnabledMessage2), Offset.ToggleMessage(jIsEnabledMessage3), Offset.ToggleMessage(jIsEnabledMessage4))), MathKt.roundToInt(ComparisonsKt.maxOf(Offset.Messages_gKt(jIsEnabledMessage), Offset.Messages_gKt(jIsEnabledMessage2), Offset.Messages_gKt(jIsEnabledMessage3), Offset.Messages_gKt(jIsEnabledMessage4))));
        }
        ColorUtilsCompanion(rect);
    }
}
