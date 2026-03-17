package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateScrollBy", ColorUtilsCompanion = "ScrollExtensions.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollExtensionsKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {40}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"previousValue"})
final class ScrollExtensionsKt$animateScrollBy$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object FlutterError;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return ScrollExtensionsKt.IsEnabledMessage(null, 0.0f, null, this);
    }

    ScrollExtensionsKt$animateScrollBy$1(Continuation<? super ScrollExtensionsKt$animateScrollBy$1> continuation) {
        super(continuation);
    }
}
