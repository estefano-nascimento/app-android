package dagger.android;

import android.app.Service;
import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public abstract class DaggerService extends Service {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
