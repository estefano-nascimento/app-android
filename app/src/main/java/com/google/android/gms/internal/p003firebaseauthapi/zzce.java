package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzce {
    private final Class zza;
    private zzcf zzd;
    private ConcurrentMap zzb = new ConcurrentHashMap();
    private final List zzc = new ArrayList();
    private zznx zze = zznx.zza;

    /* synthetic */ zzce(Class cls, zzcd zzcdVar) {
        this.zza = cls;
    }

    public final zzce zza(@Nullable Object obj, @Nullable Object obj2, zzsz zzszVar) throws GeneralSecurityException {
        zze(obj, obj2, zzszVar, false);
        return this;
    }

    public final zzce zzb(@Nullable Object obj, @Nullable Object obj2, zzsz zzszVar) throws GeneralSecurityException {
        zze(obj, obj2, zzszVar, true);
        return this;
    }

    public final zzce zzc(zznx zznxVar) {
        if (this.zzb == null) {
            throw new IllegalStateException("setAnnotations cannot be called after build");
        }
        this.zze = zznxVar;
        return this;
    }

    public final zzcj zzd() throws GeneralSecurityException {
        ConcurrentMap concurrentMap = this.zzb;
        if (concurrentMap == null) {
            throw new IllegalStateException("build cannot be called twice");
        }
        zzcj zzcjVar = new zzcj(concurrentMap, this.zzc, this.zzd, this.zze, this.zza, null);
        this.zzb = null;
        return zzcjVar;
    }

    private final zzce zze(@Nullable Object obj, @Nullable Object obj2, zzsz zzszVar, boolean z) throws GeneralSecurityException {
        byte[] bArrArray;
        if (this.zzb == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (zzszVar.zzk() != 3) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        Integer numValueOf = Integer.valueOf(zzszVar.zza());
        if (zzszVar.zze() == zztt.RAW) {
            numValueOf = null;
        }
        zzbj zzbjVarZza = zzkr.zzb().zza(zzll.zza(zzszVar.zzb().zzf(), zzszVar.zzb().zze(), zzszVar.zzb().zzb(), zzszVar.zze(), numValueOf), zzcp.zza());
        int iOrdinal = zzszVar.zze().ordinal();
        if (iOrdinal == 1) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 1).putInt(zzszVar.zza()).array();
        } else if (iOrdinal == 2) {
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(zzszVar.zza()).array();
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrArray = ByteBuffer.allocate(5).put((byte) 0).putInt(zzszVar.zza()).array();
        } else {
            bArrArray = zzbf.zza;
        }
        zzcf zzcfVar = new zzcf(obj, obj2, bArrArray, zzszVar.zzk(), zzszVar.zze(), zzszVar.zza(), zzszVar.zzb().zzf(), zzbjVarZza);
        ConcurrentMap concurrentMap = this.zzb;
        List list = this.zzc;
        ArrayList arrayList = new ArrayList();
        arrayList.add(zzcfVar);
        zzch zzchVar = new zzch(zzcfVar.zzg(), null);
        List list2 = (List) concurrentMap.put(zzchVar, Collections.unmodifiableList(arrayList));
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list2);
            arrayList2.add(zzcfVar);
            concurrentMap.put(zzchVar, Collections.unmodifiableList(arrayList2));
        }
        list.add(zzcfVar);
        if (z) {
            if (this.zzd != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.zzd = zzcfVar;
        }
        return this;
    }
}
