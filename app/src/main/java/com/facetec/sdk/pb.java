package com.facetec.sdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
final class pb extends pa {
    private Method d;
    private Method e;

    private pb(Method method, Method method2) {
        this.e = method;
        this.d = method2;
    }

    @Override // com.facetec.sdk.pa
    public final void b(SSLSocket sSLSocket, String str, List<na> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listE = e(list);
            this.e.invoke(sSLParameters, listE.toArray(new String[listE.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw nh.d("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // com.facetec.sdk.pa
    @Nullable
    public final String b(SSLSocket sSLSocket) {
        try {
            String str = (String) this.d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e) {
            throw nh.d("failed to get ALPN selected protocol", (Exception) e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw nh.d("failed to get ALPN selected protocol", (Exception) e2);
        }
    }

    public static pb a() {
        try {
            return new pb(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
