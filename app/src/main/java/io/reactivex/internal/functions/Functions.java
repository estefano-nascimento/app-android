package io.reactivex.internal.functions;

import io.reactivex.Notification;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class Functions {
    static final Function<Object, Object> WakelockPlusApi = new Identity();
    public static final Runnable ToggleMessage = new EmptyRunnable();
    public static final Action ColorUtilsCompanion = new EmptyAction();
    static final Consumer<Object> IsEnabledMessage = new EmptyConsumer();
    public static final Consumer<Throwable> ToggleMessageCompanion = new ErrorConsumer();
    public static final Consumer<Throwable> WakelockPlusApiCompanioncodec2 = new OnErrorMissingConsumer();
    public static final LongConsumer IsEnabledMessageCompanion = new EmptyLongConsumer();
    static final Predicate<Object> ColorUtils = new TruePredicate();
    static final Predicate<Object> FlutterError = new FalsePredicate();
    static final Callable<Object> Messages_gKt = new NullCallable();
    static final Comparator<Object> WakelockPlusApiCompanion = new NaturalObjectComparator();
    public static final Consumer<Subscription> ArtificialStackFrames = new MaxRequestSubscription();

    private Functions() {
        throw new IllegalStateException("No instances!");
    }

    public static <T1, T2, R> Function<Object[], R> FlutterError(BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.ColorUtils(biFunction, "f is null");
        return new Array2Func(biFunction);
    }

    public static <T1, T2, T3, R> Function<Object[], R> FlutterError(Function3<T1, T2, T3, R> function3) {
        ObjectHelper.ColorUtils(function3, "f is null");
        return new Array3Func(function3);
    }

    public static <T1, T2, T3, T4, R> Function<Object[], R> ColorUtils(Function4<T1, T2, T3, T4, R> function4) {
        ObjectHelper.ColorUtils(function4, "f is null");
        return new Array4Func(function4);
    }

    public static <T1, T2, T3, T4, T5, R> Function<Object[], R> IsEnabledMessageCompanion(Function5<T1, T2, T3, T4, T5, R> function5) {
        ObjectHelper.ColorUtils(function5, "f is null");
        return new Array5Func(function5);
    }

    public static <T1, T2, T3, T4, T5, T6, R> Function<Object[], R> IsEnabledMessage(Function6<T1, T2, T3, T4, T5, T6, R> function6) {
        ObjectHelper.ColorUtils(function6, "f is null");
        return new Array6Func(function6);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> Function<Object[], R> FlutterError(Function7<T1, T2, T3, T4, T5, T6, T7, R> function7) {
        ObjectHelper.ColorUtils(function7, "f is null");
        return new Array7Func(function7);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Function<Object[], R> IsEnabledMessage(Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> function8) {
        ObjectHelper.ColorUtils(function8, "f is null");
        return new Array8Func(function8);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Function<Object[], R> IsEnabledMessageCompanion(Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> function9) {
        ObjectHelper.ColorUtils(function9, "f is null");
        return new Array9Func(function9);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FutureAction implements Action {
        final Future<?> IsEnabledMessageCompanion;

        FutureAction(Future<?> future) {
            this.IsEnabledMessageCompanion = future;
        }

        @Override // io.reactivex.functions.Action
        public final void run() throws Exception {
            this.IsEnabledMessageCompanion.get();
        }
    }

    public static Action ColorUtilsCompanion(Future<?> future) {
        return new FutureAction(future);
    }

    static final class JustValue<T, U> implements Callable<U>, Function<T, U> {
        final U ColorUtils;

        JustValue(U u) {
            this.ColorUtils = u;
        }

        @Override // java.util.concurrent.Callable
        public final U call() throws Exception {
            return this.ColorUtils;
        }

        @Override // io.reactivex.functions.Function
        public final U apply(T t) throws Exception {
            return this.ColorUtils;
        }
    }

    public static <T> Callable<T> IsEnabledMessage(T t) {
        return new JustValue(t);
    }

    public static <T, U> Function<T, U> ColorUtilsCompanion(U u) {
        return new JustValue(u);
    }

    static final class CastToClass<T, U> implements Function<T, U> {
        final Class<U> IsEnabledMessageCompanion;

        CastToClass(Class<U> cls) {
            this.IsEnabledMessageCompanion = cls;
        }

        @Override // io.reactivex.functions.Function
        public final U apply(T t) throws Exception {
            return this.IsEnabledMessageCompanion.cast(t);
        }
    }

    public static <T, U> Function<T, U> ColorUtils(Class<U> cls) {
        return new CastToClass(cls);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ArrayListCapacityCallable<T> implements Callable<List<T>> {
        final int ColorUtilsCompanion;

        ArrayListCapacityCallable(int i) {
            this.ColorUtilsCompanion = i;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return new ArrayList(this.ColorUtilsCompanion);
        }
    }

    public static <T> Callable<List<T>> ColorUtilsCompanion(int i) {
        return new ArrayListCapacityCallable(i);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class EqualsPredicate<T> implements Predicate<T> {
        final T IsEnabledMessage;

        EqualsPredicate(T t) {
            this.IsEnabledMessage = t;
        }

        @Override // io.reactivex.functions.Predicate
        public final boolean test(T t) throws Exception {
            return ObjectHelper.ColorUtils(t, this.IsEnabledMessage);
        }
    }

    public static <T> Predicate<T> ColorUtils(T t) {
        return new EqualsPredicate(t);
    }

    public static <T> Callable<Set<T>> FlutterError() {
        return HashSetCallable.INSTANCE;
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class NotificationOnNext<T> implements Consumer<T> {
        final Consumer<? super Notification<T>> IsEnabledMessageCompanion;

        NotificationOnNext(Consumer<? super Notification<T>> consumer) {
            this.IsEnabledMessageCompanion = consumer;
        }

        @Override // io.reactivex.functions.Consumer
        public final void accept(T t) throws Exception {
            this.IsEnabledMessageCompanion.accept(Notification.createOnNext(t));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class NotificationOnError<T> implements Consumer<Throwable> {
        final Consumer<? super Notification<T>> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Throwable th) throws Exception {
            this.IsEnabledMessageCompanion.accept(Notification.createOnError(th));
        }

        NotificationOnError(Consumer<? super Notification<T>> consumer) {
            this.IsEnabledMessageCompanion = consumer;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class NotificationOnComplete<T> implements Action {
        final Consumer<? super Notification<T>> IsEnabledMessage;

        NotificationOnComplete(Consumer<? super Notification<T>> consumer) {
            this.IsEnabledMessage = consumer;
        }

        @Override // io.reactivex.functions.Action
        public final void run() throws Exception {
            this.IsEnabledMessage.accept(Notification.createOnComplete());
        }
    }

    public static <T> Consumer<T> ColorUtilsCompanion(Consumer<? super Notification<T>> consumer) {
        return new NotificationOnNext(consumer);
    }

    public static <T> Consumer<Throwable> ColorUtils(Consumer<? super Notification<T>> consumer) {
        return new NotificationOnError(consumer);
    }

    public static <T> Action IsEnabledMessageCompanion(Consumer<? super Notification<T>> consumer) {
        return new NotificationOnComplete(consumer);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ActionConsumer<T> implements Consumer<T> {
        final Action FlutterError;

        ActionConsumer(Action action) {
            this.FlutterError = action;
        }

        @Override // io.reactivex.functions.Consumer
        public final void accept(T t) throws Exception {
            this.FlutterError.run();
        }
    }

    public static <T> Consumer<T> ColorUtils(Action action) {
        return new ActionConsumer(action);
    }

    static final class ClassFilter<T, U> implements Predicate<T> {
        final Class<U> IsEnabledMessage;

        ClassFilter(Class<U> cls) {
            this.IsEnabledMessage = cls;
        }

        @Override // io.reactivex.functions.Predicate
        public final boolean test(T t) throws Exception {
            return this.IsEnabledMessage.isInstance(t);
        }
    }

    public static <T, U> Predicate<T> FlutterError(Class<U> cls) {
        return new ClassFilter(cls);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class BooleanSupplierPredicateReverse<T> implements Predicate<T> {
        final BooleanSupplier ColorUtilsCompanion;

        BooleanSupplierPredicateReverse(BooleanSupplier booleanSupplier) {
            this.ColorUtilsCompanion = booleanSupplier;
        }

        @Override // io.reactivex.functions.Predicate
        public final boolean test(T t) throws Exception {
            return !this.ColorUtilsCompanion.ColorUtils();
        }
    }

    public static <T> Predicate<T> ColorUtilsCompanion(BooleanSupplier booleanSupplier) {
        return new BooleanSupplierPredicateReverse(booleanSupplier);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class TimestampFunction<T> implements Function<T, Timed<T>> {
        final TimeUnit IsEnabledMessage;
        final Scheduler IsEnabledMessageCompanion;

        TimestampFunction(TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessage = timeUnit;
            this.IsEnabledMessageCompanion = scheduler;
        }

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            return new Timed(obj, this.IsEnabledMessageCompanion.now(this.IsEnabledMessage), this.IsEnabledMessage);
        }
    }

    public static <T> Function<T, Timed<T>> IsEnabledMessageCompanion(TimeUnit timeUnit, Scheduler scheduler) {
        return new TimestampFunction(timeUnit, scheduler);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ToMapKeySelector<K, T> implements BiConsumer<Map<K, T>, T> {
        private final Function<? super T, ? extends K> IsEnabledMessage;

        @Override // io.reactivex.functions.BiConsumer
        public final /* synthetic */ void IsEnabledMessageCompanion(Object obj, Object obj2) throws Exception {
            ((Map) obj).put(this.IsEnabledMessage.apply(obj2), obj2);
        }

        ToMapKeySelector(Function<? super T, ? extends K> function) {
            this.IsEnabledMessage = function;
        }
    }

    public static <T, K> BiConsumer<Map<K, T>, T> IsEnabledMessage(Function<? super T, ? extends K> function) {
        return new ToMapKeySelector(function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ToMapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, V>, T> {
        private final Function<? super T, ? extends K> ColorUtils;
        private final Function<? super T, ? extends V> IsEnabledMessage;

        @Override // io.reactivex.functions.BiConsumer
        public final /* synthetic */ void IsEnabledMessageCompanion(Object obj, Object obj2) throws Exception {
            ((Map) obj).put(this.ColorUtils.apply(obj2), this.IsEnabledMessage.apply(obj2));
        }

        ToMapKeyValueSelector(Function<? super T, ? extends V> function, Function<? super T, ? extends K> function2) {
            this.IsEnabledMessage = function;
            this.ColorUtils = function2;
        }
    }

    public static <T, K, V> BiConsumer<Map<K, V>, T> IsEnabledMessage(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return new ToMapKeyValueSelector(function2, function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ToMultimapKeyValueSelector<K, V, T> implements BiConsumer<Map<K, Collection<V>>, T> {
        private final Function<? super T, ? extends K> ColorUtilsCompanion;
        private final Function<? super K, ? extends Collection<? super V>> IsEnabledMessage;
        private final Function<? super T, ? extends V> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.BiConsumer
        public final /* synthetic */ void IsEnabledMessageCompanion(Object obj, Object obj2) throws Exception {
            Map map = (Map) obj;
            K kApply = this.ColorUtilsCompanion.apply(obj2);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.IsEnabledMessage.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.IsEnabledMessageCompanion.apply(obj2));
        }

        ToMultimapKeyValueSelector(Function<? super K, ? extends Collection<? super V>> function, Function<? super T, ? extends V> function2, Function<? super T, ? extends K> function3) {
            this.IsEnabledMessage = function;
            this.IsEnabledMessageCompanion = function2;
            this.ColorUtilsCompanion = function3;
        }
    }

    public static <T, K, V> BiConsumer<Map<K, Collection<V>>, T> IsEnabledMessage(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Function<? super K, ? extends Collection<? super V>> function3) {
        return new ToMultimapKeyValueSelector(function3, function2, function);
    }

    /* JADX INFO: loaded from: classes11.dex */
    enum NaturalComparator implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static <T> Comparator<T> ToggleMessage() {
        return NaturalComparator.INSTANCE;
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ListSorter<T> implements Function<List<T>, List<T>> {
        final Comparator<? super T> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object obj) throws Exception {
            List list = (List) obj;
            Collections.sort(list, this.IsEnabledMessageCompanion);
            return list;
        }

        ListSorter(Comparator<? super T> comparator) {
            this.IsEnabledMessageCompanion = comparator;
        }
    }

    public static <T> Function<List<T>, List<T>> ColorUtilsCompanion(Comparator<? super T> comparator) {
        return new ListSorter(comparator);
    }

    static final class Array2Func<T1, T2, R> implements Function<Object[], R> {
        final BiFunction<? super T1, ? super T2, ? extends R> IsEnabledMessage;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 2) {
                StringBuilder sb = new StringBuilder("Array of size 2 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.IsEnabledMessage.apply(objArr2[0], objArr2[1]);
        }

        Array2Func(BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
            this.IsEnabledMessage = biFunction;
        }
    }

    static final class Array3Func<T1, T2, T3, R> implements Function<Object[], R> {
        final Function3<T1, T2, T3, R> IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 3) {
                StringBuilder sb = new StringBuilder("Array of size 3 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.IsEnabledMessageCompanion.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2]);
        }

        Array3Func(Function3<T1, T2, T3, R> function3) {
            this.IsEnabledMessageCompanion = function3;
        }
    }

    static final class Array4Func<T1, T2, T3, T4, R> implements Function<Object[], R> {
        final Function4<T1, T2, T3, T4, R> ColorUtils;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 4) {
                StringBuilder sb = new StringBuilder("Array of size 4 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.ColorUtils.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3]);
        }

        Array4Func(Function4<T1, T2, T3, T4, R> function4) {
            this.ColorUtils = function4;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Array5Func<T1, T2, T3, T4, T5, R> implements Function<Object[], R> {
        private final Function5<T1, T2, T3, T4, T5, R> IsEnabledMessage;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 5) {
                StringBuilder sb = new StringBuilder("Array of size 5 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.IsEnabledMessage.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3], (T5) objArr2[4]);
        }

        Array5Func(Function5<T1, T2, T3, T4, T5, R> function5) {
            this.IsEnabledMessage = function5;
        }
    }

    static final class Array6Func<T1, T2, T3, T4, T5, T6, R> implements Function<Object[], R> {
        final Function6<T1, T2, T3, T4, T5, T6, R> ColorUtilsCompanion;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 6) {
                StringBuilder sb = new StringBuilder("Array of size 6 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.ColorUtilsCompanion.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3], (T5) objArr2[4], (T6) objArr2[5]);
        }

        Array6Func(Function6<T1, T2, T3, T4, T5, T6, R> function6) {
            this.ColorUtilsCompanion = function6;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Array7Func<T1, T2, T3, T4, T5, T6, T7, R> implements Function<Object[], R> {
        final Function7<T1, T2, T3, T4, T5, T6, T7, R> ColorUtils;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 7) {
                StringBuilder sb = new StringBuilder("Array of size 7 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.ColorUtils.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3], (T5) objArr2[4], (T6) objArr2[5], (T7) objArr2[6]);
        }

        Array7Func(Function7<T1, T2, T3, T4, T5, T6, T7, R> function7) {
            this.ColorUtils = function7;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Array8Func<T1, T2, T3, T4, T5, T6, T7, T8, R> implements Function<Object[], R> {
        final Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> ColorUtils;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 8) {
                StringBuilder sb = new StringBuilder("Array of size 8 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.ColorUtils.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3], (T5) objArr2[4], (T6) objArr2[5], (T7) objArr2[6], (T8) objArr2[7]);
        }

        Array8Func(Function8<T1, T2, T3, T4, T5, T6, T7, T8, R> function8) {
            this.ColorUtils = function8;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Array9Func<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements Function<Object[], R> {
        final Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> FlutterError;

        @Override // io.reactivex.functions.Function
        public final /* synthetic */ Object apply(Object[] objArr) throws Exception {
            Object[] objArr2 = objArr;
            if (objArr2.length != 9) {
                StringBuilder sb = new StringBuilder("Array of size 9 expected but got ");
                sb.append(objArr2.length);
                throw new IllegalArgumentException(sb.toString());
            }
            return this.FlutterError.apply((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3], (T5) objArr2[4], (T6) objArr2[5], (T7) objArr2[6], (T8) objArr2[7], (T9) objArr2[8]);
        }

        Array9Func(Function9<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> function9) {
            this.FlutterError = function9;
        }
    }

    static final class Identity implements Function<Object, Object> {
        @Override // io.reactivex.functions.Function
        public final Object apply(Object obj) {
            return obj;
        }

        Identity() {
        }

        public final String toString() {
            return "IdentityFunction";
        }
    }

    static final class EmptyRunnable implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }

        EmptyRunnable() {
        }

        public final String toString() {
            return "EmptyRunnable";
        }
    }

    static final class EmptyAction implements Action {
        @Override // io.reactivex.functions.Action
        public final void run() {
        }

        EmptyAction() {
        }

        public final String toString() {
            return "EmptyAction";
        }
    }

    static final class EmptyConsumer implements Consumer<Object> {
        @Override // io.reactivex.functions.Consumer
        public final void accept(Object obj) {
        }

        EmptyConsumer() {
        }

        public final String toString() {
            return "EmptyConsumer";
        }
    }

    static final class ErrorConsumer implements Consumer<Throwable> {
        ErrorConsumer() {
        }

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Throwable th) throws Exception {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    static final class OnErrorMissingConsumer implements Consumer<Throwable> {
        OnErrorMissingConsumer() {
        }

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Throwable th) throws Exception {
            RxJavaPlugins.IsEnabledMessageCompanion(new OnErrorNotImplementedException(th));
        }
    }

    static final class EmptyLongConsumer implements LongConsumer {
        EmptyLongConsumer() {
        }
    }

    static final class TruePredicate implements Predicate<Object> {
        @Override // io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return true;
        }

        TruePredicate() {
        }
    }

    static final class FalsePredicate implements Predicate<Object> {
        @Override // io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            return false;
        }

        FalsePredicate() {
        }
    }

    static final class NullCallable implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return null;
        }

        NullCallable() {
        }
    }

    static final class NaturalObjectComparator implements Comparator<Object> {
        NaturalObjectComparator() {
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class MaxRequestSubscription implements Consumer<Subscription> {
        MaxRequestSubscription() {
        }

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Subscription subscription) throws Exception {
            subscription.request(Long.MAX_VALUE);
        }
    }

    public static <T> Consumer<T> IsEnabledMessage(int i) {
        return new BoundedConsumer(i);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class BoundedConsumer implements Consumer<Subscription> {
        final int IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Consumer
        public /* synthetic */ void accept(Subscription subscription) throws Exception {
            subscription.request(this.IsEnabledMessageCompanion);
        }

        BoundedConsumer(int i) {
            this.IsEnabledMessageCompanion = i;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    enum HashSetCallable implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    public static <T> Callable<T> WakelockPlusApi() {
        return (Callable<T>) Messages_gKt;
    }

    public static <T> Comparator<T> ToggleMessageCompanion() {
        return (Comparator<T>) WakelockPlusApiCompanion;
    }

    public static <T> Function<T, T> ColorUtils() {
        return (Function<T, T>) WakelockPlusApi;
    }

    public static <T> Consumer<T> IsEnabledMessageCompanion() {
        return (Consumer<T>) IsEnabledMessage;
    }

    public static <T> Predicate<T> ColorUtilsCompanion() {
        return (Predicate<T>) ColorUtils;
    }

    public static <T> Predicate<T> IsEnabledMessage() {
        return (Predicate<T>) FlutterError;
    }
}
