package androidx.compose.foundation.text2.input;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "forEachTextValue", ColorUtilsCompanion = "TextFieldState.kt", FlutterError = "androidx.compose.foundation.text2.input.TextFieldStateKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {566}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TextFieldStateKt$forEachTextValue$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return TextFieldStateKt.IsEnabledMessage(this);
    }

    TextFieldStateKt$forEachTextValue$1(Continuation<? super TextFieldStateKt$forEachTextValue$1> continuation) {
        super(continuation);
    }
}
