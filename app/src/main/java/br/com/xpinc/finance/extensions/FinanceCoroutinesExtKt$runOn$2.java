package br.com.xpinc.finance.extensions;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Result;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FinanceCoroutinesExt.kt", FlutterError = "br.com.xpinc.finance.extensions.FinanceCoroutinesExtKt$runOn$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {19}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class FinanceCoroutinesExtKt$runOn$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends R>>, Object> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ IReporter ColorUtils;
    final /* synthetic */ Function2<T, Continuation<? super R>, Object> ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ T IsEnabledMessageCompanion;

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
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.FlutterError;
        try {
            if (i2 != 0) {
                int i3 = IsEnabledMessage;
                int i4 = i3 + 119;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = i3 + 79;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                Function2<T, Continuation<? super R>, Object> function2 = this.ColorUtilsCompanion;
                T t = this.IsEnabledMessageCompanion;
                this.FlutterError = 1;
                obj = function2.invoke(t, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
            int i8 = WakelockPlusApiCompanion + 55;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } catch (Throwable th) {
            IReporter iReporter = this.ColorUtils;
            if (iReporter != null) {
                iReporter.FlutterError(th);
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m1871boximpl(objM1872constructorimpl);
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Result<? extends R>> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((FinanceCoroutinesExtKt$runOn$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = WakelockPlusApiCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, (Continuation) obj);
        int i4 = IsEnabledMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        FinanceCoroutinesExtKt$runOn$2 financeCoroutinesExtKt$runOn$2 = new FinanceCoroutinesExtKt$runOn$2(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
        int i2 = IsEnabledMessage + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return financeCoroutinesExtKt$runOn$2;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FinanceCoroutinesExtKt$runOn$2(Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, T t, IReporter iReporter, Continuation<? super FinanceCoroutinesExtKt$runOn$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = function2;
        this.IsEnabledMessageCompanion = t;
        this.ColorUtils = iReporter;
    }
}
