package dagger.android;

import android.app.Application;
import android.content.Context;
import com.dynatrace.android.callback.Callback;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes.dex */
public abstract class DaggerApplication extends Application implements HasAndroidInjector {

    @Inject
    volatile DispatchingAndroidInjector<Object> androidInjector;

    protected abstract AndroidInjector<? extends DaggerApplication> IsEnabledMessageCompanion();

    @Override // android.app.Application
    public void onCreate() {
        Callback.onCreate(this);
        super.onCreate();
        IsEnabledMessage();
    }

    private void IsEnabledMessage() {
        if (this.androidInjector == null) {
            synchronized (this) {
                if (this.androidInjector == null) {
                    IsEnabledMessageCompanion().inject(this);
                    if (this.androidInjector == null) {
                        throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
                    }
                }
            }
        }
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        IsEnabledMessage();
        return this.androidInjector;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
