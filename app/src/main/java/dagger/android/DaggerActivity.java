package dagger.android;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerActivity extends Activity implements HasAndroidInjector {

    @Inject
    DispatchingAndroidInjector<Object> androidInjector;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        AndroidInjection.ColorUtilsCompanion(this);
        super.onCreate(bundle);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        return this.androidInjector;
    }
}
