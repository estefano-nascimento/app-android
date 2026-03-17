package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbi extends zzbs {
    public static boolean zza;
    private AdvertisingIdClient.Info zzb;
    private final zzfo zzc;
    private String zzd;
    private boolean zze;
    private final Object zzf;

    zzbi(zzbv zzbvVar) {
        super(zzbvVar);
        this.zze = false;
        this.zzf = new Object();
        this.zzc = new zzfo(zzbvVar.zzr());
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0034 A[Catch: all -> 0x0174, TryCatch #1 {, blocks: (B:106:0x0001, B:108:0x000b, B:110:0x0012, B:118:0x002e, B:122:0x0038, B:185:0x015b, B:125:0x0040, B:126:0x004a, B:186:0x015e, B:190:0x016f, B:121:0x0034, B:113:0x001c, B:115:0x0020, B:116:0x0028, B:191:0x0170, B:127:0x004b, B:130:0x0050, B:132:0x0068, B:134:0x007c, B:135:0x0085, B:136:0x008a, B:142:0x0093, B:145:0x00a7, B:151:0x00b8, B:153:0x00c6, B:155:0x00d1, B:156:0x00d5, B:154:0x00cb, B:158:0x00d8, B:160:0x00e2, B:162:0x00ec, B:161:0x00e7, B:149:0x00b2, B:163:0x00f2, B:165:0x0100, B:167:0x010b, B:169:0x0115, B:171:0x0117, B:173:0x011f, B:175:0x0121, B:177:0x0129, B:178:0x013b, B:180:0x0149, B:182:0x0154, B:183:0x0158, B:181:0x014e, B:166:0x0105, B:144:0x00a2), top: B:199:0x0001, inners: #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0040 A[Catch: all -> 0x0174, TryCatch #1 {, blocks: (B:106:0x0001, B:108:0x000b, B:110:0x0012, B:118:0x002e, B:122:0x0038, B:185:0x015b, B:125:0x0040, B:126:0x004a, B:186:0x015e, B:190:0x016f, B:121:0x0034, B:113:0x001c, B:115:0x0020, B:116:0x0028, B:191:0x0170, B:127:0x004b, B:130:0x0050, B:132:0x0068, B:134:0x007c, B:135:0x0085, B:136:0x008a, B:142:0x0093, B:145:0x00a7, B:151:0x00b8, B:153:0x00c6, B:155:0x00d1, B:156:0x00d5, B:154:0x00cb, B:158:0x00d8, B:160:0x00e2, B:162:0x00ec, B:161:0x00e7, B:149:0x00b2, B:163:0x00f2, B:165:0x0100, B:167:0x010b, B:169:0x0115, B:171:0x0117, B:173:0x011f, B:175:0x0121, B:177:0x0129, B:178:0x013b, B:180:0x0149, B:182:0x0154, B:183:0x0158, B:181:0x014e, B:166:0x0105, B:144:0x00a2), top: B:199:0x0001, inners: #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x015e A[Catch: all -> 0x0174, TRY_LEAVE, TryCatch #1 {, blocks: (B:106:0x0001, B:108:0x000b, B:110:0x0012, B:118:0x002e, B:122:0x0038, B:185:0x015b, B:125:0x0040, B:126:0x004a, B:186:0x015e, B:190:0x016f, B:121:0x0034, B:113:0x001c, B:115:0x0020, B:116:0x0028, B:191:0x0170, B:127:0x004b, B:130:0x0050, B:132:0x0068, B:134:0x007c, B:135:0x0085, B:136:0x008a, B:142:0x0093, B:145:0x00a7, B:151:0x00b8, B:153:0x00c6, B:155:0x00d1, B:156:0x00d5, B:154:0x00cb, B:158:0x00d8, B:160:0x00e2, B:162:0x00ec, B:161:0x00e7, B:149:0x00b2, B:163:0x00f2, B:165:0x0100, B:167:0x010b, B:169:0x0115, B:171:0x0117, B:173:0x011f, B:175:0x0121, B:177:0x0129, B:178:0x013b, B:180:0x0149, B:182:0x0154, B:183:0x0158, B:181:0x014e, B:166:0x0105, B:144:0x00a2), top: B:199:0x0001, inners: #2, #4, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.google.android.gms.ads.identifier.AdvertisingIdClient.Info zzc() {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzbi.zzc():com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
    }

    private static String zze(String str) {
        MessageDigest messageDigestZze = zzfs.zze("MD5");
        if (messageDigestZze == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestZze.digest(str.getBytes())));
    }

    private final boolean zzf(String str) {
        try {
            String strZze = zze(str);
            zzO("Storing hashed adid.");
            FileOutputStream fileOutputStreamOpenFileOutput = zzo().openFileOutput("gaClientIdData", 0);
            fileOutputStreamOpenFileOutput.write(strZze.getBytes());
            fileOutputStreamOpenFileOutput.close();
            this.zzd = strZze;
            return true;
        } catch (IOException e) {
            zzK("Error creating hash file", e);
            return false;
        }
    }

    public final String zza() {
        zzW();
        AdvertisingIdClient.Info infoZzc = zzc();
        String id = infoZzc != null ? infoZzc.getId() : null;
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return id;
    }

    public final boolean zzb() {
        zzW();
        AdvertisingIdClient.Info infoZzc = zzc();
        return (infoZzc == null || infoZzc.isLimitAdTrackingEnabled()) ? false : true;
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
    }
}
