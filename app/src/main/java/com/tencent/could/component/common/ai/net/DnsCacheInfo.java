package com.tencent.could.component.common.ai.net;

/* JADX INFO: loaded from: classes10.dex */
public class DnsCacheInfo {
    public String a;
    public String b;
    public long c;

    public DnsCacheInfo(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DnsCacheInfo{hostName='");
        sb.append(this.a);
        sb.append("', ip='");
        sb.append(this.b);
        sb.append("', refreshTime=");
        sb.append(this.c);
        sb.append('}');
        return sb.toString();
    }

    public void setRefreshTime(long j) {
        this.c = j;
    }

    public void setIp(String str) {
        this.b = str;
    }

    public void setHostName(String str) {
        this.a = str;
    }

    public long getRefreshTime() {
        return this.c;
    }

    public String getIp() {
        return this.b;
    }

    public String getHostName() {
        return this.a;
    }
}
