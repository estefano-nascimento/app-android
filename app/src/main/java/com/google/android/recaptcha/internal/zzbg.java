package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbg {
    public static final zzbg zza = new zzbg();

    public static final Class zza(Object obj) throws zzs {
        if (obj instanceof Class) {
            return (Class) obj;
        }
        if (obj instanceof Integer) {
            int iIntValue = ((Number) obj).intValue();
            Class cls = iIntValue == 1 ? Integer.TYPE : iIntValue == 2 ? Short.TYPE : iIntValue == 3 ? Byte.TYPE : iIntValue == 4 ? Long.TYPE : iIntValue == 5 ? Character.TYPE : iIntValue == 6 ? Float.TYPE : iIntValue == 7 ? Double.TYPE : iIntValue == 8 ? Boolean.TYPE : null;
            if (cls != null) {
                return cls;
            }
            throw new zzs(4, 6, null);
        }
        if (!(obj instanceof String)) {
            throw new zzs(6, 8, null);
        }
        String str = (String) obj;
        if (!zzaz.zzc(str)) {
            throw new zzs(6, 47, null);
        }
        try {
            return Class.forName(str);
        } catch (Exception e) {
            throw new zzs(6, 8, e);
        }
    }

    private zzbg() {
    }
}
