package io.reactivex.internal.subscriptions;

import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public class SubscriptionArbiter extends AtomicInteger implements Subscription {
    Subscription ArtificialStackFrames;
    long CoroutineDebuggingKt;
    protected boolean ICustomTabsCallback;
    final boolean WakelockPlusApiCodec;
    public volatile boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    final AtomicReference<Subscription> _CREATION = new AtomicReference<>();
    final AtomicLong WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicLong();
    final AtomicLong WakelockPlusApiCompanioncodec2 = new AtomicLong();

    public SubscriptionArbiter(boolean z) {
        this.WakelockPlusApiCodec = z;
    }

    public final void ColorUtils(Subscription subscription) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            subscription.cancel();
            return;
        }
        ObjectHelper.ColorUtils(subscription, "s is null");
        if (get() == 0 && compareAndSet(0, 1)) {
            Subscription subscription2 = this.ArtificialStackFrames;
            if (subscription2 != null && this.WakelockPlusApiCodec) {
                subscription2.cancel();
            }
            this.ArtificialStackFrames = subscription;
            long j = this.CoroutineDebuggingKt;
            if (decrementAndGet() != 0) {
                FlutterError();
            }
            if (j != 0) {
                subscription.request(j);
                return;
            }
            return;
        }
        Subscription andSet = this._CREATION.getAndSet(subscription);
        if (andSet != null && this.WakelockPlusApiCodec) {
            andSet.cancel();
        }
        if (getAndIncrement() == 0) {
            FlutterError();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        if (!SubscriptionHelper.IsEnabledMessageCompanion(j) || this.ICustomTabsCallback) {
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            long j2 = this.CoroutineDebuggingKt;
            if (j2 != Long.MAX_VALUE) {
                long jColorUtils = BackpressureHelper.ColorUtils(j2, j);
                this.CoroutineDebuggingKt = jColorUtils;
                if (jColorUtils == Long.MAX_VALUE) {
                    this.ICustomTabsCallback = true;
                }
            }
            Subscription subscription = this.ArtificialStackFrames;
            if (decrementAndGet() != 0) {
                FlutterError();
            }
            if (subscription != null) {
                subscription.request(j);
                return;
            }
            return;
        }
        BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, j);
        if (getAndIncrement() == 0) {
            FlutterError();
        }
    }

    public final void ColorUtils(long j) {
        if (this.ICustomTabsCallback) {
            return;
        }
        if (get() == 0 && compareAndSet(0, 1)) {
            long j2 = this.CoroutineDebuggingKt;
            if (j2 != Long.MAX_VALUE) {
                long j3 = j2 - j;
                if (j3 < 0) {
                    SubscriptionHelper.FlutterError(j3);
                    j3 = 0;
                }
                this.CoroutineDebuggingKt = j3;
            }
            if (decrementAndGet() == 0) {
                return;
            }
            FlutterError();
            return;
        }
        BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, j);
        if (getAndIncrement() == 0) {
            FlutterError();
        }
    }

    private void FlutterError() {
        int iAddAndGet = 1;
        long jColorUtils = 0;
        Subscription subscription = null;
        do {
            Subscription andSet = this._CREATION.get();
            if (andSet != null) {
                andSet = this._CREATION.getAndSet(null);
            }
            long andSet2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
            if (andSet2 != 0) {
                andSet2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndSet(0L);
            }
            long andSet3 = this.WakelockPlusApiCompanioncodec2.get();
            if (andSet3 != 0) {
                andSet3 = this.WakelockPlusApiCompanioncodec2.getAndSet(0L);
            }
            Subscription subscription2 = this.ArtificialStackFrames;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (subscription2 != null) {
                    subscription2.cancel();
                    this.ArtificialStackFrames = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jColorUtils2 = this.CoroutineDebuggingKt;
                if (jColorUtils2 != Long.MAX_VALUE) {
                    jColorUtils2 = BackpressureHelper.ColorUtils(jColorUtils2, andSet2);
                    if (jColorUtils2 != Long.MAX_VALUE) {
                        jColorUtils2 -= andSet3;
                        if (jColorUtils2 < 0) {
                            SubscriptionHelper.FlutterError(jColorUtils2);
                            jColorUtils2 = 0;
                        }
                    }
                    this.CoroutineDebuggingKt = jColorUtils2;
                }
                if (andSet != null) {
                    if (subscription2 != null && this.WakelockPlusApiCodec) {
                        subscription2.cancel();
                    }
                    this.ArtificialStackFrames = andSet;
                    if (jColorUtils2 != 0) {
                        jColorUtils = BackpressureHelper.ColorUtils(jColorUtils, jColorUtils2);
                        subscription = andSet;
                    }
                } else if (subscription2 != null && andSet2 != 0) {
                    jColorUtils = BackpressureHelper.ColorUtils(jColorUtils, andSet2);
                    subscription = subscription2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jColorUtils != 0) {
            subscription.request(jColorUtils);
        }
    }

    public void cancel() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        if (getAndIncrement() == 0) {
            FlutterError();
        }
    }

    public final boolean IsEnabledMessageCompanion() {
        return this.ICustomTabsCallback;
    }
}
