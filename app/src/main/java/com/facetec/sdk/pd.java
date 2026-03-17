package com.facetec.sdk;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
final class pd extends pa {
    private final Class<?> a;
    private final Class<?> b;
    private final Method c;
    private final Method d;
    private final Method e;

    private pd(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.e = method;
        this.c = method2;
        this.d = method3;
        this.b = cls;
        this.a = cls2;
    }

    @Override // com.facetec.sdk.pa
    public final void b(SSLSocket sSLSocket, String str, List<na> list) {
        try {
            this.e.invoke(null, sSLSocket, Proxy.newProxyInstance(pa.class.getClassLoader(), new Class[]{this.b, this.a}, new d(e(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw nh.d("unable to set alpn", (Exception) e);
        }
    }

    @Override // com.facetec.sdk.pa
    public final void d(SSLSocket sSLSocket) {
        try {
            this.d.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw nh.d("unable to remove alpn", (Exception) e);
        }
    }

    @Override // com.facetec.sdk.pa
    @Nullable
    public final String b(SSLSocket sSLSocket) {
        try {
            d dVar = (d) Proxy.getInvocationHandler(this.c.invoke(null, sSLSocket));
            if (!dVar.e && dVar.a == null) {
                pa.d().d(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (dVar.e) {
                return null;
            }
            return dVar.a;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw nh.d("unable to get selected protocol", (Exception) e);
        }
    }

    public static pa c() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new pd(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod(ProductAction.ACTION_REMOVE, SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    static final class d implements InvocationHandler {
        String a;
        private final List<String> c;
        boolean e;

        d(List<String> list) {
            this.c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = nh.d;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.e = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.c;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.c.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.a = str;
                            return str;
                        }
                    }
                    String str2 = this.c.get(0);
                    this.a = str2;
                    return str2;
                }
            }
            if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                this.a = (String) objArr[0];
                return null;
            }
            return method.invoke(this, objArr);
        }
    }
}
