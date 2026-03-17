package dagger.android.support;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import dagger.android.AndroidInjector;
import dagger.android.HasAndroidInjector;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class AndroidSupportInjection {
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
                FragmentActivity activity = fragment.getActivity();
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
        if (Log.isLoggable("dagger.android.support", 3)) {
            fragment.getClass().getCanonicalName();
            hasAndroidInjector.getClass().getCanonicalName();
        }
        AndroidInjector<Object> androidInjector = hasAndroidInjector.androidInjector();
        Preconditions.IsEnabledMessage(androidInjector, "%s.androidInjector() returned null", hasAndroidInjector.getClass());
        androidInjector.inject(fragment);
    }

    private AndroidSupportInjection() {
    }
}
