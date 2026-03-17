package androidx.compose.foundation.relocation;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bR\u0016\u0010\n\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;", "Landroidx/compose/foundation/relocation/BringIntoViewChildNode;", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "p0", "<init>", "(Landroidx/compose/foundation/relocation/BringIntoViewRequester;)V", "Landroidx/compose/ui/geometry/Rect;", "", "IsEnabledMessage", "(Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "()V", "n_", "ToggleMessage", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BringIntoViewRequesterNode extends BringIntoViewChildNode {
    BringIntoViewRequester IsEnabledMessageCompanion;

    public BringIntoViewRequesterNode(BringIntoViewRequester bringIntoViewRequester) {
        this.IsEnabledMessageCompanion = bringIntoViewRequester;
    }

    final void IsEnabledMessageCompanion() {
        BringIntoViewRequester bringIntoViewRequester = this.IsEnabledMessageCompanion;
        if (bringIntoViewRequester instanceof BringIntoViewRequesterImpl) {
            Intrinsics.checkNotNull(bringIntoViewRequester, "");
            MutableVector<BringIntoViewRequesterNode> mutableVectorFlutterError = ((BringIntoViewRequesterImpl) bringIntoViewRequester).FlutterError();
            int iIsEnabledMessage = mutableVectorFlutterError.IsEnabledMessage(this);
            if (iIsEnabledMessage >= 0) {
                mutableVectorFlutterError.IsEnabledMessage(iIsEnabledMessage);
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        IsEnabledMessageCompanion();
    }

    public final Object IsEnabledMessage(final Rect rect, Continuation<? super Unit> continuation) {
        BringIntoViewParent bringIntoViewParent = (BringIntoViewParent) ColorUtilsCompanion(BringIntoViewKt.FlutterError());
        if (bringIntoViewParent == null) {
            bringIntoViewParent = ((BringIntoViewChildNode) this).IsEnabledMessageCompanion;
        }
        LayoutCoordinates layoutCoordinates = ((BringIntoViewChildNode) this).FlutterError;
        if (layoutCoordinates == null || !layoutCoordinates.Messages_gKt()) {
            layoutCoordinates = null;
        }
        if (layoutCoordinates == null) {
            return Unit.INSTANCE;
        }
        Object objIsEnabledMessageCompanion = bringIntoViewParent.IsEnabledMessageCompanion(layoutCoordinates, new Function0<Rect>() { // from class: androidx.compose.foundation.relocation.BringIntoViewRequesterNode$bringIntoView$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                Rect rect2 = rect;
                if (rect2 != null) {
                    return rect2;
                }
                LayoutCoordinates layoutCoordinates2 = ((BringIntoViewChildNode) this).FlutterError;
                if (layoutCoordinates2 == null || !layoutCoordinates2.Messages_gKt()) {
                    layoutCoordinates2 = null;
                }
                if (layoutCoordinates2 != null) {
                    return SizeKt.FlutterError(IntSizeKt.IsEnabledMessageCompanion(layoutCoordinates2.ToggleMessageCompanion()));
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        }, continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        BringIntoViewRequester bringIntoViewRequester = this.IsEnabledMessageCompanion;
        IsEnabledMessageCompanion();
        if (bringIntoViewRequester instanceof BringIntoViewRequesterImpl) {
            ((BringIntoViewRequesterImpl) bringIntoViewRequester).FlutterError().FlutterError(this);
        }
        this.IsEnabledMessageCompanion = bringIntoViewRequester;
    }
}
