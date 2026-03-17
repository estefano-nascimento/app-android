package dagger.android;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.util.Log;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AndroidInjection {
    public static void ColorUtilsCompanion(Activity activity) {
        Preconditions.IsEnabledMessage(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        HasAndroidInjector hasAndroidInjector = (HasAndroidInjector) application;
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.IsEnabledMessage(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ColorUtilsCompanion(Fragment fragment) {
        HasAndroidInjector hasAndroidInjector;
        Preconditions.IsEnabledMessage(fragment, "fragment");
        Fragment parentFragment = fragment;
        while (true) {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment != 0) {
                if (parentFragment instanceof HasAndroidInjector) {
                    hasAndroidInjector = (HasAndroidInjector) parentFragment;
                    break;
                }
            } else {
                Activity activity = fragment.getActivity();
                if (activity instanceof HasAndroidInjector) {
                    hasAndroidInjector = (HasAndroidInjector) activity;
                } else {
                    if (!(activity.getApplication() instanceof HasAndroidInjector)) {
                        throw new IllegalArgumentException(String.format("No injector was found for %s", fragment.getClass().getCanonicalName()));
                    }
                    hasAndroidInjector = (HasAndroidInjector) activity.getApplication();
                }
            }
        }
        if (Log.isLoggable("dagger.android", 3)) {
            fragment.getClass().getCanonicalName();
            hasAndroidInjector.getClass().getCanonicalName();
        }
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.IsEnabledMessage(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(fragment);
    }

    public static void IsEnabledMessage(Service service) {
        Preconditions.IsEnabledMessage(service, "service");
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        HasAndroidInjector hasAndroidInjector = (HasAndroidInjector) application;
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.IsEnabledMessage(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(service);
    }

    public static void ColorUtilsCompanion(BroadcastReceiver broadcastReceiver, Context context) {
        Preconditions.IsEnabledMessage(broadcastReceiver, "broadcastReceiver");
        Preconditions.IsEnabledMessage(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof HasAndroidInjector)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), HasAndroidInjector.class.getCanonicalName()));
        }
        HasAndroidInjector hasAndroidInjector = (HasAndroidInjector) componentCallbacks2;
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.IsEnabledMessage(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(broadcastReceiver);
    }

    private AndroidInjection() {
    }
}
