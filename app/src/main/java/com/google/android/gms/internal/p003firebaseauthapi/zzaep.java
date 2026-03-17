package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.internal.p003firebaseauthapi.zzaeo;
import com.google.android.gms.internal.p003firebaseauthapi.zzaep;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzaep<MessageType extends zzaep<MessageType, BuilderType>, BuilderType extends zzaeo<MessageType, BuilderType>> implements zzahp {
    protected int zza = 0;

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahp
    public final zzaff zzo() {
        try {
            int iZzs = zzs();
            zzaff zzaffVar = zzaff.zzb;
            byte[] bArr = new byte[iZzs];
            zzafs zzafsVarZzC = zzafs.zzC(bArr, 0, iZzs);
            zzJ(zzafsVarZzC);
            zzafsVarZzC.zzD();
            return new zzafc(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public final void zzp(OutputStream outputStream) throws IOException {
        int iZzs = zzs();
        int i = zzafs.zzf;
        if (iZzs > 4096) {
            iZzs = 4096;
        }
        zzafq zzafqVar = new zzafq(outputStream, iZzs);
        zzJ(zzafqVar);
        zzafqVar.zzI();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahp
    public final byte[] zzq() {
        try {
            int iZzs = zzs();
            byte[] bArr = new byte[iZzs];
            zzafs zzafsVarZzC = zzafs.zzC(bArr, 0, iZzs);
            zzJ(zzafsVarZzC);
            zzafsVarZzC.zzD();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    int zzn(zzaib zzaibVar) {
        throw null;
    }
}
