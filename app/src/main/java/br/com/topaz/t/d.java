package br.com.topaz.t;

import java.net.InetAddress;

/* JADX INFO: loaded from: classes2.dex */
public class d implements c {
    @Override // br.com.topaz.t.c
    public String a(String str) {
        return InetAddress.getByName(str).getHostAddress();
    }
}
