package com.google.android.gms.analytics;

import android.app.Activity;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;

/* JADX INFO: loaded from: classes9.dex */
final class zzv extends zzbs {
    final /* synthetic */ Tracker zza;
    private boolean zzb;
    private int zzc;
    private long zzd;
    private boolean zze;
    private long zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected zzv(Tracker tracker, zzbv zzbvVar) {
        super(zzbvVar);
        this.zza = tracker;
        this.zzd = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(android.app.Activity r11) {
        /*
            r10 = this;
            int r0 = r10.zzc
            r1 = 1
            if (r0 != 0) goto L1e
            com.google.android.gms.common.util.Clock r0 = r10.zzC()
            long r2 = r0.elapsedRealtime()
            long r4 = r10.zzf
            long r6 = r10.zzd
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = java.lang.Math.max(r8, r6)
            long r4 = r4 + r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L1e
            r10.zze = r1
        L1e:
            int r0 = r10.zzc
            int r0 = r0 + r1
            r10.zzc = r0
            boolean r0 = r10.zzb
            if (r0 == 0) goto La5
            android.content.Intent r0 = r11.getIntent()
            if (r0 == 0) goto L36
            com.google.android.gms.analytics.Tracker r1 = r10.zza
            android.net.Uri r0 = r0.getData()
            r1.setCampaignParamsOnNextHit(r0)
        L36:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "&t"
            java.lang.String r2 = "screenview"
            r0.put(r1, r2)
            com.google.android.gms.analytics.Tracker r1 = r10.zza
            com.google.android.gms.internal.gtm.zzfr r2 = com.google.android.gms.analytics.Tracker.zzl(r1)
            if (r2 == 0) goto L65
            com.google.android.gms.analytics.Tracker r2 = r10.zza
            com.google.android.gms.internal.gtm.zzfr r2 = com.google.android.gms.analytics.Tracker.zzl(r2)
            java.lang.Class r3 = r11.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.zzg
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L63
            goto L6d
        L63:
            r3 = r2
            goto L6d
        L65:
            java.lang.Class r2 = r11.getClass()
            java.lang.String r3 = r2.getCanonicalName()
        L6d:
            java.lang.String r2 = "&cd"
            r1.set(r2, r3)
            java.lang.String r1 = "&dr"
            java.lang.Object r2 = r0.get(r1)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto La0
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r11)
            android.content.Intent r11 = r11.getIntent()
            if (r11 != 0) goto L8a
            goto L96
        L8a:
            java.lang.String r2 = "android.intent.extra.REFERRER_NAME"
            java.lang.String r11 = r11.getStringExtra(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 == 0) goto L97
        L96:
            r11 = 0
        L97:
            boolean r2 = android.text.TextUtils.isEmpty(r11)
            if (r2 != 0) goto La0
            r0.put(r1, r11)
        La0:
            com.google.android.gms.analytics.Tracker r11 = r10.zza
            r11.send(r0)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.zzv.zza(android.app.Activity):void");
    }

    public final void zzb(Activity activity) {
        int i = this.zzc - 1;
        this.zzc = i;
        int iMax = Math.max(0, i);
        this.zzc = iMax;
        if (iMax == 0) {
            this.zzf = zzC().elapsedRealtime();
        }
    }

    public final void zzc(boolean z) {
        this.zzb = z;
        zzg();
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
    }

    public final void zze(long j) {
        this.zzd = j;
        zzg();
    }

    private final void zzg() {
        if (this.zzd >= 0 || this.zzb) {
            zzp().zzk(this.zza.zze);
        } else {
            zzp().zzl(this.zza.zze);
        }
    }

    public final boolean zzf() {
        boolean z;
        synchronized (this) {
            z = this.zze;
            this.zze = false;
        }
        return z;
    }
}
