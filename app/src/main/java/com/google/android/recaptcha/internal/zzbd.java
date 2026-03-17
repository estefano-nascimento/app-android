package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbd extends zzbc {
    private final Function2 zza;
    private final String zzb;

    public zzbd(Function2 function2, String str, Object obj) {
        super(obj);
        this.zza = function2;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzbc
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        Collection collectionEmptyList;
        if (!Intrinsics.areEqual(method.getName(), this.zzb)) {
            return false;
        }
        zznd zzndVarZzf = zzng.zzf();
        if (objArr != null) {
            collectionEmptyList = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                zzne zzneVarZzf = zznf.zzf();
                zzneVarZzf.zzv(obj2.toString());
                collectionEmptyList.add((zznf) zzneVarZzf.zzj());
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        zzndVarZzf.zzd(collectionEmptyList);
        zzng zzngVar = (zzng) zzndVarZzf.zzj();
        Function2 function2 = this.zza;
        byte[] bArrZzd = zzngVar.zzd();
        function2.invoke(objArr, zzek.zzh().zzi(bArrZzd, 0, bArrZzd.length));
        return true;
    }
}
