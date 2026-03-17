package br.com.xpinc.mobile.commons.flutter.deeplink.di;

import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplink;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandler;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDefaultDeeplink;
import dagger.Binds;
import dagger.Module;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/di/FlutterDeeplinkModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandlerImpl;", "impl", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "bindDeeplinkHandler", "(Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandlerImpl;)Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDefaultDeeplink;", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;", "bindDefaultFlutterDeeplink", "(Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDefaultDeeplink;)Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplink;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FlutterDeeplinkModule {
    @Binds
    public abstract FlutterDeeplinkHandler bindDeeplinkHandler(FlutterDeeplinkHandlerImpl impl);

    @Binds
    @IntoSet
    public abstract FlutterDeeplink bindDefaultFlutterDeeplink(FlutterDefaultDeeplink impl);
}
