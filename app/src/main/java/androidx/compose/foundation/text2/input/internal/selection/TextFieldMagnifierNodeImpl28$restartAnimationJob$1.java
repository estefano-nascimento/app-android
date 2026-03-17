package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidTextFieldMagnifier.android.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {126}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TextFieldMagnifierNodeImpl28$restartAnimationJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextFieldMagnifierNodeImpl28 ColorUtils;
    int ColorUtilsCompanion;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
            final TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.ColorUtils;
            Flow flowColorUtilsCompanion = SnapshotStateKt.ColorUtilsCompanion(new Function0<Offset>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1.1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Offset invoke() {
                    return Offset.ColorUtilsCompanion(IsEnabledMessage());
                }

                public final long IsEnabledMessage() {
                    return TextFieldMagnifierKt.IsEnabledMessageCompanion(textFieldMagnifierNodeImpl28.ToggleMessage, textFieldMagnifierNodeImpl28.WakelockPlusApiCompanion, textFieldMagnifierNodeImpl28.Messages_gKt, textFieldMagnifierNodeImpl28.Messages_gKt());
                }

                {
                    super(0);
                }
            });
            final TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl282 = this.ColorUtils;
            this.ColorUtilsCompanion = 1;
            if (flowColorUtilsCompanion.collect(new FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return IsEnabledMessage(((Offset) obj2).ColorUtils, continuation);
                }

                public final Object IsEnabledMessage(long j, Continuation<? super Unit> continuation) {
                    if (OffsetKt.IsEnabledMessage(((Offset) textFieldMagnifierNodeImpl282.ColorUtils.ColorUtils.getIsEnabledMessage()).ColorUtils) && OffsetKt.IsEnabledMessage(j) && Offset.Messages_gKt(((Offset) textFieldMagnifierNodeImpl282.ColorUtils.ColorUtils.getIsEnabledMessage()).ColorUtils) != Offset.Messages_gKt(j)) {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(textFieldMagnifierNodeImpl282, j, null), 3, null);
                        return Unit.INSTANCE;
                    }
                    Object objColorUtils = textFieldMagnifierNodeImpl282.ColorUtils.ColorUtils(Offset.ColorUtilsCompanion(j), continuation);
                    return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1, reason: invalid class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AndroidTextFieldMagnifier.android.kt", FlutterError = "androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {140}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int ColorUtils;
                    final /* synthetic */ long IsEnabledMessage;
                    final /* synthetic */ TextFieldMagnifierNodeImpl28 IsEnabledMessageCompanion;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtils;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.ColorUtils = 1;
                            if (Animatable.FlutterError(this.IsEnabledMessageCompanion.ColorUtils, Offset.ColorUtilsCompanion(this.IsEnabledMessage), SelectionMagnifierKt.ColorUtils(), null, null, this, 12) == coroutine_suspended) {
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
                        return new AnonymousClass1(this.IsEnabledMessageCompanion, this.IsEnabledMessage, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, long j, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessageCompanion = textFieldMagnifierNodeImpl28;
                        this.IsEnabledMessage = j;
                    }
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
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TextFieldMagnifierNodeImpl28$restartAnimationJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextFieldMagnifierNodeImpl28$restartAnimationJob$1 textFieldMagnifierNodeImpl28$restartAnimationJob$1 = new TextFieldMagnifierNodeImpl28$restartAnimationJob$1(this.ColorUtils, continuation);
        textFieldMagnifierNodeImpl28$restartAnimationJob$1.IsEnabledMessageCompanion = obj;
        return textFieldMagnifierNodeImpl28$restartAnimationJob$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldMagnifierNodeImpl28$restartAnimationJob$1(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, Continuation<? super TextFieldMagnifierNodeImpl28$restartAnimationJob$1> continuation) {
        super(2, continuation);
        this.ColorUtils = textFieldMagnifierNodeImpl28;
    }
}
