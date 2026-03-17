package com.dynatrace.android.app;

import android.content.Context;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class Application extends android.app.Application {
    @Override // android.app.Application
    public /* synthetic */ void onCreate() {
        Callback.onCreate(this);
        super.onCreate();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
