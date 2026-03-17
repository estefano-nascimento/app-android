package dagger.android;

import android.app.IntentService;
import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public abstract class DaggerIntentService extends IntentService {
    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
