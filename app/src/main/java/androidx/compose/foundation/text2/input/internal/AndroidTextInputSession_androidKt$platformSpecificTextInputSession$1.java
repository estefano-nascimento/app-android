package androidx.compose.foundation.text2.input.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "platformSpecificTextInputSession", ColorUtilsCompanion = "AndroidTextInputSession.android.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {50}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtils;
    int FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtils = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return AndroidTextInputSession_androidKt.ColorUtils(null, null, null, null, this);
    }

    AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1(Continuation<? super AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1> continuation) {
        super(continuation);
    }
}
