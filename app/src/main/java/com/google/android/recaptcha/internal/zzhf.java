package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzgz;
import com.google.android.recaptcha.internal.zzhf;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzhf<MessageType extends zzhf<MessageType, BuilderType>, BuilderType extends zzgz<MessageType, BuilderType>> extends zzer<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzjx zzc = zzjx.zzc();

    protected static void zzC(Class cls, zzhf zzhfVar) {
        zzhfVar.zzB();
        zzb.put(cls, zzhfVar);
    }

    protected static final boolean zzE(zzhf zzhfVar, boolean z) {
        byte bByteValue = ((Byte) zzhfVar.zzh(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zziy.zza().zzb(zzhfVar.getClass()).zzl(zzhfVar);
        if (z) {
            zzhfVar.zzh(2, true != zZzl ? null : zzhfVar, null);
        }
        return zZzl;
    }

    private final int zzf(zzjc zzjcVar) {
        if (zzjcVar != null) {
            return zzjcVar.zza(this);
        }
        return zziy.zza().zzb(getClass()).zza(this);
    }

    private static zzhf zzg(zzhf zzhfVar) throws zzhp {
        if (zzhfVar == null || zzhfVar.zzo()) {
            return zzhfVar;
        }
        zzhp zzhpVarZza = new zzjv(zzhfVar).zza();
        zzhpVarZza.zzh(zzhfVar);
        throw zzhpVarZza;
    }

    private static zzhf zzi(zzhf zzhfVar, byte[] bArr, int i, int i2, zzgq zzgqVar) throws zzhp {
        zzhf zzhfVarZzs = zzhfVar.zzs();
        try {
            zzjc zzjcVarZzb = zziy.zza().zzb(zzhfVarZzs.getClass());
            zzjcVarZzb.zzi(zzhfVarZzs, bArr, 0, i2, new zzev(zzgqVar));
            zzjcVarZzb.zzf(zzhfVarZzs);
            return zzhfVarZzs;
        } catch (zzhp e) {
            e = e;
            if (e.zzl()) {
                e = new zzhp(e);
            }
            e.zzh(zzhfVarZzs);
            throw e;
        } catch (zzjv e2) {
            zzhp zzhpVarZza = e2.zza();
            zzhpVarZza.zzh(zzhfVarZzs);
            throw zzhpVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzhp) {
                throw ((zzhp) e3.getCause());
            }
            zzhp zzhpVar = new zzhp(e3);
            zzhpVar.zzh(zzhfVarZzs);
            throw zzhpVar;
        } catch (IndexOutOfBoundsException unused) {
            zzhp zzhpVarZzj = zzhp.zzj();
            zzhpVarZzj.zzh(zzhfVarZzs);
            throw zzhpVarZzj;
        }
    }

    public static zzhd zzq(zzip zzipVar, Object obj, zzip zzipVar2, zzhi zzhiVar, int i, zzkm zzkmVar, Class cls) {
        return new zzhd(zzipVar, "", null, new zzhc(null, i, zzkmVar, false, false), cls);
    }

    static zzhf zzr(Class cls) {
        Map map = zzb;
        zzhf zzhfVar = (zzhf) map.get(cls);
        if (zzhfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzhfVar = (zzhf) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzhfVar == null) {
            zzhfVar = (zzhf) ((zzhf) zzkg.zze(cls)).zzh(6, null, null);
            if (zzhfVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzhfVar);
        }
        return zzhfVar;
    }

    protected static zzhf zzu(zzhf zzhfVar, byte[] bArr) throws zzhp {
        zzhf zzhfVarZzi = zzi(zzhfVar, bArr, 0, bArr.length, zzgq.zza);
        zzg(zzhfVarZzi);
        return zzhfVarZzi;
    }

    protected static zzhk zzv() {
        return zzhg.zzf();
    }

    protected static zzhm zzw() {
        return zziz.zze();
    }

    protected static zzhm zzx(zzhm zzhmVar) {
        int size = zzhmVar.size();
        return zzhmVar.zzd(size == 0 ? 10 : size + size);
    }

    static Object zzy(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zzz(zzip zzipVar, String str, Object[] objArr) {
        return new zzja(zzipVar, str, objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zziy.zza().zzb(getClass()).zzk(this, (zzhf) obj);
    }

    public final int hashCode() {
        if (zzF()) {
            return zzm();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzm = zzm();
        this.zza = iZzm;
        return iZzm;
    }

    public final String toString() {
        return zzir.zza(this, super.toString());
    }

    protected final void zzA() {
        zziy.zza().zzb(getClass()).zzf(this);
        zzB();
    }

    @Override // com.google.android.recaptcha.internal.zzip
    public final /* synthetic */ zzio zzV() {
        return (zzgz) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzip
    public final /* synthetic */ zzio zzW() {
        zzgz zzgzVar = (zzgz) zzh(5, null, null);
        zzgzVar.zzg(this);
        return zzgzVar;
    }

    @Override // com.google.android.recaptcha.internal.zziq
    public final /* synthetic */ zzip zzX() {
        return (zzhf) zzh(6, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzip
    public final void zze(zzft zzftVar) throws IOException {
        zziy.zza().zzb(getClass()).zzj(this, zzfu.zza(zzftVar));
    }

    protected abstract Object zzh(int i, Object obj, Object obj2);

    final int zzm() {
        return zziy.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zziq
    public final boolean zzo() {
        return zzE(this, true);
    }

    protected final zzgz zzp() {
        return (zzgz) zzh(5, null, null);
    }

    final zzhf zzs() {
        return (zzhf) zzh(4, null, null);
    }

    protected static zzhf zzt(zzhf zzhfVar, InputStream inputStream) throws zzhp {
        zzfo zzfmVar;
        if (inputStream == null) {
            byte[] bArr = zzhn.zzd;
            int length = bArr.length;
            zzfmVar = zzfo.zzH(bArr, 0, 0, false);
        } else {
            zzfmVar = new zzfm(inputStream, 4096, null);
        }
        zzgq zzgqVar = zzgq.zza;
        zzhf zzhfVarZzs = zzhfVar.zzs();
        try {
            zzjc zzjcVarZzb = zziy.zza().zzb(zzhfVarZzs.getClass());
            zzjcVarZzb.zzh(zzhfVarZzs, zzfp.zzq(zzfmVar), zzgqVar);
            zzjcVarZzb.zzf(zzhfVarZzs);
            zzg(zzhfVarZzs);
            return zzhfVarZzs;
        } catch (zzhp e) {
            e = e;
            if (e.zzl()) {
                e = new zzhp(e);
            }
            e.zzh(zzhfVarZzs);
            throw e;
        } catch (zzjv e2) {
            zzhp zzhpVarZza = e2.zza();
            zzhpVarZza.zzh(zzhfVarZzs);
            throw zzhpVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzhp) {
                throw ((zzhp) e3.getCause());
            }
            zzhp zzhpVar = new zzhp(e3);
            zzhpVar.zzh(zzhfVarZzs);
            throw zzhpVar;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzhp) {
                throw ((zzhp) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzer
    final int zza(zzjc zzjcVar) {
        if (zzF()) {
            int iZzf = zzf(zzjcVar);
            if (iZzf >= 0) {
                return iZzf;
            }
            StringBuilder sb = new StringBuilder("serialized size must be non-negative, was ");
            sb.append(iZzf);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZzf2 = zzf(zzjcVar);
        if (iZzf2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZzf2;
            return iZzf2;
        }
        StringBuilder sb2 = new StringBuilder("serialized size must be non-negative, was ");
        sb2.append(iZzf2);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.recaptcha.internal.zzip
    public final int zzn() {
        int iZzf;
        if (zzF()) {
            iZzf = zzf(null);
            if (iZzf < 0) {
                StringBuilder sb = new StringBuilder("serialized size must be non-negative, was ");
                sb.append(iZzf);
                throw new IllegalStateException(sb.toString());
            }
        } else {
            iZzf = this.zzd & Integer.MAX_VALUE;
            if (iZzf == Integer.MAX_VALUE) {
                iZzf = zzf(null);
                if (iZzf < 0) {
                    StringBuilder sb2 = new StringBuilder("serialized size must be non-negative, was ");
                    sb2.append(iZzf);
                    throw new IllegalStateException(sb2.toString());
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iZzf;
            }
        }
        return iZzf;
    }

    final boolean zzF() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    final void zzD(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final void zzB() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
