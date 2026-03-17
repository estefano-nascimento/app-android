package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzgt {
    private static final zzgr zza = new zzgs();
    private static final zzgr zzb;

    static {
        zzgr zzgrVar;
        try {
            zzgrVar = (zzgr) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzgrVar = null;
        }
        zzb = zzgrVar;
    }

    static zzgr zza() {
        zzgr zzgrVar = zzb;
        if (zzgrVar != null) {
            return zzgrVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzgr zzb() {
        return zza;
    }
}
