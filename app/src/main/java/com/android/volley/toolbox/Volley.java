package com.android.volley.toolbox;

import android.content.Context;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.DiskBasedCache;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Volley {
    public static RequestQueue IsEnabledMessageCompanion(Context context) {
        BasicNetwork basicNetwork = new BasicNetwork(new HurlStack());
        final Context applicationContext = context.getApplicationContext();
        RequestQueue requestQueue = new RequestQueue(new DiskBasedCache(new DiskBasedCache.FileSupplier() { // from class: com.android.volley.toolbox.Volley.1
            private File IsEnabledMessageCompanion = null;

            @Override // com.android.volley.toolbox.DiskBasedCache.FileSupplier
            public final File IsEnabledMessageCompanion() {
                if (this.IsEnabledMessageCompanion == null) {
                    this.IsEnabledMessageCompanion = new File(applicationContext.getCacheDir(), "volley");
                }
                return this.IsEnabledMessageCompanion;
            }
        }), basicNetwork);
        requestQueue.start();
        return requestQueue;
    }
}
