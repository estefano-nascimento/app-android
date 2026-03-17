package br.com.topaz.heartbeat;

import android.content.Context;
import android.os.Looper;
import br.com.topaz.f1.r;
import br.com.topaz.heartbeat.utils.OFDException;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Heartbeat {
    public static void start(Context context, String str, StartCallback startCallback) {
        synchronized (Heartbeat.class) {
            try {
                a aVar = new a(startCallback);
                br.com.topaz.x.b.a();
                c.a(context, str, aVar).a();
            } catch (Error | Exception unused) {
                System.out.println("OFDHB:043");
                if (startCallback != null) {
                    startCallback.innerOnFailure(PlaybackException.ERROR_CODE_IO_NO_PERMISSION);
                }
            }
        }
    }

    public static void start(Context context, String str) {
        start(context, str, null);
    }

    public static void setDefaultUrl(Context context, String str) {
        br.com.topaz.a.c.a(str);
    }

    public static boolean isNotificationServiceEnabled(Context context) {
        return br.com.topaz.a.c.b(context);
    }

    public static String getSyncID(Context context) {
        return br.com.topaz.a.c.a(context);
    }

    @Deprecated
    public static String getSecurityId(Context context) {
        return br.com.topaz.a.c.a(context);
    }

    class a extends StartCallback {
        final /* synthetic */ StartCallback a;

        @Override // br.com.topaz.heartbeat.StartCallback
        public void onSuccess(int i) {
            try {
                this.a.onSuccess(i);
            } catch (Exception unused) {
                OFDException.a("181");
            }
        }

        @Override // br.com.topaz.heartbeat.StartCallback
        public void onFailure(int i) {
            try {
                this.a.onFailure(i);
            } catch (Exception unused) {
                OFDException.a("182");
            }
        }

        a(StartCallback startCallback) {
            this.a = startCallback;
        }
    }

    class b extends CurrentLocationCallback {
        final /* synthetic */ CurrentLocationCallback a;

        @Override // br.com.topaz.heartbeat.CurrentLocationCallback
        public void onSuccess(String str) {
            try {
                this.a.onSuccess(str);
            } catch (Exception e) {
                OFDException.a("202");
                e.printStackTrace();
            }
        }

        @Override // br.com.topaz.heartbeat.CurrentLocationCallback
        public void onFailure(int i) {
            try {
                this.a.onFailure(i);
            } catch (Exception e) {
                OFDException.a("203");
                e.printStackTrace();
            }
        }

        b(CurrentLocationCallback currentLocationCallback) {
            this.a = currentLocationCallback;
        }
    }

    static class c extends br.com.topaz.d1.a {
        private Context b;
        private String c;
        private StartCallback d;

        @Override // br.com.topaz.d1.b
        public void run() {
            try {
                if (Looper.myLooper() == null) {
                    Looper.prepare();
                }
                r.a(this.b);
                br.com.topaz.a.c.a(this.b.getApplicationContext(), this.c, this.d);
            } catch (Error | Exception unused) {
                System.out.println("OFDHB:051");
                StartCallback startCallback = this.d;
                if (startCallback != null) {
                    startCallback.innerOnFailure(PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
                }
            }
        }

        public static c a(Context context, String str, StartCallback startCallback) {
            return new c(br.com.topaz.x.c.a(), context, str, startCallback);
        }

        public c(br.com.topaz.x.a aVar, Context context, String str, StartCallback startCallback) {
            super(aVar);
            this.b = context;
            this.c = str;
            this.d = startCallback;
        }
    }

    @Deprecated
    public static String getInfo(Context context, int i) {
        return br.com.topaz.a.c.a(context, i);
    }

    public static void getCurrentLocation(Context context, HashMap<String, String> map, CurrentLocationCallback currentLocationCallback) {
        try {
            br.com.topaz.a.c.a(context, map, new b(currentLocationCallback));
        } catch (Exception unused) {
            OFDException.a("207");
        }
    }

    public static String getCipheredId(Context context, String str) {
        return br.com.topaz.a.c.a(context, str);
    }
}
