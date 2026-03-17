package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.foundation.MagnifierNode;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ/\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0015H\u0016¢\u0006\u0004\b\u0011\u0010\u0016J\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0017H\u0016¢\u0006\u0004\b\u0011\u0010\u0018R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R.\u0010\u0011\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020%8C@CX\u0082\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0011\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u0011\u0010)R\u0016\u0010,\u001a\u00020\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010*\u001a\u00020\u00038\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010/\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNodeImpl28;", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p1", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p2", "", "p3", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Z)V", "", "n_", "()V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "ToggleMessageCompanion", "IsEnabledMessage", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/animation/core/AnimationVector2D;", "ColorUtilsCompanion", "Landroidx/compose/animation/core/Animatable;", "ColorUtils", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "Z", "Landroidx/compose/foundation/MagnifierNode;", "FlutterError", "Landroidx/compose/foundation/MagnifierNode;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/runtime/MutableState;", "Messages_gKt", "()J", "(J)V", "ToggleMessage", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "WakelockPlusApiCompanion", "WakelockPlusApi", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldMagnifierNodeImpl28 extends TextFieldMagnifierNode implements CompositionLocalConsumerModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Job ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Animatable<Offset, AnimationVector2D> ColorUtils;
    private final MagnifierNode FlutterError;
    private boolean IsEnabledMessage;
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private TextFieldSelectionState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private TransformedTextFieldState ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private TextLayoutState Messages_gKt;

    public TextFieldMagnifierNodeImpl28(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, boolean z) {
        this.ToggleMessage = transformedTextFieldState;
        this.WakelockPlusApiCompanion = textFieldSelectionState;
        this.Messages_gKt = textLayoutState;
        this.IsEnabledMessage = z;
        IntSize.Companion companion = IntSize.INSTANCE;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntSize.IsEnabledMessage(IntSize.Companion.IsEnabledMessage()), null, 2, null);
        this.ColorUtils = new Animatable<>(Offset.ColorUtilsCompanion(TextFieldMagnifierKt.IsEnabledMessageCompanion(this.ToggleMessage, this.WakelockPlusApiCompanion, this.Messages_gKt, Messages_gKt())), SelectionMagnifierKt.IsEnabledMessageCompanion(), Offset.ColorUtilsCompanion(SelectionMagnifierKt.ColorUtilsCompanion()), null, 8, null);
        this.FlutterError = (MagnifierNode) ColorUtils(new MagnifierNode(new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Offset invoke(Density density) {
                return Offset.ColorUtilsCompanion(ColorUtilsCompanion(density));
            }

            public final long ColorUtilsCompanion(Density density) {
                return ((Offset) this.FlutterError.ColorUtils.ColorUtils.getIsEnabledMessage()).ColorUtils;
            }

            {
                super(1);
            }
        }, null, new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$2
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(DpSize dpSize) {
                ColorUtils(dpSize.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(long j) {
                TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.ColorUtilsCompanion;
                Density density = (Density) CompositionLocalConsumerModifierNodeKt.ColorUtils(textFieldMagnifierNodeImpl28, CompositionLocalsKt.IsEnabledMessage());
                textFieldMagnifierNodeImpl28.IsEnabledMessageCompanion(IntSizeKt.FlutterError(density.ColorUtils(DpSize.ColorUtils(j)), density.ColorUtils(DpSize.IsEnabledMessage(j))));
            }

            {
                super(1);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, null, 1002, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(long j) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(IntSize.IsEnabledMessage(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final long Messages_gKt() {
        return ((IntSize) this.IsEnabledMessageCompanion.getIsEnabledMessage()).ColorUtils;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        ToggleMessageCompanion();
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode
    public final void IsEnabledMessage(TransformedTextFieldState p0, TextFieldSelectionState p1, TextLayoutState p2, boolean p3) {
        TransformedTextFieldState transformedTextFieldState = this.ToggleMessage;
        TextFieldSelectionState textFieldSelectionState = this.WakelockPlusApiCompanion;
        TextLayoutState textLayoutState = this.Messages_gKt;
        boolean z = this.IsEnabledMessage;
        this.ToggleMessage = p0;
        this.WakelockPlusApiCompanion = p1;
        this.Messages_gKt = p2;
        this.IsEnabledMessage = p3;
        if (Intrinsics.areEqual(p0, transformedTextFieldState) && Intrinsics.areEqual(p1, textFieldSelectionState) && Intrinsics.areEqual(p2, textLayoutState) && p3 == z) {
            return;
        }
        ToggleMessageCompanion();
    }

    private final void ToggleMessageCompanion() {
        Job job = this.ColorUtilsCompanion;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
        this.ColorUtilsCompanion = null;
        if (this.IsEnabledMessage && Magnifier_androidKt.IsEnabledMessageCompanion()) {
            this.ColorUtilsCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, null, new TextFieldMagnifierNodeImpl28$restartAnimationJob$1(this, null), 3, null);
        }
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        contentDrawScope.FlutterError();
        this.FlutterError.IsEnabledMessageCompanion(contentDrawScope);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.layout.OnGloballyPositionedModifier
    public final void IsEnabledMessageCompanion(LayoutCoordinates p0) {
        this.FlutterError.IsEnabledMessage(p0);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.FlutterError.IsEnabledMessageCompanion(semanticsPropertyReceiver);
    }
}
