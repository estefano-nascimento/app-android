package br.com.xp.carteira.di;

import android.app.Application;
import br.com.xp.carteira.CustomApplication;
import dagger.BindsInstance;
import dagger.Component;
import dagger.android.AndroidInjector;
import dagger.android.DaggerApplication;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/carteira/di/AppComponent;", "Ldagger/android/AndroidInjector;", "Ldagger/android/DaggerApplication;", "Lbr/com/xp/carteira/CustomApplication;", "p0", "", "FlutterError", "(Lbr/com/xp/carteira/CustomApplication;)V", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Component
@Singleton
public interface AppComponent extends AndroidInjector<DaggerApplication> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/carteira/di/AppComponent$Builder;", "", "Landroid/app/Application;", "p0", "FlutterError", "(Landroid/app/Application;)Lbr/com/xp/carteira/di/AppComponent$Builder;", "Lbr/com/xp/carteira/di/AppComponent;", "ColorUtils", "()Lbr/com/xp/carteira/di/AppComponent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Component.Builder
    public interface Builder {
        AppComponent ColorUtils();

        @BindsInstance
        Builder FlutterError(Application p0);
    }

    void FlutterError(CustomApplication p0);
}
