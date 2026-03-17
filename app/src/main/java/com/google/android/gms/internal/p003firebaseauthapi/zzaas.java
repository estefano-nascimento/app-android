package com.google.android.gms.internal.p003firebaseauthapi;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaas {
    private static final String zza = "com.google.android.gms.internal.firebase-auth-api.zzaas";

    public static Object zza(String str, Type type) throws zzyl {
        if (type == String.class) {
            try {
                zzacj zzacjVar = new zzacj();
                zzacjVar.zzb(str);
                if (zzacjVar.zzd()) {
                    return zzacjVar.zzc();
                }
                throw new zzyl("No error message: " + str);
            } catch (Exception e) {
                throw new zzyl("Json conversion failed! ".concat(String.valueOf(e.getMessage())), e);
            }
        }
        if (type == Void.class) {
            return null;
        }
        try {
            zzaau zzaauVar = (zzaau) ((Class) type).getConstructor(new Class[0]).newInstance(new Object[0]);
            try {
                zzaauVar.zza(str);
                return zzaauVar;
            } catch (Exception e2) {
                throw new zzyl("Json conversion failed! ".concat(String.valueOf(e2.getMessage())), e2);
            }
        } catch (Exception e3) {
            throw new zzyl("Instantiation of JsonResponse failed! ".concat(type.toString()), e3);
        }
    }

    private zzaas() {
    }
}
