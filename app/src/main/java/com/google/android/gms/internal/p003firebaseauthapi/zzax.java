package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
final class zzax extends zzaq {
    static final zzaq zza = new zzax(null, new Object[0], 0);
    final transient Object[] zzb;

    @CheckForNull
    private final transient Object zzc;
    private final transient int zzd;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v7 */
    static zzax zzg(int i, Object[] objArr, zzap zzapVar) {
        int iHighestOneBit;
        short[] sArr;
        ?? r2;
        ?? r7;
        int i2 = i;
        Object[] objArrCopyOf = objArr;
        if (i2 == 0) {
            return (zzax) zza;
        }
        zzao zzaoVar = null;
        ?? r22 = 0;
        zzao zzaoVar2 = null;
        zzao zzaoVar3 = null;
        if (i2 == 1) {
            Object obj = objArrCopyOf[0];
            obj.getClass();
            Object obj2 = objArrCopyOf[1];
            obj2.getClass();
            zzai.zza(obj, obj2);
            return new zzax(null, objArrCopyOf, 1);
        }
        zzy.zzb(i2, objArrCopyOf.length >> 1, FirebaseAnalytics.Param.INDEX);
        char c = 2;
        int iMax = Math.max(i2, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i2 == 1) {
            Object obj3 = objArrCopyOf[0];
            obj3.getClass();
            Object obj4 = objArrCopyOf[1];
            obj4.getClass();
            zzai.zza(obj3, obj4);
        } else {
            int i3 = iHighestOneBit - 1;
            byte b = -1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i4 = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = i4 + i4;
                    int i7 = i5 + i5;
                    Object obj5 = objArrCopyOf[i7];
                    obj5.getClass();
                    Object obj6 = objArrCopyOf[i7 ^ 1];
                    obj6.getClass();
                    zzai.zza(obj5, obj6);
                    int iZza = zzaj.zza(obj5.hashCode());
                    while (true) {
                        int i8 = iZza & i3;
                        int i9 = bArr[i8] & 255;
                        if (i9 == 255) {
                            bArr[i8] = (byte) i6;
                            if (i4 < i5) {
                                objArrCopyOf[i6] = obj5;
                                objArrCopyOf[i6 ^ 1] = obj6;
                            }
                            i4++;
                        } else {
                            if (obj5.equals(objArrCopyOf[i9 == true ? 1 : 0])) {
                                int i10 = ~i9;
                                Object obj7 = objArrCopyOf[i10 == true ? 1 : 0];
                                obj7.getClass();
                                zzao zzaoVar4 = new zzao(obj5, obj6, obj7);
                                objArrCopyOf[i10 == true ? 1 : 0] = obj6;
                                zzaoVar2 = zzaoVar4;
                                break;
                            }
                            iZza = i8 + 1;
                        }
                    }
                }
                if (i4 == i2) {
                    r2 = bArr;
                    c = 2;
                    r22 = r2;
                } else {
                    c = 2;
                    r22 = new Object[]{bArr, Integer.valueOf(i4), zzaoVar2};
                }
            } else if (iHighestOneBit <= 32768) {
                sArr = new short[iHighestOneBit];
                Arrays.fill(sArr, (short) -1);
                int i11 = 0;
                for (int i12 = 0; i12 < i2; i12++) {
                    int i13 = i11 + i11;
                    int i14 = i12 + i12;
                    Object obj8 = objArrCopyOf[i14];
                    obj8.getClass();
                    Object obj9 = objArrCopyOf[i14 ^ 1];
                    obj9.getClass();
                    zzai.zza(obj8, obj9);
                    int iZza2 = zzaj.zza(obj8.hashCode());
                    while (true) {
                        int i15 = iZza2 & i3;
                        char c2 = (char) sArr[i15];
                        if (c2 == 65535) {
                            sArr[i15] = (short) i13;
                            if (i11 < i12) {
                                objArrCopyOf[i13] = obj8;
                                objArrCopyOf[i13 ^ 1] = obj9;
                            }
                            i11++;
                        } else {
                            if (obj8.equals(objArrCopyOf[c2])) {
                                int i16 = c2 ^ 1;
                                Object obj10 = objArrCopyOf[i16 == true ? 1 : 0];
                                obj10.getClass();
                                zzao zzaoVar5 = new zzao(obj8, obj9, obj10);
                                objArrCopyOf[i16 == true ? 1 : 0] = obj9;
                                zzaoVar3 = zzaoVar5;
                                break;
                            }
                            iZza2 = i15 + 1;
                        }
                    }
                }
                if (i11 != i2) {
                    c = 2;
                    r7 = new Object[]{sArr, Integer.valueOf(i11), zzaoVar3};
                    r22 = r7;
                }
                r2 = sArr;
                c = 2;
                r22 = r2;
            } else {
                sArr = new int[iHighestOneBit];
                Arrays.fill((int[]) sArr, -1);
                int i17 = 0;
                int i18 = 0;
                while (i17 < i2) {
                    int i19 = i18 + i18;
                    int i20 = i17 + i17;
                    Object obj11 = objArrCopyOf[i20];
                    obj11.getClass();
                    Object obj12 = objArrCopyOf[i20 ^ 1];
                    obj12.getClass();
                    zzai.zza(obj11, obj12);
                    int iZza3 = zzaj.zza(obj11.hashCode());
                    while (true) {
                        int i21 = iZza3 & i3;
                        ?? r15 = sArr[i21];
                        if (r15 == b) {
                            sArr[i21] = i19;
                            if (i18 < i17) {
                                objArrCopyOf[i19] = obj11;
                                objArrCopyOf[i19 ^ 1] = obj12;
                            }
                            i18++;
                        } else {
                            if (obj11.equals(objArrCopyOf[r15])) {
                                int i22 = r15 ^ 1;
                                Object obj13 = objArrCopyOf[i22 == true ? 1 : 0];
                                obj13.getClass();
                                zzao zzaoVar6 = new zzao(obj11, obj12, obj13);
                                objArrCopyOf[i22 == true ? 1 : 0] = obj12;
                                zzaoVar = zzaoVar6;
                                break;
                            }
                            iZza3 = i21 + 1;
                            b = -1;
                        }
                    }
                    i17++;
                    b = -1;
                }
                if (i18 != i2) {
                    c = 2;
                    r7 = new Object[]{sArr, Integer.valueOf(i18), zzaoVar};
                    r22 = r7;
                }
                r2 = sArr;
                c = 2;
                r22 = r2;
            }
        }
        boolean z = r22 instanceof Object[];
        ?? r23 = r22;
        if (z) {
            Object[] objArr2 = (Object[]) r22;
            zzapVar.zzc = (zzao) objArr2[c];
            Object obj14 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
            r23 = obj14;
            i2 = iIntValue;
        }
        return new zzax(r23, objArrCopyOf, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x008f A[EDGE_INSN: B:92:0x008f->B:84:0x008f BREAK  A[LOOP:0: B:64:0x0035->B:70:0x004d], EDGE_INSN: B:94:0x008f->B:84:0x008f BREAK  A[LOOP:1: B:74:0x0060->B:80:0x0079], EDGE_INSN: B:96:0x008f->B:84:0x008f BREAK  A[LOOP:2: B:82:0x0087->B:91:0x00a1]] */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaq, java.util.Map
    @javax.annotation.CheckForNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(@javax.annotation.CheckForNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.zzc
            java.lang.Object[] r1 = r8.zzb
            int r2 = r8.zzd
            r3 = 0
            if (r9 != 0) goto Lb
            goto L8f
        Lb:
            r4 = 1
            if (r2 != r4) goto L21
            r0 = 0
            r0 = r1[r0]
            r0.getClass()
            boolean r9 = r0.equals(r9)
            if (r9 == 0) goto L8f
            r9 = r1[r4]
            r9.getClass()
            goto L9d
        L21:
            if (r0 != 0) goto L25
            goto L8f
        L25:
            boolean r2 = r0 instanceof byte[]
            if (r2 == 0) goto L50
            r2 = r0
            byte[] r2 = (byte[]) r2
            int r5 = r2.length
            int r0 = r9.hashCode()
            int r0 = com.google.android.gms.internal.p003firebaseauthapi.zzaj.zza(r0)
        L35:
            int r6 = r5 + (-1)
            r0 = r0 & r6
            r6 = r2[r0]
            r7 = 255(0xff, float:3.57E-43)
            r6 = r6 & r7
            if (r6 != r7) goto L40
            goto L8f
        L40:
            r7 = r1[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L4d
            r9 = r6 ^ 1
            r9 = r1[r9]
            goto L9d
        L4d:
            int r0 = r0 + 1
            goto L35
        L50:
            boolean r2 = r0 instanceof short[]
            if (r2 == 0) goto L7c
            r2 = r0
            short[] r2 = (short[]) r2
            int r5 = r2.length
            int r0 = r9.hashCode()
            int r0 = com.google.android.gms.internal.p003firebaseauthapi.zzaj.zza(r0)
        L60:
            int r6 = r5 + (-1)
            r0 = r0 & r6
            short r6 = r2[r0]
            char r6 = (char) r6
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r6 != r7) goto L6c
            goto L8f
        L6c:
            r7 = r1[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L79
            r9 = r6 ^ 1
            r9 = r1[r9]
            goto L9d
        L79:
            int r0 = r0 + 1
            goto L60
        L7c:
            int[] r0 = (int[]) r0
            int r2 = r0.length
            int r5 = r9.hashCode()
            int r5 = com.google.android.gms.internal.p003firebaseauthapi.zzaj.zza(r5)
        L87:
            int r6 = r2 + (-1)
            r5 = r5 & r6
            r6 = r0[r5]
            r7 = -1
            if (r6 != r7) goto L91
        L8f:
            r9 = r3
            goto L9d
        L91:
            r7 = r1[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto La1
            r9 = r6 ^ 1
            r9 = r1[r9]
        L9d:
            if (r9 != 0) goto La0
            return r3
        La0:
            return r9
        La1:
            int r5 = r5 + 1
            goto L87
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzax.get(java.lang.Object):java.lang.Object");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaq
    final zzak zza() {
        return new zzaw(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaq
    final zzar zzd() {
        return new zzau(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaq
    final zzar zze() {
        return new zzav(this, new zzaw(this.zzb, 0, this.zzd));
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    private zzax(@CheckForNull Object obj, Object[] objArr, int i) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i;
    }
}
