package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowRecomposer.android.kt", FlutterError = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {115, 121}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$flow", "$this$flow"})
final class WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 extends SuspendLambda implements Function2<FlowCollector<? super Float>, Continuation<? super Unit>, Object> {
    final /* synthetic */ WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 ColorUtils;
    final /* synthetic */ Context ColorUtilsCompanion;
    final /* synthetic */ Channel<Unit> FlutterError;
    final /* synthetic */ Uri IsEnabledMessage;
    final /* synthetic */ ContentResolver IsEnabledMessageCompanion;
    private /* synthetic */ Object ToggleMessage;
    int WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060 A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {all -> 0x0091, blocks: (B:7:0x0016, B:16:0x0048, B:19:0x0058, B:21:0x0060, B:12:0x002a, B:15:0x0042), top: B:29:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0082 -> B:16:0x0048). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.WakelockPlusApi
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r7.WakelockPlusApiCompanion
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.ToggleMessage
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L91
            goto L48
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L22:
            java.lang.Object r1 = r7.WakelockPlusApiCompanion
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            java.lang.Object r4 = r7.ToggleMessage
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L91
            goto L58
        L2e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.ToggleMessage
            r4 = r8
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            android.content.ContentResolver r8 = r7.IsEnabledMessageCompanion
            android.net.Uri r1 = r7.IsEnabledMessage
            androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 r5 = r7.ColorUtils
            r6 = 0
            android.database.ContentObserver r5 = (android.database.ContentObserver) r5
            r8.registerContentObserver(r1, r6, r5)
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r8 = r7.FlutterError     // Catch: java.lang.Throwable -> L91
            kotlinx.coroutines.channels.ChannelIterator r1 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L91
        L48:
            r8 = r7
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8     // Catch: java.lang.Throwable -> L91
            r7.ToggleMessage = r4     // Catch: java.lang.Throwable -> L91
            r7.WakelockPlusApiCompanion = r1     // Catch: java.lang.Throwable -> L91
            r7.WakelockPlusApi = r3     // Catch: java.lang.Throwable -> L91
            java.lang.Object r8 = r1.ColorUtils(r8)     // Catch: java.lang.Throwable -> L91
            if (r8 != r0) goto L58
            return r0
        L58:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L91
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L91
            if (r8 == 0) goto L85
            r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L91
            android.content.Context r8 = r7.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L91
            android.content.ContentResolver r8 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L91
            java.lang.String r5 = "animator_duration_scale"
            r6 = 1065353216(0x3f800000, float:1.0)
            float r8 = android.provider.Settings.Global.getFloat(r8, r5, r6)     // Catch: java.lang.Throwable -> L91
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r8)     // Catch: java.lang.Throwable -> L91
            r5 = r7
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Throwable -> L91
            r7.ToggleMessage = r4     // Catch: java.lang.Throwable -> L91
            r7.WakelockPlusApiCompanion = r1     // Catch: java.lang.Throwable -> L91
            r7.WakelockPlusApi = r2     // Catch: java.lang.Throwable -> L91
            java.lang.Object r8 = r4.emit(r8, r5)     // Catch: java.lang.Throwable -> L91
            if (r8 != r0) goto L48
            return r0
        L85:
            android.content.ContentResolver r8 = r7.IsEnabledMessageCompanion
            androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 r0 = r7.ColorUtils
            android.database.ContentObserver r0 = (android.database.ContentObserver) r0
            r8.unregisterContentObserver(r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L91:
            r8 = move-exception
            android.content.ContentResolver r0 = r7.IsEnabledMessageCompanion
            androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 r1 = r7.ColorUtils
            android.database.ContentObserver r1 = (android.database.ContentObserver) r1
            r0.unregisterContentObserver(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(FlowCollector<? super Float> flowCollector, Continuation<? super Unit> continuation) {
        return ((WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 = new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion, continuation);
        windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.ToggleMessage = obj;
        return windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(ContentResolver contentResolver, Uri uri, WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1, Channel<Unit> channel, Context context, Continuation<? super WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = contentResolver;
        this.IsEnabledMessage = uri;
        this.ColorUtils = windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1;
        this.FlutterError = channel;
        this.ColorUtilsCompanion = context;
    }
}
