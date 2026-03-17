package androidx.compose.ui.platform;

import android.view.DragEvent;
import android.view.View;
import androidx.collection.ArraySet;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropManager;
import androidx.compose.ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012>\u0010\f\u001a:\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0005\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u001c8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0014\u0010\u0017\u001a\u00020!8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"RL\u0010\u001d\u001a:\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u0005\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0005\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u000b0\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#"}, d2 = {"Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroid/view/View$OnDragListener;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "Lkotlin/Function3;", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "Lkotlin/ParameterName;", "Landroidx/compose/ui/geometry/Size;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "ColorUtilsCompanion", "(Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;)Z", "Landroid/view/View;", "Landroid/view/DragEvent;", "p1", "onDrag", "(Landroid/view/View;Landroid/view/DragEvent;)Z", "FlutterError", "(Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;)V", "Landroidx/collection/ArraySet;", "IsEnabledMessageCompanion", "Landroidx/collection/ArraySet;", "Landroidx/compose/ui/Modifier;", "IsEnabledMessage", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "ColorUtils", "Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Landroidx/compose/ui/draganddrop/DragAndDropNode;", "Lkotlin/jvm/functions/Function3;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DragAndDropModifierOnDragListener implements View.OnDragListener, DragAndDropManager {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function3<DragAndDropTransferData, Size, Function1<? super DrawScope, Unit>, Boolean> IsEnabledMessage;
    private final DragAndDropNode FlutterError = new DragAndDropNode(new Function1<DragAndDropEvent, DragAndDropTarget>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$rootDragAndDropNode$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final DragAndDropTarget invoke(DragAndDropEvent dragAndDropEvent) {
            return null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ArraySet<DragAndDropModifierNode> ColorUtilsCompanion = new ArraySet<>(0, 1, null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Modifier ColorUtils = new ModifierNodeElement<DragAndDropNode>() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object p0) {
            return p0 == this;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public final /* bridge */ /* synthetic */ Modifier.Node IsEnabledMessage() {
            return this.ColorUtilsCompanion.FlutterError;
        }

        public final int hashCode() {
            return this.ColorUtilsCompanion.FlutterError.hashCode();
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropModifierOnDragListener(Function3<? super DragAndDropTransferData, ? super Size, ? super Function1<? super DrawScope, Unit>, Boolean> function3) {
        this.IsEnabledMessage = function3;
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View p0, DragEvent p1) {
        DragAndDropEvent dragAndDropEvent = new DragAndDropEvent(p1);
        int action = p1.getAction();
        if (action == 1) {
            boolean zIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(dragAndDropEvent);
            for (DragAndDropModifierNode dragAndDropModifierNode : this.ColorUtilsCompanion) {
            }
            return zIsEnabledMessageCompanion;
        }
        if (action == 2) {
            this.FlutterError.FlutterError(dragAndDropEvent);
        } else {
            if (action == 3) {
                return this.FlutterError.ColorUtilsCompanion(dragAndDropEvent);
            }
            if (action == 4) {
                this.FlutterError.IsEnabledMessage(dragAndDropEvent);
            } else if (action == 6) {
                this.FlutterError.ColorUtils(dragAndDropEvent);
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public final void FlutterError(DragAndDropModifierNode p0) {
        this.ColorUtilsCompanion.add(p0);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public final boolean ColorUtilsCompanion(DragAndDropModifierNode p0) {
        return this.ColorUtilsCompanion.contains(p0);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final Modifier getColorUtils() {
        return this.ColorUtils;
    }
}
