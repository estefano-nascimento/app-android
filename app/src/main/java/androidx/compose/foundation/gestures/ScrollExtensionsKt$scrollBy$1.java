package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "scrollBy", ColorUtilsCompanion = "ScrollExtensions.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollExtensionsKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {61}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"consumed"})
final class ScrollExtensionsKt$scrollBy$1 extends ContinuationImpl {
    Object FlutterError;
    int IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return ScrollExtensionsKt.ColorUtilsCompanion(null, 0.0f, this);
    }

    ScrollExtensionsKt$scrollBy$1(Continuation<? super ScrollExtensionsKt$scrollBy$1> continuation) {
        super(continuation);
    }
}
