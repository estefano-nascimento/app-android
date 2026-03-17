package br.com.topaz.heartbeat.sosus;

import android.app.Activity;
import android.content.Context;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import br.com.topaz.y0.g;
import br.com.topaz.y0.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final AtomicBoolean f = new AtomicBoolean();
    private static final AtomicBoolean g = new AtomicBoolean();
    private final Context a;
    private g b;
    private final br.com.topaz.u0.a d;
    private String c = "";
    private final List<h> e = new ArrayList();

    protected void a() {
        g.set(true);
        c();
    }

    public int a(g gVar) {
        AtomicBoolean atomicBoolean = f;
        if (atomicBoolean.getAndSet(true)) {
            return 3;
        }
        if (c()) {
            return 4;
        }
        this.b = gVar;
        Activity activityB = b();
        if (activityB == null) {
            atomicBoolean.set(false);
            return -1;
        }
        String name = activityB.getClass().getName();
        if (name.equals("")) {
            atomicBoolean.set(false);
            return -1;
        }
        if (this.c.equals(name)) {
            atomicBoolean.set(false);
            return 2;
        }
        this.c = name;
        br.com.topaz.y0.a aVarA = gVar.a(name);
        if (aVarA.a() == 2) {
            atomicBoolean.set(false);
            return 2;
        }
        a(name, activityB, aVarA);
        atomicBoolean.set(false);
        return 1;
    }

    private boolean c() {
        if (!g.getAndSet(false)) {
            return false;
        }
        this.c = "";
        f.set(false);
        Iterator<h> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.e.clear();
        return true;
    }

    protected static Activity b() {
        Object objInvoke;
        Field declaredField;
        Field declaredField2;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method method = cls.getMethod("currentActivityThread", new Class[0]);
            if (method == null || (objInvoke = method.invoke(null, new Object[0])) == null || (declaredField = cls.getDeclaredField("mActivities")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap == null) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField3 = cls2.getDeclaredField("paused");
                if (declaredField3 != null) {
                    declaredField3.setAccessible(true);
                    if (!declaredField3.getBoolean(obj) && (declaredField2 = cls2.getDeclaredField("activity")) != null) {
                        declaredField2.setAccessible(true);
                        return (Activity) declaredField2.get(obj);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private void a(String str, String str2, EditText editText) {
        h hVar = new h(str, str2, editText, this.d);
        this.e.add(hVar);
        editText.addTextChangedListener(hVar);
    }

    private void a(String str, EditText editText, br.com.topaz.y0.a aVar) {
        String resourceName;
        if (c() || editText == null || editText.getResources() == null || (resourceName = editText.getResources().getResourceName(editText.getId())) == null || !aVar.a(resourceName)) {
            return;
        }
        a(str, resourceName, editText);
    }

    private void a(String str, ViewGroup viewGroup, br.com.topaz.y0.a aVar, int i) {
        if (c()) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        int i2 = i + 1;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof ViewGroup) {
                if (i2 < this.b.e()) {
                    a(str, (ViewGroup) childAt, aVar, i2);
                }
            } else if (childAt instanceof EditText) {
                a(str, (EditText) childAt, aVar);
            }
        }
    }

    private void a(String str, Activity activity, br.com.topaz.y0.a aVar) {
        a(str, (ViewGroup) activity.getWindow().getDecorView(), aVar, 0);
    }

    public a(Context context, br.com.topaz.u0.a aVar) {
        this.a = context;
        this.d = aVar;
    }
}
