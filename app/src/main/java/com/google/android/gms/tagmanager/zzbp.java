package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzbp {
    private static volatile DynamiteModule zza;
    private static volatile zzcs zzb;
    private static final Map<String, CustomTagProvider> zzc = new HashMap();
    private static final Map<String, CustomVariableProvider> zzd = new HashMap();

    static IBinder zza(Context context) {
        try {
            try {
                return zzcu.asInterface(zzg(context).instantiate("com.google.android.gms.tagmanager.TagManagerServiceProviderImpl")).getService(ObjectWrapper.wrap(context), zzh(context), new zzbo()).asBinder();
            } catch (RemoteException e) {
                throw new IllegalStateException(e);
            }
        } catch (DynamiteModule.LoadingException e2) {
            throw new RuntimeException(e2);
        }
    }

    static void zze(Context context) {
        zzcs zzcsVarZzi = zzi(context);
        synchronized (zzbp.class) {
            try {
                try {
                    zzcsVarZzi.initialize(ObjectWrapper.wrap(context), zzh(context), new zzbo());
                } catch (RemoteException e) {
                    throw new IllegalStateException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void zzf(Intent intent, Context context) {
        zzcs zzcsVarZzi = zzi(context);
        synchronized (zzbp.class) {
            try {
                try {
                    zzcsVarZzi.previewIntent(intent, ObjectWrapper.wrap(context), ObjectWrapper.wrap(zza.getModuleContext()), zzh(context), new zzbo());
                } catch (RemoteException e) {
                    throw new IllegalStateException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static DynamiteModule zzg(Context context) throws DynamiteModule.LoadingException {
        DynamiteModule dynamiteModule = zza;
        if (dynamiteModule == null) {
            synchronized (zzbp.class) {
                dynamiteModule = zza;
                if (zza == null) {
                    DynamiteModule dynamiteModuleLoad = DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, ModuleDescriptor.MODULE_ID);
                    zza = dynamiteModuleLoad;
                    dynamiteModule = dynamiteModuleLoad;
                }
            }
        }
        return dynamiteModule;
    }

    private static zzcp zzh(Context context) {
        return new zzbn(AppMeasurement.getInstance(context));
    }

    private static zzcs zzi(Context context) {
        zzcs zzcsVar = zzb;
        if (zzcsVar == null) {
            synchronized (zzbp.class) {
                zzcsVar = zzb;
                if (zzcsVar == null) {
                    try {
                        zzcs zzcsVarAsInterface = zzcr.asInterface(zzg(context).instantiate("com.google.android.gms.tagmanager.TagManagerApiImpl"));
                        zzb = zzcsVarAsInterface;
                        zzcsVar = zzcsVarAsInterface;
                    } catch (DynamiteModule.LoadingException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return zzcsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object zzj(String str, Class<?> cls) {
        try {
            Class<?> cls2 = Class.forName(str);
            Class<?>[] interfaces = cls2.getInterfaces();
            int length = interfaces.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    String canonicalName = cls.getCanonicalName();
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 30 + String.valueOf(canonicalName).length());
                    sb.append(str);
                    sb.append(" doesn't implement ");
                    sb.append(canonicalName);
                    sb.append(" interface.");
                    Log.e("GoogleTagManagerAPI", sb.toString());
                    break;
                }
                if (interfaces[i].equals(cls)) {
                    try {
                        try {
                            try {
                                return cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
                            } catch (IllegalAccessException unused) {
                                Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have an accessible no-arg constructor"));
                                return null;
                            } catch (InstantiationException unused2) {
                                Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" is an abstract class."));
                                return null;
                            }
                        } catch (NoSuchMethodException unused3) {
                            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have a valid no-arg constructor"));
                            return null;
                        } catch (InvocationTargetException unused4) {
                            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" construction threw an exception."));
                            return null;
                        }
                    } catch (SecurityException unused5) {
                        Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have an accessible no-arg constructor"));
                        return null;
                    }
                }
                i++;
            }
        } catch (ClassNotFoundException unused6) {
            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" can't be found in the application."));
        }
    }

    private zzbp() {
    }
}
