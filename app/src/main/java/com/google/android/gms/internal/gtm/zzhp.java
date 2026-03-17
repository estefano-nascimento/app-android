package com.google.android.gms.internal.gtm;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DefaultClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
final class zzhp implements zzhd {
    private static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ('%s' TEXT UNIQUE);", "gtm_hit_unique_ids", "hit_unique_id");
    private static final String zzb = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT UNIQUE, '%s' TEXT, '%s' TEXT);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time", "hit_method", "hit_unique_id", "hit_headers", "hit_body");
    private static final String zzc = String.format("CREATE TRIGGER IF NOT EXISTS %s DELETE ON %s FOR EACH ROW WHEN OLD.%s NOTNULL BEGIN     INSERT OR IGNORE INTO %s (%s) VALUES (OLD.%s); END;", "save_unique_on_delete", "gtm_hits", "hit_unique_id", "gtm_hit_unique_ids", "hit_unique_id", "hit_unique_id");
    private static final String zzd = String.format("CREATE TRIGGER IF NOT EXISTS %s BEFORE INSERT ON %s FOR EACH ROW WHEN NEW.%s NOT NULL BEGIN     SELECT RAISE(ABORT, 'Duplicate unique ID.')     WHERE EXISTS (SELECT 1 FROM %s WHERE %s = NEW.%s); END;", "check_unique_on_insert", "gtm_hits", "hit_unique_id", "gtm_hit_unique_ids", "hit_unique_id", "hit_unique_id");
    private final zzho zze;
    private volatile zzgw zzf;
    private final Context zzg;
    private final String zzh;
    private long zzi;
    private final Clock zzj;
    private final int zzk;
    private final zzie zzl;

    zzhp(zzie zzieVar, Context context, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        this.zzg = applicationContext;
        this.zzh = "gtm_urls.db";
        this.zzl = zzieVar;
        this.zzj = DefaultClock.getInstance();
        this.zze = new zzho(this, applicationContext, "gtm_urls.db");
        this.zzf = new zzin(applicationContext, new zzhn(this));
        this.zzi = 0L;
        this.zzk = 2000;
    }

    static /* synthetic */ void zzl(zzhp zzhpVar, long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzn = zzhpVar.zzn("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzn == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            sQLiteDatabaseZzn.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 70);
            sb.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId ");
            sb.append(j);
            sb.append(": ");
            sb.append(message);
            zzhl.zze(sb.toString());
            zzhpVar.zzo(j);
        }
    }

    private final SQLiteDatabase zzn(String str) {
        try {
            return this.zze.getWritableDatabase();
        } catch (SQLiteException e) {
            Context context = this.zzg;
            zzhl.zzf(str, e);
            if (CrashUtils.addDynamiteErrorToDropBox(context, e)) {
                zzhl.zzd("Crash reported successfully.");
                return null;
            }
            zzhl.zzd("Failed to report crash");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzo(long j) {
        zzm(new String[]{String.valueOf(j)});
    }

    private final void zzp(long j, String str, String str2, String str3, Map<String, String> map, String str4) {
        SQLiteDatabase sQLiteDatabaseZzn = zzn("Error opening database for putHit");
        if (sQLiteDatabaseZzn == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        if (str2 == null) {
            str2 = "GET";
        }
        contentValues.put("hit_method", str2);
        contentValues.put("hit_unique_id", str3);
        contentValues.put("hit_headers", map == null ? null : new JSONObject(map).toString());
        contentValues.put("hit_body", str4);
        try {
            sQLiteDatabaseZzn.insertOrThrow("gtm_hits", null, contentValues);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19);
            sb.append("Hit stored (url = ");
            sb.append(str);
            sb.append(")");
            zzhl.zzd(sb.toString());
            this.zzl.zza(false);
        } catch (SQLiteConstraintException unused) {
            String strValueOf = String.valueOf(str);
            zzhl.zzd(strValueOf.length() != 0 ? "Hit has already been sent: ".concat(strValueOf) : new String("Hit has already been sent: "));
        } catch (SQLiteException e) {
            String strValueOf2 = String.valueOf(e.getMessage());
            zzhl.zze(strValueOf2.length() != 0 ? "Error storing hit: ".concat(strValueOf2) : new String("Error storing hit: "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a3 A[Catch: all -> 0x01de, TRY_ENTER, TryCatch #17 {all -> 0x01de, blocks: (B:22:0x00ba, B:25:0x00c1, B:27:0x00ce, B:29:0x00f7, B:31:0x00fd, B:32:0x010c, B:34:0x0112, B:37:0x0123, B:41:0x016f, B:42:0x0171, B:39:0x012e, B:40:0x0152, B:59:0x0193, B:62:0x01a3, B:64:0x01ad, B:65:0x01ba, B:67:0x01c0, B:72:0x01d4, B:63:0x01a8), top: B:147:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8 A[Catch: all -> 0x01de, TryCatch #17 {all -> 0x01de, blocks: (B:22:0x00ba, B:25:0x00c1, B:27:0x00ce, B:29:0x00f7, B:31:0x00fd, B:32:0x010c, B:34:0x0112, B:37:0x0123, B:41:0x016f, B:42:0x0171, B:39:0x012e, B:40:0x0152, B:59:0x0193, B:62:0x01a3, B:64:0x01ad, B:65:0x01ba, B:67:0x01c0, B:72:0x01d4, B:63:0x01a8), top: B:147:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c0 A[Catch: all -> 0x01de, TryCatch #17 {all -> 0x01de, blocks: (B:22:0x00ba, B:25:0x00c1, B:27:0x00ce, B:29:0x00f7, B:31:0x00fd, B:32:0x010c, B:34:0x0112, B:37:0x0123, B:41:0x016f, B:42:0x0171, B:39:0x012e, B:40:0x0152, B:59:0x0193, B:62:0x01a3, B:64:0x01ad, B:65:0x01ba, B:67:0x01c0, B:72:0x01d4, B:63:0x01a8), top: B:147:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0212 A[Catch: all -> 0x029c, TRY_ENTER, TryCatch #14 {all -> 0x029c, blocks: (B:94:0x0202, B:97:0x0212, B:99:0x021c, B:98:0x0217), top: B:156:0x0202 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217 A[Catch: all -> 0x029c, TryCatch #14 {all -> 0x029c, blocks: (B:94:0x0202, B:97:0x0212, B:99:0x021c, B:98:0x0217), top: B:156:0x0202 }] */
    /* JADX WARN: Type inference failed for: r0v73, types: [com.google.android.gms.internal.gtm.zzie] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.gtm.zzhd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzhp.zza():void");
    }

    @Override // com.google.android.gms.internal.gtm.zzhd
    public final void zzb(long j, String str, String str2, String str3, Map<String, String> map, String str4) throws Throwable {
        long jCurrentTimeMillis = this.zzj.currentTimeMillis();
        if (jCurrentTimeMillis > this.zzi + 86400000) {
            this.zzi = jCurrentTimeMillis;
            SQLiteDatabase sQLiteDatabaseZzn = zzn("Error opening database for deleteStaleHits.");
            if (sQLiteDatabaseZzn != null) {
                int iDelete = sQLiteDatabaseZzn.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzj.currentTimeMillis() - 2592000000L)});
                StringBuilder sb = new StringBuilder(31);
                sb.append("Removed ");
                sb.append(iDelete);
                sb.append(" stale hits.");
                zzhl.zzd(sb.toString());
                this.zzl.zza(zzc("gtm_hits") == 0);
            }
        }
        int iZzc = (zzc("gtm_hits") - this.zzk) + 1;
        if (iZzc > 0) {
            ArrayList arrayList = new ArrayList();
            SQLiteDatabase sQLiteDatabaseZzn2 = zzn("Error opening database for peekHitIds.");
            if (sQLiteDatabaseZzn2 != null) {
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = sQLiteDatabaseZzn2.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(iZzc));
                        if (cursorQuery.moveToFirst()) {
                            do {
                                arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                            } while (cursorQuery.moveToNext());
                        }
                    } catch (SQLiteException e) {
                        String strValueOf = String.valueOf(e.getMessage());
                        zzhl.zze(strValueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf) : new String("Error in peekHits fetching hitIds: "));
                        if (cursorQuery != null) {
                        }
                        int size = arrayList.size();
                        StringBuilder sb2 = new StringBuilder(51);
                        sb2.append("Store full, deleting ");
                        sb2.append(size);
                        sb2.append(" hits to make room.");
                        zzhl.zzd(sb2.toString());
                        zzm((String[]) arrayList.toArray(new String[0]));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }
            int size2 = arrayList.size();
            StringBuilder sb22 = new StringBuilder(51);
            sb22.append("Store full, deleting ");
            sb22.append(size2);
            sb22.append(" hits to make room.");
            zzhl.zzd(sb22.toString());
            zzm((String[]) arrayList.toArray(new String[0]));
        }
        zzp(j, str, str2, str3, map, str4);
        if (zzhs.zza().zzd()) {
            zzhl.zzd("Sending hits immediately under preview.");
            zza();
        }
    }

    final int zzc(String str) {
        SQLiteDatabase sQLiteDatabaseZzn = zzn("Error opening database for getNumRecords.");
        if (sQLiteDatabaseZzn == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseZzn.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                if (cursorRawQuery != null) {
                    return i;
                }
            } catch (SQLiteException e) {
                String strValueOf = String.valueOf(e.getMessage());
                zzhl.zze(strValueOf.length() != 0 ? "Error getting numStoredRecords: ".concat(strValueOf) : new String("Error getting numStoredRecords: "));
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    return 0;
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    final void zzm(String[] strArr) {
        int length;
        SQLiteDatabase sQLiteDatabaseZzn;
        if (strArr == null || (length = strArr.length) == 0 || (sQLiteDatabaseZzn = zzn("Error opening database for deleteHits.")) == null) {
            return;
        }
        boolean z = true;
        try {
            sQLiteDatabaseZzn.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(length, Global.QUESTION))), strArr);
            zzie zzieVar = this.zzl;
            if (zzc("gtm_hits") != 0) {
                z = false;
            }
            zzieVar.zza(z);
        } catch (SQLiteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzhl.zze(strValueOf.length() != 0 ? "Error deleting hits: ".concat(strValueOf) : new String("Error deleting hits: "));
        }
    }
}
