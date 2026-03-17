package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zziw {
    private static final zziv zza;
    private static final zziv zzb;

    static {
        zziv zzivVar;
        try {
            zzivVar = (zziv) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzivVar = null;
        }
        zza = zzivVar;
        zzb = new zziv();
    }

    static zziv zzb() {
        return zzb;
    }

    static zziv zza() {
        return zza;
    }
}
