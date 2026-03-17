package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.zzak;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaal extends AsyncTask {
    private static final Logger zza = new Logger("FirebaseAuth", "GetAuthDomainTask");
    private final String zzb;
    private final String zzc;
    private final WeakReference zzd;
    private final Uri.Builder zze;
    private final String zzf;
    private final FirebaseApp zzg;

    public zzaal(String str, String str2, Intent intent, FirebaseApp firebaseApp, zzaan zzaanVar) {
        this.zzb = Preconditions.checkNotEmpty(str);
        this.zzg = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(intent);
        String strCheckNotEmpty = Preconditions.checkNotEmpty(intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY"));
        Uri.Builder builderBuildUpon = Uri.parse(zzaanVar.zzc(strCheckNotEmpty)).buildUpon();
        builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter(Constants.KEY, strCheckNotEmpty).appendQueryParameter("androidPackageName", str).appendQueryParameter("sha1Cert", (String) Preconditions.checkNotNull(str2));
        this.zzc = builderBuildUpon.build().toString();
        this.zzd = new WeakReference(zzaanVar);
        this.zze = zzaanVar.zzb(intent, str, str2);
        this.zzf = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(zzaak zzaakVar) {
        String strZzc;
        String strZzd;
        Uri.Builder builder;
        zzaan zzaanVar = (zzaan) this.zzd.get();
        if (zzaakVar != null) {
            strZzc = zzaakVar.zzc();
            strZzd = zzaakVar.zzd();
        } else {
            strZzc = null;
            strZzd = null;
        }
        if (zzaanVar == null) {
            zza.e("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(strZzc) || (builder = this.zze) == null) {
            zzaanVar.zze(this.zzb, zzak.zza(strZzd));
        } else {
            builder.authority(strZzc);
            zzaanVar.zzf(this.zze.build(), this.zzb, FirebaseAuth.getInstance(this.zzg).zzD());
        }
    }

    private static byte[] zzb(InputStream inputStream, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Object doInBackground(Object[] objArr) throws Exception {
        String str;
        if (!TextUtils.isEmpty(this.zzf)) {
            return zzaak.zza(this.zzf);
        }
        try {
            try {
                URL url = new URL(this.zzc);
                zzaan zzaanVar = (zzaan) this.zzd.get();
                HttpURLConnection httpURLConnectionZzd = zzaanVar.zzd(url);
                httpURLConnectionZzd.addRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpURLConnectionZzd.setConnectTimeout(HuiYanResultSender.TIMEOUT_MS);
                new zzaax(zzaanVar.zza(), this.zzg, zzaav.zza().zzb()).zza(httpURLConnectionZzd);
                int responseCode = Callback.getResponseCode(httpURLConnectionZzd);
                if (responseCode != 200) {
                    try {
                    } catch (IOException e) {
                        zza.w("Error parsing error message from response body in getErrorMessageFromBody. ".concat(e.toString()), new Object[0]);
                    }
                    if (Callback.getResponseCode(httpURLConnectionZzd) >= 400) {
                        InputStream errorStream = httpURLConnectionZzd.getErrorStream();
                        str = errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : (String) zzaas.zza(new String(zzb(errorStream, 128)), String.class);
                    } else {
                        str = null;
                    }
                    zza.e(String.format("Error getting project config. Failed with %s %s", str, Integer.valueOf(responseCode)), new Object[0]);
                    return zzaak.zzb(str);
                }
                zzadd zzaddVar = new zzadd();
                zzaddVar.zzb(new String(zzb(Callback.getInputStream(httpURLConnectionZzd), 128)));
                for (String str2 : zzaddVar.zzc()) {
                    if (str2.endsWith("firebaseapp.com") || str2.endsWith("web.app")) {
                        return zzaak.zza(str2);
                    }
                }
                return null;
            } catch (zzyl e2) {
                zza.e("ConversionException encountered: ".concat(String.valueOf(e2.getMessage())), new Object[0]);
                return null;
            } catch (NullPointerException e3) {
                zza.e("Null pointer encountered: ".concat(String.valueOf(e3.getMessage())), new Object[0]);
                return null;
            }
        } catch (IOException e4) {
            zza.e("IOException occurred: ".concat(String.valueOf(e4.getMessage())), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onCancelled(Object obj) {
        onPostExecute(null);
    }
}
