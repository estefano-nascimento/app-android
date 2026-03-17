package com.google.android.gms.internal.p003firebaseauthapi;

import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.Preconditions;
import com.google.zxing.client.android.Intents;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzabr {
    public static void zza(String str, zzabo zzaboVar, Type type, zzaax zzaaxVar) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(HuiYanResultSender.TIMEOUT_MS);
            zzaaxVar.zza(httpURLConnection);
            zzc(httpURLConnection, zzaboVar, type);
        } catch (SocketTimeoutException unused) {
            zzaboVar.zza(Intents.Scan.TIMEOUT);
        } catch (UnknownHostException unused2) {
            zzaboVar.zza("<<Network Error>>");
        } catch (IOException e) {
            zzaboVar.zza(e.getMessage());
        }
    }

    public static void zzb(String str, zzaat zzaatVar, zzabo zzaboVar, Type type, zzaax zzaaxVar) throws IllegalAccessException, InvocationTargetException {
        try {
            Preconditions.checkNotNull(zzaatVar);
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDoOutput(true);
            byte[] bytes = zzaatVar.zza().getBytes(Charset.defaultCharset());
            int length = bytes.length;
            httpURLConnection.setFixedLengthStreamingMode(length);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setConnectTimeout(HuiYanResultSender.TIMEOUT_MS);
            zzaaxVar.zza(httpURLConnection);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(Callback.getOutputStream(httpURLConnection), length);
            try {
                bufferedOutputStream.write(bytes, 0, length);
                bufferedOutputStream.close();
                zzc(httpURLConnection, zzaboVar, type);
            } catch (Throwable th) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
                throw th;
            }
        } catch (NullPointerException e) {
            e = e;
            zzaboVar.zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            zzaboVar.zza(Intents.Scan.TIMEOUT);
        } catch (UnknownHostException unused2) {
            zzaboVar.zza("<<Network Error>>");
        } catch (IOException e2) {
            e = e2;
            zzaboVar.zza(e.getMessage());
        } catch (JSONException e3) {
            e = e3;
            zzaboVar.zza(e.getMessage());
        }
    }

    private static void zzc(HttpURLConnection httpURLConnection, zzabo zzaboVar, Type type) {
        try {
            try {
                int responseCode = Callback.getResponseCode(httpURLConnection);
                InputStream inputStream = zzd(responseCode) ? Callback.getInputStream(httpURLConnection) : httpURLConnection.getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
                String string = sb.toString();
                if (zzd(responseCode)) {
                    zzaboVar.zzb((zzaau) zzaas.zza(string, type));
                } else {
                    zzaboVar.zza((String) zzaas.zza(string, String.class));
                }
                httpURLConnection.disconnect();
            } catch (zzyl e) {
                e = e;
                zzaboVar.zza(e.getMessage());
                httpURLConnection.disconnect();
            } catch (SocketTimeoutException unused) {
                zzaboVar.zza(Intents.Scan.TIMEOUT);
                httpURLConnection.disconnect();
            } catch (IOException e2) {
                e = e2;
                zzaboVar.zza(e.getMessage());
                httpURLConnection.disconnect();
            }
        } catch (Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }

    private static final boolean zzd(int i) {
        return i >= 200 && i < 300;
    }
}
