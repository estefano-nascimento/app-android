package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "load", ColorUtilsCompanion = "FontListFontFamilyTypefaceAdapter.kt", FlutterError = "androidx.compose.ui.text.font.AsyncFontListLoader", IsEnabledMessage = {0, 0, 0, 0, 1, 1, 1}, IsEnabledMessageCompanion = {272, 285}, ToggleMessage = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0"}, ToggleMessageCompanion = {"this", "$this$fastForEach$iv", "font", "index$iv", "this", "$this$fastForEach$iv", "index$iv"})
final class AsyncFontListLoader$load$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    final /* synthetic */ AsyncFontListLoader ToggleMessage;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.Messages_gKt |= Integer.MIN_VALUE;
        return this.ToggleMessage.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncFontListLoader$load$1(AsyncFontListLoader asyncFontListLoader, Continuation<? super AsyncFontListLoader$load$1> continuation) {
        super(continuation);
        this.ToggleMessage = asyncFontListLoader;
    }
}
