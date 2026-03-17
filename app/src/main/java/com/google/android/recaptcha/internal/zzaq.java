package com.google.android.recaptcha.internal;

import android.net.TrafficStats;
import android.webkit.URLUtil;
import com.dynatrace.android.callback.Callback;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaq implements zzap {
    private final String zza;

    private static final void zzb(byte[] bArr) {
        for (zzlo zzloVar : zzlr.zzk(bArr).zzG()) {
            if (CollectionsKt.listOf((Object[]) new String[]{"INIT_TOTAL", "EXECUTE_TOTAL"}).contains(zzloVar.zzj().name()) && zzloVar.zzS()) {
                zzloVar.zzH();
                zzloVar.zzI();
                zzloVar.zzj();
                zzloVar.zzg().zzk();
                zzloVar.zzg().zzf();
                zzloVar.zzT();
            } else {
                zzloVar.zzH();
                zzloVar.zzI();
                zzloVar.zzj();
                zzloVar.zzT();
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzap
    public final boolean zza(byte[] bArr) {
        HttpURLConnection httpURLConnection;
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            zzb(bArr);
            if (URLUtil.isHttpUrl(this.zza)) {
                URLConnection uRLConnectionOpenConnection = new URL(this.zza).openConnection();
                Callback.openConnection(uRLConnectionOpenConnection);
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } else {
                if (!URLUtil.isHttpsUrl(this.zza)) {
                    throw new MalformedURLException("Recaptcha server url only allows using Http or Https.");
                }
                URLConnection uRLConnectionOpenConnection2 = new URL(this.zza).openConnection();
                Callback.openConnection(uRLConnectionOpenConnection2);
                Intrinsics.checkNotNull(uRLConnectionOpenConnection2, "");
                httpURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection2;
            }
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-protobuffer");
            httpURLConnection.connect();
            Callback.getOutputStream(httpURLConnection).write(bArr);
            return Callback.getResponseCode(httpURLConnection) == 200;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public zzaq(String str) {
        this.zza = str;
    }
}
