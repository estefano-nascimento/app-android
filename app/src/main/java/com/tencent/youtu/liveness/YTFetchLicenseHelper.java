package com.tencent.youtu.liveness;

import android.content.Context;
import android.util.Base64;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.callback.Callback;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YTFetchLicenseHelper {

    /* JADX INFO: renamed from: com.tencent.youtu.liveness.YTFetchLicenseHelper$1FetchThreadRunnable, reason: invalid class name */
    public class C1FetchThreadRunnable implements Runnable {
        public FetchLicenseResult a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ String h;

        public C1FetchThreadRunnable(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = str6;
            this.h = str7;
            this.a = new FetchLicenseResult(YTFetchLicenseHelper.this);
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x01fe: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:127:0x01fd */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            HttpsURLConnection httpsURLConnection;
            HttpsURLConnection httpsURLConnection2;
            StringBuilder sb;
            BufferedReader bufferedReader = null;
            try {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.b);
                    sb2.append(Global.HYPHEN);
                    sb2.append(jCurrentTimeMillis);
                    String string = sb2.toString();
                    Mac mac = Mac.getInstance("HmacSHA256");
                    mac.init(new SecretKeySpec(this.c.getBytes(), "HmacSHA256"));
                    String strEncodeToString = Base64.encodeToString(mac.doFinal(string.getBytes()), 2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("app_id", this.b);
                    jSONObject.put("auth_string", strEncodeToString);
                    jSONObject.put("machine_type", this.d);
                    jSONObject.put("machine_id", this.e);
                    jSONObject.put("machine_info", this.f);
                    jSONObject.put("package_name", this.g);
                    jSONObject.put("time_stamp", jCurrentTimeMillis);
                    String string2 = jSONObject.toString();
                    URLConnection uRLConnectionOpenConnection = new URL(this.h).openConnection();
                    Callback.openConnection(uRLConnectionOpenConnection);
                    httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                    try {
                        httpsURLConnection.setRequestMethod("POST");
                        httpsURLConnection.setDoInput(true);
                        httpsURLConnection.setDoOutput(true);
                        httpsURLConnection.setUseCaches(false);
                        httpsURLConnection.setInstanceFollowRedirects(false);
                        httpsURLConnection.setRequestProperty("Content-type", "application/json");
                        httpsURLConnection.setConnectTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                        httpsURLConnection.setReadTimeout(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
                        httpsURLConnection.connect();
                        DataOutputStream dataOutputStream = new DataOutputStream(Callback.getOutputStream((HttpURLConnection) httpsURLConnection));
                        dataOutputStream.write(string2.getBytes());
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        this.a.http_status = Callback.getResponseCode(httpsURLConnection);
                    } catch (MalformedURLException e) {
                        e = e;
                    } catch (ProtocolException e2) {
                        e = e2;
                    } catch (SocketTimeoutException e3) {
                        e = e3;
                    } catch (IOException e4) {
                        e = e4;
                    } catch (InvalidKeyException e5) {
                        e = e5;
                    } catch (NoSuchAlgorithmException e6) {
                        e = e6;
                    } catch (JSONException e7) {
                        e = e7;
                    }
                } catch (MalformedURLException e8) {
                    e = e8;
                    httpsURLConnection = null;
                } catch (ProtocolException e9) {
                    e = e9;
                    httpsURLConnection = null;
                } catch (SocketTimeoutException e10) {
                    e = e10;
                    httpsURLConnection = null;
                } catch (IOException e11) {
                    e = e11;
                    httpsURLConnection = null;
                } catch (InvalidKeyException e12) {
                    e = e12;
                    httpsURLConnection = null;
                } catch (NoSuchAlgorithmException e13) {
                    e = e13;
                    httpsURLConnection = null;
                } catch (JSONException e14) {
                    e = e14;
                    httpsURLConnection = null;
                } catch (Throwable th) {
                    th = th;
                    httpsURLConnection = null;
                }
                if (this.a.http_status == 200) {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Callback.getInputStream((HttpURLConnection) httpsURLConnection)));
                    try {
                        sb = new StringBuilder();
                    } catch (MalformedURLException e15) {
                        e = e15;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (ProtocolException e17) {
                        e = e17;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e18) {
                                e18.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (SocketTimeoutException e19) {
                        e = e19;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e20) {
                                e20.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (IOException e21) {
                        e = e21;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e22) {
                                e22.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (InvalidKeyException e23) {
                        e = e23;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e24) {
                                e24.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (NoSuchAlgorithmException e25) {
                        e = e25;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e26) {
                                e26.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (JSONException e27) {
                        e = e27;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e28) {
                                e28.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e29) {
                                e29.printStackTrace();
                            }
                        }
                        if (httpsURLConnection == null) {
                            throw th;
                        }
                        httpsURLConnection.disconnect();
                        throw th;
                    }
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                        httpsURLConnection.disconnect();
                    }
                    JSONObject jSONObject2 = new JSONObject(sb.toString());
                    if (jSONObject2.has(StateEvent.Name.ERROR_CODE)) {
                        this.a.error_code = jSONObject2.optInt(StateEvent.Name.ERROR_CODE);
                        this.a.error_msg = jSONObject2.optString("error_msg");
                        if (this.a.error_code == 0) {
                            this.a.license = jSONObject2.optString("license");
                            this.a.bind_type = jSONObject2.optString("bind_type");
                            this.a.auth_type = jSONObject2.optString("auth_type");
                        }
                    }
                    bufferedReader = bufferedReader2;
                } else {
                    int i = this.a.http_status;
                }
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e30) {
                        e30.printStackTrace();
                    }
                }
                httpsURLConnection.disconnect();
            } catch (Throwable th3) {
                th = th3;
                httpsURLConnection = httpsURLConnection2;
                bufferedReader = null;
            }
        }
    }

    public class FetchLicenseResult {
        public int error_code = 1002;
        public int http_status = -1;
        public String error_msg = "";
        public String license = "";
        public String bind_type = "";
        public String auth_type = "";

        public FetchLicenseResult(YTFetchLicenseHelper yTFetchLicenseHelper) {
        }
    }

    public FetchLicenseResult fetchLicenseOnline(Context context, String str, String str2, String str3, YTDeviceInfo yTDeviceInfo) {
        C1FetchThreadRunnable c1FetchThreadRunnable = new C1FetchThreadRunnable(str2, str3, yTDeviceInfo == null ? "ANDROID" : yTDeviceInfo.platform, yTDeviceInfo == null ? "" : yTDeviceInfo.device_id, yTDeviceInfo != null ? yTDeviceInfo.device_info_encrypted : "", context.getPackageName(), str);
        Thread thread = new Thread(c1FetchThreadRunnable);
        try {
            thread.start();
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return c1FetchThreadRunnable.a;
    }
}
