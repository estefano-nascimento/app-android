package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
final class zzaex implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzaff zzaffVar = (zzaff) obj;
        zzaff zzaffVar2 = (zzaff) obj2;
        zzaew zzaewVar = new zzaew(zzaffVar);
        zzaew zzaewVar2 = new zzaew(zzaffVar2);
        while (zzaewVar.hasNext() && zzaewVar2.hasNext()) {
            int iCompareTo = Integer.valueOf(zzaewVar.zza() & 255).compareTo(Integer.valueOf(zzaewVar2.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzaffVar.zzd()).compareTo(Integer.valueOf(zzaffVar2.zzd()));
    }

    zzaex() {
    }
}
