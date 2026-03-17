package br.com.xpinc.mobile.commons.flutter.host.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/di/FlutterHostModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterActivity;", "bindsCommonsFlutterActivity", "()Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterActivity;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity;", "bindsCommonsFlutterFragmentActivity", "()Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity;", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/DeeplinkHandlerFlutterActivity;", "bindsDeeplinkHandlerActivity", "()Lbr/com/xpinc/mobile/commons/flutter/deeplink/DeeplinkHandlerFlutterActivity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FlutterHostModuleBuilder {
    @ContributesAndroidInjector
    @ActivityScope
    public abstract CommonsFlutterActivity bindsCommonsFlutterActivity();

    @ContributesAndroidInjector
    @ActivityScope
    public abstract CommonsFlutterFragmentActivity bindsCommonsFlutterFragmentActivity();

    @ContributesAndroidInjector
    public abstract DeeplinkHandlerFlutterActivity bindsDeeplinkHandlerActivity();
}
