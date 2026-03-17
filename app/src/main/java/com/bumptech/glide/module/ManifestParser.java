package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ManifestParser {
    private final Context FlutterError;

    public ManifestParser(Context context) {
        this.FlutterError = context;
    }

    public final List<GlideModule> ColorUtils() {
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.FlutterError.getPackageManager().getApplicationInfo(this.FlutterError.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                return arrayList;
            }
            if (Log.isLoggable("ManifestParser", 2)) {
                Bundle bundle = applicationInfo.metaData;
            }
            for (String str : applicationInfo.metaData.keySet()) {
                if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                    arrayList.add(IsEnabledMessage(str));
                    Log.isLoggable("ManifestParser", 3);
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }

    private static GlideModule IsEnabledMessage(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                if (!(objNewInstance instanceof GlideModule)) {
                    StringBuilder sb = new StringBuilder("Expected instanceof GlideModule, but found: ");
                    sb.append(objNewInstance);
                    throw new RuntimeException(sb.toString());
                }
                return (GlideModule) objNewInstance;
            } catch (IllegalAccessException e) {
                StringBuilder sb2 = new StringBuilder("Unable to instantiate GlideModule implementation for ");
                sb2.append(cls);
                throw new RuntimeException(sb2.toString(), e);
            } catch (InstantiationException e2) {
                StringBuilder sb3 = new StringBuilder("Unable to instantiate GlideModule implementation for ");
                sb3.append(cls);
                throw new RuntimeException(sb3.toString(), e2);
            } catch (NoSuchMethodException e3) {
                StringBuilder sb4 = new StringBuilder("Unable to instantiate GlideModule implementation for ");
                sb4.append(cls);
                throw new RuntimeException(sb4.toString(), e3);
            } catch (InvocationTargetException e4) {
                StringBuilder sb5 = new StringBuilder("Unable to instantiate GlideModule implementation for ");
                sb5.append(cls);
                throw new RuntimeException(sb5.toString(), e4);
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }
}
