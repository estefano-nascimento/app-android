package io.reactivex.internal.operators.flowable;

import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.BlockingSubscriber;
import io.reactivex.internal.subscribers.BoundedSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.BlockingIgnoringReceiver;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.LinkedBlockingQueue;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableBlockingSubscribe {
    private FlowableBlockingSubscribe() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void FlutterError(Publisher<? extends T> publisher, Subscriber<? super T> subscriber) {
        Object objPoll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        BlockingSubscriber blockingSubscriber = new BlockingSubscriber(linkedBlockingQueue);
        publisher.subscribe(blockingSubscriber);
        do {
            try {
                if (blockingSubscriber.get() == SubscriptionHelper.CANCELLED) {
                    return;
                }
                objPoll = linkedBlockingQueue.poll();
                if (objPoll == null) {
                    if (blockingSubscriber.get() == SubscriptionHelper.CANCELLED) {
                        return;
                    }
                    BlockingHelper.IsEnabledMessageCompanion();
                    objPoll = linkedBlockingQueue.take();
                }
                if (blockingSubscriber.get() == SubscriptionHelper.CANCELLED || objPoll == BlockingSubscriber.IsEnabledMessage) {
                    return;
                }
            } catch (InterruptedException e) {
                blockingSubscriber.cancel();
                subscriber.onError(e);
                return;
            }
        } while (!NotificationLite.ColorUtils(objPoll, subscriber));
    }

    public static <T> void ColorUtils(Publisher<? extends T> publisher) {
        BlockingIgnoringReceiver blockingIgnoringReceiver = new BlockingIgnoringReceiver();
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(Functions.IsEnabledMessageCompanion(), blockingIgnoringReceiver, blockingIgnoringReceiver, Functions.ArtificialStackFrames);
        publisher.subscribe(lambdaSubscriber);
        BlockingHelper.IsEnabledMessageCompanion(blockingIgnoringReceiver, lambdaSubscriber);
        Throwable th = blockingIgnoringReceiver.FlutterError;
        if (th != null) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    public static <T> void ColorUtilsCompanion(Publisher<? extends T> publisher, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        ObjectHelper.ColorUtils(consumer, "onNext is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        FlutterError(publisher, new LambdaSubscriber(consumer, consumer2, action, Functions.ArtificialStackFrames));
    }

    public static <T> void FlutterError(Publisher<? extends T> publisher, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, int i) {
        ObjectHelper.ColorUtils(consumer, "onNext is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        ObjectHelper.IsEnabledMessageCompanion(i, "number > 0 required");
        FlutterError(publisher, new BoundedSubscriber(consumer, consumer2, action, Functions.IsEnabledMessage(i), i));
    }
}
