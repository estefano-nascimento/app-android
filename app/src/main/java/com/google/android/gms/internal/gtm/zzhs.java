package com.google.android.gms.internal.gtm;

import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhs {
    private static zzhs zza;
    private volatile int zzd = 1;
    private volatile String zzc = null;
    private volatile String zzb = null;

    public static zzhs zza() {
        zzhs zzhsVar;
        synchronized (zzhs.class) {
            if (zza == null) {
                zza = new zzhs();
            }
            zzhsVar = zza;
        }
        return zzhsVar;
    }

    public final boolean zze(String str) {
        return zzd() && this.zzb.equals(str);
    }

    public final boolean zzf(String str, Uri uri) {
        synchronized (this) {
            try {
                String strDecode = URLDecoder.decode(uri.toString(), "UTF-8");
                if (!strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\S+")) {
                    String strValueOf = String.valueOf(strDecode);
                    zzhl.zze(strValueOf.length() != 0 ? "Bad preview url: ".concat(strValueOf) : new String("Bad preview url: "));
                    return false;
                }
                String queryParameter = uri.getQueryParameter("id");
                String queryParameter2 = uri.getQueryParameter("gtm_auth");
                String queryParameter3 = uri.getQueryParameter("gtm_preview");
                if (!str.equals(queryParameter)) {
                    zzhl.zze("Preview fails (container doesn't match the container specified by the asset)");
                    return false;
                }
                if (queryParameter == null || queryParameter.length() <= 0) {
                    String strValueOf2 = String.valueOf(strDecode);
                    zzhl.zze(strValueOf2.length() != 0 ? "Bad preview url: ".concat(strValueOf2) : new String("Bad preview url: "));
                    return false;
                }
                if (queryParameter3 != null && queryParameter3.length() == 0) {
                    if (queryParameter.equals(this.zzb) && this.zzd != 1) {
                        String strValueOf3 = String.valueOf(this.zzb);
                        zzhl.zzd(strValueOf3.length() != 0 ? "Exit preview mode for container: ".concat(strValueOf3) : new String("Exit preview mode for container: "));
                        this.zzd = 1;
                        this.zzb = null;
                        this.zzc = null;
                    }
                    zzhl.zze("Error in exiting preview mode. The container is not in preview.");
                    return false;
                }
                if (queryParameter3 == null || queryParameter3.length() <= 0 || queryParameter2 == null || queryParameter2.length() <= 0) {
                    String strValueOf4 = String.valueOf(strDecode);
                    zzhl.zze(strValueOf4.length() != 0 ? "Bad preview url: ".concat(strValueOf4) : new String("Bad preview url: "));
                    return false;
                }
                this.zzd = 2;
                this.zzc = uri.getQuery();
                this.zzb = queryParameter;
                return true;
            } catch (UnsupportedEncodingException e) {
                String strValueOf5 = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf5).length() + 32);
                sb.append("Error decoding the preview url: ");
                sb.append(strValueOf5);
                zzhl.zze(sb.toString());
                return false;
            }
        }
    }

    public final boolean zzd() {
        return this.zzd == 2;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzc;
    }

    zzhs() {
    }
}
