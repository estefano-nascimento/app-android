package io.reactivex.parallel;

import io.ktor.http.LinkHeader;
import io.reactivex.Flowable;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.parallel.ParallelFromPublisher;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public abstract class ParallelFlowable<T> {
    public abstract int FlutterError();

    public abstract void FlutterError(Subscriber<? super T>[] subscriberArr);

    protected final boolean ColorUtils(Subscriber<?>[] subscriberArr) {
        int iFlutterError = FlutterError();
        if (subscriberArr.length == iFlutterError) {
            return true;
        }
        StringBuilder sb = new StringBuilder("parallelism = ");
        sb.append(iFlutterError);
        sb.append(", subscribers = ");
        sb.append(subscriberArr.length);
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(sb.toString());
        for (Subscriber<?> subscriber : subscriberArr) {
            EmptySubscription.ColorUtils(illegalArgumentException, subscriber);
        }
        return false;
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> ColorUtilsCompanion(Publisher<? extends T> publisher) {
        return ColorUtilsCompanion(publisher, Runtime.getRuntime().availableProcessors(), Flowable.bufferSize());
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> ColorUtilsCompanion(Publisher<? extends T> publisher, int i) {
        return ColorUtilsCompanion(publisher, i, Flowable.bufferSize());
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> ColorUtilsCompanion(Publisher<? extends T> publisher, int i, int i2) {
        ObjectHelper.ColorUtils(publisher, "source");
        ObjectHelper.IsEnabledMessageCompanion(i, "parallelism");
        ObjectHelper.IsEnabledMessageCompanion(i2, LinkHeader.Rel.Prefetch);
        return RxJavaPlugins.IsEnabledMessage(new ParallelFromPublisher(publisher, i, i2));
    }
}
