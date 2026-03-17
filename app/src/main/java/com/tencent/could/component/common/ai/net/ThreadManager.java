package com.tencent.could.component.common.ai.net;

import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class ThreadManager {
    public static ThreadManager f = new ThreadManager();
    public ThreadPoolExecutor b;
    public HttpTask d;
    public LinkedBlockingQueue<Runnable> a = new LinkedBlockingQueue<>();
    public DelayQueue<HttpTask> c = new DelayQueue<>();
    public Runnable failedRunnable = new Runnable() { // from class: com.tencent.could.component.common.ai.net.ThreadManager.1
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    HttpTask httpTask = (HttpTask) ThreadManager.this.c.take();
                    ThreadManager.this.d = httpTask;
                    int failedNum = httpTask.getFailedNum();
                    NetWorkParam requestNetWorkParam = httpTask.getRequestNetWorkParam();
                    if (failedNum < (requestNetWorkParam == null ? 3 : requestNetWorkParam.getRetryTimes())) {
                        httpTask.setFailedNum(httpTask.getFailedNum() + 1);
                        ThreadManager.this.b.execute(httpTask);
                        TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
                        StringBuilder sb = new StringBuilder();
                        sb.append("network test time: ");
                        sb.append(httpTask.getFailedNum());
                        txNetWorkHelper.logDebug("ThreadManager", sb.toString());
                    } else {
                        CallBackListener callBackListener = ((JsonHttpRequest) httpTask.getIHttpRequest()).getCallBackListener();
                        if (callBackListener != null) {
                            callBackListener.onFailed(httpTask.getTaskError());
                        }
                    }
                } catch (InterruptedException e) {
                    TxNetWorkHelper txNetWorkHelper2 = TxNetWorkHelper.getInstance();
                    StringBuilder sb2 = new StringBuilder("network error , message: ");
                    sb2.append(e.getMessage());
                    txNetWorkHelper2.logError("ThreadManager", sb2.toString());
                }
            }
        }
    };
    public Runnable e = new Runnable() { // from class: com.tencent.could.component.common.ai.net.ThreadManager.2
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Runnable runnableTake = ThreadManager.this.a.take();
                    if (runnableTake instanceof HttpTask) {
                        ThreadManager.this.d = (HttpTask) runnableTake;
                    }
                    ThreadManager.this.b.execute(runnableTake);
                } catch (InterruptedException e) {
                    TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
                    StringBuilder sb = new StringBuilder("network error , message: ");
                    sb.append(e.getMessage());
                    txNetWorkHelper.logError("ThreadManager", sb.toString());
                }
            }
        }
    };

    public ThreadManager() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 10, 15L, TimeUnit.SECONDS, new ArrayBlockingQueue(4), new RejectedExecutionHandler() { // from class: com.tencent.could.component.common.ai.net.ThreadManager.3
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                ThreadManager.this.addTask(runnable);
            }
        });
        this.b = threadPoolExecutor;
        threadPoolExecutor.execute(this.e);
        this.b.execute(this.failedRunnable);
    }

    public void addFailedTask(HttpTask httpTask) {
        if (httpTask == null) {
            return;
        }
        httpTask.setDelayTime(1000L);
        this.c.offer(httpTask);
    }

    public void addTask(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            this.a.put(runnable);
        } catch (InterruptedException e) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("add network task error , message: ");
            sb.append(e.getMessage());
            txNetWorkHelper.logError("ThreadManager", sb.toString());
        }
    }

    public void stopCurrentRequest() {
        synchronized (this) {
            HttpTask httpTask = this.d;
            if (httpTask != null) {
                httpTask.cleanRequest();
            }
        }
    }

    public static ThreadManager getInstance() {
        return f;
    }
}
