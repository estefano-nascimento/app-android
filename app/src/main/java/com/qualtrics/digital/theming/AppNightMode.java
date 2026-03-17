package com.qualtrics.digital.theming;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import androidx.appcompat.app.AppCompatDelegate;

/* JADX INFO: loaded from: classes10.dex */
public class AppNightMode {
    private boolean a() {
        int iColorUtils = AppCompatDelegate.ColorUtils();
        return iColorUtils == 2 || iColorUtils == 1;
    }

    public void makeNightAware(Context context) {
        if (!a() || Build.VERSION.SDK_INT >= 31) {
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        a(configuration);
        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
    }

    private void a(Configuration configuration) {
        int iColorUtils = AppCompatDelegate.ColorUtils();
        int i = configuration.uiMode & (-49);
        configuration.uiMode = i;
        if (iColorUtils == 2) {
            configuration.uiMode = i | 32;
        } else if (iColorUtils == 1) {
            configuration.uiMode = i | 16;
        }
    }
}
