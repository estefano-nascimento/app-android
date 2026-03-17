package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzgy implements zzin {
    private static final zzgy zza = new zzgy();

    @Override // com.google.android.recaptcha.internal.zzin
    public final zzim zzb(Class cls) {
        if (!zzhf.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            return (zzim) zzhf.zzr(cls.asSubclass(zzhf.class)).zzh(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(String.valueOf(cls.getName())), e);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzin
    public final boolean zzc(Class cls) {
        return zzhf.class.isAssignableFrom(cls);
    }

    public static zzgy zza() {
        return zza;
    }

    private zzgy() {
    }
}
