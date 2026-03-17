package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p003firebaseauthapi.zzadk;
import com.google.android.gms.internal.p003firebaseauthapi.zzaea;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbe {
    @Nullable
    public static MultiFactorInfo zza(zzadk zzadkVar) {
        if (zzadkVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(zzadkVar.zzf())) {
            return new PhoneMultiFactorInfo(zzadkVar.zze(), zzadkVar.zzd(), zzadkVar.zza(), Preconditions.checkNotEmpty(zzadkVar.zzf()));
        }
        if (zzadkVar.zzc() != null) {
            return new com.google.firebase.auth.zzau(zzadkVar.zze(), zzadkVar.zzd(), zzadkVar.zza(), (zzaea) Preconditions.checkNotNull(zzadkVar.zzc(), "totpInfo cannot not be null."));
        }
        return null;
    }

    public static List zzb(List list) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MultiFactorInfo multiFactorInfoZza = zza((zzadk) it.next());
            if (multiFactorInfoZza != null) {
                arrayList.add(multiFactorInfoZza);
            }
        }
        return arrayList;
    }
}
