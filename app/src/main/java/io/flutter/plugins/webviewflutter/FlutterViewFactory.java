package io.flutter.plugins.webviewflutter;

import android.content.Context;
import android.view.View;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;

/* JADX INFO: loaded from: classes10.dex */
class FlutterViewFactory extends PlatformViewFactory {
    private final AndroidWebkitLibraryPigeonInstanceManager instanceManager;

    FlutterViewFactory(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        super(StandardMessageCodec.INSTANCE);
        this.instanceManager = androidWebkitLibraryPigeonInstanceManager;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i, Object obj) {
        if (((Integer) obj) == null) {
            throw new IllegalStateException("An identifier is required to retrieve a View instance.");
        }
        final Object androidWebkitLibraryPigeonInstanceManager = this.instanceManager.getInstance(r3.intValue());
        if (androidWebkitLibraryPigeonInstanceManager instanceof PlatformView) {
            return (PlatformView) androidWebkitLibraryPigeonInstanceManager;
        }
        if (androidWebkitLibraryPigeonInstanceManager instanceof View) {
            return new PlatformView() { // from class: io.flutter.plugins.webviewflutter.FlutterViewFactory.1
                @Override // io.flutter.plugin.platform.PlatformView
                public void dispose() {
                }

                @Override // io.flutter.plugin.platform.PlatformView
                public View getView() {
                    return (View) androidWebkitLibraryPigeonInstanceManager;
                }

                @Override // io.flutter.plugin.platform.PlatformView
                public /* synthetic */ void onInputConnectionUnlocked() {
                    PlatformView.CC.$default$onInputConnectionUnlocked(this);
                }

                @Override // io.flutter.plugin.platform.PlatformView
                public /* synthetic */ void onInputConnectionLocked() {
                    PlatformView.CC.$default$onInputConnectionLocked(this);
                }

                @Override // io.flutter.plugin.platform.PlatformView
                public /* synthetic */ void onFlutterViewDetached() {
                    PlatformView.CC.$default$onFlutterViewDetached(this);
                }

                @Override // io.flutter.plugin.platform.PlatformView
                public /* synthetic */ void onFlutterViewAttached(View view) {
                    PlatformView.CC.$default$onFlutterViewAttached(this, view);
                }
            };
        }
        StringBuilder sb = new StringBuilder("Unable to find a PlatformView or View instance: ");
        sb.append(obj);
        sb.append(", ");
        sb.append(androidWebkitLibraryPigeonInstanceManager);
        throw new IllegalStateException(sb.toString());
    }
}
