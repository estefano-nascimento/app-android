package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzeq;
import com.google.android.recaptcha.internal.zzer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzer<MessageType extends zzer<MessageType, BuilderType>, BuilderType extends zzeq<MessageType, BuilderType>> implements zzip {
    protected int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected static void zzc(Iterable iterable, List list) {
        if (iterable instanceof zzhx) {
            List listZzh = ((zzhx) iterable).zzh();
            zzhx zzhxVar = (zzhx) list;
            int size = list.size();
            for (Object obj : listZzh) {
                if (obj == null) {
                    int size2 = zzhxVar.size();
                    StringBuilder sb = new StringBuilder("Element at index ");
                    sb.append(size2 - size);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = zzhxVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        zzhxVar.remove(size3);
                    }
                } else if (obj instanceof zzfi) {
                    zzhxVar.zzi((zzfi) obj);
                } else {
                    zzhxVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzix) {
            list.addAll(iterable);
            return;
        }
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                int size5 = list.size();
                StringBuilder sb2 = new StringBuilder("Element at index ");
                sb2.append(size5 - size4);
                sb2.append(" is null.");
                String string2 = sb2.toString();
                int size6 = list.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(string2);
                    }
                    list.remove(size6);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzip
    public final zzfi zzb() {
        try {
            int iZzn = zzn();
            byte[] bArr = new byte[iZzn];
            zzft zzftVarZzA = zzft.zzA(bArr, 0, iZzn);
            zze(zzftVarZzA);
            zzftVarZzA.zzB();
            return new zzff(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final byte[] zzd() {
        try {
            int iZzn = zzn();
            byte[] bArr = new byte[iZzn];
            zzft zzftVarZzA = zzft.zzA(bArr, 0, iZzn);
            zze(zzftVarZzA);
            zzftVarZzA.zzB();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    int zza(zzjc zzjcVar) {
        throw null;
    }
}
