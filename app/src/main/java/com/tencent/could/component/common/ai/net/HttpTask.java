package com.tencent.could.component.common.ai.net;

import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class HttpTask implements Runnable, Delayed {
    public IHttpRequest b;
    public long d;
    public String a = "";
    public int c = 0;
    public boolean e = false;

    public HttpTask(CallBackListener callBackListener, NetWorkParam netWorkParam) {
        OkHttpRequest okHttpRequest = new OkHttpRequest();
        this.b = okHttpRequest;
        okHttpRequest.setListener(callBackListener);
        this.b.setNetWorkParam(netWorkParam);
        this.b.setNeedUseDeputy(false);
        this.b.setNeedIpBackUrl(false);
    }

    @Override // java.lang.Comparable
    public int compareTo(Delayed delayed) {
        return 0;
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(getDelayTime() - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public NetWorkParam getRequestNetWorkParam() {
        return this.b.getNetWorkParam();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.b.execute();
        } catch (Exception e) {
            if (this.e) {
                TxNetWorkHelper.getInstance().logDebug("HttpTask", "already stop , do not net retry");
                return;
            }
            this.a = e.getMessage();
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("fail error: ");
            sb.append(this.a);
            txNetWorkHelper.logDebug("HttpTask", sb.toString());
            if (this.c == 1) {
                TxNetWorkHelper.getInstance().logDebug("HttpTask", "next try use deputy!");
                this.b.setNeedUseDeputy(true);
            }
            if (this.c == 2) {
                TxNetWorkHelper.getInstance().logDebug("HttpTask", "next try use back ip!");
                this.b.setNeedIpBackUrl(true);
            }
            if (this.c > 2) {
                TxNetWorkHelper.getInstance().logDebug("HttpTask", "next try use back ip array!");
                this.b.setNeedIpBackUrls(true, this.c - 3);
            }
            ThreadManager.getInstance().addFailedTask(this);
        }
    }

    public void setDelayTime(long j) {
        this.d = j + System.currentTimeMillis();
    }

    public void cleanRequest() {
        this.e = true;
        IHttpRequest iHttpRequest = this.b;
        if (iHttpRequest != null) {
            iHttpRequest.cleanExecute();
        }
    }

    public void setTaskError(String str) {
        this.a = str;
    }

    public void setFailedNum(int i) {
        this.c = i;
    }

    public String getTaskError() {
        return this.a;
    }

    public IHttpRequest getIHttpRequest() {
        return this.b;
    }

    public int getFailedNum() {
        return this.c;
    }

    public long getDelayTime() {
        return this.d;
    }
}
