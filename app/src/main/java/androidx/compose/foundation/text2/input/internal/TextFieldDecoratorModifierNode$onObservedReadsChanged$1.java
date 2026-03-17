package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldDecoratorModifierNode$onObservedReadsChanged$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TextFieldDecoratorModifierNode IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtils();
        return Unit.INSTANCE;
    }

    public final void ColorUtils() {
        TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.IsEnabledMessageCompanion;
        textFieldDecoratorModifierNode._CREATION = (WindowInfo) CompositionLocalConsumerModifierNodeKt.ColorUtils(textFieldDecoratorModifierNode, CompositionLocalsKt.WakelockPlusApiCompanionExternalSyntheticLambda0());
        TextFieldDecoratorModifierNode.FlutterError(this.IsEnabledMessageCompanion);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldDecoratorModifierNode$onObservedReadsChanged$1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        super(0);
        this.IsEnabledMessageCompanion = textFieldDecoratorModifierNode;
    }
}
