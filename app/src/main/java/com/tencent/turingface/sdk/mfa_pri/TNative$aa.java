package com.tencent.turingface.sdk.mfa_pri;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.SparseArray;
import java.lang.reflect.InvocationHandler;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class TNative$aa {

    public static class bb implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public native void onServiceConnected(ComponentName componentName, IBinder iBinder);

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static native SparseArray<Object> a90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i);

    public static native SparseArray<Object> b90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i);

    public static native SparseArray<Object> c90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context);

    public static native SparseArray<Object> d90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, int i);

    public static native SparseArray<Object> e90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i);

    public static native SparseArray<Object> f90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, byte[] bArr, int i);

    public static native SparseArray<Object> g90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i);

    public static native SparseArray<Object> h90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i);

    public static native SparseArray<Object> i90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3);

    public static native String j90_2E8CB56FE7DFB648();

    public static native byte[] k90_2E8CB56FE7DFB648(byte[] bArr);

    public static native void l90_2E8CB56FE7DFB648(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader);

    public static native SparseArray<Object> m90_2E8CB56FE7DFB648(SparseArray<Object> sparseArray, Context context, Map<String, String> map);
}
