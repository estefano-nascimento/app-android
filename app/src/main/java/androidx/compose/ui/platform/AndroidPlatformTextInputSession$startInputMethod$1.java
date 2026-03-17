package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "startInputMethod", ColorUtilsCompanion = "AndroidPlatformTextInputSession.android.kt", FlutterError = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", IsEnabledMessage = {}, IsEnabledMessageCompanion = {69}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AndroidPlatformTextInputSession$startInputMethod$1 extends ContinuationImpl {
    int ColorUtils;
    final /* synthetic */ AndroidPlatformTextInputSession FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessageCompanion(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidPlatformTextInputSession$startInputMethod$1(AndroidPlatformTextInputSession androidPlatformTextInputSession, Continuation<? super AndroidPlatformTextInputSession$startInputMethod$1> continuation) {
        super(continuation);
        this.FlutterError = androidPlatformTextInputSession;
    }
}
