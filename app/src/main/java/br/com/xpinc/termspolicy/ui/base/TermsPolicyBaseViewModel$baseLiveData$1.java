package br.com.xpinc.termspolicy.ui.base;

import androidx.view.LiveDataScope;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"T", "Landroidx/lifecycle/LiveDataScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyBaseViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.base.TermsPolicyBaseViewModel$baseLiveData$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {23, 27}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$liveData", "e"})
final class TermsPolicyBaseViewModel$baseLiveData$1<T> extends SuspendLambda implements Function2<LiveDataScope<T>, Continuation<? super Unit>, Object> {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ Function2<LiveDataScope<T>, Continuation<? super Unit>, Object> ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ Function3<LiveDataScope<T>, Exception, Continuation<? super Unit>, Object> IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        try {
        } catch (CancellationException e) {
            StringBuilder sb = new StringBuilder("baseLiveData ");
            sb.append(e);
            System.out.println((Object) sb.toString());
        } catch (Exception e2) {
            Function3<LiveDataScope<T>, Exception, Continuation<? super Unit>, Object> function3 = this.IsEnabledMessage;
            if (function3 == null) {
                throw e2;
            }
            this.ColorUtilsCompanion = e2;
            this.IsEnabledMessageCompanion = 2;
            if (function3.invoke(i2, e2, this) == coroutine_suspended) {
                int i3 = WakelockPlusApiCompanion + 39;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return coroutine_suspended;
            }
        }
        if (i2 != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 53;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0 ? i2 != 1 : i2 != 0) {
                int i7 = i5 + 25;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i9 = i5 + 119;
                WakelockPlusApiCompanion = i9 % 128;
                int i10 = i9 % 2;
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            LiveDataScope liveDataScope = (LiveDataScope) this.ColorUtilsCompanion;
            ResultKt.throwOnFailure(obj);
            i2 = liveDataScope;
        } else {
            ResultKt.throwOnFailure(obj);
            LiveDataScope liveDataScope2 = (LiveDataScope) this.ColorUtilsCompanion;
            Function2<LiveDataScope<T>, Continuation<? super Unit>, Object> function2 = this.ColorUtils;
            this.ColorUtilsCompanion = liveDataScope2;
            this.IsEnabledMessageCompanion = 1;
            Object objInvoke = function2.invoke(liveDataScope2, this);
            i2 = liveDataScope2;
            if (objInvoke == coroutine_suspended) {
                int i11 = FlutterError + 109;
                WakelockPlusApiCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError((LiveDataScope) obj, continuation);
        int i4 = WakelockPlusApiCompanion + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return objFlutterError;
        }
        throw null;
    }

    private Object FlutterError(LiveDataScope<T> liveDataScope, Continuation<? super Unit> continuation) throws Exception {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((TermsPolicyBaseViewModel$baseLiveData$1) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = WakelockPlusApiCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyBaseViewModel$baseLiveData$1 termsPolicyBaseViewModel$baseLiveData$1 = new TermsPolicyBaseViewModel$baseLiveData$1(this.ColorUtils, this.IsEnabledMessage, continuation);
        termsPolicyBaseViewModel$baseLiveData$1.ColorUtilsCompanion = obj;
        TermsPolicyBaseViewModel$baseLiveData$1 termsPolicyBaseViewModel$baseLiveData$12 = termsPolicyBaseViewModel$baseLiveData$1;
        int i2 = WakelockPlusApiCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return termsPolicyBaseViewModel$baseLiveData$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TermsPolicyBaseViewModel$baseLiveData$1(Function2<? super LiveDataScope<T>, ? super Continuation<? super Unit>, ? extends Object> function2, Function3<? super LiveDataScope<T>, ? super Exception, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super TermsPolicyBaseViewModel$baseLiveData$1> continuation) {
        super(2, continuation);
        this.ColorUtils = function2;
        this.IsEnabledMessage = function3;
    }
}
