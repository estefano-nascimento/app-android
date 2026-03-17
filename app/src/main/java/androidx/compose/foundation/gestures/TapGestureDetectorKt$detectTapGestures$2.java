package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {99}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TapGestureDetectorKt$detectTapGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Offset, Unit> ColorUtils;
    final /* synthetic */ Function1<Offset, Unit> ColorUtilsCompanion;
    final /* synthetic */ PointerInputScope FlutterError;
    final /* synthetic */ Function1<Offset, Unit> IsEnabledMessage;
    final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;
    int Messages_gKt;
    private /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.Messages_gKt;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.WakelockPlusApi;
            PressGestureScopeImpl pressGestureScopeImpl = new PressGestureScopeImpl(this.FlutterError);
            this.Messages_gKt = 1;
            if (ForEachGestureKt.IsEnabledMessageCompanion(this.FlutterError, new AnonymousClass1(coroutineScope, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, pressGestureScopeImpl, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", IsEnabledMessage = {0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, IsEnabledMessageCompanion = {100, 114, TsExtractor.TS_STREAM_TYPE_AC3, 141, 156, 178}, ToggleMessage = {"L$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "longPressTimeout", "$this$awaitEachGesture", "upOrCancel", "secondDown"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope ColorUtils;
        final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> ColorUtilsCompanion;
        final /* synthetic */ Function1<Offset, Unit> FlutterError;
        final /* synthetic */ Function1<Offset, Unit> IsEnabledMessage;
        final /* synthetic */ Function1<Offset, Unit> IsEnabledMessageCompanion;
        Object Messages_gKt;
        final /* synthetic */ PressGestureScopeImpl ToggleMessage;
        Object ToggleMessageCompanion;
        long WakelockPlusApi;
        int WakelockPlusApiCodec;
        Object WakelockPlusApiCompanion;
        private /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00fc A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00fd  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0106 A[Catch: PointerEventTimeoutCancellationException -> 0x013f, TryCatch #2 {PointerEventTimeoutCancellationException -> 0x013f, blocks: (B:31:0x0100, B:33:0x0106, B:34:0x011c), top: B:88:0x0100 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x011c A[Catch: PointerEventTimeoutCancellationException -> 0x013f, TRY_LEAVE, TryCatch #2 {PointerEventTimeoutCancellationException -> 0x013f, blocks: (B:31:0x0100, B:33:0x0106, B:34:0x011c), top: B:88:0x0100 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0169 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0233  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x0246  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0263 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 652
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {103}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class C00161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PressGestureScopeImpl ColorUtils;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessageCompanion;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.IsEnabledMessageCompanion = 1;
                    if (this.ColorUtils.ColorUtilsCompanion(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00161(this.ColorUtils, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00161(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super C00161> continuation) {
                super(2, continuation);
                this.ColorUtils = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {106}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PointerInputChange ColorUtils;
            final /* synthetic */ PressGestureScopeImpl FlutterError;
            int IsEnabledMessage;
            final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessage;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> function3 = this.IsEnabledMessageCompanion;
                    PressGestureScopeImpl pressGestureScopeImpl = this.FlutterError;
                    Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(this.ColorUtils.getIsEnabledMessage());
                    this.IsEnabledMessage = 1;
                    if (function3.invoke(pressGestureScopeImpl, offsetColorUtilsCompanion, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtils, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.IsEnabledMessageCompanion = function3;
                this.FlutterError = pressGestureScopeImpl;
                this.ColorUtils = pointerInputChange;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {115}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass3 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {
            private /* synthetic */ Object FlutterError;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessageCompanion;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.IsEnabledMessageCompanion = 1;
                    obj = TapGestureDetectorKt.FlutterError((AwaitPointerEventScope) this.FlutterError, PointerEventPass.Main, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super PointerInputChange> continuation) {
                return ((AnonymousClass3) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                anonymousClass3.FlutterError = obj;
                return anonymousClass3;
            }

            AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ColorUtilsCompanion;
            final /* synthetic */ PressGestureScopeImpl IsEnabledMessage;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ColorUtilsCompanion == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.IsEnabledMessage;
                    pressGestureScopeImpl.IsEnabledMessageCompanion = true;
                    pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.IsEnabledMessage, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.IsEnabledMessage = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PressGestureScopeImpl ColorUtilsCompanion;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.IsEnabledMessageCompanion == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.ColorUtilsCompanion;
                    pressGestureScopeImpl.ColorUtilsCompanion = true;
                    pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.ColorUtilsCompanion, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.ColorUtilsCompanion = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PressGestureScopeImpl ColorUtils;
            int ColorUtilsCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ColorUtilsCompanion == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.ColorUtils;
                    pressGestureScopeImpl.ColorUtilsCompanion = true;
                    pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass6(this.ColorUtils, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.ColorUtils = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", IsEnabledMessage = {}, IsEnabledMessageCompanion = {148}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int FlutterError;
            final /* synthetic */ PressGestureScopeImpl IsEnabledMessage;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.FlutterError;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.FlutterError = 1;
                    if (this.IsEnabledMessage.ColorUtilsCompanion(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.IsEnabledMessage, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass7(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.IsEnabledMessage = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", IsEnabledMessage = {}, IsEnabledMessageCompanion = {151}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ PointerInputChange ColorUtils;
            final /* synthetic */ PressGestureScopeImpl ColorUtilsCompanion;
            final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> IsEnabledMessage;
            int IsEnabledMessageCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.IsEnabledMessageCompanion;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> function3 = this.IsEnabledMessage;
                    PressGestureScopeImpl pressGestureScopeImpl = this.ColorUtilsCompanion;
                    Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(this.ColorUtils.getIsEnabledMessage());
                    this.IsEnabledMessageCompanion = 1;
                    if (function3.invoke(pressGestureScopeImpl, offsetColorUtilsCompanion, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass8(this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass8(Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, PressGestureScopeImpl pressGestureScopeImpl, PointerInputChange pointerInputChange, Continuation<? super AnonymousClass8> continuation) {
                super(2, continuation);
                this.IsEnabledMessage = function3;
                this.ColorUtilsCompanion = pressGestureScopeImpl;
                this.ColorUtils = pointerInputChange;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9", IsEnabledMessage = {}, IsEnabledMessageCompanion = {157}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass9 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Offset, Unit> ColorUtils;
            final /* synthetic */ Ref.ObjectRef<PointerInputChange> ColorUtilsCompanion;
            final /* synthetic */ Function1<Offset, Unit> FlutterError;
            final /* synthetic */ PressGestureScopeImpl IsEnabledMessage;
            final /* synthetic */ CoroutineScope IsEnabledMessageCompanion;
            int Messages_gKt;
            private /* synthetic */ Object WakelockPlusApiCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.Messages_gKt;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.Messages_gKt = 1;
                    obj = TapGestureDetectorKt.FlutterError((AwaitPointerEventScope) this.WakelockPlusApiCompanion, PointerEventPass.Main, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                if (pointerInputChange == null) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new AnonymousClass2(this.IsEnabledMessage, null), 3, null);
                    Function1<Offset, Unit> function1 = this.FlutterError;
                    if (function1 == null) {
                        return null;
                    }
                    function1.invoke(Offset.ColorUtilsCompanion(this.ColorUtilsCompanion.element.getIsEnabledMessage()));
                    return Unit.INSTANCE;
                }
                pointerInputChange.ColorUtilsCompanion.ColorUtils = true;
                pointerInputChange.ColorUtilsCompanion.IsEnabledMessageCompanion = true;
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessageCompanion, null, null, new C00171(this.IsEnabledMessage, null), 3, null);
                this.ColorUtils.invoke(Offset.ColorUtilsCompanion(pointerInputChange.getIsEnabledMessage()));
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class C00171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl ColorUtils;
                int FlutterError;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.FlutterError == 0) {
                        ResultKt.throwOnFailure(obj);
                        PressGestureScopeImpl pressGestureScopeImpl = this.ColorUtils;
                        pressGestureScopeImpl.ColorUtilsCompanion = true;
                        pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C00171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00171(this.ColorUtils, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00171(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super C00171> continuation) {
                    super(2, continuation);
                    this.ColorUtils = pressGestureScopeImpl;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$9$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int ColorUtilsCompanion;
                final /* synthetic */ PressGestureScopeImpl FlutterError;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.ColorUtilsCompanion == 0) {
                        ResultKt.throwOnFailure(obj);
                        PressGestureScopeImpl pressGestureScopeImpl = this.FlutterError;
                        pressGestureScopeImpl.IsEnabledMessageCompanion = true;
                        pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.FlutterError, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.FlutterError = pressGestureScopeImpl;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass9) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessage, continuation);
                anonymousClass9.WakelockPlusApiCompanion = obj;
                return anonymousClass9;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass9(CoroutineScope coroutineScope, Function1<? super Offset, Unit> function1, Function1<? super Offset, Unit> function12, Ref.ObjectRef<PointerInputChange> objectRef, PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass9> continuation) {
                super(2, continuation);
                this.IsEnabledMessageCompanion = coroutineScope;
                this.ColorUtils = function1;
                this.FlutterError = function12;
                this.ColorUtilsCompanion = objectRef;
                this.IsEnabledMessage = pressGestureScopeImpl;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TapGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$10", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
        static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ColorUtils;
            final /* synthetic */ PressGestureScopeImpl ColorUtilsCompanion;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.ColorUtils == 0) {
                    ResultKt.throwOnFailure(obj);
                    PressGestureScopeImpl pressGestureScopeImpl = this.ColorUtilsCompanion;
                    pressGestureScopeImpl.ColorUtilsCompanion = true;
                    pressGestureScopeImpl.IsEnabledMessage.ColorUtils(null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass10(this.ColorUtilsCompanion, continuation);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass10(PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass10> continuation) {
                super(2, continuation);
                this.ColorUtilsCompanion = pressGestureScopeImpl;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ToggleMessage, continuation);
            anonymousClass1.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(CoroutineScope coroutineScope, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super Offset, Unit> function1, Function1<? super Offset, Unit> function12, Function1<? super Offset, Unit> function13, PressGestureScopeImpl pressGestureScopeImpl, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtils = coroutineScope;
            this.ColorUtilsCompanion = function3;
            this.FlutterError = function1;
            this.IsEnabledMessageCompanion = function12;
            this.IsEnabledMessage = function13;
            this.ToggleMessage = pressGestureScopeImpl;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TapGestureDetectorKt$detectTapGestures$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TapGestureDetectorKt$detectTapGestures$2 tapGestureDetectorKt$detectTapGestures$2 = new TapGestureDetectorKt$detectTapGestures$2(this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, continuation);
        tapGestureDetectorKt$detectTapGestures$2.WakelockPlusApi = obj;
        return tapGestureDetectorKt$detectTapGestures$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TapGestureDetectorKt$detectTapGestures$2(PointerInputScope pointerInputScope, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> function3, Function1<? super Offset, Unit> function1, Function1<? super Offset, Unit> function12, Function1<? super Offset, Unit> function13, Continuation<? super TapGestureDetectorKt$detectTapGestures$2> continuation) {
        super(2, continuation);
        this.FlutterError = pointerInputScope;
        this.IsEnabledMessageCompanion = function3;
        this.IsEnabledMessage = function1;
        this.ColorUtils = function12;
        this.ColorUtilsCompanion = function13;
    }
}
