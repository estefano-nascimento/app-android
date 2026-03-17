package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzagc {
    private static final zzagc zzb = new zzagc(true);
    final zzaio zza = new zzaie(16);
    private boolean zzc;
    private boolean zzd;

    private zzagc() {
    }

    public static zzagc zza() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void zzd(com.google.android.gms.internal.p003firebaseauthapi.zzagb r3, java.lang.Object r4) {
        /*
            com.google.android.gms.internal.firebase-auth-api.zzaji r0 = r3.zzb()
            byte[] r1 = com.google.android.gms.internal.p003firebaseauthapi.zzagq.zzd
            r4.getClass()
            com.google.android.gms.internal.firebase-auth-api.zzaji r1 = com.google.android.gms.internal.p003firebaseauthapi.zzaji.DOUBLE
            com.google.android.gms.internal.firebase-auth-api.zzajj r1 = com.google.android.gms.internal.p003firebaseauthapi.zzajj.INT
            com.google.android.gms.internal.firebase-auth-api.zzajj r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L43;
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L2b;
                case 7: goto L22;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L48
        L19:
            boolean r0 = r4 instanceof com.google.android.gms.internal.p003firebaseauthapi.zzahp
            if (r0 != 0) goto L47
            boolean r0 = r4 instanceof com.google.android.gms.internal.p003firebaseauthapi.zzagu
            if (r0 == 0) goto L48
            goto L47
        L22:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L47
            boolean r0 = r4 instanceof com.google.android.gms.internal.p003firebaseauthapi.zzagm
            if (r0 == 0) goto L48
            goto L47
        L2b:
            boolean r0 = r4 instanceof com.google.android.gms.internal.p003firebaseauthapi.zzaff
            if (r0 != 0) goto L47
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L48
            goto L47
        L34:
            boolean r0 = r4 instanceof java.lang.String
            goto L45
        L37:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L45
        L3a:
            boolean r0 = r4 instanceof java.lang.Double
            goto L45
        L3d:
            boolean r0 = r4 instanceof java.lang.Float
            goto L45
        L40:
            boolean r0 = r4 instanceof java.lang.Long
            goto L45
        L43:
            boolean r0 = r4 instanceof java.lang.Integer
        L45:
            if (r0 == 0) goto L48
        L47:
            return
        L48:
            int r0 = r3.zza()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.google.android.gms.internal.firebase-auth-api.zzaji r3 = r3.zzb()
            com.google.android.gms.internal.firebase-auth-api.zzajj r3 = r3.zza()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r0
            r0 = 1
            r1[r0] = r3
            r3 = 2
            r1[r3] = r4
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r4 = java.lang.String.format(r4, r1)
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzagc.zzd(com.google.android.gms.internal.firebase-auth-api.zzagb, java.lang.Object):void");
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzagc zzagcVar = new zzagc();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            zzagcVar.zzc((zzagb) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : this.zza.zzc()) {
            zzagcVar.zzc((zzagb) entry.getKey(), entry.getValue());
        }
        zzagcVar.zzd = this.zzd;
        return zzagcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzagc) {
            return this.zza.equals(((zzagc) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzc) {
            return;
        }
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry entryZzg = this.zza.zzg(i);
            if (entryZzg.getValue() instanceof zzagk) {
                ((zzagk) entryZzg.getValue()).zzF();
            }
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzc(zzagb zzagbVar, Object obj) {
        if (!zzagbVar.zzc()) {
            zzd(zzagbVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zzd(zzagbVar, arrayList.get(i));
            }
            obj = arrayList;
        }
        if (obj instanceof zzagu) {
            this.zzd = true;
        }
        this.zza.put(zzagbVar, obj);
    }

    private zzagc(boolean z) {
        zzb();
        zzb();
    }
}
