package com.google.android.gms.safetynet;

import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class SafeBrowsingData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SafeBrowsingData> CREATOR = new zzj();
    private static final String zza = "SafeBrowsingData";
    private String zzb;
    private DataHolder zzc;
    private ParcelFileDescriptor zzd;
    private long zze;
    private byte[] zzf;
    private byte[] zzg;
    private File zzh;

    public SafeBrowsingData() {
        this(null, null, null, 0L, null);
    }

    private static final void zza(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public byte[] getSerializedLists() {
        ParcelFileDescriptor parcelFileDescriptor = this.zzd;
        if (parcelFileDescriptor == null) {
            return null;
        }
        DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
        try {
            byte[] bArr = new byte[dataInputStream.readInt()];
            dataInputStream.read(bArr);
            return bArr;
        } catch (IOException unused) {
            return null;
        } finally {
            zza(dataInputStream);
            this.zzd = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    @Override // android.os.Parcelable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void writeToParcel(android.os.Parcel r5, int r6) throws java.lang.Throwable {
        /*
            r4 = this;
            android.os.ParcelFileDescriptor r0 = r4.zzd
            r1 = 0
            if (r0 != 0) goto L62
            byte[] r0 = r4.zzg
            if (r0 == 0) goto L62
            java.io.File r0 = r4.zzh
            if (r0 != 0) goto Le
            goto L39
        Le:
            java.lang.String r2 = "xlb"
            java.lang.String r3 = ".tmp"
            java.io.File r0 = java.io.File.createTempFile(r2, r3, r0)     // Catch: java.lang.Throwable -> L2c java.io.IOException -> L33
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L34
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L34
            r3 = 268435456(0x10000000, float:2.524355E-29)
            android.os.ParcelFileDescriptor r3 = android.os.ParcelFileDescriptor.open(r0, r3)     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L34
            r4.zzd = r3     // Catch: java.lang.Throwable -> L29 java.io.IOException -> L34
            if (r0 == 0) goto L3a
            r0.delete()
            goto L3a
        L29:
            r5 = move-exception
            r1 = r0
            goto L2d
        L2c:
            r5 = move-exception
        L2d:
            if (r1 == 0) goto L32
            r1.delete()
        L32:
            throw r5
        L33:
            r0 = r1
        L34:
            if (r0 == 0) goto L39
            r0.delete()
        L39:
            r2 = r1
        L3a:
            if (r2 == 0) goto L62
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream
            r0.<init>(r2)
            java.io.DataOutputStream r2 = new java.io.DataOutputStream
            r2.<init>(r0)
            byte[] r0 = r4.zzg     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5f
            int r0 = r0.length     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5f
            r2.writeInt(r0)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5f
            byte[] r0 = r4.zzg     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5f
            r2.write(r0)     // Catch: java.lang.Throwable -> L5a java.io.IOException -> L5f
            zza(r2)
            r6 = r6 | 1
            com.google.android.gms.safetynet.zzj.zza(r4, r5, r6)
            goto L65
        L5a:
            r5 = move-exception
            zza(r2)
            throw r5
        L5f:
            zza(r2)
        L62:
            com.google.android.gms.safetynet.zzj.zza(r4, r5, r6)
        L65:
            r4.zzd = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.safetynet.SafeBrowsingData.writeToParcel(android.os.Parcel, int):void");
    }

    public SafeBrowsingData(long j, byte[] bArr) {
        this(null, null, null, j, bArr);
    }

    public SafeBrowsingData(String str) {
        this(str, null, null, 0L, null);
    }

    public SafeBrowsingData(String str, DataHolder dataHolder) {
        this(str, dataHolder, null, 0L, null);
    }

    public SafeBrowsingData(String str, DataHolder dataHolder, ParcelFileDescriptor parcelFileDescriptor, long j, byte[] bArr) {
        this.zzb = str;
        this.zzc = dataHolder;
        this.zzd = parcelFileDescriptor;
        this.zze = j;
        this.zzf = bArr;
    }

    public void setTempDir(File file) {
        if (file != null) {
            this.zzh = file;
        }
    }

    public void setSerializedLists(byte[] bArr) {
        this.zzg = bArr;
    }

    public byte[] getState() {
        return this.zzf;
    }

    public String getMetadata() {
        return this.zzb;
    }

    public DataHolder getListsDataHolder() {
        return this.zzc;
    }

    public long getLastUpdateTimeMs() {
        return this.zze;
    }

    public ParcelFileDescriptor getFileDescriptor() {
        return this.zzd;
    }
}
