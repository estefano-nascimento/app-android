package io.reactivex.rxkotlin;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0086\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000e"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lio/reactivex/Single;", "cast", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "T", "", "Lio/reactivex/SingleSource;", "Lio/reactivex/Flowable;", "concatAll", "(Ljava/lang/Iterable;)Lio/reactivex/Flowable;", "mergeAllSingles", "(Lio/reactivex/Flowable;)Lio/reactivex/Flowable;", "Lio/reactivex/Observable;", "(Lio/reactivex/Observable;)Lio/reactivex/Observable;"}, k = 2, mv = {2, 2, 0})
public final class SingleKt {
    public static final /* synthetic */ <R> Single<R> cast(Single<?> single) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Single<R> single2 = (Single<R>) single.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(single2, "");
        return single2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> mergeAllSingles(Observable<Single<T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.flatMapSingle(new Function<T, SingleSource<? extends R>>() { // from class: io.reactivex.rxkotlin.SingleKt.mergeAllSingles.1
            @Override // io.reactivex.functions.Function
            public final Single<T> apply(Single<T> single) {
                return single;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> mergeAllSingles(Flowable<Single<T>> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.flatMapSingle(new Function<T, SingleSource<? extends R>>() { // from class: io.reactivex.rxkotlin.SingleKt.mergeAllSingles.2
            @Override // io.reactivex.functions.Function
            public final Single<T> apply(Single<T> single) {
                return single;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> concatAll(Iterable<? extends SingleSource<T>> iterable) {
        Flowable<T> flowableConcat = Single.concat(iterable);
        Intrinsics.checkExpressionValueIsNotNull(flowableConcat, "");
        return flowableConcat;
    }
}
