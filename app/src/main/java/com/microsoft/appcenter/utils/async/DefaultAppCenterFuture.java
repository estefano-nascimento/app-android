package com.microsoft.appcenter.utils.async;

import com.microsoft.appcenter.utils.HandlerUtils;
import java.util.Collection;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultAppCenterFuture<T> implements AppCenterFuture<T> {
    private final CountDownLatch ColorUtilsCompanion = new CountDownLatch(1);
    private Collection<AppCenterConsumer<T>> FlutterError;
    private T IsEnabledMessage;

    static /* synthetic */ Collection FlutterError(DefaultAppCenterFuture defaultAppCenterFuture) {
        defaultAppCenterFuture.FlutterError = null;
        return null;
    }

    private boolean ColorUtilsCompanion() {
        while (true) {
            try {
                return this.ColorUtilsCompanion.await(0L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.utils.async.DefaultAppCenterFuture$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ AppCenterConsumer ColorUtils;
        final /* synthetic */ DefaultAppCenterFuture IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            Object unused = this.IsEnabledMessageCompanion.IsEnabledMessage;
        }
    }

    public final void FlutterError(final T t) {
        synchronized (this) {
            if (!ColorUtilsCompanion()) {
                this.IsEnabledMessage = t;
                this.ColorUtilsCompanion.countDown();
                if (this.FlutterError != null) {
                    HandlerUtils.ColorUtils(new Runnable() { // from class: com.microsoft.appcenter.utils.async.DefaultAppCenterFuture.2
                        @Override // java.lang.Runnable
                        public void run() {
                            for (AppCenterConsumer appCenterConsumer : DefaultAppCenterFuture.this.FlutterError) {
                            }
                            DefaultAppCenterFuture.FlutterError(DefaultAppCenterFuture.this);
                        }
                    });
                }
            }
        }
    }
}
