package com.tencent.turingcam;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.turingcam.CXNbL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class p0hgx extends Handler {
    public final A0y4R a;
    public final List<JUeK5> b;

    public p0hgx(Looper looper, A0y4R a0y4R) {
        super(looper);
        this.b = new ArrayList();
        this.a = a0y4R;
    }

    public final void a() {
        for (JUeK5 jUeK5 : this.b) {
            synchronized (JUeK5.i) {
                int i = JUeK5.j;
                if (i < 200) {
                    JUeK5.j = i + 1;
                    jUeK5.a = JUeK5.k;
                    JUeK5.k = jUeK5;
                }
            }
        }
        this.b.clear();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        e7l68 e7l68Var = null;
        if (i == 1) {
            Object obj = message.obj;
            if (obj instanceof String) {
                ((CXNbL.spXPg) this.a).a(new OViPc((String) obj, 3, null));
                return;
            }
            return;
        }
        if (i == 2) {
            Object obj2 = message.obj;
            if (obj2 instanceof JUeK5) {
                JUeK5 jUeK5 = (JUeK5) obj2;
                String str = jUeK5.b;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (!this.b.isEmpty() && !this.b.get(0).b.equals(jUeK5.b)) {
                    a();
                }
                int i2 = jUeK5.c;
                if (i2 == 0) {
                    a();
                    this.b.add(jUeK5);
                    return;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        this.b.isEmpty();
                        this.b.add(jUeK5);
                        return;
                    } else {
                        if (i2 == 3) {
                            a();
                            return;
                        }
                        return;
                    }
                }
                if (this.b.isEmpty()) {
                    return;
                }
                this.b.add(jUeK5);
                List<JUeK5> list = this.b;
                ArrayList<JUeK5> arrayList = new ArrayList();
                if (list.size() <= 8) {
                    arrayList.addAll(list);
                } else {
                    JUeK5 jUeK52 = list.get(0);
                    JUeK5 jUeK53 = list.get(list.size() - 1);
                    list.remove(jUeK52);
                    list.remove(jUeK53);
                    int iCeil = (int) Math.ceil(list.size() / 6.0f);
                    arrayList.add(jUeK52);
                    for (int i3 = 1; i3 < list.size(); i3 += iCeil) {
                        arrayList.add(list.get(i3));
                    }
                    arrayList.add(jUeK53);
                }
                if (!arrayList.isEmpty()) {
                    JUeK5 jUeK54 = (JUeK5) arrayList.get(0);
                    e7l68 e7l68Var2 = new e7l68();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = jUeK54.h;
                    e7l68Var2.b = (int) (jCurrentTimeMillis - j);
                    e7l68Var2.a = j;
                    ArrayList<Nb4Ck> arrayList2 = new ArrayList<>();
                    for (JUeK5 jUeK55 : arrayList) {
                        Nb4Ck nb4Ck = new Nb4Ck();
                        int i4 = jUeK55.c;
                        if (i4 == 0) {
                            nb4Ck.a = 1;
                        } else if (i4 == 1) {
                            nb4Ck.a = 3;
                        } else if (i4 == 2) {
                            nb4Ck.a = 2;
                        } else if (i4 != 3) {
                            nb4Ck.a = 0;
                        } else {
                            nb4Ck.a = 4;
                        }
                        nb4Ck.d = jUeK55.f;
                        nb4Ck.e = jUeK55.g;
                        arrayList2.add(nb4Ck);
                    }
                    e7l68Var2.c = arrayList2;
                    e7l68Var = e7l68Var2;
                }
                if (e7l68Var != null) {
                    if (jUeK5.d <= 0) {
                        e7l68Var.d |= 1;
                    }
                    if (jUeK5.e == 0) {
                        e7l68Var.d |= 2;
                    }
                    if (e7l68Var.d != 0) {
                        ((CXNbL.spXPg) this.a).a(new OViPc(str, 2, e7l68Var));
                    } else {
                        ((CXNbL.spXPg) this.a).a(new OViPc(str, 1, e7l68Var));
                    }
                    a();
                }
            }
        }
    }
}
