package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJB\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00118\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u000f\u001a\u00020\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/ClickableNode;", "Landroidx/compose/foundation/AbstractClickableNode;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "p0", "", "p1", "", "p2", "Landroidx/compose/ui/semantics/Role;", "p3", "Lkotlin/Function0;", "", "p4", "<init>", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "ColorUtilsCompanion", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/ClickablePointerInputNode;", "Landroidx/compose/foundation/ClickablePointerInputNode;", "WakelockPlusApiCompanioncodec2", "()Landroidx/compose/foundation/ClickablePointerInputNode;", "FlutterError", "Landroidx/compose/foundation/ClickableSemanticsNode;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/ClickableSemanticsNode;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Landroidx/compose/foundation/ClickableSemanticsNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClickableNode extends AbstractClickableNode {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ClickablePointerInputNode FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ClickableSemanticsNode ColorUtilsCompanion;

    private ClickableNode(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0<Unit> function0) {
        super(mutableInteractionSource, z, str, role, function0, null);
        this.ColorUtilsCompanion = (ClickableSemanticsNode) ColorUtils(new ClickableSemanticsNode(z, str, role, function0, null, null, null));
        this.FlutterError = (ClickablePointerInputNode) ColorUtils(new ClickablePointerInputNode(z, mutableInteractionSource, function0, getColorUtilsCompanion()));
    }

    public final void ColorUtilsCompanion(MutableInteractionSource p0, boolean p1, String p2, Role p3, Function0<Unit> p4) {
        FlutterError(p0, p1, p2, p3, p4);
        getColorUtilsCompanion().ColorUtils(p1, p2, p3, p4, null, null);
        IsEnabledMessage().IsEnabledMessageCompanion(p1, p0, p4);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final ClickableSemanticsNode getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter and merged with bridge method [inline-methods] */
    public final ClickablePointerInputNode IsEnabledMessage() {
        return this.FlutterError;
    }

    public /* synthetic */ ClickableNode(MutableInteractionSource mutableInteractionSource, boolean z, String str, Role role, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(mutableInteractionSource, z, str, role, function0);
    }
}
