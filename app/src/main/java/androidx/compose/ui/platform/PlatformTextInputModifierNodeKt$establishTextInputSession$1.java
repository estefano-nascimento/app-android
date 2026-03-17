package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "establishTextInputSession", ColorUtilsCompanion = "PlatformTextInputModifierNode.kt", FlutterError = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {101}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PlatformTextInputModifierNodeKt$establishTextInputSession$1 extends ContinuationImpl {
    int ColorUtils;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return PlatformTextInputModifierNodeKt.IsEnabledMessageCompanion(null, null, this);
    }

    PlatformTextInputModifierNodeKt$establishTextInputSession$1(Continuation<? super PlatformTextInputModifierNodeKt$establishTextInputSession$1> continuation) {
        super(continuation);
    }
}
