package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.PurchaseHandler;
import com.dynatrace.android.agent.Global;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1kSDK implements AFd1mSDK {
    private static final int valueOf = (int) TimeUnit.SECONDS.toMillis(30);
    private ScheduledExecutorService AFInAppEventParameterName;
    private ExecutorService AFInAppEventType;
    private ExecutorService AFKeystoreWrapper;
    private PurchaseHandler AFLogger;
    private AFc1pSDK AFLogger$LogLevel;
    private AFd1uSDK AFVersionDeclaration;
    private AFg1mSDK AppsFlyer2dXConversionCallback;
    private AFe1gSDK afDebugLog;
    private AFh1bSDK afErrorLog;
    private AFd1ySDK afErrorLogForExcManagerOnly;
    private AFi1lSDK afInfoLog;
    private AFc1iSDK afLogForce;
    private AFd1fSDK afRDLog;
    private AFb1uSDK afVerboseLog;
    private AFg1xSDK afWarnLog;
    private AFe1ySDK d;
    private AFg1gSDK e;
    private AFb1bSDK force;
    private AFh1lSDK getLevel;
    private AFg1sSDK i;
    private AFf1aSDK init;
    private AFa1cSDK onAppOpenAttributionNative;
    private AFh1iSDK onInstallConversionDataLoadedNative;
    private AFc1qSDK onInstallConversionFailureNative;
    private AFd1qSDK onResponseErrorNative;
    private AFf1eSDK registerClient;
    private AFd1pSDK unregisterClient;
    private AFi1rSDK v;
    public final AFd1nSDK values = new AFd1nSDK();
    private AFe1cSDK w;

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFe1wSDK AFKeystoreWrapper() {
        return new AFe1wSDK(onInstallConversionDataLoadedNative(), values(), AppsFlyerProperties.getInstance(), afErrorLog());
    }

    private AFe1ySDK onInstallConversionDataLoadedNative() {
        AFe1ySDK aFe1ySDK;
        synchronized (this) {
            if (this.d == null) {
                this.d = new AFe1ySDK(new AFe1rSDK(valueOf), AFInAppEventParameterName());
            }
            aFe1ySDK = this.d;
        }
        return aFe1ySDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFd1pSDK values() {
        AFd1pSDK aFd1pSDK;
        synchronized (this) {
            if (this.unregisterClient == null) {
                AFd1nSDK aFd1nSDKV = v();
                Context context = this.values.AFKeystoreWrapper;
                if (context != null) {
                    this.unregisterClient = new AFd1pSDK(aFd1nSDKV, new AFd1sSDK(AFb1tSDK.AFKeystoreWrapper(context)));
                } else {
                    throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                }
            }
            aFd1pSDK = this.unregisterClient;
        }
        return aFd1pSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFd1xSDK valueOf() {
        Context context = this.values.AFKeystoreWrapper;
        if (context != null) {
            return new AFd1sSDK(AFb1tSDK.AFKeystoreWrapper(context));
        }
        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final PurchaseHandler AFLogger() {
        PurchaseHandler purchaseHandler;
        synchronized (this) {
            if (this.AFLogger == null) {
                this.AFLogger = new PurchaseHandler(this);
            }
            purchaseHandler = this.AFLogger;
        }
        return purchaseHandler;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFf1eSDK registerClient() {
        AFf1eSDK aFf1eSDK;
        synchronized (this) {
            if (this.registerClient == null) {
                AFf1cSDK aFf1cSDK = new AFf1cSDK(valueOf());
                this.registerClient = new AFf1eSDK(new AFf1fSDK(), values(), force(), aFf1cSDK, new AFe1wSDK(onInstallConversionDataLoadedNative(), values(), AppsFlyerProperties.getInstance(), afErrorLog()), new AFf1gSDK(values(), aFf1cSDK), i());
            }
            aFf1eSDK = this.registerClient;
        }
        return aFf1eSDK;
    }

    private AFf1aSDK AppsFlyer2dXConversionCallback() {
        AFf1aSDK aFf1aSDK;
        synchronized (this) {
            if (this.init == null) {
                this.init = new AFf1aSDK(v(), values());
            }
            aFf1aSDK = this.init;
        }
        return aFf1aSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFg1gSDK d() {
        AFg1gSDK aFg1gSDK;
        synchronized (this) {
            if (this.e == null) {
                this.e = new AFg1gSDK(valueOf());
            }
            aFg1gSDK = this.e;
        }
        return aFg1gSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFg1sSDK unregisterClient() {
        if (this.i == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                if (this.afErrorLog == null) {
                    this.afErrorLog = new AFh1dSDK();
                }
                AFh1bSDK aFh1bSDK = this.afErrorLog;
                if (this.afErrorLogForExcManagerOnly == null) {
                    this.afErrorLogForExcManagerOnly = new AFa1vSDK();
                }
                AFd1ySDK aFd1ySDK = this.afErrorLogForExcManagerOnly;
                if (this.afInfoLog == null) {
                    Context context2 = this.values.AFKeystoreWrapper;
                    if (context2 != null) {
                        this.afInfoLog = new AFi1nSDK(context2, onAppOpenAttributionNative());
                    } else {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                }
                AFi1lSDK aFi1lSDK = this.afInfoLog;
                if (this.onAppOpenAttributionNative == null) {
                    this.onAppOpenAttributionNative = new AFb1zSDK();
                }
                AFa1cSDK aFa1cSDK = this.onAppOpenAttributionNative;
                AFg1gSDK aFg1gSDKD = d();
                AFd1xSDK aFd1xSDKValueOf = valueOf();
                AFd1pSDK aFd1pSDKValues = values();
                if (this.getLevel == null) {
                    Context context3 = this.values.AFKeystoreWrapper;
                    if (context3 != null) {
                        this.getLevel = new AFh1lSDK(context3);
                    } else {
                        throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
                    }
                }
                AFh1lSDK aFh1lSDK = this.getLevel;
                AFg1xSDK aFg1xSDKForce = force();
                AFb1aSDK aFb1aSDK = new AFb1aSDK();
                AFd1nSDK aFd1nSDKV = v();
                AFf1aSDK aFf1aSDKAppsFlyer2dXConversionCallback = AppsFlyer2dXConversionCallback();
                if (this.onResponseErrorNative == null) {
                    this.onResponseErrorNative = new AFd1qSDK();
                }
                this.i = new AFg1wSDK(context, aFh1bSDK, aFd1ySDK, aFi1lSDK, aFa1cSDK, aFg1gSDKD, aFd1xSDKValueOf, aFd1pSDKValues, aFh1lSDK, aFg1xSDKForce, aFb1aSDK, aFd1nSDKV, aFf1aSDKAppsFlyer2dXConversionCallback, this.onResponseErrorNative);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.i;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFi1lSDK e() {
        if (this.afInfoLog == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                this.afInfoLog = new AFi1nSDK(context, onAppOpenAttributionNative());
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.afInfoLog;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFb1bSDK afInfoLog() {
        AFb1bSDK aFb1bSDK;
        synchronized (this) {
            if (this.force == null) {
                this.force = new AFb1gSDK(this);
            }
            aFb1bSDK = this.force;
        }
        return aFb1bSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFi1rSDK w() {
        AFi1rSDK aFi1rSDK;
        synchronized (this) {
            if (this.v == null) {
                this.v = new AFi1rSDK(this);
            }
            aFi1rSDK = this.v;
        }
        return aFi1rSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFg1xSDK force() {
        AFg1xSDK aFg1xSDK;
        synchronized (this) {
            if (this.afWarnLog == null) {
                this.afWarnLog = new AFg1xSDK(v(), new AFg1zSDK());
            }
            aFg1xSDK = this.afWarnLog;
        }
        return aFg1xSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFd1nSDK v() {
        AFd1nSDK aFd1nSDK;
        synchronized (this) {
            aFd1nSDK = this.values;
        }
        return aFd1nSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFb1uSDK afWarnLog() {
        AFb1uSDK aFb1uSDK;
        synchronized (this) {
            if (this.afVerboseLog == null) {
                this.afVerboseLog = new AFb1jSDK(v());
            }
            aFb1uSDK = this.afVerboseLog;
        }
        return aFb1uSDK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.appsflyer.internal.AFd1mSDK
    /* JADX INFO: renamed from: onConversionDataSuccess, reason: merged with bridge method [inline-methods] */
    public AFd1fSDK onInstallConversionFailureNative() {
        AFd1fSDK aFd1fSDK;
        synchronized (this) {
            if (this.afRDLog == null) {
                this.afRDLog = new AFd1fSDK(this);
            }
            aFd1fSDK = this.afRDLog;
        }
        return aFd1fSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFe1gSDK afErrorLog() {
        AFe1gSDK aFe1gSDK;
        synchronized (this) {
            if (this.afDebugLog == null) {
                this.afDebugLog = new AFe1gSDK(values(), valueOf());
            }
            aFe1gSDK = this.afDebugLog;
        }
        return aFe1gSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFh1bSDK afDebugLog() {
        if (this.afErrorLog == null) {
            this.afErrorLog = new AFh1dSDK();
        }
        return this.afErrorLog;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFc1pSDK afVerboseLog() {
        AFc1pSDK aFc1pSDK;
        synchronized (this) {
            if (this.AFLogger$LogLevel == null) {
                this.AFLogger$LogLevel = new AFc1pSDK(this);
            }
            aFc1pSDK = this.AFLogger$LogLevel;
        }
        return aFc1pSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFc1iSDK afRDLog() {
        AFc1iSDK aFc1iSDK;
        synchronized (this) {
            if (this.afLogForce == null) {
                this.afLogForce = new AFc1eSDK(v());
            }
            aFc1iSDK = this.afLogForce;
        }
        return aFc1iSDK;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFh1lSDK getLevel() {
        if (this.getLevel == null) {
            Context context = this.values.AFKeystoreWrapper;
            if (context != null) {
                this.getLevel = new AFh1lSDK(context);
            } else {
                throw new IllegalStateException("Context must be set via setContext method before calling this dependency.");
            }
        }
        return this.getLevel;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFh1iSDK AFVersionDeclaration() {
        if (this.onInstallConversionDataLoadedNative == null) {
            this.onInstallConversionDataLoadedNative = new AFh1cSDK();
        }
        return this.onInstallConversionDataLoadedNative;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFd1qSDK AFLogger$LogLevel() {
        if (this.onResponseErrorNative == null) {
            this.onResponseErrorNative = new AFd1qSDK();
        }
        return this.onResponseErrorNative;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFd1uSDK afLogForce() {
        if (this.AFVersionDeclaration == null) {
            ExecutorService executorServiceOnAppOpenAttributionNative = onAppOpenAttributionNative();
            ScheduledExecutorService scheduledExecutorServiceAFInAppEventType = AFInAppEventType();
            AFc1pSDK aFc1pSDKAfVerboseLog = afVerboseLog();
            if (this.onInstallConversionDataLoadedNative == null) {
                this.onInstallConversionDataLoadedNative = new AFh1cSDK();
            }
            this.AFVersionDeclaration = new AFd1wSDK(executorServiceOnAppOpenAttributionNative, scheduledExecutorServiceAFInAppEventType, aFc1pSDKAfVerboseLog, this.onInstallConversionDataLoadedNative);
        }
        return this.AFVersionDeclaration;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFg1mSDK afErrorLogForExcManagerOnly() {
        if (this.AppsFlyer2dXConversionCallback == null) {
            this.AppsFlyer2dXConversionCallback = new AFg1kSDK(this);
        }
        return this.AppsFlyer2dXConversionCallback;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFc1qSDK init() {
        if (this.onInstallConversionFailureNative == null) {
            this.onInstallConversionFailureNative = new AFc1jSDK(valueOf());
        }
        return this.onInstallConversionFailureNative;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void AFKeystoreWrapper(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        try {
            threadPoolExecutor.getQueue().put(runnable);
        } catch (InterruptedException e) {
            AFLogger.afErrorLogForExcManagerOnly("could not create executor for queue", e);
            Thread.currentThread().interrupt();
        }
    }

    static final class AFa1zSDK implements ThreadFactory {
        private static final AtomicInteger AFKeystoreWrapper = new AtomicInteger();
        private final AtomicInteger valueOf = new AtomicInteger();

        public AFa1zSDK() {
            AFKeystoreWrapper.incrementAndGet();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            int i = AFKeystoreWrapper.get();
            int iIncrementAndGet = this.valueOf.incrementAndGet();
            StringBuilder sb = new StringBuilder("queue-");
            sb.append(i);
            sb.append(Global.HYPHEN);
            sb.append(iIncrementAndGet);
            return new Thread(runnable, sb.toString());
        }
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final ExecutorService AFInAppEventParameterName() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.AFInAppEventType == null) {
                this.AFInAppEventType = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
            }
            executorService = this.AFInAppEventType;
        }
        return executorService;
    }

    private ExecutorService onAppOpenAttributionNative() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.AFKeystoreWrapper == null) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
                this.AFKeystoreWrapper = executorServiceNewSingleThreadExecutor;
            }
            executorService = this.AFKeystoreWrapper;
        }
        return executorService;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final ScheduledExecutorService AFInAppEventType() {
        ScheduledExecutorService scheduledExecutorService;
        synchronized (this) {
            if (this.AFInAppEventParameterName == null) {
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(2);
                Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "");
                this.AFInAppEventParameterName = scheduledExecutorServiceNewScheduledThreadPool;
            }
            scheduledExecutorService = this.AFInAppEventParameterName;
        }
        return scheduledExecutorService;
    }

    @Override // com.appsflyer.internal.AFd1mSDK
    public final AFe1cSDK i() {
        AFe1cSDK aFe1cSDK;
        synchronized (this) {
            if (this.w == null) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 6, 300L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>() { // from class: com.appsflyer.internal.AFd1kSDK.4
                    /* JADX INFO: Access modifiers changed from: private */
                    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
                    /* JADX INFO: renamed from: values, reason: merged with bridge method [inline-methods] */
                    public boolean offer(Runnable runnable) {
                        if (isEmpty()) {
                            return super.offer(runnable);
                        }
                        return false;
                    }
                }, new AFa1zSDK());
                threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: com.appsflyer.internal.AFd1kSDK$$ExternalSyntheticLambda0
                    @Override // java.util.concurrent.RejectedExecutionHandler
                    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                        AFd1kSDK.AFKeystoreWrapper(runnable, threadPoolExecutor2);
                    }
                });
                this.w = new AFe1cSDK(threadPoolExecutor);
            }
            aFe1cSDK = this.w;
        }
        return aFe1cSDK;
    }
}
