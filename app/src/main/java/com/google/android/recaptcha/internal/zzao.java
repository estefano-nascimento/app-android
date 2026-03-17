package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
public final class zzao implements zzaj {
    public static final zzak zza = new zzak(null);
    private static Timer zzb;
    private final zzap zzc;
    private final CoroutineScope zzd;
    private final zzad zze;

    public /* synthetic */ zzao(Context context, zzap zzapVar, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        CoroutineScope coroutineScopeZza = zzp.zza();
        this.zzc = zzapVar;
        this.zzd = coroutineScopeZza;
        zzad zzadVar = zzad.zzc;
        zzadVar = zzadVar == null ? new zzad(context, null) : zzadVar;
        zzad.zzc = zzadVar;
        this.zze = zzadVar;
        zzh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        zzmy zzmyVarZzk;
        int iZzH;
        int i;
        for (List<zzae> list : CollectionsKt.windowed(this.zze.zzd(), 20, 20, true)) {
            zzlq zzlqVarZzi = zzlr.zzi();
            ArrayList arrayList = new ArrayList();
            for (zzae zzaeVar : list) {
                try {
                    zzmyVarZzk = zzmy.zzk(zzek.zzg().zzj(zzaeVar.zzc()));
                    iZzH = zzmyVarZzk.zzH();
                    i = iZzH - 1;
                } catch (Exception unused) {
                    this.zze.zzf(zzaeVar);
                }
                if (iZzH == 0) {
                    throw null;
                }
                if (i == 0) {
                    zzlqVarZzi.zzp(zzmyVarZzk.zzf());
                } else if (i == 1) {
                    zzlqVarZzi.zzq(zzmyVarZzk.zzg());
                }
                arrayList.add(zzaeVar);
            }
            if (zzlqVarZzi.zzd() + zzlqVarZzi.zze() != 0) {
                if (this.zzc.zza(((zzlr) zzlqVarZzi.zzj()).zzd())) {
                    this.zze.zza(arrayList);
                }
            }
        }
    }

    private final void zzh() {
        if (zzb == null) {
            Timer timer = new Timer();
            zzb = timer;
            timer.schedule(new zzal(this), 120000L, 120000L);
        }
    }

    public final void zzf(zzmy zzmyVar) {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.zzd, null, null, new zzan(zzmyVar, this, null), 3, null);
        zzh();
    }
}
