package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class AFe1cSDK {
    public Executor AFInAppEventParameterName;
    final Set<AFe1eSDK> AFInAppEventType;
    final ExecutorService AFKeystoreWrapper;
    final Set<AFe1eSDK> AFLogger;
    final NavigableSet<AFe1dSDK<?>> d;
    final Set<AFe1dSDK<?>> e;
    final NavigableSet<AFe1dSDK<?>> registerClient;
    final List<AFe1dSDK<?>> unregisterClient;
    public final List<AFe1fSDK> valueOf;
    final Timer values;

    public AFe1cSDK(ExecutorService executorService) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
        this.AFInAppEventParameterName = executorServiceNewSingleThreadExecutor;
        this.values = new Timer(true);
        this.valueOf = new CopyOnWriteArrayList();
        this.AFInAppEventType = new CopyOnWriteArraySet();
        this.AFLogger = Collections.newSetFromMap(new ConcurrentHashMap());
        this.d = new ConcurrentSkipListSet();
        this.registerClient = new ConcurrentSkipListSet();
        this.unregisterClient = new ArrayList();
        this.e = Collections.newSetFromMap(new ConcurrentHashMap());
        this.AFKeystoreWrapper = executorService;
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1cSDK$5 */
    public final class AnonymousClass5 implements Runnable {
        private /* synthetic */ AFe1dSDK valueOf;

        public AnonymousClass5(AFe1dSDK aFe1dSDK) {
            this.valueOf = aFe1dSDK;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zAdd;
            synchronized (AFe1cSDK.this.d) {
                if (AFe1cSDK.this.e.contains(this.valueOf)) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1jSDK aFg1jSDK = AFg1jSDK.QUEUE;
                    StringBuilder sb = new StringBuilder("tried to add already running task: ");
                    sb.append(this.valueOf);
                    aFLogger.d(aFg1jSDK, sb.toString());
                    return;
                }
                if (!AFe1cSDK.this.d.contains(this.valueOf) && !AFe1cSDK.this.registerClient.contains(this.valueOf)) {
                    AFe1cSDK aFe1cSDK = AFe1cSDK.this;
                    AFe1dSDK aFe1dSDK = this.valueOf;
                    for (AFe1eSDK aFe1eSDK : aFe1dSDK.valueOf) {
                        if (aFe1cSDK.AFLogger.contains(aFe1eSDK)) {
                            aFe1dSDK.AFInAppEventParameterName.add(aFe1eSDK);
                        }
                    }
                    if (AFe1cSDK.this.values(this.valueOf)) {
                        zAdd = AFe1cSDK.this.d.add(this.valueOf);
                    } else {
                        zAdd = AFe1cSDK.this.registerClient.add(this.valueOf);
                        if (zAdd) {
                            AFLogger aFLogger2 = AFLogger.INSTANCE;
                            AFg1jSDK aFg1jSDK2 = AFg1jSDK.QUEUE;
                            StringBuilder sb2 = new StringBuilder("new task was blocked: ");
                            sb2.append(this.valueOf);
                            aFLogger2.d(aFg1jSDK2, sb2.toString());
                            this.valueOf.valueOf();
                        }
                    }
                    if (zAdd) {
                        AFe1cSDK.this.d.addAll(AFe1cSDK.this.unregisterClient);
                        AFe1cSDK.this.unregisterClient.clear();
                    } else {
                        AFLogger aFLogger3 = AFLogger.INSTANCE;
                        AFg1jSDK aFg1jSDK3 = AFg1jSDK.QUEUE;
                        StringBuilder sb3 = new StringBuilder("task not added, it's already in the queue: ");
                        sb3.append(this.valueOf);
                        aFLogger3.d(aFg1jSDK3, sb3.toString());
                    }
                    if (zAdd) {
                        AFe1cSDK.this.AFLogger.add(this.valueOf.AFInAppEventType);
                        AFLogger aFLogger4 = AFLogger.INSTANCE;
                        AFg1jSDK aFg1jSDK4 = AFg1jSDK.QUEUE;
                        StringBuilder sb4 = new StringBuilder("new task added: ");
                        sb4.append(this.valueOf);
                        aFLogger4.d(aFg1jSDK4, sb4.toString());
                        for (AFe1fSDK aFe1fSDK : AFe1cSDK.this.valueOf) {
                        }
                        AFe1cSDK aFe1cSDK2 = AFe1cSDK.this;
                        aFe1cSDK2.AFKeystoreWrapper.submit(aFe1cSDK2.new AnonymousClass1());
                        AFe1cSDK aFe1cSDK3 = AFe1cSDK.this;
                        synchronized (aFe1cSDK3.d) {
                            for (int size = (aFe1cSDK3.d.size() + aFe1cSDK3.registerClient.size()) - 40; size > 0; size--) {
                                boolean z = !aFe1cSDK3.registerClient.isEmpty();
                                boolean z2 = !aFe1cSDK3.d.isEmpty();
                                if (z2 && z) {
                                    if (aFe1cSDK3.d.first().compareTo(aFe1cSDK3.registerClient.first()) > 0) {
                                        aFe1cSDK3.AFInAppEventType(aFe1cSDK3.d);
                                    } else {
                                        aFe1cSDK3.AFInAppEventType(aFe1cSDK3.registerClient);
                                    }
                                } else if (z2) {
                                    aFe1cSDK3.AFInAppEventType(aFe1cSDK3.d);
                                } else if (z) {
                                    aFe1cSDK3.AFInAppEventType(aFe1cSDK3.registerClient);
                                }
                            }
                        }
                        return;
                    }
                    AFLogger aFLogger5 = AFLogger.INSTANCE;
                    AFg1jSDK aFg1jSDK5 = AFg1jSDK.QUEUE;
                    StringBuilder sb5 = new StringBuilder("QUEUE: tried to add already pending task: ");
                    sb5.append(this.valueOf);
                    aFLogger5.w(aFg1jSDK5, sb5.toString());
                    return;
                }
                AFLogger aFLogger6 = AFLogger.INSTANCE;
                AFg1jSDK aFg1jSDK6 = AFg1jSDK.QUEUE;
                StringBuilder sb6 = new StringBuilder("tried to add already scheduled task: ");
                sb6.append(this.valueOf);
                aFLogger6.d(aFg1jSDK6, sb6.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1cSDK$1 */
    final class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (AFe1cSDK.this.d) {
                AFe1dSDK<?> aFe1dSDKPollFirst = AFe1cSDK.this.d.pollFirst();
                if (aFe1dSDKPollFirst == null) {
                    return;
                }
                AFe1cSDK.this.e.add(aFe1dSDKPollFirst);
                long jAFInAppEventParameterName = aFe1dSDKPollFirst.AFInAppEventParameterName();
                AFf1ySDK aFf1ySDK = new AFf1ySDK(Thread.currentThread());
                if (jAFInAppEventParameterName > 0) {
                    AFe1cSDK.this.values.schedule(aFf1ySDK, jAFInAppEventParameterName);
                }
                AFe1cSDK aFe1cSDK = AFe1cSDK.this;
                aFe1cSDK.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1cSDK.2
                    private /* synthetic */ AFe1dSDK valueOf;

                    AnonymousClass2(AFe1dSDK aFe1dSDKPollFirst2) {
                        aFe1dSDK = aFe1dSDKPollFirst2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
                        while (it.hasNext()) {
                            it.next().AFKeystoreWrapper(aFe1dSDK);
                        }
                    }
                });
                if (!AFe1cSDK.this.d.isEmpty()) {
                    AFe1cSDK aFe1cSDK2 = AFe1cSDK.this;
                    aFe1cSDK2.AFKeystoreWrapper.submit(aFe1cSDK2.new AnonymousClass1());
                }
                try {
                    AFLogger.INSTANCE.d(AFg1jSDK.QUEUE, "starting task execution: ".concat(String.valueOf(aFe1dSDKPollFirst2)));
                    AFe1bSDK aFe1bSDKCall = aFe1dSDKPollFirst2.call();
                    aFf1ySDK.cancel();
                    AFe1cSDK aFe1cSDK3 = AFe1cSDK.this;
                    aFe1cSDK3.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1cSDK.3
                        private /* synthetic */ AFe1dSDK AFInAppEventParameterName;
                        private /* synthetic */ AFe1bSDK AFKeystoreWrapper;

                        AnonymousClass3(AFe1dSDK aFe1dSDKPollFirst2, AFe1bSDK aFe1bSDKCall2) {
                            aFe1dSDK = aFe1dSDKPollFirst2;
                            aFe1bSDK = aFe1bSDKCall2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1jSDK aFg1jSDK = AFg1jSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1dSDK);
                            sb.append(", result: ");
                            sb.append(aFe1bSDK);
                            aFLogger.d(aFg1jSDK, sb.toString());
                            AFe1cSDK.this.e.remove(aFe1dSDK);
                            Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
                            while (it.hasNext()) {
                                it.next().valueOf(aFe1dSDK, aFe1bSDK);
                            }
                            if (aFe1bSDK == AFe1bSDK.SUCCESS) {
                                AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                                AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                                return;
                            }
                            if (aFe1dSDK.AFKeystoreWrapper()) {
                                if (AFe1cSDK.valueOf(aFe1dSDK)) {
                                    synchronized (AFe1cSDK.this.d) {
                                        AFe1cSDK.this.unregisterClient.add(aFe1dSDK);
                                        for (AFe1fSDK aFe1fSDK : AFe1cSDK.this.valueOf) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                            AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                        }
                    });
                } catch (InterruptedIOException | InterruptedException unused) {
                    AFLogger.INSTANCE.d(AFg1jSDK.QUEUE, "task was interrupted: ".concat(String.valueOf(aFe1dSDKPollFirst2)));
                    aFe1dSDKPollFirst2.AFKeystoreWrapper = AFe1bSDK.TIMEOUT;
                    AFe1cSDK aFe1cSDK4 = AFe1cSDK.this;
                    aFe1cSDK4.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1cSDK.3
                        private /* synthetic */ AFe1dSDK AFInAppEventParameterName;
                        private /* synthetic */ AFe1bSDK AFKeystoreWrapper;

                        AnonymousClass3(AFe1dSDK aFe1dSDKPollFirst2, AFe1bSDK aFe1bSDKCall2) {
                            aFe1dSDK = aFe1dSDKPollFirst2;
                            aFe1bSDK = aFe1bSDKCall2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1jSDK aFg1jSDK = AFg1jSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1dSDK);
                            sb.append(", result: ");
                            sb.append(aFe1bSDK);
                            aFLogger.d(aFg1jSDK, sb.toString());
                            AFe1cSDK.this.e.remove(aFe1dSDK);
                            Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
                            while (it.hasNext()) {
                                it.next().valueOf(aFe1dSDK, aFe1bSDK);
                            }
                            if (aFe1bSDK == AFe1bSDK.SUCCESS) {
                                AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                                AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                                return;
                            }
                            if (aFe1dSDK.AFKeystoreWrapper()) {
                                if (AFe1cSDK.valueOf(aFe1dSDK)) {
                                    synchronized (AFe1cSDK.this.d) {
                                        AFe1cSDK.this.unregisterClient.add(aFe1dSDK);
                                        for (AFe1fSDK aFe1fSDK : AFe1cSDK.this.valueOf) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                            AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                        }
                    });
                } catch (Throwable unused2) {
                    aFf1ySDK.cancel();
                    AFe1cSDK aFe1cSDK5 = AFe1cSDK.this;
                    aFe1cSDK5.AFInAppEventParameterName.execute(new Runnable() { // from class: com.appsflyer.internal.AFe1cSDK.3
                        private /* synthetic */ AFe1dSDK AFInAppEventParameterName;
                        private /* synthetic */ AFe1bSDK AFKeystoreWrapper;

                        AnonymousClass3(AFe1dSDK aFe1dSDKPollFirst2, AFe1bSDK aFe1bSDKCall2) {
                            aFe1dSDK = aFe1dSDKPollFirst2;
                            aFe1bSDK = aFe1bSDKCall2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            AFLogger aFLogger = AFLogger.INSTANCE;
                            AFg1jSDK aFg1jSDK = AFg1jSDK.QUEUE;
                            StringBuilder sb = new StringBuilder("execution finished for ");
                            sb.append(aFe1dSDK);
                            sb.append(", result: ");
                            sb.append(aFe1bSDK);
                            aFLogger.d(aFg1jSDK, sb.toString());
                            AFe1cSDK.this.e.remove(aFe1dSDK);
                            Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
                            while (it.hasNext()) {
                                it.next().valueOf(aFe1dSDK, aFe1bSDK);
                            }
                            if (aFe1bSDK == AFe1bSDK.SUCCESS) {
                                AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                                AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                                return;
                            }
                            if (aFe1dSDK.AFKeystoreWrapper()) {
                                if (AFe1cSDK.valueOf(aFe1dSDK)) {
                                    synchronized (AFe1cSDK.this.d) {
                                        AFe1cSDK.this.unregisterClient.add(aFe1dSDK);
                                        for (AFe1fSDK aFe1fSDK : AFe1cSDK.this.valueOf) {
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                            AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1cSDK$2 */
    final class AnonymousClass2 implements Runnable {
        private /* synthetic */ AFe1dSDK valueOf;

        AnonymousClass2(AFe1dSDK aFe1dSDKPollFirst2) {
            aFe1dSDK = aFe1dSDKPollFirst2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
            while (it.hasNext()) {
                it.next().AFKeystoreWrapper(aFe1dSDK);
            }
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFe1cSDK$3 */
    final class AnonymousClass3 implements Runnable {
        private /* synthetic */ AFe1dSDK AFInAppEventParameterName;
        private /* synthetic */ AFe1bSDK AFKeystoreWrapper;

        AnonymousClass3(AFe1dSDK aFe1dSDKPollFirst2, AFe1bSDK aFe1bSDKCall2) {
            aFe1dSDK = aFe1dSDKPollFirst2;
            aFe1bSDK = aFe1bSDKCall2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1jSDK aFg1jSDK = AFg1jSDK.QUEUE;
            StringBuilder sb = new StringBuilder("execution finished for ");
            sb.append(aFe1dSDK);
            sb.append(", result: ");
            sb.append(aFe1bSDK);
            aFLogger.d(aFg1jSDK, sb.toString());
            AFe1cSDK.this.e.remove(aFe1dSDK);
            Iterator<AFe1fSDK> it = AFe1cSDK.this.valueOf.iterator();
            while (it.hasNext()) {
                it.next().valueOf(aFe1dSDK, aFe1bSDK);
            }
            if (aFe1bSDK == AFe1bSDK.SUCCESS) {
                AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
                AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
                return;
            }
            if (aFe1dSDK.AFKeystoreWrapper()) {
                if (AFe1cSDK.valueOf(aFe1dSDK)) {
                    synchronized (AFe1cSDK.this.d) {
                        AFe1cSDK.this.unregisterClient.add(aFe1dSDK);
                        for (AFe1fSDK aFe1fSDK : AFe1cSDK.this.valueOf) {
                        }
                    }
                    return;
                }
                return;
            }
            AFe1cSDK.this.AFInAppEventType.add(aFe1dSDK.AFInAppEventType);
            AFe1cSDK.AFKeystoreWrapper(AFe1cSDK.this);
        }
    }

    final void AFInAppEventType(NavigableSet<AFe1dSDK<?>> navigableSet) {
        AFe1dSDK<?> aFe1dSDKPollFirst = navigableSet.pollFirst();
        this.AFInAppEventType.add(aFe1dSDKPollFirst.AFInAppEventType);
        Iterator<AFe1fSDK> it = this.valueOf.iterator();
        while (it.hasNext()) {
            it.next().valueOf(aFe1dSDKPollFirst);
        }
    }

    public static boolean valueOf(AFe1dSDK<?> aFe1dSDK) {
        return ((aFe1dSDK instanceof AFf1mSDK) && aFe1dSDK.AFInAppEventType == AFe1eSDK.ARS_VALIDATE) ? false : true;
    }

    public boolean values(AFe1dSDK<?> aFe1dSDK) {
        return this.AFInAppEventType.containsAll(aFe1dSDK.AFInAppEventParameterName);
    }

    static /* synthetic */ void AFKeystoreWrapper(AFe1cSDK aFe1cSDK) {
        synchronized (aFe1cSDK.d) {
            Iterator<AFe1dSDK<?>> it = aFe1cSDK.registerClient.iterator();
            boolean z = false;
            while (it.hasNext()) {
                AFe1dSDK<?> next = it.next();
                if (aFe1cSDK.values(next)) {
                    it.remove();
                    aFe1cSDK.d.add(next);
                    z = true;
                }
            }
            if (z) {
                aFe1cSDK.AFKeystoreWrapper.submit(aFe1cSDK.new AnonymousClass1());
            }
        }
    }
}
