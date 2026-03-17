package io.reactivex.rxkotlin;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\rH\u0007¢\u0006\u0004\b\u000b\u0010\u000e\u001a*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u000f\u0010\u0004"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lio/reactivex/Maybe;", "cast", "(Lio/reactivex/Maybe;)Lio/reactivex/Maybe;", "T", "", "Lio/reactivex/MaybeSource;", "Lio/reactivex/Flowable;", "concatAll", "(Ljava/lang/Iterable;)Lio/reactivex/Flowable;", "mergeAllMaybes", "(Lio/reactivex/Flowable;)Lio/reactivex/Flowable;", "Lio/reactivex/Observable;", "(Lio/reactivex/Observable;)Lio/reactivex/Observable;", "ofType"}, k = 2, mv = {2, 2, 0})
public final class MaybeKt {
    @SchedulerSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Maybe<R> cast(Maybe<?> maybe) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Maybe<R> maybe2 = (Maybe<R>) maybe.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(maybe2, "");
        return maybe2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Maybe<R> ofType(Maybe<?> maybe) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Maybe<R> maybe2 = (Maybe<R>) maybe.ofType(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(maybe2, "");
        return maybe2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> mergeAllMaybes(Observable<Maybe<T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.flatMapMaybe(new Function<T, MaybeSource<? extends R>>() { // from class: io.reactivex.rxkotlin.MaybeKt.mergeAllMaybes.1
            @Override // io.reactivex.functions.Function
            public final Maybe<T> apply(Maybe<T> maybe) {
                return maybe;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> mergeAllMaybes(Flowable<Maybe<T>> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.flatMapMaybe(new Function<T, MaybeSource<? extends R>>() { // from class: io.reactivex.rxkotlin.MaybeKt.mergeAllMaybes.2
            @Override // io.reactivex.functions.Function
            public final Maybe<T> apply(Maybe<T> maybe) {
                return maybe;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> concatAll(Iterable<? extends MaybeSource<T>> iterable) {
        Flowable<T> flowableConcat = Maybe.concat(iterable);
        Intrinsics.checkExpressionValueIsNotNull(flowableConcat, "");
        return flowableConcat;
    }
}
