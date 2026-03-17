package com.google.android.gms.tagmanager;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.gtm.zzfz;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
final class zzbe implements zzax {
    private static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", "ID", Constants.KEY, "value", "expires");
    private final Executor zzb;
    private final Context zzc;
    private final zzbc zzd;
    private final Clock zze;

    public zzbe(Context context) {
        Clock defaultClock = DefaultClock.getInstance();
        ExecutorService executorServiceZza = zzfz.zza().zza(2);
        this.zzc = context;
        this.zze = defaultClock;
        this.zzb = executorServiceZza;
        this.zzd = new zzbc(this, context, "google_tagmanager.db");
    }

    static /* synthetic */ List zzf(zzbe zzbeVar) {
        ObjectInputStream objectInputStream;
        try {
            zzbeVar.zzk(zzbeVar.zze.currentTimeMillis());
            SQLiteDatabase sQLiteDatabaseZzi = zzbeVar.zzi("Error opening database for loadSerialized.");
            ArrayList<zzbd> arrayList = new ArrayList();
            if (sQLiteDatabaseZzi != null) {
                Cursor cursorQuery = sQLiteDatabaseZzi.query("datalayer", new String[]{Constants.KEY, "value"}, null, null, null, null, "ID", null);
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(new zzbd(cursorQuery.getString(0), cursorQuery.getBlob(1)));
                    } finally {
                        cursorQuery.close();
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (zzbd zzbdVar : arrayList) {
                String str = zzbdVar.zza;
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(zzbdVar.zzb);
                ObjectInputStream objectInputStream2 = null;
                object = null;
                object = null;
                object = null;
                Object object = null;
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        object = objectInputStream.readObject();
                    } catch (IOException unused) {
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        arrayList2.add(new zzau(str, object));
                    } catch (ClassNotFoundException unused2) {
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        arrayList2.add(new zzau(str, object));
                    } catch (Throwable th) {
                        th = th;
                        objectInputStream2 = objectInputStream;
                        if (objectInputStream2 != null) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused3) {
                                throw th;
                            }
                        }
                        byteArrayInputStream.close();
                        throw th;
                    }
                } catch (IOException unused4) {
                    objectInputStream = null;
                } catch (ClassNotFoundException unused5) {
                    objectInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                } catch (IOException unused6) {
                }
                arrayList2.add(new zzau(str, object));
            }
            return arrayList2;
        } finally {
            zzbeVar.zzj();
        }
    }

    static /* synthetic */ void zzg(zzbe zzbeVar, String str) {
        SQLiteDatabase sQLiteDatabaseZzi = zzbeVar.zzi("Error opening database for clearKeysWithPrefix.");
        if (sQLiteDatabaseZzi == null) {
            return;
        }
        try {
            int iDelete = sQLiteDatabaseZzi.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")});
            StringBuilder sb = new StringBuilder(25);
            sb.append("Cleared ");
            sb.append(iDelete);
            sb.append(" items");
            zzdh.zzb.zzd(sb.toString());
        } catch (SQLiteException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(strValueOf).length());
            sb2.append("Error deleting entries with key prefix: ");
            sb2.append(str);
            sb2.append(" (");
            sb2.append(strValueOf);
            sb2.append(").");
            zzdh.zzc(sb2.toString());
        } finally {
            zzbeVar.zzj();
        }
    }

    private final SQLiteDatabase zzi(String str) {
        try {
            return this.zzd.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdh.zzc(str);
            return null;
        }
    }

    private final void zzj() {
        try {
            this.zzd.close();
        } catch (SQLiteException unused) {
        }
    }

    private final void zzk(long j) {
        SQLiteDatabase sQLiteDatabaseZzi = zzi("Error opening database for deleteOlderThan.");
        if (sQLiteDatabaseZzi == null) {
            return;
        }
        try {
            int iDelete = sQLiteDatabaseZzi.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)});
            StringBuilder sb = new StringBuilder(33);
            sb.append("Deleted ");
            sb.append(iDelete);
            sb.append(" expired items");
            zzdh.zzb.zzd(sb.toString());
        } catch (SQLiteException unused) {
            zzdh.zzc("Error deleting old entries.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #2 {all -> 0x0190, blocks: (B:4:0x0003, B:15:0x0030, B:26:0x0047, B:28:0x004c, B:57:0x00c8, B:59:0x00f3, B:62:0x00f7, B:64:0x00ff, B:65:0x011a, B:67:0x0120, B:69:0x012e, B:71:0x013c, B:70:0x0135, B:56:0x00c5, B:75:0x0144, B:76:0x0147, B:77:0x0148, B:80:0x0151, B:81:0x0155, B:83:0x015b, B:89:0x018c, B:90:0x018f, B:24:0x0043), top: B:101:0x0003, outer: #5, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b2 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:35:0x007f, B:37:0x0085, B:50:0x00a4, B:52:0x00b2, B:54:0x00c0, B:53:0x00b9), top: B:98:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b9 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:35:0x007f, B:37:0x0085, B:50:0x00a4, B:52:0x00b2, B:54:0x00c0, B:53:0x00b9), top: B:98:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c5 A[Catch: all -> 0x0190, PHI: r7 r8
      0x00c5: PHI (r7v14 ??) = (r7v13 ??), (r7v15 ??) binds: [B:55:0x00c3, B:39:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r8v6 android.database.Cursor) = (r8v5 android.database.Cursor), (r8v7 android.database.Cursor) binds: [B:55:0x00c3, B:39:0x0096] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x0190, blocks: (B:4:0x0003, B:15:0x0030, B:26:0x0047, B:28:0x004c, B:57:0x00c8, B:59:0x00f3, B:62:0x00f7, B:64:0x00ff, B:65:0x011a, B:67:0x0120, B:69:0x012e, B:71:0x013c, B:70:0x0135, B:56:0x00c5, B:75:0x0144, B:76:0x0147, B:77:0x0148, B:80:0x0151, B:81:0x0155, B:83:0x015b, B:89:0x018c, B:90:0x018f, B:24:0x0043), top: B:101:0x0003, outer: #5, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0151 A[Catch: all -> 0x0190, TryCatch #2 {all -> 0x0190, blocks: (B:4:0x0003, B:15:0x0030, B:26:0x0047, B:28:0x004c, B:57:0x00c8, B:59:0x00f3, B:62:0x00f7, B:64:0x00ff, B:65:0x011a, B:67:0x0120, B:69:0x012e, B:71:0x013c, B:70:0x0135, B:56:0x00c5, B:75:0x0144, B:76:0x0147, B:77:0x0148, B:80:0x0151, B:81:0x0155, B:83:0x015b, B:89:0x018c, B:90:0x018f, B:24:0x0043), top: B:101:0x0003, outer: #5, inners: #6 }] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzl(java.util.List<com.google.android.gms.tagmanager.zzbd> r18, long r19) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbe.zzl(java.util.List, long):void");
    }

    @Override // com.google.android.gms.tagmanager.zzax
    public final void zza(String str) {
        this.zzb.execute(new zzbb(this, str));
    }

    @Override // com.google.android.gms.tagmanager.zzax
    public final void zzb(zzaw zzawVar) {
        this.zzb.execute(new zzba(this, zzawVar));
    }

    @Override // com.google.android.gms.tagmanager.zzax
    public final void zzc(List<zzau> list, long j) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ArrayList arrayList = new ArrayList();
        for (zzau zzauVar : list) {
            String str = zzauVar.zza;
            Object obj = zzauVar.zzb;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream2 = null;
            byteArray = null;
            byte[] byteArray = null;
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (IOException unused) {
                    if (objectOutputStream != null) {
                    }
                    byteArrayOutputStream.close();
                    arrayList.add(new zzbd(str, byteArray));
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream2 = objectOutputStream;
                    if (objectOutputStream2 != null) {
                        try {
                            objectOutputStream2.close();
                        } catch (IOException unused2) {
                            throw th;
                        }
                    }
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (IOException unused3) {
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                objectOutputStream.close();
                byteArrayOutputStream.close();
            } catch (IOException unused4) {
            }
            arrayList.add(new zzbd(str, byteArray));
        }
        this.zzb.execute(new zzaz(this, arrayList, j));
    }
}
