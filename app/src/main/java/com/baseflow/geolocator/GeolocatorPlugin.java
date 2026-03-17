package com.baseflow.geolocator;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.baseflow.geolocator.GeolocatorLocationService;
import com.baseflow.geolocator.location.GeolocationManager;
import com.baseflow.geolocator.location.LocationAccuracyManager;
import com.baseflow.geolocator.location.LocationServiceStatusReceiver;
import com.baseflow.geolocator.permission.PermissionManager;
import io.flutter.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes9.dex */
public class GeolocatorPlugin implements FlutterPlugin, ActivityAware {
    private LocationServiceHandlerImpl ColorUtilsCompanion;
    private GeolocatorLocationService FlutterError;
    private MethodCallHandlerImpl IsEnabledMessage;
    private StreamHandlerImpl ToggleMessage;
    private PluginRegistry.Registrar ToggleMessageCompanion;
    private ActivityPluginBinding WakelockPlusApi;
    private final ServiceConnection Messages_gKt = new ServiceConnection() { // from class: com.baseflow.geolocator.GeolocatorPlugin.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.d("FlutterGeolocator", "Geolocator foreground service connected");
            if (iBinder instanceof GeolocatorLocationService.LocalBinder) {
                GeolocatorPlugin.ColorUtils(GeolocatorPlugin.this, ((GeolocatorLocationService.LocalBinder) iBinder).IsEnabledMessage);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d("FlutterGeolocator", "Geolocator foreground service disconnected");
            if (GeolocatorPlugin.this.FlutterError != null) {
                GeolocatorPlugin.this.FlutterError.ColorUtils = null;
                GeolocatorPlugin.IsEnabledMessageCompanion(GeolocatorPlugin.this);
            }
        }
    };
    private final PermissionManager WakelockPlusApiCompanion = new PermissionManager();
    private final GeolocationManager ColorUtils = new GeolocationManager();
    private final LocationAccuracyManager IsEnabledMessageCompanion = new LocationAccuracyManager();

