package com.google.android.gms.internal.gtm;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class zziz {
    private final Context zza;

    public final String[] zza() throws IOException {
        return this.zza.getAssets().list("");
    }

    public final String[] zzb(String str) throws IOException {
        return this.zza.getAssets().list("containers");
    }

    public zziz(Context context) {
        this.zza = context;
    }
}
