package br.com.xpinc.mobile.commons.flutter.host.di;

import android.app.Activity;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/di/CommonsFlutterFragmentActivityModule;", "", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity;", "impl", "Landroid/app/Activity;", "providesCommonsFlutterFragmentActivity", "(Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity;)Landroid/app/Activity;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public interface CommonsFlutterFragmentActivityModule {
    @Binds
    Activity providesCommonsFlutterFragmentActivity(CommonsFlutterFragmentActivity impl);
}
