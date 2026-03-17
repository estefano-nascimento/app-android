package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzil {
    private static final zzik zza;
    private static final zzik zzb;

    static {
        zzik zzikVar;
        try {
            zzikVar = (zzik) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzikVar = null;
        }
        zza = zzikVar;
        zzb = new zzik();
    }

    static zzik zzb() {
        return zzb;
    }

    static zzik zza() {
        return zza;
    }
}
