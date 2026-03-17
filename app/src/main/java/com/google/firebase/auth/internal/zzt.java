package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class zzt implements AuthResult {
    public static final Parcelable.Creator<zzt> CREATOR = new zzu();
    private zzz zza;
    private zzr zzb;
    private com.google.firebase.auth.zze zzc;

    public zzt(zzz zzzVar) {
        zzz zzzVar2 = (zzz) Preconditions.checkNotNull(zzzVar);
        this.zza = zzzVar2;
        List listZzo = zzzVar2.zzo();
        this.zzb = null;
        for (int i = 0; i < listZzo.size(); i++) {
            if (!TextUtils.isEmpty(((zzv) listZzo.get(i)).zza())) {
                this.zzb = new zzr(((zzv) listZzo.get(i)).getProviderId(), ((zzv) listZzo.get(i)).zza(), zzzVar.zzs());
            }
        }
        if (this.zzb == null) {
            this.zzb = new zzr(zzzVar.zzs());
        }
        this.zzc = zzzVar.zzj();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.firebase.auth.AuthResult
    public final FirebaseUser getUser() {
        return this.zza;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AuthCredential getCredential() {
        return this.zzc;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AdditionalUserInfo getAdditionalUserInfo() {
        return this.zzb;
    }

    zzt(zzz zzzVar, zzr zzrVar, com.google.firebase.auth.zze zzeVar) {
        this.zza = zzzVar;
        this.zzb = zzrVar;
        this.zzc = zzeVar;
    }
}
