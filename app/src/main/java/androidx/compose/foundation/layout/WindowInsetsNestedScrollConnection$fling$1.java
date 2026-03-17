package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "fling-huYlsQE", ColorUtilsCompanion = "WindowInsetsConnection.android.kt", FlutterError = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 2, 2}, IsEnabledMessageCompanion = {320, 346, 371}, ToggleMessage = {"L$0", "J$0", "F$0", "L$0", "L$1", "J$0", "L$0", "J$0"}, ToggleMessageCompanion = {"this", "available", "flingAmount", "this", "endVelocity", "available", "this", "available"})
final class WindowInsetsNestedScrollConnection$fling$1 extends ContinuationImpl {
    Object ColorUtils;
    long ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    float IsEnabledMessageCompanion;
    /* synthetic */ Object Messages_gKt;
    final /* synthetic */ WindowInsetsNestedScrollConnection ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.Messages_gKt = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion(0L, 0.0f, false, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$1(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Continuation<? super WindowInsetsNestedScrollConnection$fling$1> continuation) {
        super(continuation);
        this.ToggleMessageCompanion = windowInsetsNestedScrollConnection;
    }
}
