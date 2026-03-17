package io.reactivex.rxkotlin;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Action;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u0006\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\bH\u0007¢\u0006\u0004\b\u0006\u0010\t\u001a\u0017\u0010\f\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\f\u001a\u00020\u0002*\u00020\u000e¢\u0006\u0004\b\f\u0010\u000f\u001a\u0019\u0010\f\u001a\u00020\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0010¢\u0006\u0004\b\f\u0010\u0011\u001a\u0019\u0010\f\u001a\u00020\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0012¢\u0006\u0004\b\f\u0010\u0013"}, d2 = {"", "Lio/reactivex/CompletableSource;", "Lio/reactivex/Completable;", "concatAll", "(Ljava/lang/Iterable;)Lio/reactivex/Completable;", "Lio/reactivex/Flowable;", "mergeAllCompletables", "(Lio/reactivex/Flowable;)Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "(Lio/reactivex/Observable;)Lio/reactivex/Completable;", "Lkotlin/Function0;", "", "toCompletable", "(Lkotlin/jvm/functions/Function0;)Lio/reactivex/Completable;", "Lio/reactivex/functions/Action;", "(Lio/reactivex/functions/Action;)Lio/reactivex/Completable;", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Lio/reactivex/Completable;", "Ljava/util/concurrent/Future;", "(Ljava/util/concurrent/Future;)Lio/reactivex/Completable;"}, k = 2, mv = {2, 2, 0})
public final class CompletableKt {
    public static final Completable toCompletable(Action action) {
        Completable completableFromAction = Completable.fromAction(action);
        Intrinsics.checkExpressionValueIsNotNull(completableFromAction, "");
        return completableFromAction;
    }

    public static final Completable toCompletable(Callable<? extends Object> callable) {
        Completable completableFromCallable = Completable.fromCallable(callable);
        Intrinsics.checkExpressionValueIsNotNull(completableFromCallable, "");
        return completableFromCallable;
    }

    public static final Completable toCompletable(Future<? extends Object> future) {
        Completable completableFromFuture = Completable.fromFuture(future);
        Intrinsics.checkExpressionValueIsNotNull(completableFromFuture, "");
        return completableFromFuture;
    }

    public static final Completable toCompletable(final Function0<? extends Object> function0) {
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: io.reactivex.rxkotlin.CompletableKt$sam$java_util_concurrent_Callable$0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return function0.invoke();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(completableFromCallable, "");
        return completableFromCallable;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Completable mergeAllCompletables(Observable<Completable> observable) {
        Completable completableFlatMapCompletable = observable.flatMapCompletable(new Function<Completable, CompletableSource>() { // from class: io.reactivex.rxkotlin.CompletableKt.mergeAllCompletables.1
            @Override // io.reactivex.functions.Function
            public final Completable apply(Completable completable) {
                return completable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(completableFlatMapCompletable, "");
        return completableFlatMapCompletable;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final Completable mergeAllCompletables(Flowable<Completable> flowable) {
        Completable completableFlatMapCompletable = flowable.flatMapCompletable(new Function<Completable, CompletableSource>() { // from class: io.reactivex.rxkotlin.CompletableKt.mergeAllCompletables.2
            @Override // io.reactivex.functions.Function
            public final Completable apply(Completable completable) {
                return completable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(completableFlatMapCompletable, "");
        return completableFlatMapCompletable;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Completable concatAll(Iterable<? extends CompletableSource> iterable) {
        Completable completableConcat = Completable.concat(iterable);
        Intrinsics.checkExpressionValueIsNotNull(completableConcat, "");
        return completableConcat;
    }
}
