package io.flutter.plugins.googlemaps;

import android.content.Context;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapsSdkInitializedCallback;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes10.dex */
final class GoogleMapInitializer implements OnMapsSdkInitializedCallback, MethodChannel.MethodCallHandler {
    private static MethodChannel.Result initializationResult;
    private final Context context;
    private final MethodChannel methodChannel;
    private boolean rendererInitialized = false;

    GoogleMapInitializer(Context context, BinaryMessenger binaryMessenger) {
        this.context = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.flutter.dev/google_maps_android_initializer");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("initializer#preferRenderer")) {
            initializeWithPreferredRenderer((String) methodCall.argument("value"), result);
        } else {
            result.notImplemented();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void initializeWithPreferredRenderer(java.lang.String r5, io.flutter.plugin.common.MethodChannel.Result r6) {
        /*
            r4 = this;
            boolean r0 = r4.rendererInitialized
            r1 = 0
            if (r0 != 0) goto L65
            io.flutter.plugin.common.MethodChannel$Result r0 = io.flutter.plugins.googlemaps.GoogleMapInitializer.initializationResult
            if (r0 != 0) goto L65
            io.flutter.plugins.googlemaps.GoogleMapInitializer.initializationResult = r6
            r5.hashCode()
            int r6 = r5.hashCode()
            r0 = -1109880953(0xffffffffbdd88f87, float:-0.10574251)
            r2 = 2
            r3 = 1
            if (r6 == r0) goto L38
            r0 = -1106578487(0xffffffffbe0af3c9, float:-0.13569559)
            if (r6 == r0) goto L2e
            r0 = 1544803905(0x5c13d641, float:1.6644958E17)
            if (r6 == r0) goto L24
            goto L42
        L24:
            java.lang.String r6 = "default"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L42
            r5 = r2
            goto L43
        L2e:
            java.lang.String r6 = "legacy"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L42
            r5 = r3
            goto L43
        L38:
            java.lang.String r6 = "latest"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L42
            r5 = 0
            goto L43
        L42:
            r5 = -1
        L43:
            if (r5 == 0) goto L5f
            if (r5 == r3) goto L59
            if (r5 == r2) goto L55
            io.flutter.plugin.common.MethodChannel$Result r5 = io.flutter.plugins.googlemaps.GoogleMapInitializer.initializationResult
            java.lang.String r6 = "Invalid renderer type"
            java.lang.String r0 = "Renderer initialization called with invalid renderer type"
            r5.error(r6, r0, r1)
            io.flutter.plugins.googlemaps.GoogleMapInitializer.initializationResult = r1
            return
        L55:
            r4.initializeWithRendererRequest(r1)
            return
        L59:
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.Renderer.LEGACY
            r4.initializeWithRendererRequest(r5)
            return
        L5f:
            com.google.android.gms.maps.MapsInitializer$Renderer r5 = com.google.android.gms.maps.MapsInitializer.Renderer.LATEST
            r4.initializeWithRendererRequest(r5)
            return
        L65:
            java.lang.String r5 = "Renderer already initialized"
            java.lang.String r0 = "Renderer initialization called multiple times"
            r6.error(r5, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.GoogleMapInitializer.initializeWithPreferredRenderer(java.lang.String, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    public final void initializeWithRendererRequest(MapsInitializer.Renderer renderer) {
        MapsInitializer.initialize(this.context, renderer, this);
    }

    /* JADX INFO: renamed from: io.flutter.plugins.googlemaps.GoogleMapInitializer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer;

        static {
            int[] iArr = new int[MapsInitializer.Renderer.values().length];
            $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer = iArr;
            try {
                iArr[MapsInitializer.Renderer.LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[MapsInitializer.Renderer.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.google.android.gms.maps.OnMapsSdkInitializedCallback
    public final void onMapsSdkInitialized(MapsInitializer.Renderer renderer) {
        this.rendererInitialized = true;
        if (initializationResult != null) {
            int i = AnonymousClass1.$SwitchMap$com$google$android$gms$maps$MapsInitializer$Renderer[renderer.ordinal()];
            if (i == 1) {
                initializationResult.success("latest");
            } else if (i == 2) {
                initializationResult.success("legacy");
            } else {
                initializationResult.error("Unknown renderer type", "Initialized with unknown renderer type", null);
            }
            initializationResult = null;
        }
    }
}
