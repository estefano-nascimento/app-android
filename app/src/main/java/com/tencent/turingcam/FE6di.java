package com.tencent.turingcam;

import android.os.Handler;
import android.os.Message;
import com.tencent.turingcam.b0J7G;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class FE6di implements Handler.Callback {
    public final Handler.Callback a;
    public final eh5ma b;
    public final String c;

    public FE6di(Handler.Callback callback, eh5ma eh5maVar, String str) {
        this.a = callback;
        this.b = eh5maVar;
        this.c = str;
    }

    public final boolean a(Message message) {
        Object objA;
        Object obj = message.obj;
        if (obj == null) {
            return false;
        }
        Object objA2 = oqKCa.a(obj.getClass(), "argi3", message.obj);
        if (!(objA2 instanceof Integer) || (objA = oqKCa.a(message.obj.getClass(), "arg1", message.obj)) == null) {
            return false;
        }
        Class<?> cls = objA.getClass();
        Class[] clsArr = {Boolean.TYPE, Integer.TYPE};
        Object[] objArr = {Boolean.FALSE, objA2};
        try {
            Method methodA = oqKCa.a(cls, "setPerformAccessibilityActionResult", (Class<?>[]) clsArr);
            if (methodA != null) {
                methodA.invoke(objA, objArr);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (message.what == 1) {
                eh5ma eh5maVar = this.b;
                String str = this.c;
                b0J7G.spXPg spxpg = (b0J7G.spXPg) eh5maVar;
                if (!spxpg.a.get()) {
                    spxpg.b.obtainMessage(1, str).sendToTarget();
                }
                if (Bi3eT.a.get() && a(message)) {
                    return true;
                }
            }
            Handler.Callback callback = this.a;
            if (callback != null) {
                return callback.handleMessage(message);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
