package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BlockingObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.BlockingIgnoringReceiver;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBlockingSubscribe {
    private ObservableBlockingSubscribe() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void IsEnabledMessage(ObservableSource<? extends T> observableSource, Observer<? super T> observer) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        BlockingObserver blockingObserver = new BlockingObserver(linkedBlockingQueue);
        observer.onSubscribe(blockingObserver);
        observableSource.subscribe(blockingObserver);
        while (!blockingObserver.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e) {
                    blockingObserver.dispose();
                    observer.onError(e);
                    return;
                }
            }
            if (blockingObserver.isDisposed() || objPoll == BlockingObserver.FlutterError || NotificationLite.ColorUtils(objPoll, observer)) {
                return;
            }
        }
    }

    public static <T> void IsEnabledMessage(ObservableSource<? extends T> observableSource) {
        BlockingIgnoringReceiver blockingIgnoringReceiver = new BlockingIgnoringReceiver();
        LambdaObserver lambdaObserver = new LambdaObserver(Functions.IsEnabledMessageCompanion(), blockingIgnoringReceiver, blockingIgnoringReceiver, Functions.IsEnabledMessageCompanion());
        observableSource.subscribe(lambdaObserver);
        BlockingHelper.IsEnabledMessageCompanion(blockingIgnoringReceiver, lambdaObserver);
        Throwable th = blockingIgnoringReceiver.FlutterError;
        if (th != null) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    public static <T> void ColorUtils(ObservableSource<? extends T> observableSource, Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        ObjectHelper.ColorUtils(consumer, "onNext is null");
        ObjectHelper.ColorUtils(consumer2, "onError is null");
        ObjectHelper.ColorUtils(action, "onComplete is null");
        IsEnabledMessage(observableSource, new LambdaObserver(consumer, consumer2, action, Functions.IsEnabledMessageCompanion()));
    }
}
