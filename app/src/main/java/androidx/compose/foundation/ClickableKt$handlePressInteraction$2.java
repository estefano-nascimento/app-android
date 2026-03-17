package androidx.compose.foundation;

import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Clickable.kt", FlutterError = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2", IsEnabledMessage = {0, 1, 2}, IsEnabledMessageCompanion = {StatusLine.HTTP_TEMP_REDIRECT, 309, 316, 317, 326}, ToggleMessage = {"L$0", "Z$0", "L$0"}, ToggleMessageCompanion = {"delayJob", FirebaseAnalytics.Param.SUCCESS, "release"})
final class ClickableKt$handlePressInteraction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableInteractionSource ColorUtils;
    final /* synthetic */ Function0<Boolean> ColorUtilsCompanion;
    final /* synthetic */ AbstractClickableNode.InteractionData FlutterError;
    final /* synthetic */ PressGestureScope IsEnabledMessage;
    final /* synthetic */ long IsEnabledMessageCompanion;
    int ToggleMessage;
    private /* synthetic */ Object ToggleMessageCompanion;
    boolean WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.ClickableKt$handlePressInteraction$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ClickableKt$handlePressInteraction$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClickableKt$handlePressInteraction$2 clickableKt$handlePressInteraction$2 = new ClickableKt$handlePressInteraction$2(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion, continuation);
        clickableKt$handlePressInteraction$2.ToggleMessageCompanion = obj;
        return clickableKt$handlePressInteraction$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClickableKt$handlePressInteraction$2(PressGestureScope pressGestureScope, long j, MutableInteractionSource mutableInteractionSource, AbstractClickableNode.InteractionData interactionData, Function0<Boolean> function0, Continuation<? super ClickableKt$handlePressInteraction$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = pressGestureScope;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = mutableInteractionSource;
        this.FlutterError = interactionData;
        this.ColorUtilsCompanion = function0;
    }
}
