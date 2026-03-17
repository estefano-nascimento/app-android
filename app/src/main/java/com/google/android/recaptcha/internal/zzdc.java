package com.google.android.recaptcha.internal;

import android.webkit.JavascriptInterface;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdc {
    final /* synthetic */ zzdi zza;
    private Long zzb;
    private final zzdt zzc = zzdt.zzb();

    public zzdc(zzdi zzdiVar) {
        this.zza = zzdiVar;
    }

    private final void zzb() {
        if (this.zzb == null) {
            this.zzc.zzf();
            this.zzb = Long.valueOf(this.zzc.zza(TimeUnit.MILLISECONDS));
        }
    }

    @JavascriptInterface
    public final void zzoed(String str) throws zzhp {
        zzb();
        zzmq zzmqVarZzg = zzmq.zzg(zzek.zzh().zzj(str));
        zzmqVarZzg.zzi();
        zzmqVarZzg.zzk();
        CancellableContinuation cancellableContinuation = (CancellableContinuation) this.zza.zzk.remove(zzmqVarZzg.zzj());
        String strZzk = zzmqVarZzg.zzk();
        if (strZzk != null && strZzk.length() != 0) {
            if (cancellableContinuation != null) {
                cancellableContinuation.resumeWith(Result.m1872constructorimpl(zzmqVarZzg.zzk()));
                return;
            }
            return;
        }
        zzmqVarZzg.zzi();
        zzh zzhVarZza = zzg.zza(zzmqVarZzg.zzi());
        zzmqVarZzg.zzj();
        if (cancellableContinuation != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(zzhVarZza)));
        }
    }

    @JavascriptInterface
    public final void zzoid(String str) throws zzhp {
        zzb();
        zzmu zzmuVarZzg = zzmu.zzg(zzek.zzh().zzj(str));
        zzmuVarZzg.zzi();
        if (zzmuVarZzg.zzi() == zzmw.JS_CODE_SUCCESS) {
            this.zza.zzm().hashCode();
            if (this.zza.zzm().ColorUtilsCompanion(Unit.INSTANCE)) {
                return;
            }
            this.zza.zzm().hashCode();
            return;
        }
        zzmuVarZzg.zzi();
        zzh zzhVarZza = zzg.zza(zzmuVarZzg.zzi());
        this.zza.zzm().hashCode();
        this.zza.zzm().FlutterError(zzhVarZza);
    }

    @JavascriptInterface
    public final void zzrp(String str) {
        zzb();
        this.zza.zzd().zza(str);
    }

    public final Long zza() {
        return this.zzb;
    }
}
