package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.tracing.Trace;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context != null) {
            if (context.getApplicationContext() == null) {
                return true;
            }
            AppInitializer appInitializerColorUtils = AppInitializer.ColorUtils(context);
            try {
                try {
                    Trace.ColorUtils("Startup");
                    Bundle bundle = appInitializerColorUtils.IsEnabledMessage.getPackageManager().getProviderInfo(new ComponentName(appInitializerColorUtils.IsEnabledMessage.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                    String string = appInitializerColorUtils.IsEnabledMessage.getString(R.string.IsEnabledMessage);
                    if (bundle != null) {
                        try {
                            HashSet hashSet = new HashSet();
                            for (String str : bundle.keySet()) {
                                if (string.equals(bundle.getString(str, null))) {
                                    Class<?> cls = Class.forName(str);
                                    if (Initializer.class.isAssignableFrom(cls)) {
                                        appInitializerColorUtils.ColorUtilsCompanion.add((Class<? extends Initializer<?>>) cls);
                                    }
                                }
                            }
                            Iterator<Class<? extends Initializer<?>>> it = appInitializerColorUtils.ColorUtilsCompanion.iterator();
                            while (it.hasNext()) {
                                appInitializerColorUtils.IsEnabledMessage(it.next(), hashSet);
                            }
                        } catch (ClassNotFoundException e) {
                            throw new StartupException(e);
                        }
                    }
                    return true;
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new StartupException(e2);
                }
            } finally {
                Trace.FlutterError();
            }
        }
        throw new StartupException("Context cannot be null");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
