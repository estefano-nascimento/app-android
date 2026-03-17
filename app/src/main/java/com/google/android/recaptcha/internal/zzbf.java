package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbf extends zzbc {
    private final zzbe zza;
    private final String zzb;

    public zzbf(zzbe zzbeVar, String str, Object obj) {
        super(obj);
        this.zza = zzbeVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzbc
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        List listEmptyList;
        if (!Intrinsics.areEqual(method.getName(), this.zzb)) {
            return false;
        }
        zzbe zzbeVar = this.zza;
        if (objArr == null || (listEmptyList = ArraysKt.asList(objArr)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        zzbeVar.zzb(listEmptyList);
        return true;
    }
}
