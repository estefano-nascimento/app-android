package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.internal.p003firebaseauthapi.zzagg;
import com.google.android.gms.internal.p003firebaseauthapi.zzagk;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzagk<MessageType extends zzagk<MessageType, BuilderType>, BuilderType extends zzagg<MessageType, BuilderType>> extends zzaep<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzait zzc = zzait.zzc();

    protected static zzagp zzA() {
        return zzahy.zze();
    }

    protected static zzagp zzB(zzagp zzagpVar) {
        int size = zzagpVar.size();
        return zzagpVar.zzd(size == 0 ? 10 : size + size);
    }

    static Object zzD(Method method, Object obj, Object... objArr) {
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

    protected static Object zzE(zzahp zzahpVar, String str, Object[] objArr) {
        return new zzahz(zzahpVar, str, objArr);
    }

    protected static void zzH(Class cls, zzagk zzagkVar) {
        zzagkVar.zzG();
        zzb.put(cls, zzagkVar);
    }

    private final int zza(zzaib zzaibVar) {
        if (zzaibVar != null) {
            return zzaibVar.zza(this);
        }
        return zzahx.zza().zzb(getClass()).zza(this);
    }

    private static zzagk zzb(zzagk zzagkVar) throws zzags {
        if (zzagkVar == null || zzagkVar.zzK()) {
            return zzagkVar;
        }
        zzags zzagsVarZza = new zzair(zzagkVar).zza();
        zzagsVarZza.zzh(zzagkVar);
        throw zzagsVarZza;
    }

    private static zzagk zzc(zzagk zzagkVar, byte[] bArr, int i, int i2, zzafx zzafxVar) throws zzags {
        zzagk zzagkVarZzw = zzagkVar.zzw();
        try {
            zzaib zzaibVarZzb = zzahx.zza().zzb(zzagkVarZzw.getClass());
            zzaibVarZzb.zzi(zzagkVarZzw, bArr, 0, i2, new zzaes(zzafxVar));
            zzaibVarZzb.zzf(zzagkVarZzw);
            return zzagkVarZzw;
        } catch (zzags e) {
            e = e;
            if (e.zzl()) {
                e = new zzags(e);
            }
            e.zzh(zzagkVarZzw);
            throw e;
        } catch (zzair e2) {
            zzags zzagsVarZza = e2.zza();
            zzagsVarZza.zzh(zzagkVarZzw);
            throw zzagsVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzags) {
                throw ((zzags) e3.getCause());
            }
            zzags zzagsVar = new zzags(e3);
            zzagsVar.zzh(zzagkVarZzw);
            throw zzagsVar;
        } catch (IndexOutOfBoundsException unused) {
            zzags zzagsVarZzj = zzags.zzj();
            zzagsVarZzj.zzh(zzagkVarZzw);
            throw zzagsVarZzj;
        }
    }

    static zzagk zzv(Class cls) {
        Map map = zzb;
        zzagk zzagkVar = (zzagk) map.get(cls);
        if (zzagkVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzagkVar = (zzagk) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzagkVar == null) {
            zzagkVar = (zzagk) ((zzagk) zzajc.zze(cls)).zzj(6, null, null);
            if (zzagkVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, zzagkVar);
        }
        return zzagkVar;
    }

    protected static zzagk zzx(zzagk zzagkVar, zzaff zzaffVar, zzafx zzafxVar) throws zzags {
        zzafl zzaflVarZzh = zzaffVar.zzh();
        zzagk zzagkVarZzw = zzagkVar.zzw();
        try {
            zzaib zzaibVarZzb = zzahx.zza().zzb(zzagkVarZzw.getClass());
            zzaibVarZzb.zzh(zzagkVarZzw, zzafm.zzq(zzaflVarZzh), zzafxVar);
            zzaibVarZzb.zzf(zzagkVarZzw);
            try {
                zzaflVarZzh.zzz(0);
                zzb(zzagkVarZzw);
                return zzagkVarZzw;
            } catch (zzags e) {
                e.zzh(zzagkVarZzw);
                throw e;
            }
        } catch (zzags e2) {
            e = e2;
            if (e.zzl()) {
                e = new zzags(e);
            }
            e.zzh(zzagkVarZzw);
            throw e;
        } catch (zzair e3) {
            zzags zzagsVarZza = e3.zza();
            zzagsVarZza.zzh(zzagkVarZzw);
            throw zzagsVarZza;
        } catch (IOException e4) {
            if (e4.getCause() instanceof zzags) {
                throw ((zzags) e4.getCause());
            }
            zzags zzagsVar = new zzags(e4);
            zzagsVar.zzh(zzagkVarZzw);
            throw zzagsVar;
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof zzags) {
                throw ((zzags) e5.getCause());
            }
            throw e5;
        }
    }

    protected static zzagk zzz(zzagk zzagkVar, byte[] bArr, zzafx zzafxVar) throws zzags {
        zzagk zzagkVarZzc = zzc(zzagkVar, bArr, 0, bArr.length, zzafxVar);
        zzb(zzagkVarZzc);
        return zzagkVarZzc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzahx.zza().zzb(getClass()).zzj(this, (zzagk) obj);
    }

    public final int hashCode() {
        if (zzL()) {
            return zzr();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzr = zzr();
        this.zza = iZzr;
        return iZzr;
    }

    public final String toString() {
        return zzahr.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahp
    public final /* synthetic */ zzaho zzC() {
        return (zzagg) zzj(5, null, null);
    }

    protected final void zzF() {
        zzahx.zza().zzb(getClass()).zzf(this);
        zzG();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahp
    public final void zzJ(zzafs zzafsVar) throws IOException {
        zzahx.zza().zzb(getClass()).zzm(this, zzaft.zza(zzafsVar));
    }

    public final boolean zzK() {
        Boolean bool = Boolean.TRUE;
        byte bByteValue = ((Byte) zzj(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzk = zzahx.zza().zzb(getClass()).zzk(this);
        zzj(2, true != zZzk ? null : this, null);
        return zZzk;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahq
    public final /* synthetic */ zzahp zzM() {
        return (zzagk) zzj(6, null, null);
    }

    protected abstract Object zzj(int i, Object obj, Object obj2);

    final int zzr() {
        return zzahx.zza().zzb(getClass()).zzb(this);
    }

    protected final zzagg zzt() {
        return (zzagg) zzj(5, null, null);
    }

    public final zzagg zzu() {
        zzagg zzaggVar = (zzagg) zzj(5, null, null);
        zzaggVar.zzh(this);
        return zzaggVar;
    }

    final zzagk zzw() {
        return (zzagk) zzj(4, null, null);
    }

    protected static zzagk zzy(zzagk zzagkVar, InputStream inputStream, zzafx zzafxVar) throws zzags {
        zzafj zzafjVar = new zzafj(inputStream, 4096, null);
        zzagk zzagkVarZzw = zzagkVar.zzw();
        try {
            zzaib zzaibVarZzb = zzahx.zza().zzb(zzagkVarZzw.getClass());
            zzaibVarZzb.zzh(zzagkVarZzw, zzafm.zzq(zzafjVar), zzafxVar);
            zzaibVarZzb.zzf(zzagkVarZzw);
            zzb(zzagkVarZzw);
            return zzagkVarZzw;
        } catch (zzags e) {
            e = e;
            if (e.zzl()) {
                e = new zzags(e);
            }
            e.zzh(zzagkVarZzw);
            throw e;
        } catch (zzair e2) {
            zzags zzagsVarZza = e2.zza();
            zzagsVarZza.zzh(zzagkVarZzw);
            throw zzagsVarZza;
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzags) {
                throw ((zzags) e3.getCause());
            }
            zzags zzagsVar = new zzags(e3);
            zzagsVar.zzh(zzagkVarZzw);
            throw zzagsVar;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzags) {
                throw ((zzags) e4.getCause());
            }
            throw e4;
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaep
    final int zzn(zzaib zzaibVar) {
        if (zzL()) {
            int iZza = zza(zzaibVar);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = zza(zzaibVar);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahp
    public final int zzs() {
        int iZza;
        if (zzL()) {
            iZza = zza(null);
            if (iZza < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
            }
        } else {
            iZza = this.zzd & Integer.MAX_VALUE;
            if (iZza == Integer.MAX_VALUE) {
                iZza = zza(null);
                if (iZza < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza;
            }
        }
        return iZza;
    }

    final boolean zzL() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    final void zzI(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    final void zzG() {
        this.zzd &= Integer.MAX_VALUE;
    }
}
