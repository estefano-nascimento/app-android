package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p1", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p2", "", "p3", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Z)Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidTextFieldMagnifier_androidKt {
    public static final TextFieldMagnifierNode IsEnabledMessageCompanion(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, boolean z) {
        if (Magnifier_androidKt.IsEnabledMessageCompanion()) {
            return new TextFieldMagnifierNodeImpl28(transformedTextFieldState, textFieldSelectionState, textLayoutState, z);
        }
        return new TextFieldMagnifierNode() { // from class: androidx.compose.foundation.text2.input.internal.selection.AndroidTextFieldMagnifier_androidKt$textFieldMagnifierNode$1
            @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode
            public final void IsEnabledMessage(TransformedTextFieldState p0, TextFieldSelectionState p1, TextLayoutState p2, boolean p3) {
            }
        };
    }
}
