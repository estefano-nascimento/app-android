package io.reactivex.rxkotlin;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgression;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a[\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00062\u001f\b\u0004\u0010\n\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\b¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u0004\u001a/\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000f\u001a1\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0004\u001a1\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0004\u001aP\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\b\u0004\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0007H\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u000f\u001a/\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0004\u001a1\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u000f\u001a*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u0019\u0010\u0004\u001a/\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u0004\u001a/\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\u001b\u0010\u0004\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001aK\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#0\"\"\b\b\u0000\u0010\u001f*\u00020\u0000\"\b\b\u0001\u0010 *\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!0\u0002H\u0007¢\u0006\u0004\b$\u0010%\u001aQ\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010&0#0\"\"\b\b\u0000\u0010\u001f*\u00020\u0000\"\b\b\u0001\u0010 *\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!0\u0002H\u0007¢\u0006\u0004\b'\u0010%\u001a)\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000(H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020,0\u0002*\u00020+H\u0007¢\u0006\u0004\b)\u0010-\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020/0\u0002*\u00020.H\u0007¢\u0006\u0004\b)\u00100\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u0002020\u0002*\u000201H\u0007¢\u0006\u0004\b)\u00103\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u0002050\u0002*\u000204H\u0007¢\u0006\u0004\b)\u00106\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u0002080\u0002*\u000207H\u0007¢\u0006\u0004\b)\u00109\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020;0\u0002*\u00020:H\u0007¢\u0006\u0004\b)\u0010<\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020>0\u0002*\u00020=H\u0007¢\u0006\u0004\b)\u0010?\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020A0\u0002*\u00020@H\u0007¢\u0006\u0004\b)\u0010B\u001a)\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b)\u0010\u000f\u001a)\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0007¢\u0006\u0004\b)\u0010C\u001a\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020;0\u0002*\u00020DH\u0007¢\u0006\u0004\b)\u0010E\u001a)\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0007¢\u0006\u0004\b)\u0010F\u001a[\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00062\u001f\b\u0004\u0010G\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\t\u0012\u0004\u0012\u00028\u00010\u0007H\u0087\b¢\u0006\u0004\bH\u0010\f"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lio/reactivex/Observable;", "cast", "(Lio/reactivex/Observable;)Lio/reactivex/Observable;", "T", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "combineFunction", "combineLatest", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Observable;", "concatAll", "Lio/reactivex/ObservableSource;", "(Ljava/lang/Iterable;)Lio/reactivex/Observable;", "concatMapIterable", "flatMapIterable", "Lkotlin/sequences/Sequence;", "body", "flatMapSequence", "(Lio/reactivex/Observable;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Observable;", "merge", "mergeAll", "mergeDelayError", "ofType", "switchLatest", "switchOnNext", "", "toIterable", "(Ljava/util/Iterator;)Ljava/lang/Iterable;", "A", "B", "Lkotlin/Pair;", "Lio/reactivex/Single;", "", "toMap", "(Lio/reactivex/Observable;)Lio/reactivex/Single;", "", "toMultimap", "", "toObservable", "([Ljava/lang/Object;)Lio/reactivex/Observable;", "", "", "([Z)Lio/reactivex/Observable;", "", "", "([B)Lio/reactivex/Observable;", "", "", "([C)Lio/reactivex/Observable;", "", "", "([D)Lio/reactivex/Observable;", "", "", "([F)Lio/reactivex/Observable;", "", "", "([I)Lio/reactivex/Observable;", "", "", "([J)Lio/reactivex/Observable;", "", "", "([S)Lio/reactivex/Observable;", "(Ljava/util/Iterator;)Lio/reactivex/Observable;", "Lkotlin/ranges/IntProgression;", "(Lkotlin/ranges/IntProgression;)Lio/reactivex/Observable;", "(Lkotlin/sequences/Sequence;)Lio/reactivex/Observable;", "zipFunction", "zip"}, k = 2, mv = {2, 2, 0})
public final class ObservableKt {
    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Boolean> toObservable(boolean[] zArr) {
        return toObservable(ArraysKt.asIterable(zArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Byte> toObservable(byte[] bArr) {
        return toObservable(ArraysKt.asIterable(bArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Character> toObservable(char[] cArr) {
        return toObservable(ArraysKt.asIterable(cArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Short> toObservable(short[] sArr) {
        return toObservable(ArraysKt.asIterable(sArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Integer> toObservable(int[] iArr) {
        return toObservable(ArraysKt.asIterable(iArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Long> toObservable(long[] jArr) {
        return toObservable(ArraysKt.asIterable(jArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Float> toObservable(float[] fArr) {
        return toObservable(ArraysKt.asIterable(fArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Double> toObservable(double[] dArr) {
        return toObservable(ArraysKt.asIterable(dArr));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> toObservable(T[] tArr) {
        Observable<T> observableFromArray = Observable.fromArray(Arrays.copyOf(tArr, tArr.length));
        Intrinsics.checkExpressionValueIsNotNull(observableFromArray, "");
        return observableFromArray;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final Observable<Integer> toObservable(IntProgression intProgression) {
        if (intProgression.getStep() != 1 || ((long) intProgression.getLast()) - ((long) intProgression.getFirst()) >= 2147483647L) {
            Observable<Integer> observableFromIterable = Observable.fromIterable(intProgression);
            Intrinsics.checkExpressionValueIsNotNull(observableFromIterable, "");
            return observableFromIterable;
        }
        Observable<Integer> observableRange = Observable.range(intProgression.getFirst(), Math.max(0, (intProgression.getLast() - intProgression.getFirst()) + 1));
        Intrinsics.checkExpressionValueIsNotNull(observableRange, "");
        return observableRange;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> toObservable(Iterator<? extends T> it) {
        return toObservable(toIterable(it));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> toObservable(Iterable<? extends T> iterable) {
        Observable<T> observableFromIterable = Observable.fromIterable(iterable);
        Intrinsics.checkExpressionValueIsNotNull(observableFromIterable, "");
        return observableFromIterable;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> toObservable(Sequence<? extends T> sequence) {
        return toObservable(SequencesKt.asIterable(sequence));
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> merge(Iterable<? extends Observable<? extends T>> iterable) {
        Observable<T> observableMerge = Observable.merge(toObservable(iterable));
        Intrinsics.checkExpressionValueIsNotNull(observableMerge, "");
        return observableMerge;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> mergeDelayError(Iterable<? extends Observable<? extends T>> iterable) {
        Observable<T> observableMergeDelayError = Observable.mergeDelayError(toObservable(iterable));
        Intrinsics.checkExpressionValueIsNotNull(observableMergeDelayError, "");
        return observableMergeDelayError;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> flatMapIterable(Observable<? extends Iterable<? extends T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.flatMapIterable(new Function<T, Iterable<? extends U>>() { // from class: io.reactivex.rxkotlin.ObservableKt.flatMapIterable.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Function
            public final Iterable<T> apply(Iterable<? extends T> iterable) {
                return iterable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> concatMapIterable(Observable<? extends Iterable<? extends T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.concatMapIterable(new Function<T, Iterable<? extends U>>() { // from class: io.reactivex.rxkotlin.ObservableKt.concatMapIterable.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.Function
            public final Iterable<T> apply(Iterable<? extends T> iterable) {
                return iterable;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T, R> Observable<R> flatMapSequence(Observable<T> observable, final Function1<? super T, ? extends Sequence<? extends R>> function1) {
        Observable<R> observableFlatMap = observable.flatMap(new Function<T, ObservableSource<? extends R>>() { // from class: io.reactivex.rxkotlin.ObservableKt.flatMapSequence.1
            @Override // io.reactivex.functions.Function
            public final Observable<R> apply(T t) {
                return ObservableKt.toObservable((Sequence) function1.invoke(t));
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableFlatMap, "");
        return observableFlatMap;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T, R> Observable<R> combineLatest(Iterable<? extends Observable<T>> iterable, final Function1<? super List<? extends T>, ? extends R> function1) {
        Observable<R> observableCombineLatest = Observable.combineLatest(iterable, new Function<Object[], R>() { // from class: io.reactivex.rxkotlin.ObservableKt.combineLatest.1
            @Override // io.reactivex.functions.Function
            public final R apply(Object[] objArr) {
                Function1 function12 = function1;
                List listAsList = ArraysKt.asList(objArr);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsList, 10));
                for (T t : listAsList) {
                    if (t == null) {
                        throw new TypeCastException("null cannot be cast to non-null type T");
                    }
                    arrayList.add(t);
                }
                return (R) function12.invoke(arrayList);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableCombineLatest, "");
        return observableCombineLatest;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T, R> Observable<R> zip(Iterable<? extends Observable<T>> iterable, final Function1<? super List<? extends T>, ? extends R> function1) {
        Observable<R> observableZip = Observable.zip(iterable, new Function<Object[], R>() { // from class: io.reactivex.rxkotlin.ObservableKt.zip.1
            @Override // io.reactivex.functions.Function
            public final R apply(Object[] objArr) {
                Function1 function12 = function1;
                List listAsList = ArraysKt.asList(objArr);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAsList, 10));
                for (T t : listAsList) {
                    if (t == null) {
                        throw new TypeCastException("null cannot be cast to non-null type T");
                    }
                    arrayList.add(t);
                }
                return (R) function12.invoke(arrayList);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableZip, "");
        return observableZip;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Observable<R> cast(Observable<?> observable) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Observable<R> observable2 = (Observable<R>) observable.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Observable<R> ofType(Observable<?> observable) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Observable<R> observable2 = (Observable<R>) observable.ofType(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.reactivex.rxkotlin.ObservableKt$toIterable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/reactivex/rxkotlin/ObservableKt$toIterable$1;", "", "", "iterator", "()Ljava/util/Iterator;"}, k = 1, mv = {2, 2, 0})
    public static final class C06701<T> implements Iterable<T>, KMappedMarker {
        final /* synthetic */ Iterator $this_toIterable;

        C06701(Iterator<? extends T> it) {
            this.$this_toIterable = it;
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return this.$this_toIterable;
        }
    }

    private static final <T> Iterable<T> toIterable(Iterator<? extends T> it) {
        return new C06701(it);
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> mergeAll(Observable<Observable<T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.flatMap(new Function<T, ObservableSource<? extends R>>() { // from class: io.reactivex.rxkotlin.ObservableKt.mergeAll.1
            @Override // io.reactivex.functions.Function
            public final Observable<T> apply(Observable<T> observable3) {
                return observable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> concatAll(Observable<Observable<T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.concatMap(new Function<T, ObservableSource<? extends R>>() { // from class: io.reactivex.rxkotlin.ObservableKt.concatAll.1
            @Override // io.reactivex.functions.Function
            public final Observable<T> apply(Observable<T> observable3) {
                return observable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> switchLatest(Observable<Observable<T>> observable) {
        Observable<T> observable2 = (Observable<T>) observable.switchMap(new Function<T, ObservableSource<? extends R>>() { // from class: io.reactivex.rxkotlin.ObservableKt.switchLatest.1
            @Override // io.reactivex.functions.Function
            public final Observable<T> apply(Observable<T> observable3) {
                return observable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observable2, "");
        return observable2;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> switchOnNext(Observable<Observable<T>> observable) {
        Observable<T> observableSwitchOnNext = Observable.switchOnNext(observable);
        Intrinsics.checkExpressionValueIsNotNull(observableSwitchOnNext, "");
        return observableSwitchOnNext;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <A, B> Single<Map<A, B>> toMap(Observable<Pair<A, B>> observable) {
        Single<Map<A, B>> single = (Single<Map<A, B>>) observable.toMap(new Function<T, K>() { // from class: io.reactivex.rxkotlin.ObservableKt.toMap.1
            /* JADX WARN: Type inference failed for: r1v1, types: [A, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final A apply(Pair<? extends A, ? extends B> pair) {
                return pair.getFirst();
            }
        }, new Function<T, V>() { // from class: io.reactivex.rxkotlin.ObservableKt.toMap.2
            /* JADX WARN: Type inference failed for: r1v1, types: [B, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final B apply(Pair<? extends A, ? extends B> pair) {
                return pair.getSecond();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(single, "");
        return single;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <A, B> Single<Map<A, Collection<B>>> toMultimap(Observable<Pair<A, B>> observable) {
        Single<Map<A, Collection<B>>> single = (Single<Map<A, Collection<B>>>) observable.toMultimap(new Function<T, K>() { // from class: io.reactivex.rxkotlin.ObservableKt.toMultimap.1
            /* JADX WARN: Type inference failed for: r1v1, types: [A, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final A apply(Pair<? extends A, ? extends B> pair) {
                return pair.getFirst();
            }
        }, new Function<T, V>() { // from class: io.reactivex.rxkotlin.ObservableKt.toMultimap.2
            /* JADX WARN: Type inference failed for: r1v1, types: [B, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final B apply(Pair<? extends A, ? extends B> pair) {
                return pair.getSecond();
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(single, "");
        return single;
    }

    @SchedulerSupport
    @CheckReturnValue
    public static final <T> Observable<T> concatAll(Iterable<? extends ObservableSource<T>> iterable) {
        Observable<T> observableConcat = Observable.concat(iterable);
        Intrinsics.checkExpressionValueIsNotNull(observableConcat, "");
        return observableConcat;
    }
}
