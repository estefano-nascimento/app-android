package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "loadWithTimeoutOrNull$ui_text_release", ColorUtilsCompanion = "FontListFontFamilyTypefaceAdapter.kt", FlutterError = "androidx.compose.ui.text.font.AsyncFontListLoader", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {304}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$loadWithTimeoutOrNull"})
final class AsyncFontListLoader$loadWithTimeoutOrNull$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;
    final /* synthetic */ AsyncFontListLoader IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncFontListLoader$loadWithTimeoutOrNull$1(AsyncFontListLoader asyncFontListLoader, Continuation<? super AsyncFontListLoader$loadWithTimeoutOrNull$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = asyncFontListLoader;
    }
}
