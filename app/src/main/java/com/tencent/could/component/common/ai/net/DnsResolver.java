package com.tencent.could.component.common.ai.net;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes10.dex */
public class DnsResolver implements Runnable {
    public final String a;
    public InetAddress b;

    public DnsResolver(String str) {
        this.a = str;
    }

    public InetAddress getHasAddress() {
        InetAddress inetAddress;
        synchronized (this) {
            inetAddress = this.b;
        }
        return inetAddress;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            setAddress(InetAddress.getByName(this.a));
        } catch (UnknownHostException e) {
            TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.getInstance();
            StringBuilder sb = new StringBuilder("UnknownHostException ");
            sb.append(this.a);
            sb.append(" e: ");
            sb.append(e.getLocalizedMessage());
            txNetWorkHelper.logError("DnsResolver", sb.toString());
            this.b = null;
        }
    }

    public void setAddress(InetAddress inetAddress) {
        synchronized (this) {
            this.b = inetAddress;
        }
    }
}
