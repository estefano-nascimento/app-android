package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.input.ImeAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "Landroidx/compose/ui/text/input/ImeAction;", "p0", "", "ColorUtilsCompanion", "(I)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDecoratorModifierNode$keyboardActionScope$1 implements KeyboardActionScope {
    final /* synthetic */ TextFieldDecoratorModifierNode IsEnabledMessageCompanion;

    TextFieldDecoratorModifierNode$keyboardActionScope$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        this.IsEnabledMessageCompanion = textFieldDecoratorModifierNode;
    }

    @Override // androidx.compose.foundation.text.KeyboardActionScope
    public final void ColorUtilsCompanion(int p0) {
        ImeAction.Companion companion = ImeAction.INSTANCE;
        if (!ImeAction.FlutterError(p0, ImeAction.Companion.IsEnabledMessage())) {
            ImeAction.Companion companion2 = ImeAction.INSTANCE;
            if (!ImeAction.FlutterError(p0, ImeAction.Companion.WakelockPlusApiCompanion())) {
                ImeAction.Companion companion3 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(p0, ImeAction.Companion.ColorUtilsCompanion())) {
                    this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2().ColorUtils();
                    return;
                }
                ImeAction.Companion companion4 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(p0, ImeAction.Companion.IsEnabledMessageCompanion())) {
                    return;
                }
                ImeAction.Companion companion5 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(p0, ImeAction.Companion.Messages_gKt())) {
                    return;
                }
                ImeAction.Companion companion6 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(p0, ImeAction.Companion.ToggleMessage())) {
                    return;
                }
                ImeAction.Companion companion7 = ImeAction.INSTANCE;
                if (ImeAction.FlutterError(p0, ImeAction.Companion.FlutterError())) {
                    return;
                }
                ImeAction.Companion companion8 = ImeAction.INSTANCE;
                ImeAction.FlutterError(p0, ImeAction.Companion.ColorUtils());
                return;
            }
            FocusManager focusManager = (FocusManager) CompositionLocalConsumerModifierNodeKt.ColorUtils(this.IsEnabledMessageCompanion, CompositionLocalsKt.ColorUtilsCompanion());
            FocusDirection.Companion companion9 = FocusDirection.INSTANCE;
            focusManager.ColorUtilsCompanion(FocusDirection.Companion.WakelockPlusApi());
            return;
        }
        FocusManager focusManager2 = (FocusManager) CompositionLocalConsumerModifierNodeKt.ColorUtils(this.IsEnabledMessageCompanion, CompositionLocalsKt.ColorUtilsCompanion());
        FocusDirection.Companion companion10 = FocusDirection.INSTANCE;
        focusManager2.ColorUtilsCompanion(FocusDirection.Companion.ColorUtilsCompanion());
    }
}
