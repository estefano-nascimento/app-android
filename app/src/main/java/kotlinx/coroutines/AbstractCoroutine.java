package kotlinx.coroutines;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u000f\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0017J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0014\u0010\u0010J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\rH\u0004¢\u0006\u0004\b\u0018\u0010\u0010J\u001e\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0010JO\u0010\u001f\u001a\u00020\u000e\"\u0004\b\u0001\u0010\u001b2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00028\u00012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001d¢\u0006\u0002\b\u001eø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\u0018\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0014\u0010\u000f\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/AbstractCoroutine;", "T", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/CoroutineContext;", "p0", "", "p1", "p2", "<init>", "(Lkotlin/coroutines/CoroutineContext;ZZ)V", "", "", "FlutterError", "(Ljava/lang/Object;)V", "", "()Ljava/lang/String;", "", "a_", "(Ljava/lang/Throwable;)V", "ColorUtils", "(Ljava/lang/Throwable;Z)V", "IsEnabledMessageCompanion", "Lkotlin/Result;", "resumeWith", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineStart;", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "IsEnabledMessage", "(Lkotlinx/coroutines/CoroutineStart;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "ColorUtilsCompanion", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "isActive", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractCoroutine<T> extends JobSupport implements Job, Continuation<T>, CoroutineScope {
    private final CoroutineContext ColorUtilsCompanion;

    protected void FlutterError(Throwable p0, boolean p1) {
    }

    protected void a_(T p0) {
    }

    public AbstractCoroutine(CoroutineContext coroutineContext, boolean z, boolean z2) {
        super(z2);
        if (z) {
            ColorUtils((Job) coroutineContext.get(Job.FlutterError));
        }
        this.ColorUtilsCompanion = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.Job
    public boolean isActive() {
        return super.isActive();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.JobSupport
    public final String FlutterError() {
        StringBuilder sb = new StringBuilder();
        sb.append(DebugStringsKt.FlutterError((Object) this));
        sb.append(" was cancelled");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.JobSupport
    protected final void IsEnabledMessageCompanion(Object p0) {
        if (p0 instanceof CompletedExceptionally) {
            CompletedExceptionally completedExceptionally = (CompletedExceptionally) p0;
            FlutterError(completedExceptionally.FlutterError, CompletedExceptionally.IsEnabledMessageCompanion.get(completedExceptionally) != 0);
        } else {
            a_(p0);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object p0) {
        Object objMessages_gKt = Messages_gKt(CompletionStateKt.ColorUtilsCompanion(p0, (Function1<? super Throwable, Unit>) null));
        if (objMessages_gKt == JobSupportKt.FlutterError) {
            return;
        }
        FlutterError(objMessages_gKt);
    }

    protected void FlutterError(Object p0) {
        ColorUtils(p0);
    }

    @Override // kotlinx.coroutines.JobSupport
    public final void a_(Throwable p0) {
        CoroutineExceptionHandlerKt.ColorUtils(this.ColorUtilsCompanion, p0);
    }

    @Override // kotlinx.coroutines.JobSupport
    public String ColorUtils() {
        String strIsEnabledMessageCompanion = CoroutineContextKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        if (strIsEnabledMessageCompanion == null) {
            return super.ColorUtils();
        }
        StringBuilder sb = new StringBuilder("\"");
        sb.append(strIsEnabledMessageCompanion);
        sb.append("\":");
        sb.append(super.ColorUtils());
        return sb.toString();
    }

    public final <R> void IsEnabledMessage(CoroutineStart p0, R p1, Function2<? super R, ? super Continuation<? super T>, ? extends Object> p2) {
        AbstractCoroutine<T> abstractCoroutine = this;
        int i = CoroutineStart.WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i == 1) {
            CancellableKt.ColorUtilsCompanion(p2, p1, abstractCoroutine);
            return;
        }
        if (i == 2) {
            ContinuationKt.startCoroutine(p2, p1, abstractCoroutine);
        } else if (i == 3) {
            UndispatchedKt.ColorUtilsCompanion(p2, p1, abstractCoroutine);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.ColorUtilsCompanion;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final CoroutineContext get$context() {
        return this.ColorUtilsCompanion;
    }
}
