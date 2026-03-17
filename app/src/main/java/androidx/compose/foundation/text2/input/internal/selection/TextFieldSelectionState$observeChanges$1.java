package androidx.compose.foundation.text2.input.internal.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "observeChanges", ColorUtilsCompanion = "TextFieldSelectionState.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {393}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class TextFieldSelectionState$observeChanges$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    final /* synthetic */ TextFieldSelectionState IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.ColorUtils(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionState$observeChanges$1(TextFieldSelectionState textFieldSelectionState, Continuation<? super TextFieldSelectionState$observeChanges$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = textFieldSelectionState;
    }
}
