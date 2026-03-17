package androidx.compose.runtime;

import androidx.compose.runtime.BroadcastFrameClock;
import androidx.compose.runtime.MonotonicFrameClock;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001cB\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR \u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0011\u0010\b\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR \u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock;", "Landroidx/compose/runtime/MonotonicFrameClock;", "Lkotlin/Function0;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "ColorUtils", "(J)V", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "FlutterError", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter;", "ColorUtilsCompanion", "Ljava/util/List;", "IsEnabledMessage", "", "Ljava/lang/Throwable;", "", "IsEnabledMessageCompanion", "()Z", "", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "FrameAwaiter"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BroadcastFrameClock implements MonotonicFrameClock {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Throwable FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<FrameAwaiter<?>> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<FrameAwaiter<?>> Messages_gKt;

    public BroadcastFrameClock(Function0<Unit> function0) {
        this.ColorUtilsCompanion = function0;
        this.IsEnabledMessageCompanion = new Object();
        this.IsEnabledMessage = new ArrayList();
        this.Messages_gKt = new ArrayList();
    }

    public /* synthetic */ BroadcastFrameClock(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) MonotonicFrameClock.DefaultImpls.IsEnabledMessageCompanion(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) MonotonicFrameClock.DefaultImpls.IsEnabledMessageCompanion(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return MonotonicFrameClock.DefaultImpls.ColorUtils(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return MonotonicFrameClock.DefaultImpls.IsEnabledMessage(this, coroutineContext);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter;", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "Lkotlin/Function1;", "", "p0", "Lkotlin/coroutines/Continuation;", "p1", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "IsEnabledMessage", "Lkotlin/coroutines/Continuation;", "FlutterError", "()Lkotlin/coroutines/Continuation;", "ColorUtils", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class FrameAwaiter<R> {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final Continuation<R> ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final Function1<Long, R> ColorUtilsCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public FrameAwaiter(Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
            this.ColorUtilsCompanion = function1;
            this.ColorUtils = continuation;
        }

        public final Continuation<R> FlutterError() {
            return this.ColorUtils;
        }
    }

    public final boolean IsEnabledMessageCompanion() {
        boolean zIsEmpty;
        synchronized (this.IsEnabledMessageCompanion) {
            zIsEmpty = this.IsEnabledMessage.isEmpty();
        }
        return !zIsEmpty;
    }

    public final void ColorUtils(long p0) {
        Object objM1872constructorimpl;
        synchronized (this.IsEnabledMessageCompanion) {
            List<FrameAwaiter<?>> list = this.IsEnabledMessage;
            this.IsEnabledMessage = this.Messages_gKt;
            this.Messages_gKt = list;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                FrameAwaiter<?> frameAwaiter = list.get(i);
                Continuation<?> continuation = frameAwaiter.ColorUtils;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM1872constructorimpl = Result.m1872constructorimpl(frameAwaiter.ColorUtilsCompanion.invoke(Long.valueOf(p0)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
                }
                continuation.resumeWith(objM1872constructorimpl);
            }
            list.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.compose.runtime.BroadcastFrameClock$FrameAwaiter] */
    @Override // androidx.compose.runtime.MonotonicFrameClock
    public final <R> Object FlutterError(Function1<? super Long, ? extends R> function1, Continuation<? super R> continuation) {
        FrameAwaiter<?> frameAwaiter;
        Function0<Unit> function0;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.IsEnabledMessageCompanion) {
            Throwable th = this.FlutterError;
            if (th != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(th)));
            } else {
                objectRef.element = new FrameAwaiter(function1, cancellableContinuationImpl2);
                boolean zIsEmpty = this.IsEnabledMessage.isEmpty();
                List<FrameAwaiter<?>> list = this.IsEnabledMessage;
                if (objectRef.element == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    frameAwaiter = null;
                } else {
                    frameAwaiter = (FrameAwaiter) objectRef.element;
                }
                list.add(frameAwaiter);
                cancellableContinuationImpl2.FlutterError((Function1<? super Throwable, Unit>) new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Throwable th2) {
                        ColorUtilsCompanion(th2);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final void ColorUtilsCompanion(Throwable th2) {
                        BroadcastFrameClock.FrameAwaiter frameAwaiter2;
                        Object obj = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                        BroadcastFrameClock broadcastFrameClock = this.ColorUtilsCompanion;
                        Ref.ObjectRef<BroadcastFrameClock.FrameAwaiter<R>> objectRef2 = objectRef;
                        synchronized (obj) {
                            List list2 = broadcastFrameClock.IsEnabledMessage;
                            if (objectRef2.element == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                frameAwaiter2 = null;
                            } else {
                                frameAwaiter2 = (BroadcastFrameClock.FrameAwaiter) objectRef2.element;
                            }
                            list2.remove(frameAwaiter2);
                            Unit unit = Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
                if (zIsEmpty && (function0 = this.ColorUtilsCompanion) != null) {
                    try {
                        function0.invoke();
                    } catch (Throwable th2) {
                        synchronized (this.IsEnabledMessageCompanion) {
                            if (this.FlutterError == null) {
                                this.FlutterError = th2;
                                List<FrameAwaiter<?>> list2 = this.IsEnabledMessage;
                                int size = list2.size();
                                for (int i = 0; i < size; i++) {
                                    Continuation<?> continuationFlutterError = list2.get(i).FlutterError();
                                    Result.Companion companion2 = Result.INSTANCE;
                                    continuationFlutterError.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(th2)));
                                }
                                this.IsEnabledMessage.clear();
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        }
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final /* synthetic */ CoroutineContext.Key getKey() {
        return MonotonicFrameClock.CC.ColorUtilsCompanion();
    }

    public BroadcastFrameClock() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
