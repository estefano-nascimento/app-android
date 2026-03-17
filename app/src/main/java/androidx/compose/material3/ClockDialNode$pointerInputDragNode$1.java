package androidx.compose.material3;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.material3.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1292}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ClockDialNode$pointerInputDragNode$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ ClockDialNode ColorUtilsCompanion;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.IsEnabledMessageCompanion;
            final ClockDialNode clockDialNode = this.ColorUtilsCompanion;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.1

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1296, 1298}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class C00641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int FlutterError;
                    final /* synthetic */ ClockDialNode IsEnabledMessageCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.FlutterError;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            int iToggleMessageCompanion = this.IsEnabledMessageCompanion.ToggleMessage.ToggleMessageCompanion();
                            Selection.Companion companion = Selection.INSTANCE;
                            if (!Selection.ColorUtils(iToggleMessageCompanion, Selection.Companion.ColorUtilsCompanion()) || !this.IsEnabledMessageCompanion.ColorUtils) {
                                int iToggleMessageCompanion2 = this.IsEnabledMessageCompanion.ToggleMessage.ToggleMessageCompanion();
                                Selection.Companion companion2 = Selection.INSTANCE;
                                if (Selection.ColorUtils(iToggleMessageCompanion2, Selection.Companion.ColorUtils())) {
                                    this.FlutterError = 2;
                                    if (this.IsEnabledMessageCompanion.ToggleMessage.FlutterError(this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                TimePickerState timePickerState = this.IsEnabledMessageCompanion.ToggleMessage;
                                Selection.Companion companion3 = Selection.INSTANCE;
                                timePickerState.IsEnabledMessage(Selection.Companion.ColorUtils());
                                this.FlutterError = 1;
                                if (this.IsEnabledMessageCompanion.ToggleMessage.IsEnabledMessage(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i != 1 && i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C00641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C00641(this.IsEnabledMessageCompanion, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00641(ClockDialNode clockDialNode, Continuation<? super C00641> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessageCompanion = clockDialNode;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessageCompanion();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion() {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(clockDialNode.CoroutineDebuggingKt(), null, null, new C00641(clockDialNode, null), 3, null);
                }

                {
                    super(0);
                }
            };
            final ClockDialNode clockDialNode2 = this.ColorUtilsCompanion;
            this.ColorUtils = 1;
            if (DragGestureDetectorKt.IsEnabledMessageCompanion(pointerInputScope, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$2
                public final void ColorUtils(long j) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Offset offset) {
                    ColorUtils(offset.ColorUtils);
                    return Unit.INSTANCE;
                }
            }, function0, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$4
                public final void FlutterError() {
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }
            }, new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(PointerInputChange pointerInputChange, Offset offset) {
                    FlutterError(pointerInputChange, offset.ColorUtils);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1305}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ long ColorUtils;
                    int ColorUtilsCompanion;
                    final /* synthetic */ ClockDialNode IsEnabledMessage;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtilsCompanion;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.IsEnabledMessage.IsEnabledMessage += Offset.ToggleMessage(this.ColorUtils);
                            this.IsEnabledMessage.ColorUtilsCompanion += Offset.Messages_gKt(this.ColorUtils);
                            this.ColorUtilsCompanion = 1;
                            if (this.IsEnabledMessage.ToggleMessage.FlutterError(TimePickerKt.IsEnabledMessage(this.IsEnabledMessage.ColorUtilsCompanion - IntOffset.ToggleMessageCompanion(this.IsEnabledMessage.ToggleMessage.FlutterError()), this.IsEnabledMessage.IsEnabledMessage - IntOffset.ColorUtilsCompanion(this.IsEnabledMessage.ToggleMessage.FlutterError())), false, (Continuation<? super Unit>) this) == coroutine_suspended) {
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
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.IsEnabledMessage, this.ColorUtils, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(ClockDialNode clockDialNode, long j, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessage = clockDialNode;
                        this.ColorUtils = j;
                    }
                }

                public final void FlutterError(PointerInputChange pointerInputChange, long j) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(clockDialNode2.CoroutineDebuggingKt(), null, null, new AnonymousClass1(clockDialNode2, j, null), 3, null);
                    clockDialNode2.ToggleMessage.FlutterError(clockDialNode2.IsEnabledMessage, clockDialNode2.ColorUtilsCompanion, DelegatableNodeKt.ColorUtils(clockDialNode2).IsEnabledMessageCompanion(TimePickerKt.WakelockPlusApiCompanion));
                }

                {
                    super(2);
                }
            }, this) == coroutine_suspended) {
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
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ClockDialNode$pointerInputDragNode$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClockDialNode$pointerInputDragNode$1 clockDialNode$pointerInputDragNode$1 = new ClockDialNode$pointerInputDragNode$1(this.ColorUtilsCompanion, continuation);
        clockDialNode$pointerInputDragNode$1.IsEnabledMessageCompanion = obj;
        return clockDialNode$pointerInputDragNode$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ClockDialNode$pointerInputDragNode$1(ClockDialNode clockDialNode, Continuation<? super ClockDialNode$pointerInputDragNode$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = clockDialNode;
    }
}