    static /* synthetic */ GeolocatorLocationService IsEnabledMessageCompanion(GeolocatorPlugin geolocatorPlugin) {
        geolocatorPlugin.FlutterError = null;
        return null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        LocationServiceStatusReceiver locationServiceStatusReceiver;
        MethodChannel methodChannel;
        MethodCallHandlerImpl methodCallHandlerImpl = new MethodCallHandlerImpl(this.WakelockPlusApiCompanion, this.ColorUtils, this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = methodCallHandlerImpl;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        if (methodCallHandlerImpl.ColorUtils != null && (methodChannel = methodCallHandlerImpl.ColorUtils) != null) {
            methodChannel.setMethodCallHandler(null);
            methodCallHandlerImpl.ColorUtils = null;
        }
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geolocator_android");
        methodCallHandlerImpl.ColorUtils = methodChannel2;
        methodChannel2.setMethodCallHandler(methodCallHandlerImpl);
        methodCallHandlerImpl.ColorUtilsCompanion = applicationContext;
        StreamHandlerImpl streamHandlerImpl = new StreamHandlerImpl(this.WakelockPlusApiCompanion);
        this.ToggleMessage = streamHandlerImpl;
        Context applicationContext2 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger2 = flutterPluginBinding.getBinaryMessenger();
        if (streamHandlerImpl.FlutterError != null && streamHandlerImpl.FlutterError != null) {
            streamHandlerImpl.IsEnabledMessageCompanion(false);
            streamHandlerImpl.FlutterError.setStreamHandler(null);
            streamHandlerImpl.FlutterError = null;
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger2, "flutter.baseflow.com/geolocator_updates_android");
        streamHandlerImpl.FlutterError = eventChannel;
        eventChannel.setStreamHandler(streamHandlerImpl);
        streamHandlerImpl.IsEnabledMessageCompanion = applicationContext2;
        LocationServiceHandlerImpl locationServiceHandlerImpl = new LocationServiceHandlerImpl();
        this.ColorUtilsCompanion = locationServiceHandlerImpl;
        locationServiceHandlerImpl.IsEnabledMessage = flutterPluginBinding.getApplicationContext();
        LocationServiceHandlerImpl locationServiceHandlerImpl2 = this.ColorUtilsCompanion;
        Context applicationContext3 = flutterPluginBinding.getApplicationContext();
        BinaryMessenger binaryMessenger3 = flutterPluginBinding.getBinaryMessenger();
        if (locationServiceHandlerImpl2.IsEnabledMessageCompanion != null && locationServiceHandlerImpl2.IsEnabledMessageCompanion != null) {
            Context context = locationServiceHandlerImpl2.IsEnabledMessage;
            if (context != null && (locationServiceStatusReceiver = locationServiceHandlerImpl2.ColorUtilsCompanion) != null) {
                context.unregisterReceiver(locationServiceStatusReceiver);
            }
            locationServiceHandlerImpl2.IsEnabledMessageCompanion.setStreamHandler(null);
            locationServiceHandlerImpl2.IsEnabledMessageCompanion = null;
        }
        EventChannel eventChannel2 = new EventChannel(binaryMessenger3, "flutter.baseflow.com/geolocator_service_updates_android");
        locationServiceHandlerImpl2.IsEnabledMessageCompanion = eventChannel2;
        eventChannel2.setStreamHandler(locationServiceHandlerImpl2);
        locationServiceHandlerImpl2.IsEnabledMessage = applicationContext3;
        Context applicationContext4 = flutterPluginBinding.getApplicationContext();
        applicationContext4.bindService(new Intent(applicationContext4, (Class<?>) GeolocatorLocationService.class), this.Messages_gKt, 1);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        LocationServiceStatusReceiver locationServiceStatusReceiver;
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        GeolocatorLocationService geolocatorLocationService = this.FlutterError;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.IsEnabledMessageCompanion--;
            int i = geolocatorLocationService.IsEnabledMessageCompanion;
        }
        applicationContext.unbindService(this.Messages_gKt);
        Log.d("FlutterGeolocator", "Disposing Geolocator services");
        MethodCallHandlerImpl methodCallHandlerImpl = this.IsEnabledMessage;
        if (methodCallHandlerImpl != null) {
            MethodChannel methodChannel = methodCallHandlerImpl.ColorUtils;
            if (methodChannel != null) {
                methodChannel.setMethodCallHandler(null);
                methodCallHandlerImpl.ColorUtils = null;
            }
            this.IsEnabledMessage.IsEnabledMessageCompanion = null;
            this.IsEnabledMessage = null;
        }
        StreamHandlerImpl streamHandlerImpl = this.ToggleMessage;
        if (streamHandlerImpl != null) {
            if (streamHandlerImpl.FlutterError != null) {
                streamHandlerImpl.IsEnabledMessageCompanion(false);
                streamHandlerImpl.FlutterError.setStreamHandler(null);
                streamHandlerImpl.FlutterError = null;
            }
            this.ToggleMessage.IsEnabledMessage = null;
            this.ToggleMessage = null;
        }
        LocationServiceHandlerImpl locationServiceHandlerImpl = this.ColorUtilsCompanion;
        if (locationServiceHandlerImpl != null) {
            locationServiceHandlerImpl.IsEnabledMessage = null;
            LocationServiceHandlerImpl locationServiceHandlerImpl2 = this.ColorUtilsCompanion;
            if (locationServiceHandlerImpl2.IsEnabledMessageCompanion != null) {
                Context context = locationServiceHandlerImpl2.IsEnabledMessage;
                if (context != null && (locationServiceStatusReceiver = locationServiceHandlerImpl2.ColorUtilsCompanion) != null) {
                    context.unregisterReceiver(locationServiceStatusReceiver);
                }
                locationServiceHandlerImpl2.IsEnabledMessageCompanion.setStreamHandler(null);
                locationServiceHandlerImpl2.IsEnabledMessageCompanion = null;
            }
            this.ColorUtilsCompanion = null;
        }
        GeolocatorLocationService geolocatorLocationService2 = this.FlutterError;
        if (geolocatorLocationService2 != null) {
            geolocatorLocationService2.ColorUtils = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Log.d("FlutterGeolocator", "Attaching Geolocator to activity");
        this.WakelockPlusApi = activityPluginBinding;
        PluginRegistry.Registrar registrar = this.ToggleMessageCompanion;
        if (registrar != null) {
            registrar.addActivityResultListener(this.ColorUtils);
            this.ToggleMessageCompanion.addRequestPermissionsResultListener(this.WakelockPlusApiCompanion);
        } else if (activityPluginBinding != null) {
            activityPluginBinding.addActivityResultListener(this.ColorUtils);
            this.WakelockPlusApi.addRequestPermissionsResultListener(this.WakelockPlusApiCompanion);
        }
        MethodCallHandlerImpl methodCallHandlerImpl = this.IsEnabledMessage;
        if (methodCallHandlerImpl != null) {
            methodCallHandlerImpl.IsEnabledMessageCompanion = activityPluginBinding.getActivity();
        }
        StreamHandlerImpl streamHandlerImpl = this.ToggleMessage;
        if (streamHandlerImpl != null) {
            Activity activity = activityPluginBinding.getActivity();
            if (activity == null && streamHandlerImpl.ColorUtils != null && streamHandlerImpl.FlutterError != null && streamHandlerImpl.FlutterError != null) {
                streamHandlerImpl.IsEnabledMessageCompanion(false);
                streamHandlerImpl.FlutterError.setStreamHandler(null);
                streamHandlerImpl.FlutterError = null;
            }
            streamHandlerImpl.ColorUtilsCompanion = activity;
        }
        GeolocatorLocationService geolocatorLocationService = this.FlutterError;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.ColorUtils = this.WakelockPlusApi.getActivity();
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        Log.d("FlutterGeolocator", "Detaching Geolocator from activity");
        ActivityPluginBinding activityPluginBinding = this.WakelockPlusApi;
        if (activityPluginBinding != null) {
            activityPluginBinding.removeActivityResultListener(this.ColorUtils);
            this.WakelockPlusApi.removeRequestPermissionsResultListener(this.WakelockPlusApiCompanion);
        }
        MethodCallHandlerImpl methodCallHandlerImpl = this.IsEnabledMessage;
        if (methodCallHandlerImpl != null) {
            methodCallHandlerImpl.IsEnabledMessageCompanion = null;
        }
        StreamHandlerImpl streamHandlerImpl = this.ToggleMessage;
        if (streamHandlerImpl != null) {
            if (streamHandlerImpl.ColorUtils != null && streamHandlerImpl.FlutterError != null && streamHandlerImpl.FlutterError != null) {
                streamHandlerImpl.IsEnabledMessageCompanion(false);
                streamHandlerImpl.FlutterError.setStreamHandler(null);
                streamHandlerImpl.FlutterError = null;
            }
            streamHandlerImpl.ColorUtilsCompanion = null;
        }
        GeolocatorLocationService geolocatorLocationService = this.FlutterError;
        if (geolocatorLocationService != null) {
            geolocatorLocationService.ColorUtils = null;
        }
        if (this.WakelockPlusApi != null) {
            this.WakelockPlusApi = null;
        }
    }

    static /* synthetic */ void ColorUtils(GeolocatorPlugin geolocatorPlugin, GeolocatorLocationService geolocatorLocationService) {
        Log.d("FlutterGeolocator", "Initializing Geolocator services");
        geolocatorPlugin.FlutterError = geolocatorLocationService;
        geolocatorLocationService.IsEnabledMessageCompanion++;
        int i = geolocatorLocationService.IsEnabledMessageCompanion;
        StreamHandlerImpl streamHandlerImpl = geolocatorPlugin.ToggleMessage;
        if (streamHandlerImpl != null) {
            streamHandlerImpl.IsEnabledMessage = geolocatorLocationService;
        }
    }
}
