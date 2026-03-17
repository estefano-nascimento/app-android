package com.google.android.gms.internal.gtm;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgb implements zzgd {
    final /* synthetic */ zzge zza;

    @Override // com.google.android.gms.internal.gtm.zzgd
    public final AdvertisingIdClient.Info zza() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(this.zza.zzj);
        } catch (GooglePlayServicesNotAvailableException e) {
            this.zza.zze = false;
            zzhl.zzf("GooglePlayServicesNotAvailableException getting Advertising Id Info", e);
            return null;
        } catch (GooglePlayServicesRepairableException e2) {
            zzhl.zzf("GooglePlayServicesRepairableException getting Advertising Id Info", e2);
            return null;
        } catch (IOException e3) {
            zzhl.zzf("IOException getting Ad Id Info", e3);
            return null;
        } catch (IllegalStateException e4) {
            zzhl.zzf("IllegalStateException getting Advertising Id Info", e4);
            return null;
        } catch (Exception e5) {
            zzhl.zzf("Unknown exception. Could not get the Advertising Id Info.", e5);
            return null;
        }
    }

    zzgb(zzge zzgeVar) {
        this.zza = zzgeVar;
    }
}
