package io.reactivex.rxkotlin;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntProgression;
import kotlin.reflect.KDeclarationContainer;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¸\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0003\u001a*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001aM\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\b\b\u0010\t\u001ak\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\r0\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000\"\b\b\u0002\u0010\n*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u000e\u001a[\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u000f2\u001f\b\u0004\u0010\u0013\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0002\b\u0012\u0012\u0004\u0012\u00028\u00010\u0010H\u0087\b¢\u0006\u0004\b\b\u0010\u0014\u001a/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0004\u001a/\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0017\u001aP\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\b\u0004\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u0010H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u000fH\u0007¢\u0006\u0004\b\u001c\u0010\u0017\u001a/\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u0004\u001a1\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00020\u000fH\u0007¢\u0006\u0004\b\u001e\u0010\u0017\u001a*\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0087\b¢\u0006\u0004\b\u001f\u0010\u0004\u001a/\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b \u0010\u0004\u001a/\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002H\u0007¢\u0006\u0004\b!\u0010\u0004\u001a)\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\"H\u0007¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020&0\u0002*\u00020%H\u0007¢\u0006\u0004\b#\u0010'\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020)0\u0002*\u00020(H\u0007¢\u0006\u0004\b#\u0010*\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020,0\u0002*\u00020+H\u0007¢\u0006\u0004\b#\u0010-\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020/0\u0002*\u00020.H\u0007¢\u0006\u0004\b#\u00100\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u0002020\u0002*\u000201H\u0007¢\u0006\u0004\b#\u00103\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u0002050\u0002*\u000204H\u0007¢\u0006\u0004\b#\u00106\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u0002080\u0002*\u000207H\u0007¢\u0006\u0004\b#\u00109\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020;0\u0002*\u00020:H\u0007¢\u0006\u0004\b#\u0010<\u001a)\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0007¢\u0006\u0004\b#\u0010\u0017\u001a'\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000=¢\u0006\u0004\b#\u0010>\u001a\u0019\u0010#\u001a\b\u0012\u0004\u0012\u0002050\u0002*\u00020?H\u0007¢\u0006\u0004\b#\u0010@\u001a'\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b#\u0010A\u001a)\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0005*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000=H\u0002¢\u0006\u0004\bB\u0010C\u001aK\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010G0F\"\b\b\u0000\u0010D*\u00020\u0000\"\b\b\u0001\u0010E*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0002H\u0007¢\u0006\u0004\bH\u0010I\u001aQ\u0010K\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010J0G0F\"\b\b\u0000\u0010D*\u00020\u0000\"\b\b\u0001\u0010E*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0002H\u0007¢\u0006\u0004\bK\u0010I\u001a[\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\b\b\u0000\u0010\u0005*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u000f2\u001f\b\u0004\u0010L\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0002\b\u0012\u0012\u0004\u0012\u00028\u00010\u0010H\u0087\b¢\u0006\u0004\bM\u0010\u0014"}, d2 = {"", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lio/reactivex/Flowable;", "cast", "(Lio/reactivex/Flowable;)Lio/reactivex/Flowable;", "T", "flowable", "Lkotlin/Pair;", "combineLatest", "(Lio/reactivex/Flowable;Lio/reactivex/Flowable;)Lio/reactivex/Flowable;", CoreConstants.Wrapper.Type.UNITY, "flowable1", "flowable2", "Lkotlin/Triple;", "(Lio/reactivex/Flowable;Lio/reactivex/Flowable;Lio/reactivex/Flowable;)Lio/reactivex/Flowable;", "", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "combineFunction", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Flowable;", "concatAll", "Lorg/reactivestreams/Publisher;", "(Ljava/lang/Iterable;)Lio/reactivex/Flowable;", "Lkotlin/sequences/Sequence;", "body", "flatMapSequence", "(Lio/reactivex/Flowable;Lkotlin/jvm/functions/Function1;)Lio/reactivex/Flowable;", "merge", "mergeAll", "mergeDelayError", "ofType", "switchLatest", "switchOnNext", "", "toFlowable", "([Ljava/lang/Object;)Lio/reactivex/Flowable;", "", "", "([Z)Lio/reactivex/Flowable;", "", "", "([B)Lio/reactivex/Flowable;", "", "", "([C)Lio/reactivex/Flowable;", "", "", "([D)Lio/reactivex/Flowable;", "", "", "([F)Lio/reactivex/Flowable;", "", "", "([I)Lio/reactivex/Flowable;", "", "", "([J)Lio/reactivex/Flowable;", "", "", "([S)Lio/reactivex/Flowable;", "", "(Ljava/util/Iterator;)Lio/reactivex/Flowable;", "Lkotlin/ranges/IntProgression;", "(Lkotlin/ranges/IntProgression;)Lio/reactivex/Flowable;", "(Lkotlin/sequences/Sequence;)Lio/reactivex/Flowable;", "toIterable", "(Ljava/util/Iterator;)Ljava/lang/Iterable;", "A", "B", "Lio/reactivex/Single;", "", "toMap", "(Lio/reactivex/Flowable;)Lio/reactivex/Single;", "", "toMultimap", "zipFunction", "zip"}, k = 2, mv = {2, 2, 0})
public final class FlowableKt {
    @CheckReturnValue
    public static final Flowable<Boolean> toFlowable(boolean[] zArr) {
        return toFlowable(ArraysKt.asIterable(zArr));
    }

