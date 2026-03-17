package com.google.android.gms.maps;

import android.content.Context;

/* JADX INFO: loaded from: classes9.dex */
public final class MapsInitializer {
    private static final String zza = "MapsInitializer";
    private static boolean zzb = false;
    private static Renderer zzc = Renderer.LEGACY;

    public enum Renderer {
        LEGACY,
        LATEST
    }

    public static int initialize(Context context) {
        int iInitialize;
        synchronized (MapsInitializer.class) {
            iInitialize = initialize(context, null, null);
        }
        return iInitialize;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int initialize(android.content.Context r5, com.google.android.gms.maps.MapsInitializer.Renderer r6, com.google.android.gms.maps.OnMapsSdkInitializedCallback r7) {
        /*
            java.lang.Class<com.google.android.gms.maps.MapsInitializer> r0 = com.google.android.gms.maps.MapsInitializer.class
            monitor-enter(r0)
            java.lang.String r1 = "Context is null"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5, r1)     // Catch: java.lang.Throwable -> L5f
            boolean r1 = com.google.android.gms.maps.MapsInitializer.zzb     // Catch: java.lang.Throwable -> L5f
            r2 = 0
            if (r1 == 0) goto L16
            if (r7 == 0) goto L14
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.zzc     // Catch: java.lang.Throwable -> L5f
            r7.onMapsSdkInitialized(r5)     // Catch: java.lang.Throwable -> L5f
        L14:
            monitor-exit(r0)
            return r2
        L16:
            com.google.android.gms.maps.internal.zzf r1 = com.google.android.gms.maps.internal.zzcb.zza(r5, r6)     // Catch: com.google.android.gms.common.GooglePlayServicesNotAvailableException -> L5a java.lang.Throwable -> L5f
            com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate r3 = r1.zze()     // Catch: android.os.RemoteException -> L53 java.lang.Throwable -> L5f
            com.google.android.gms.maps.CameraUpdateFactory.zza(r3)     // Catch: android.os.RemoteException -> L53 java.lang.Throwable -> L5f
            com.google.android.gms.internal.maps.zzi r3 = r1.zzj()     // Catch: android.os.RemoteException -> L53 java.lang.Throwable -> L5f
            com.google.android.gms.maps.model.BitmapDescriptorFactory.zza(r3)     // Catch: android.os.RemoteException -> L53 java.lang.Throwable -> L5f
            r3 = 1
            com.google.android.gms.maps.MapsInitializer.zzb = r3     // Catch: java.lang.Throwable -> L5f
            r4 = 2
            if (r6 == 0) goto L38
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L5f
            if (r6 == 0) goto L39
            if (r6 != r3) goto L38
            r3 = r4
            goto L39
        L38:
            r3 = r2
        L39:
            int r6 = r1.zzd()     // Catch: android.os.RemoteException -> L4a java.lang.Throwable -> L5f
            if (r6 != r4) goto L43
            com.google.android.gms.maps.MapsInitializer$Renderer r6 = com.google.android.gms.maps.MapsInitializer.Renderer.LATEST     // Catch: android.os.RemoteException -> L4a java.lang.Throwable -> L5f
            com.google.android.gms.maps.MapsInitializer.zzc = r6     // Catch: android.os.RemoteException -> L4a java.lang.Throwable -> L5f
        L43:
            com.google.android.gms.dynamic.IObjectWrapper r5 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r5)     // Catch: android.os.RemoteException -> L4a java.lang.Throwable -> L5f
            r1.zzl(r5, r3)     // Catch: android.os.RemoteException -> L4a java.lang.Throwable -> L5f
        L4a:
            if (r7 == 0) goto L51
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.zzc     // Catch: java.lang.Throwable -> L5f
            r7.onMapsSdkInitialized(r5)     // Catch: java.lang.Throwable -> L5f
        L51:
            monitor-exit(r0)
            return r2
        L53:
            r5 = move-exception
            com.google.android.gms.maps.model.RuntimeRemoteException r6 = new com.google.android.gms.maps.model.RuntimeRemoteException     // Catch: java.lang.Throwable -> L5f
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L5f
            throw r6     // Catch: java.lang.Throwable -> L5f
        L5a:
            r5 = move-exception
            int r5 = r5.errorCode     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r0)
            return r5
        L5f:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.maps.MapsInitializer.initialize(android.content.Context, com.google.android.gms.maps.MapsInitializer$Renderer, com.google.android.gms.maps.OnMapsSdkInitializedCallback):int");
    }

    private MapsInitializer() {
    }
}
