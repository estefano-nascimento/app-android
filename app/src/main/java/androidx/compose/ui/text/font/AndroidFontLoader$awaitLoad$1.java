package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitLoad", ColorUtilsCompanion = "AndroidFontLoader.android.kt", FlutterError = "androidx.compose.ui.text.font.AndroidFontLoader", IsEnabledMessage = {1, 1}, IsEnabledMessageCompanion = {57, 58}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "font"})
final class AndroidFontLoader$awaitLoad$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ AndroidFontLoader FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.FlutterError(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidFontLoader$awaitLoad$1(AndroidFontLoader androidFontLoader, Continuation<? super AndroidFontLoader$awaitLoad$1> continuation) {
        super(continuation);
        this.FlutterError = androidFontLoader;
    }
}
