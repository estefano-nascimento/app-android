package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzagf implements zzahn {
    private static final zzagf zza = new zzagf();

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahn
    public final zzahm zzb(Class cls) {
        if (!zzagk.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (zzahm) zzagk.zzv(cls.asSubclass(zzagk.class)).zzj(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahn
    public final boolean zzc(Class cls) {
        return zzagk.class.isAssignableFrom(cls);
    }

    public static zzagf zza() {
        return zza;
    }

    private zzagf() {
    }
}
