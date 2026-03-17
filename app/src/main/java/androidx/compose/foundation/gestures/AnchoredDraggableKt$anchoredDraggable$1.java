package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "velocity", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.foundation.gestures.AnchoredDraggableKt$anchoredDraggable$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AnchoredDraggableKt$anchoredDraggable$1 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    int ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ AnchoredDraggableState<T> IsEnabledMessage;
    /* synthetic */ float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableKt$anchoredDraggable$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AnchoredDraggable.kt", FlutterError = "androidx.compose.foundation.gestures.AnchoredDraggableKt$anchoredDraggable$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {176}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnchoredDraggableState<T> ColorUtils;
        int FlutterError;
        final /* synthetic */ float IsEnabledMessage;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objFlutterError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.FlutterError;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState<T> anchoredDraggableState = this.ColorUtils;
                float f = this.IsEnabledMessage;
                AnonymousClass1 anonymousClass1 = this;
                this.FlutterError = 1;
                Object objColorUtils = anchoredDraggableState.ColorUtils();
                if (true ^ Float.isNaN(anchoredDraggableState.ColorUtilsCompanion())) {
                    Object objIsEnabledMessage = anchoredDraggableState.IsEnabledMessage(anchoredDraggableState.ColorUtilsCompanion(), objColorUtils, f);
                    if (anchoredDraggableState.ColorUtilsCompanion.invoke(objIsEnabledMessage).booleanValue()) {
                        objFlutterError = AnchoredDraggableKt.FlutterError(anchoredDraggableState, objIsEnabledMessage, f, anonymousClass1);
                        if (objFlutterError != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objFlutterError = Unit.INSTANCE;
                        }
                    } else {
                        objFlutterError = AnchoredDraggableKt.FlutterError(anchoredDraggableState, objColorUtils, f, anonymousClass1);
                        if (objFlutterError != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objFlutterError = Unit.INSTANCE;
                        }
                    }
                    if (objFlutterError == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?".toString());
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
            return new AnonymousClass1(this.ColorUtils, this.IsEnabledMessage, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AnchoredDraggableState<T> anchoredDraggableState, float f, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtils = anchoredDraggableState;
            this.IsEnabledMessage = f;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.ColorUtils != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default((CoroutineScope) this.ColorUtilsCompanion, null, null, new AnonymousClass1(this.IsEnabledMessage, this.IsEnabledMessageCompanion, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
        float fFloatValue = f.floatValue();
        AnchoredDraggableKt$anchoredDraggable$1 anchoredDraggableKt$anchoredDraggable$1 = new AnchoredDraggableKt$anchoredDraggable$1(this.IsEnabledMessage, continuation);
        anchoredDraggableKt$anchoredDraggable$1.ColorUtilsCompanion = coroutineScope;
        anchoredDraggableKt$anchoredDraggable$1.IsEnabledMessageCompanion = fFloatValue;
        return anchoredDraggableKt$anchoredDraggable$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AnchoredDraggableKt$anchoredDraggable$1(AnchoredDraggableState<T> anchoredDraggableState, Continuation<? super AnchoredDraggableKt$anchoredDraggable$1> continuation) {
        super(3, continuation);
        this.IsEnabledMessage = anchoredDraggableState;
    }
}
