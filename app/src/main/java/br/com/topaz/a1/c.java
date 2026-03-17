package br.com.topaz.a1;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    @SerializedName(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_CT)
    private String a;

    @SerializedName("cd")
    private long b;

    public void a(long j) {
        this.b = j;
    }

    public c(String str) {
        this.a = str;
    }
}