    @CheckReturnValue
    public static final Flowable<Byte> toFlowable(byte[] bArr) {
        return toFlowable(ArraysKt.asIterable(bArr));
    }

    @CheckReturnValue
    public static final Flowable<Character> toFlowable(char[] cArr) {
        return toFlowable(ArraysKt.asIterable(cArr));
    }

    @CheckReturnValue
    public static final Flowable<Short> toFlowable(short[] sArr) {
        return toFlowable(ArraysKt.asIterable(sArr));
    }

    @CheckReturnValue
    public static final Flowable<Integer> toFlowable(int[] iArr) {
        return toFlowable(ArraysKt.asIterable(iArr));
    }

    @CheckReturnValue
    public static final Flowable<Long> toFlowable(long[] jArr) {
        return toFlowable(ArraysKt.asIterable(jArr));
    }

    @CheckReturnValue
    public static final Flowable<Float> toFlowable(float[] fArr) {
        return toFlowable(ArraysKt.asIterable(fArr));
    }

    @CheckReturnValue
    public static final Flowable<Double> toFlowable(double[] dArr) {
        return toFlowable(ArraysKt.asIterable(dArr));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> toFlowable(T[] tArr) {
        Flowable<T> flowableFromArray = Flowable.fromArray(Arrays.copyOf(tArr, tArr.length));
        Intrinsics.checkExpressionValueIsNotNull(flowableFromArray, "");
        return flowableFromArray;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final Flowable<Integer> toFlowable(IntProgression intProgression) {
        if (intProgression.getStep() != 1 || ((long) intProgression.getLast()) - ((long) intProgression.getFirst()) >= 2147483647L) {
            Flowable<Integer> flowableFromIterable = Flowable.fromIterable(intProgression);
            Intrinsics.checkExpressionValueIsNotNull(flowableFromIterable, "");
            return flowableFromIterable;
        }
        Flowable<Integer> flowableRange = Flowable.range(intProgression.getFirst(), Math.max(0, (intProgression.getLast() - intProgression.getFirst()) + 1));
        Intrinsics.checkExpressionValueIsNotNull(flowableRange, "");
        return flowableRange;
    }

    public static final <T> Flowable<T> toFlowable(Iterator<? extends T> it) {
        return toFlowable(toIterable(it));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> toFlowable(Iterable<? extends T> iterable) {
        Flowable<T> flowableFromIterable = Flowable.fromIterable(iterable);
        Intrinsics.checkExpressionValueIsNotNull(flowableFromIterable, "");
        return flowableFromIterable;
    }

    public static final <T> Flowable<T> toFlowable(Sequence<? extends T> sequence) {
        return toFlowable(SequencesKt.asIterable(sequence));
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> merge(Iterable<? extends Flowable<? extends T>> iterable) {
        Flowable<T> flowableMerge = Flowable.merge(toFlowable(iterable));
        Intrinsics.checkExpressionValueIsNotNull(flowableMerge, "");
        return flowableMerge;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> mergeDelayError(Iterable<? extends Flowable<? extends T>> iterable) {
        Flowable<T> flowableMergeDelayError = Flowable.mergeDelayError(toFlowable(iterable));
        Intrinsics.checkExpressionValueIsNotNull(flowableMergeDelayError, "");
        return flowableMergeDelayError;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T, R> Flowable<R> flatMapSequence(Flowable<T> flowable, final Function1<? super T, ? extends Sequence<? extends R>> function1) {
        Flowable<R> flowableFlatMap = flowable.flatMap(new Function<T, Publisher<? extends R>>() { // from class: io.reactivex.rxkotlin.FlowableKt.flatMapSequence.1
            @Override // io.reactivex.functions.Function
            public final Flowable<R> apply(T t) {
                return FlowableKt.toFlowable((Sequence) function1.invoke(t));
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowableFlatMap, "");
        return flowableFlatMap;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T, R> Flowable<R> combineLatest(Iterable<? extends Flowable<T>> iterable, final Function1<? super List<? extends T>, ? extends R> function1) {
        Flowable<R> flowableCombineLatest = Flowable.combineLatest(iterable, new Function<Object[], R>() { // from class: io.reactivex.rxkotlin.FlowableKt.combineLatest.1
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
        Intrinsics.checkExpressionValueIsNotNull(flowableCombineLatest, "");
        return flowableCombineLatest;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T, R> Flowable<R> zip(Iterable<? extends Flowable<T>> iterable, final Function1<? super List<? extends T>, ? extends R> function1) {
        Flowable<R> flowableZip = Flowable.zip(iterable, new Function<Object[], R>() { // from class: io.reactivex.rxkotlin.FlowableKt.zip.1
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
        Intrinsics.checkExpressionValueIsNotNull(flowableZip, "");
        return flowableZip;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Flowable<R> cast(Flowable<?> flowable) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Flowable<R> flowable2 = (Flowable<R>) flowable.cast(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final /* synthetic */ <R> Flowable<R> ofType(Flowable<?> flowable) {
        Intrinsics.reifiedOperationMarker(4, CoreConstants.Wrapper.Type.REACT_NATIVE);
        Flowable<R> flowable2 = (Flowable<R>) flowable.ofType(Object.class);
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: io.reactivex.rxkotlin.FlowableKt$toIterable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/reactivex/rxkotlin/FlowableKt$toIterable$1;", "", "", "iterator", "()Ljava/util/Iterator;"}, k = 1, mv = {2, 2, 0})
    public static final class C06451<T> implements Iterable<T>, KMappedMarker {
        final /* synthetic */ Iterator $this_toIterable;

        C06451(Iterator<? extends T> it) {
            this.$this_toIterable = it;
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return this.$this_toIterable;
        }
    }

    private static final <T> Iterable<T> toIterable(Iterator<? extends T> it) {
        return new C06451(it);
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: renamed from: io.reactivex.rxkotlin.FlowableKt$combineLatest$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u000b\u0010\u0004\u001a\u00078\u0000¢\u0006\u0002\b\u00032\u000b\u0010\u0005\u001a\u00078\u0001¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "T", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/ParameterName;", "p1", "p2", "Lkotlin/Pair;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
    static final /* synthetic */ class AnonymousClass2<R, T> extends FunctionReference implements Function2<T, R, Pair<? extends T, ? extends R>> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlin.jvm.functions.Function2
        public final Pair<T, R> invoke(T t, R r) {
            Intrinsics.checkParameterIsNotNull(t, "");
            Intrinsics.checkParameterIsNotNull(r, "");
            return new Pair<>(t, r);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/Object;Ljava/lang/Object;)V";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Pair.class);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        AnonymousClass2() {
            super(2);
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T, R> Flowable<Pair<T, R>> combineLatest(Flowable<T> flowable, Flowable<R> flowable2) {
        Flowable<T> flowable3 = flowable;
        Flowable<R> flowable4 = flowable2;
        final AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        Object obj = anonymousClass2;
        if (anonymousClass2 != null) {
            obj = new BiFunction() { // from class: io.reactivex.rxkotlin.FlowableKt$sam$io_reactivex_functions_BiFunction$0
                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj2, Object obj3) {
                    return anonymousClass2.invoke(obj2, obj3);
                }
            };
        }
        Flowable<Pair<T, R>> flowableCombineLatest = Flowable.combineLatest(flowable3, flowable4, (BiFunction) obj);
        Intrinsics.checkExpressionValueIsNotNull(flowableCombineLatest, "");
        return flowableCombineLatest;
    }

    /* JADX INFO: Add missing generic type declarations: [R, T, U] */
    /* JADX INFO: renamed from: io.reactivex.rxkotlin.FlowableKt$combineLatest$3, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u000b\u0010\u0005\u001a\u00078\u0000¢\u0006\u0002\b\u00042\u000b\u0010\u0006\u001a\u00078\u0001¢\u0006\u0002\b\u00042\u000b\u0010\u0007\u001a\u00078\u0002¢\u0006\u0002\b\u0004¢\u0006\u0004\b\t\u0010\n"}, d2 = {"", "T", CoreConstants.Wrapper.Type.REACT_NATIVE, CoreConstants.Wrapper.Type.UNITY, "Lkotlin/ParameterName;", "p1", "p2", "p3", "Lkotlin/Triple;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Triple;"}, k = 3, mv = {2, 2, 0})
    static final /* synthetic */ class AnonymousClass3<R, T, U> extends FunctionReference implements Function3<T, R, U, Triple<? extends T, ? extends R, ? extends U>> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        @Override // kotlin.jvm.functions.Function3
        public final Triple<T, R, U> invoke(T t, R r, U u) {
            Intrinsics.checkParameterIsNotNull(t, "");
            Intrinsics.checkParameterIsNotNull(r, "");
            Intrinsics.checkParameterIsNotNull(u, "");
            return new Triple<>(t, r, u);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Triple.class);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        AnonymousClass3() {
            super(3);
        }
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T, R, U> Flowable<Triple<T, R, U>> combineLatest(Flowable<T> flowable, Flowable<R> flowable2, Flowable<U> flowable3) {
        Flowable<T> flowable4 = flowable;
        Flowable<R> flowable5 = flowable2;
        Flowable<U> flowable6 = flowable3;
        final AnonymousClass3 anonymousClass3 = AnonymousClass3.INSTANCE;
        Object obj = anonymousClass3;
        if (anonymousClass3 != null) {
            obj = new io.reactivex.functions.Function3() { // from class: io.reactivex.rxkotlin.FlowableKt$sam$io_reactivex_functions_Function3$0
                @Override // io.reactivex.functions.Function3
                public final /* synthetic */ Object apply(Object obj2, Object obj3, Object obj4) {
                    return anonymousClass3.invoke(obj2, obj3, obj4);
                }
            };
        }
        Flowable<Triple<T, R, U>> flowableCombineLatest = Flowable.combineLatest(flowable4, flowable5, flowable6, (io.reactivex.functions.Function3) obj);
        Intrinsics.checkExpressionValueIsNotNull(flowableCombineLatest, "");
        return flowableCombineLatest;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> mergeAll(Flowable<Flowable<T>> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.flatMap(new Function<T, Publisher<? extends R>>() { // from class: io.reactivex.rxkotlin.FlowableKt.mergeAll.1
            @Override // io.reactivex.functions.Function
            public final Flowable<T> apply(Flowable<T> flowable3) {
                return flowable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> concatAll(Flowable<Flowable<T>> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.concatMap(new Function<T, Publisher<? extends R>>() { // from class: io.reactivex.rxkotlin.FlowableKt.concatAll.1
            @Override // io.reactivex.functions.Function
            public final Flowable<T> apply(Flowable<T> flowable3) {
                return flowable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> switchLatest(Flowable<Flowable<T>> flowable) {
        Flowable<T> flowable2 = (Flowable<T>) flowable.switchMap(new Function<T, Publisher<? extends R>>() { // from class: io.reactivex.rxkotlin.FlowableKt.switchLatest.1
            @Override // io.reactivex.functions.Function
            public final Flowable<T> apply(Flowable<T> flowable3) {
                return flowable3;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(flowable2, "");
        return flowable2;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> switchOnNext(Flowable<Flowable<T>> flowable) {
        Flowable<T> flowableSwitchOnNext = Flowable.switchOnNext(flowable);
        Intrinsics.checkExpressionValueIsNotNull(flowableSwitchOnNext, "");
        return flowableSwitchOnNext;
    }

    @SchedulerSupport
    @BackpressureSupport
    @CheckReturnValue
    public static final <A, B> Single<Map<A, B>> toMap(Flowable<Pair<A, B>> flowable) {
        Single<Map<A, B>> single = (Single<Map<A, B>>) flowable.toMap(new Function<T, K>() { // from class: io.reactivex.rxkotlin.FlowableKt.toMap.1
            /* JADX WARN: Type inference failed for: r1v1, types: [A, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final A apply(Pair<? extends A, ? extends B> pair) {
                return pair.getFirst();
            }
        }, new Function<T, V>() { // from class: io.reactivex.rxkotlin.FlowableKt.toMap.2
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
    @BackpressureSupport
    @CheckReturnValue
    public static final <A, B> Single<Map<A, Collection<B>>> toMultimap(Flowable<Pair<A, B>> flowable) {
        Single<Map<A, Collection<B>>> single = (Single<Map<A, Collection<B>>>) flowable.toMultimap(new Function<T, K>() { // from class: io.reactivex.rxkotlin.FlowableKt.toMultimap.1
            /* JADX WARN: Type inference failed for: r1v1, types: [A, java.lang.Object] */
            @Override // io.reactivex.functions.Function
            public final A apply(Pair<? extends A, ? extends B> pair) {
                return pair.getFirst();
            }
        }, new Function<T, V>() { // from class: io.reactivex.rxkotlin.FlowableKt.toMultimap.2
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
    @BackpressureSupport
    @CheckReturnValue
    public static final <T> Flowable<T> concatAll(Iterable<? extends Publisher<T>> iterable) {
        Flowable<T> flowableConcat = Flowable.concat(iterable);
        Intrinsics.checkExpressionValueIsNotNull(flowableConcat, "");
        return flowableConcat;
    }
}
