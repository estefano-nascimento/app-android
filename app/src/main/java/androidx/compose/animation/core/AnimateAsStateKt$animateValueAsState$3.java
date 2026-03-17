package androidx.compose.animation.core;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AnimateAsState.kt", FlutterError = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {419}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$LaunchedEffect"})
final class AnimateAsStateKt$animateValueAsState$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel<T> ColorUtils;
    final /* synthetic */ Animatable<T, V> ColorUtilsCompanion;
    final /* synthetic */ State<Function1<T, Unit>> FlutterError;
    final /* synthetic */ State<AnimationSpec<T>> IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    private /* synthetic */ Object WakelockPlusApi;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003f -> B:12:0x0042). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r0 = r15
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.Messages_gKt
            r3 = 1
            if (r2 == 0) goto L22
            if (r2 != r3) goto L1a
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.channels.ChannelIterator r2 = (kotlinx.coroutines.channels.ChannelIterator) r2
            java.lang.Object r4 = r0.WakelockPlusApi
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r16)
            r5 = r16
            goto L42
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L22:
            kotlin.ResultKt.throwOnFailure(r16)
            java.lang.Object r2 = r0.WakelockPlusApi
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlinx.coroutines.channels.Channel<T> r4 = r0.ColorUtils
            kotlinx.coroutines.channels.ChannelIterator r4 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()
            r14 = r4
            r4 = r2
            r2 = r14
        L32:
            r5 = r0
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r0.WakelockPlusApi = r4
            r0.IsEnabledMessageCompanion = r2
            r0.Messages_gKt = r3
            java.lang.Object r5 = r2.ColorUtils(r5)
            if (r5 != r1) goto L42
            return r1
        L42:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L78
            java.lang.Object r5 = r2.IsEnabledMessage()
            kotlinx.coroutines.channels.Channel<T> r6 = r0.ColorUtils
            java.lang.Object r6 = r6.ICustomTabsCallback()
            java.lang.Object r6 = kotlinx.coroutines.channels.ChannelResult.IsEnabledMessageCompanion(r6)
            if (r6 == 0) goto L5c
            r8 = r6
            goto L5d
        L5c:
            r8 = r5
        L5d:
            r5 = 0
            r13 = 0
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r6 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
            androidx.compose.animation.core.Animatable<T, V> r9 = r0.ColorUtilsCompanion
            androidx.compose.runtime.State<androidx.compose.animation.core.AnimationSpec<T>> r10 = r0.IsEnabledMessage
            androidx.compose.runtime.State<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r11 = r0.FlutterError
            r12 = 0
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12)
            r9 = r6
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r10 = 3
            r11 = 0
            r6 = r4
            r7 = r5
            r8 = r13
            kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r6, r7, r8, r9, r10, r11)
            goto L32
        L78:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AnimateAsState.kt", FlutterError = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {428}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ColorUtils;
        final /* synthetic */ T ColorUtilsCompanion;
        final /* synthetic */ State<AnimationSpec<T>> FlutterError;
        final /* synthetic */ State<Function1<T, Unit>> IsEnabledMessage;
        final /* synthetic */ Animatable<T, V> IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ColorUtils;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.ColorUtils())) {
                    this.ColorUtils = 1;
                    if (Animatable.FlutterError(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, AnimateAsStateKt.ColorUtils(this.FlutterError), null, null, this, 12) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1 function1IsEnabledMessage = AnimateAsStateKt.IsEnabledMessage(this.IsEnabledMessage);
            if (function1IsEnabledMessage != null) {
                function1IsEnabledMessage.invoke(this.IsEnabledMessageCompanion.ColorUtils.getIsEnabledMessage());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(T t, Animatable<T, V> animatable, State<? extends AnimationSpec<T>> state, State<? extends Function1<? super T, Unit>> state2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = t;
            this.IsEnabledMessageCompanion = animatable;
            this.FlutterError = state;
            this.IsEnabledMessage = state2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AnimateAsStateKt$animateValueAsState$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnimateAsStateKt$animateValueAsState$3 animateAsStateKt$animateValueAsState$3 = new AnimateAsStateKt$animateValueAsState$3(this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError, continuation);
        animateAsStateKt$animateValueAsState$3.WakelockPlusApi = obj;
        return animateAsStateKt$animateValueAsState$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AnimateAsStateKt$animateValueAsState$3(Channel<T> channel, Animatable<T, V> animatable, State<? extends AnimationSpec<T>> state, State<? extends Function1<? super T, Unit>> state2, Continuation<? super AnimateAsStateKt$animateValueAsState$3> continuation) {
        super(2, continuation);
        this.ColorUtils = channel;
        this.ColorUtilsCompanion = animatable;
        this.IsEnabledMessage = state;
        this.FlutterError = state2;
    }
}
