package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowRecomposer.android.kt", FlutterError = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {394}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"durationScaleJob"})
final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Recomposer ColorUtils;
    final /* synthetic */ LifecycleOwner ColorUtilsCompanion;
    final /* synthetic */ View FlutterError;
    final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 IsEnabledMessage;
    final /* synthetic */ Ref.ObjectRef<MotionDurationScaleImpl> IsEnabledMessageCompanion;
    private /* synthetic */ Object ToggleMessage;
    int ToggleMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.ToggleMessageCompanion
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r0 = r10.ToggleMessage
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L13
            goto L6b
        L13:
            r11 = move-exception
            goto L84
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.ToggleMessage
            r3 = r11
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            r11 = 0
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.platform.MotionDurationScaleImpl> r1 = r10.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L80
            T r1 = r1.element     // Catch: java.lang.Throwable -> L80
            androidx.compose.ui.platform.MotionDurationScaleImpl r1 = (androidx.compose.ui.platform.MotionDurationScaleImpl) r1     // Catch: java.lang.Throwable -> L80
            if (r1 == 0) goto L5a
            android.view.View r4 = r10.FlutterError     // Catch: java.lang.Throwable -> L80
            android.content.Context r4 = r4.getContext()     // Catch: java.lang.Throwable -> L80
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L80
            kotlinx.coroutines.flow.StateFlow r4 = androidx.compose.ui.platform.WindowRecomposer_androidKt.IsEnabledMessageCompanion(r4)     // Catch: java.lang.Throwable -> L80
            java.lang.Object r5 = r4.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> L80
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Throwable -> L80
            float r5 = r5.floatValue()     // Catch: java.lang.Throwable -> L80
            r1.IsEnabledMessageCompanion(r5)     // Catch: java.lang.Throwable -> L80
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1 r5 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1     // Catch: java.lang.Throwable -> L80
            r5.<init>(r4, r1, r11)     // Catch: java.lang.Throwable -> L80
            r4 = 0
            r1 = 0
            r6 = r5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: java.lang.Throwable -> L80
            r7 = 3
            r8 = 0
            r5 = r1
            kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L80
        L5a:
            androidx.compose.runtime.Recomposer r1 = r10.ColorUtils     // Catch: java.lang.Throwable -> L80
            r3 = r10
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Throwable -> L80
            r10.ToggleMessage = r11     // Catch: java.lang.Throwable -> L80
            r10.ToggleMessageCompanion = r2     // Catch: java.lang.Throwable -> L80
            java.lang.Object r1 = r1.ColorUtils(r3)     // Catch: java.lang.Throwable -> L80
            if (r1 != r0) goto L6a
            return r0
        L6a:
            r0 = r11
        L6b:
            if (r0 == 0) goto L70
            kotlinx.coroutines.Job.DefaultImpls.FlutterError(r0)
        L70:
            androidx.lifecycle.LifecycleOwner r11 = r10.ColorUtilsCompanion
            androidx.lifecycle.Lifecycle r11 = r11.getLifecycle()
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r0 = r10.IsEnabledMessage
            androidx.lifecycle.LifecycleObserver r0 = (androidx.view.LifecycleObserver) r0
            r11.removeObserver(r0)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L80:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
        L84:
            if (r0 == 0) goto L89
            kotlinx.coroutines.Job.DefaultImpls.FlutterError(r0)
        L89:
            androidx.lifecycle.LifecycleOwner r0 = r10.ColorUtilsCompanion
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r1 = r10.IsEnabledMessage
            androidx.lifecycle.LifecycleObserver r1 = (androidx.view.LifecycleObserver) r1
            r0.removeObserver(r1)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.ToggleMessage = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref.ObjectRef<MotionDurationScaleImpl> objectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation<? super WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = objectRef;
        this.ColorUtils = recomposer;
        this.ColorUtilsCompanion = lifecycleOwner;
        this.IsEnabledMessage = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.FlutterError = view;
    }
}
