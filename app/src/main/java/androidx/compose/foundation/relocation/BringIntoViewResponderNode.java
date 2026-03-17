package androidx.compose.foundation.relocation;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\f\u001a\u00020\u000e8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u00020\u00038\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;", "Landroidx/compose/foundation/relocation/BringIntoViewChildNode;", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;", "p0", "<init>", "(Landroidx/compose/foundation/relocation/BringIntoViewResponder;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Rect;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "ColorUtilsCompanion", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "IsEnabledMessage", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "ColorUtils", "Landroidx/compose/foundation/relocation/BringIntoViewResponder;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewResponderNode extends BringIntoViewChildNode implements BringIntoViewParent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    BringIntoViewResponder IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ModifierLocalMap IsEnabledMessageCompanion = ModifierLocalModifierNodeKt.IsEnabledMessageCompanion(TuplesKt.to(BringIntoViewKt.FlutterError(), this));

    public BringIntoViewResponderNode(BringIntoViewResponder bringIntoViewResponder) {
        this.IsEnabledMessage = bringIntoViewResponder;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewParent
    public final Object IsEnabledMessageCompanion(final LayoutCoordinates layoutCoordinates, final Function0<Rect> function0, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new BringIntoViewResponderNode$bringChildIntoView$2(this, layoutCoordinates, function0, new Function0<Rect>() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$parentRect$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                Rect rectIsEnabledMessageCompanion = BringIntoViewResponderNode.IsEnabledMessageCompanion(this.ColorUtils, layoutCoordinates, function0);
                if (rectIsEnabledMessageCompanion != null) {
                    return this.ColorUtils.IsEnabledMessage.ColorUtilsCompanion(rectIsEnabledMessageCompanion);
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public static final /* synthetic */ Rect IsEnabledMessageCompanion(BringIntoViewResponderNode bringIntoViewResponderNode, LayoutCoordinates layoutCoordinates, Function0 function0) {
        Rect rect;
        LayoutCoordinates layoutCoordinates2 = ((BringIntoViewChildNode) bringIntoViewResponderNode).FlutterError;
        if (layoutCoordinates2 == null || !layoutCoordinates2.Messages_gKt()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 == null) {
            return null;
        }
        if (!layoutCoordinates.Messages_gKt()) {
            layoutCoordinates = null;
        }
        if (layoutCoordinates == null || (rect = (Rect) function0.invoke()) == null) {
            return null;
        }
        return BringIntoViewResponderKt.ColorUtilsCompanion(layoutCoordinates2, layoutCoordinates, rect);
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewChildNode, androidx.compose.ui.modifier.ModifierLocalModifierNode
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ModifierLocalMap getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
