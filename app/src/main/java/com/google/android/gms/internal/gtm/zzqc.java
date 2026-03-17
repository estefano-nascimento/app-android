package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.IOUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class zzqc implements Runnable {
    private final Context zza;
    private final zzph zzb;
    private final zzqb zzc;
    private final zzpq zzd;
    private final zzpy zze;

    public zzqc(Context context, zzpq zzpqVar, zzph zzphVar) {
        zzqb zzqbVar = new zzqb();
        zzpy zzpyVar = new zzpy();
        this.zza = (Context) Preconditions.checkNotNull(context);
        this.zzb = (zzph) Preconditions.checkNotNull(zzphVar);
        this.zzd = zzpqVar;
        this.zzc = zzqbVar;
        this.zze = zzpyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputStream inputStreamZza;
        if (!zza("android.permission.INTERNET")) {
            zzhl.zza("Missing android.permission.INTERNET. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.INTERNET\" />");
        } else if (zza("android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.zza.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                zzhl.zzd("Starting to load resource from Network.");
                zzpz zzpzVar = new zzpz();
                try {
                    String strZza = this.zze.zza(this.zzd.zza());
                    String strValueOf = String.valueOf(strZza);
                    zzhl.zzd(strValueOf.length() != 0 ? "Loading resource from ".concat(strValueOf) : new String("Loading resource from "));
                    try {
                        try {
                            inputStreamZza = zzpzVar.zza(strZza);
                        } catch (zzqe unused) {
                            String strValueOf2 = String.valueOf(strZza);
                            zzhl.zza(strValueOf2.length() != 0 ? "NetworkLoader: Error when loading resource for url: ".concat(strValueOf2) : new String("NetworkLoader: Error when loading resource for url: "));
                            this.zzb.zzb(3, 0);
                            inputStreamZza = null;
                        } catch (IOException e) {
                            String message = e.getMessage();
                            StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 54 + String.valueOf(message).length());
                            sb.append("NetworkLoader: Error when loading resource from url: ");
                            sb.append(strZza);
                            sb.append(" ");
                            sb.append(message);
                            zzhl.zzb(sb.toString(), e);
                            this.zzb.zzb(1, 0);
                            zzpzVar.zzb();
                            return;
                        }
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            IOUtils.copyStream(inputStreamZza, byteArrayOutputStream);
                            this.zzb.zzc(byteArrayOutputStream.toByteArray());
                            zzpzVar.zzb();
                            return;
                        } catch (IOException e2) {
                            String message2 = e2.getMessage();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 66 + String.valueOf(message2).length());
                            sb2.append("NetworkLoader: Error when parsing downloaded resources from url: ");
                            sb2.append(strZza);
                            sb2.append(" ");
                            sb2.append(message2);
                            zzhl.zzb(sb2.toString(), e2);
                            this.zzb.zzb(2, 0);
                            zzpzVar.zzb();
                            return;
                        }
                    } catch (FileNotFoundException unused2) {
                        String strValueOf3 = String.valueOf(strZza);
                        zzhl.zza(strValueOf3.length() != 0 ? "NetworkLoader: No data was retrieved from the given url: ".concat(strValueOf3) : new String("NetworkLoader: No data was retrieved from the given url: "));
                        this.zzb.zzb(2, 0);
                        zzpzVar.zzb();
                        return;
                    }
                } catch (Throwable th) {
                    zzpzVar.zzb();
                    throw th;
                }
            }
            zzhl.zze("No network connectivity - Offline");
        } else {
            zzhl.zza("Missing android.permission.ACCESS_NETWORK_STATE. Please add the following declaration to your AndroidManifest.xml: <uses-permission android:name=\"android.permission.ACCESS_NETWORK_STATE\" />");
        }
        this.zzb.zzb(0, 0);
    }

    final boolean zza(String str) {
        return this.zza.getPackageManager().checkPermission(str, this.zza.getPackageName()) == 0;
    }
}
