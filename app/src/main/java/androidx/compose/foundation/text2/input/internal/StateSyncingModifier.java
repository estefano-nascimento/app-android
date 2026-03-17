package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StateSyncingModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text2/input/internal/StateSyncingModifierNode;", "Landroidx/compose/foundation/text2/input/TextFieldState;", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "p1", "Lkotlin/Function1;", "", "p2", "", "p3", "<init>", "(Landroidx/compose/foundation/text2/input/TextFieldState;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "Landroidx/compose/foundation/text2/input/TextFieldState;", "ColorUtils", "Landroidx/compose/ui/text/input/TextFieldValue;", "FlutterError", "ColorUtilsCompanion", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateSyncingModifier extends ModifierNodeElement<StateSyncingModifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextFieldValue FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion = false;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextFieldState ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<TextFieldValue, Unit> IsEnabledMessage;

    public final boolean equals(Object p0) {
        return false;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        StateSyncingModifierNode stateSyncingModifierNode = (StateSyncingModifierNode) node;
        TextFieldValue textFieldValue = this.FlutterError;
        stateSyncingModifierNode.ColorUtilsCompanion = this.IsEnabledMessage;
        if (stateSyncingModifierNode.FlutterError) {
            stateSyncingModifierNode.IsEnabledMessage = textFieldValue;
        } else {
            stateSyncingModifierNode.FlutterError(textFieldValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StateSyncingModifier(TextFieldState textFieldState, TextFieldValue textFieldValue, Function1<? super TextFieldValue, Unit> function1, boolean z) {
        this.ColorUtils = textFieldState;
        this.FlutterError = textFieldValue;
        this.IsEnabledMessage = function1;
    }

    public final int hashCode() {
        return this.ColorUtils.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new StateSyncingModifierNode(this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
    }
}
