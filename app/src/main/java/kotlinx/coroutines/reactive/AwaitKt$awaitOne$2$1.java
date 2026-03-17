package kotlinx.coroutines.reactive;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lkotlinx/coroutines/reactive/AwaitKt$awaitOne$2$1;", "Lorg/reactivestreams/Subscriber;", "", "onComplete", "()V", "", "p0", "onError", "(Ljava/lang/Throwable;)V", "onNext", "(Ljava/lang/Object;)V", "Lorg/reactivestreams/Subscription;", "onSubscribe", "(Lorg/reactivestreams/Subscription;)V", "", "ColorUtils", "Z", "FlutterError", "IsEnabledMessage", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lorg/reactivestreams/Subscription;", "Messages_gKt", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AwaitKt$awaitOne$2$1<T> implements Subscriber<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean FlutterError;
    final /* synthetic */ T ColorUtilsCompanion;
    final /* synthetic */ CancellableContinuation<T> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;
    final /* synthetic */ Mode IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private T IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Subscription ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    AwaitKt$awaitOne$2$1(CancellableContinuation<? super T> cancellableContinuation, Mode mode, T t) {
        this.FlutterError = cancellableContinuation;
        this.IsEnabledMessageCompanion = mode;
        this.ColorUtilsCompanion = t;
    }

    public static final /* synthetic */ void FlutterError(AwaitKt$awaitOne$2$1 awaitKt$awaitOne$2$1, Function0 function0) {
        synchronized (awaitKt$awaitOne$2$1) {
            function0.invoke();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(final Subscription p0) {
        if (this.ColorUtils != null) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtilsCompanion();
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion() {
                    p0.cancel();
                }

                {
                    super(0);
                }
            };
            synchronized (this) {
                function0.invoke();
            }
        } else {
            this.ColorUtils = p0;
            this.FlutterError.FlutterError(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    FlutterError(th);
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Throwable th) {
                    AwaitKt$awaitOne$2$1 awaitKt$awaitOne$2$1 = this.IsEnabledMessage;
                    final Subscription subscription = p0;
                    AwaitKt$awaitOne$2$1.FlutterError(awaitKt$awaitOne$2$1, new Function0<Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$2.1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            IsEnabledMessage();
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage() {
                            subscription.cancel();
                        }

                        {
                            super(0);
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            final Mode mode = this.IsEnabledMessageCompanion;
            Function0<Unit> function02 = new Function0<Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onSubscribe$3
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    IsEnabledMessage();
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage() {
                    p0.request((mode == Mode.FIRST || mode == Mode.FIRST_OR_DEFAULT) ? 1L : Long.MAX_VALUE);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            };
            synchronized (this) {
                function02.invoke();
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T p0) {
        final Subscription subscription = this.ColorUtils;
        CancellableContinuation<T> cancellableContinuation = this.FlutterError;
        if (subscription == null) {
            CoroutineExceptionHandlerKt.ColorUtils(cancellableContinuation.getContext(), new IllegalStateException("'onNext' was called before 'onSubscribe'"));
            return;
        }
        if (this.FlutterError) {
            AwaitKt.IsEnabledMessage(cancellableContinuation.getContext(), "onNext");
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.IsEnabledMessageCompanion.ordinal()];
        if (i == 1 || i == 2) {
            if (this.IsEnabledMessageCompanion) {
                AwaitKt.IsEnabledMessageCompanion(this.FlutterError.getContext(), this.IsEnabledMessageCompanion);
                return;
            }
            this.IsEnabledMessageCompanion = true;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onNext$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    FlutterError();
                    return Unit.INSTANCE;
                }

                public final void FlutterError() {
                    subscription.cancel();
                }

                {
                    super(0);
                }
            };
            synchronized (this) {
                function0.invoke();
            }
            CancellableContinuation<T> cancellableContinuation2 = this.FlutterError;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m1872constructorimpl(p0));
            return;
        }
        if (i == 3 || i == 4 || i == 5) {
            if ((this.IsEnabledMessageCompanion == Mode.SINGLE || this.IsEnabledMessageCompanion == Mode.SINGLE_OR_DEFAULT) && this.IsEnabledMessageCompanion) {
                Function0<Unit> function02 = new Function0<Unit>() { // from class: kotlinx.coroutines.reactive.AwaitKt$awaitOne$2$1$onNext$2
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessageCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion() {
                        subscription.cancel();
                    }

                    {
                        super(0);
                    }
                };
                synchronized (this) {
                    function02.invoke();
                }
                if (this.FlutterError.ColorUtilsCompanion()) {
                    CancellableContinuation<T> cancellableContinuation3 = this.FlutterError;
                    Result.Companion companion2 = Result.INSTANCE;
                    StringBuilder sb = new StringBuilder("More than one onNext value for ");
                    sb.append(this.IsEnabledMessageCompanion);
                    cancellableContinuation3.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(new IllegalArgumentException(sb.toString()))));
                    return;
                }
                return;
            }
            this.IsEnabledMessage = p0;
            this.IsEnabledMessageCompanion = true;
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (!this.FlutterError) {
            this.FlutterError = true;
            if (this.IsEnabledMessageCompanion) {
                if (this.IsEnabledMessageCompanion == Mode.FIRST_OR_DEFAULT || this.IsEnabledMessageCompanion == Mode.FIRST || !this.FlutterError.ColorUtilsCompanion()) {
                    return;
                }
                CancellableContinuation<T> cancellableContinuation = this.FlutterError;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(this.IsEnabledMessage));
                return;
            }
            if (this.IsEnabledMessageCompanion == Mode.FIRST_OR_DEFAULT || this.IsEnabledMessageCompanion == Mode.SINGLE_OR_DEFAULT) {
                CancellableContinuation<T> cancellableContinuation2 = this.FlutterError;
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m1872constructorimpl(this.ColorUtilsCompanion));
                return;
            } else {
                if (this.FlutterError.ColorUtilsCompanion()) {
                    CancellableContinuation<T> cancellableContinuation3 = this.FlutterError;
                    Result.Companion companion3 = Result.INSTANCE;
                    StringBuilder sb = new StringBuilder("No value received via onNext for ");
                    sb.append(this.IsEnabledMessageCompanion);
                    cancellableContinuation3.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(new NoSuchElementException(sb.toString()))));
                    return;
                }
                return;
            }
        }
        AwaitKt.IsEnabledMessage(this.FlutterError.getContext(), "onComplete");
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable p0) {
        if (!this.FlutterError) {
            this.FlutterError = true;
            CancellableContinuation<T> cancellableContinuation = this.FlutterError;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(p0)));
            return;
        }
        AwaitKt.IsEnabledMessage(this.FlutterError.getContext(), "onError");
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.FIRST_OR_DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.LAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Mode.SINGLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Mode.SINGLE_OR_DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
