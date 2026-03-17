package com.google.android.gms.analytics;

import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
final class zzf implements Comparator<zzj> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzj zzjVar, zzj zzjVar2) {
        return zzjVar.getClass().getCanonicalName().compareTo(zzjVar2.getClass().getCanonicalName());
    }

    zzf(zzg zzgVar) {
    }
}
