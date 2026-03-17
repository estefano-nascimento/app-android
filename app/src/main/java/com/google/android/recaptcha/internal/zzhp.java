package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class zzhp extends IOException {
    private zzip zza;
    private boolean zzb;

    public zzhp(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.zza = null;
    }

    static zzho zza() {
        return new zzho("Protocol message tag had invalid wire type.");
    }

    static zzhp zzb() {
        return new zzhp("Protocol message end-group tag did not match expected tag.");
    }

    static zzhp zzc() {
        return new zzhp("Protocol message contained an invalid tag (zero).");
    }

    static zzhp zzd() {
        return new zzhp("Protocol message had invalid UTF-8.");
    }

    static zzhp zze() {
        return new zzhp("CodedInputStream encountered a malformed varint.");
    }

    static zzhp zzf() {
        return new zzhp("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static zzhp zzg() {
        return new zzhp("Failed to parse the message.");
    }

    static zzhp zzi() {
        return new zzhp("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static zzhp zzj() {
        return new zzhp("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public zzhp(String str) {
        super(str);
        this.zza = null;
    }

    final boolean zzl() {
        return this.zzb;
    }

    final void zzk() {
        this.zzb = true;
    }

    public final zzhp zzh(zzip zzipVar) {
        this.zza = zzipVar;
        return this;
    }
}
