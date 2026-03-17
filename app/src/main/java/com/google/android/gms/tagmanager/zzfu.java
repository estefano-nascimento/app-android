package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes9.dex */
final class zzfu extends Number implements Comparable<zzfu> {
    private double zza;
    private long zzb;
    private final boolean zzc = false;

    private zzfu(double d) {
        this.zza = d;
    }

    public static zzfu zzc(Double d) {
        return new zzfu(d.doubleValue());
    }

    public static zzfu zzd(long j) {
        return new zzfu(j);
    }

    public static zzfu zze(String str) throws NumberFormatException {
        try {
            try {
                return new zzfu(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return new zzfu(Double.parseDouble(str));
            }
        } catch (NumberFormatException unused2) {
            throw new NumberFormatException(String.valueOf(str).concat(" is not a valid TypedNumber"));
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzfu) && compareTo((zzfu) obj) == 0;
    }

    public final int hashCode() {
        return new Long(zzb()).hashCode();
    }

    public final String toString() {
        return this.zzc ? Long.toString(this.zzb) : Double.toString(this.zza);
    }

    private zzfu(long j) {
        this.zzb = j;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzfu zzfuVar) {
        return (this.zzc && zzfuVar.zzc) ? new Long(this.zzb).compareTo(Long.valueOf(zzfuVar.zzb)) : Double.compare(doubleValue(), zzfuVar.doubleValue());
    }

    public final boolean zzg() {
        return this.zzc;
    }

    public final boolean zzf() {
        return !this.zzc;
    }

    public final long zzb() {
        return this.zzc ? this.zzb : (long) this.zza;
    }

    @Override // java.lang.Number
    public final short shortValue() {
        return (short) zzb();
    }

    @Override // java.lang.Number
    public final long longValue() {
        return zzb();
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) zzb();
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return (float) doubleValue();
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return this.zzc ? this.zzb : this.zza;
    }

    @Override // java.lang.Number
    public final byte byteValue() {
        return (byte) zzb();
    }
}
