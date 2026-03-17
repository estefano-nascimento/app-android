package br.com.topaz.c;

import android.content.Context;
import android.os.Build;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class b implements a {
    private OFDException a;
    Context b;

    public String d() {
        return Build.getSerial();
    }

    public String c() {
        return Build.SERIAL;
    }

    @Override // br.com.topaz.c.a
    public String b() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, "ril.serialnumber");
        } catch (Exception e) {
            this.a.b(e, "018");
            return "";
        }
    }

    public boolean a(int i) {
        return i <= Build.VERSION.SDK_INT;
    }

    @Override // br.com.topaz.c.a
    public String a() {
        return Build.VERSION.SDK_INT >= 29 ? "" : a(23) ? this.b.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? a(26) ? d() : c() : "" : c();
    }

    public b(Context context, g0 g0Var) {
        this.b = context;
        this.a = new OFDException(g0Var);
    }
}
