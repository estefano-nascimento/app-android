package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000e\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010 \u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/StateSyncingModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/foundation/text2/input/TextFieldState;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/TextFieldValue;", "", "p1", "", "p2", "<init>", "(Landroidx/compose/foundation/text2/input/TextFieldState;Lkotlin/jvm/functions/Function1;Z)V", "ColorUtils", "(Z)V", "n_", "()V", "Landroidx/compose/ui/focus/FocusState;", "IsEnabledMessage", "(Landroidx/compose/ui/focus/FocusState;)V", "j_", "FlutterError", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "Z", "Landroidx/compose/ui/text/input/TextFieldValue;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "h_", "()Z", "Landroidx/compose/foundation/text2/input/TextFieldState;", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateSyncingModifierNode extends Modifier.Node implements ObserverModifierNode, FocusEventModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    TextFieldValue IsEnabledMessage;
    Function1<? super TextFieldValue, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextFieldState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanion;

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean h_() {
        return false;
    }

    public StateSyncingModifierNode(TextFieldState textFieldState, Function1<? super TextFieldValue, Unit> function1, boolean z) {
        this.IsEnabledMessageCompanion = textFieldState;
        this.ColorUtilsCompanion = function1;
        this.WakelockPlusApiCompanion = z;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void n_() {
        ColorUtils(false);
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void IsEnabledMessage(FocusState p0) {
        if (this.FlutterError && !p0.IsEnabledMessage()) {
            TextFieldValue textFieldValue = this.IsEnabledMessage;
            if (textFieldValue != null) {
                FlutterError(textFieldValue);
            }
            this.IsEnabledMessage = null;
        }
        this.FlutterError = p0.IsEnabledMessage();
    }

    private final void ColorUtils(boolean p0) {
        TextFieldCharSequence textFieldCharSequence;
        TextFieldCharSequence textFieldCharSequence2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ObserverModifierNodeKt.ColorUtils(this, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.StateSyncingModifierNode$observeTextState$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.foundation.text2.input.TextFieldCharSequence] */
            public final void IsEnabledMessage() {
                objectRef.element = this.IsEnabledMessageCompanion.FlutterError();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        if (p0) {
            TextFieldCharSequence textFieldCharSequence3 = null;
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textFieldCharSequence = null;
            } else {
                textFieldCharSequence = (TextFieldCharSequence) objectRef.element;
            }
            String string = textFieldCharSequence.toString();
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                textFieldCharSequence2 = null;
            } else {
                textFieldCharSequence2 = (TextFieldCharSequence) objectRef.element;
            }
            long colorUtilsCompanion = textFieldCharSequence2.getColorUtilsCompanion();
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                textFieldCharSequence3 = (TextFieldCharSequence) objectRef.element;
            }
            this.ColorUtilsCompanion.invoke(new TextFieldValue(string, colorUtilsCompanion, textFieldCharSequence3.getIsEnabledMessageCompanion(), (DefaultConstructorMarker) null));
        }
    }

    final void FlutterError(TextFieldValue p0) {
        TextFieldState textFieldState = this.IsEnabledMessageCompanion;
        TextFieldBuffer textFieldBufferColorUtils = TextFieldState.ColorUtils(textFieldState.FlutterError());
        textFieldBufferColorUtils.IsEnabledMessageCompanion(p0.ColorUtilsCompanion.getColorUtils());
        if (this.WakelockPlusApiCompanion) {
            textFieldBufferColorUtils.ColorUtils(p0.getIsEnabledMessage());
        }
        textFieldState.FlutterError(textFieldBufferColorUtils);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void j_() {
        ColorUtils(true);
    }
}
