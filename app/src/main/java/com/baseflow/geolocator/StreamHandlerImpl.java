package com.baseflow.geolocator;

import android.app.Activity;
import android.app.NotificationChannel;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.util.Util$$ExternalSyntheticApiModelOutline0;
import androidx.view.ComponentDialog$$ExternalSyntheticApiModelOutline0;
import com.baseflow.geolocator.errors.ErrorCallback;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.errors.PermissionUndefinedException;
import com.baseflow.geolocator.location.BackgroundNotification;
import com.baseflow.geolocator.location.ForegroundNotificationOptions;
import com.baseflow.geolocator.location.GeolocationManager;
import com.baseflow.geolocator.location.LocationClient;
import com.baseflow.geolocator.location.LocationMapper;
import com.baseflow.geolocator.location.LocationOptions;
import com.baseflow.geolocator.location.PositionChangedCallback;
import com.baseflow.geolocator.permission.LocationPermission;
import com.baseflow.geolocator.permission.PermissionManager;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class StreamHandlerImpl implements EventChannel.StreamHandler {
    LocationClient ColorUtils;
    Activity ColorUtilsCompanion;
    EventChannel FlutterError;
    GeolocatorLocationService IsEnabledMessage;
    Context IsEnabledMessageCompanion;
    private GeolocationManager Messages_gKt = new GeolocationManager();
    private final PermissionManager ToggleMessage;

    public StreamHandlerImpl(PermissionManager permissionManager) {
        this.ToggleMessage = permissionManager;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        IsEnabledMessageCompanion(true);
    }

    final void IsEnabledMessageCompanion(boolean z) {
        GeolocationManager geolocationManager;
        GeolocatorLocationService geolocatorLocationService = this.IsEnabledMessage;
        if (geolocatorLocationService != null && (!z ? geolocatorLocationService.IsEnabledMessageCompanion == 0 : geolocatorLocationService.WakelockPlusApiCompanion == 1)) {
            this.IsEnabledMessage.FlutterError();
            this.IsEnabledMessage.ColorUtilsCompanion();
        }
        LocationClient locationClient = this.ColorUtils;
        if (locationClient == null || (geolocationManager = this.Messages_gKt) == null) {
            return;
        }
        geolocationManager.FlutterError.remove(locationClient);
        locationClient.FlutterError();
        this.ColorUtils = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, final EventChannel.EventSink eventSink) {
        try {
            LocationPermission locationPermissionIsEnabledMessageCompanion = PermissionManager.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
            if (locationPermissionIsEnabledMessageCompanion != LocationPermission.whileInUse && locationPermissionIsEnabledMessageCompanion != LocationPermission.always) {
                eventSink.error(ErrorCodes.permissionDenied.toString(), ErrorCodes.permissionDenied.FlutterError(), null);
                return;
            }
            if (this.IsEnabledMessage == null) {
                return;
            }
            Map map = (Map) obj;
            boolean zBooleanValue = (map == null || map.get("forceLocationManager") == null) ? false : ((Boolean) map.get("forceLocationManager")).booleanValue();
            LocationOptions locationOptionsColorUtilsCompanion = LocationOptions.ColorUtilsCompanion(map);
            ForegroundNotificationOptions foregroundNotificationOptionsFlutterError = map != null ? ForegroundNotificationOptions.FlutterError((Map) map.get("foregroundNotificationConfig")) : null;
            if (foregroundNotificationOptionsFlutterError != null) {
                GeolocatorLocationService geolocatorLocationService = this.IsEnabledMessage;
                geolocatorLocationService.WakelockPlusApiCompanion++;
                if (geolocatorLocationService.FlutterError != null) {
                    LocationClient locationClientFlutterError = GeolocationManager.FlutterError(geolocatorLocationService.getApplicationContext(), Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue)), locationOptionsColorUtilsCompanion);
                    geolocatorLocationService.ToggleMessageCompanion = locationClientFlutterError;
                    GeolocationManager geolocationManager = geolocatorLocationService.FlutterError;
                    Activity activity = geolocatorLocationService.ColorUtils;
                    PositionChangedCallback positionChangedCallback = new PositionChangedCallback() { // from class: com.baseflow.geolocator.GeolocatorLocationService$$ExternalSyntheticLambda1
                        @Override // com.baseflow.geolocator.location.PositionChangedCallback
                        public final void IsEnabledMessage(Location location) {
                            GeolocatorLocationService.IsEnabledMessageCompanion(eventSink, location);
                        }
                    };
                    ErrorCallback errorCallback = new ErrorCallback() { // from class: com.baseflow.geolocator.GeolocatorLocationService$$ExternalSyntheticLambda2
                        @Override // com.baseflow.geolocator.errors.ErrorCallback
                        public final void ColorUtils(ErrorCodes errorCodes) {
                            GeolocatorLocationService.FlutterError(eventSink, errorCodes);
                        }
                    };
                    geolocationManager.FlutterError.add(locationClientFlutterError);
                    locationClientFlutterError.ColorUtils(activity, positionChangedCallback, errorCallback);
                }
                GeolocatorLocationService geolocatorLocationService2 = this.IsEnabledMessage;
                if (geolocatorLocationService2.IsEnabledMessage != null) {
                    BackgroundNotification backgroundNotification = geolocatorLocationService2.IsEnabledMessage;
                    if (backgroundNotification != null) {
                        backgroundNotification.IsEnabledMessageCompanion(foregroundNotificationOptionsFlutterError, geolocatorLocationService2.ColorUtilsCompanion);
                        geolocatorLocationService2.IsEnabledMessageCompanion(foregroundNotificationOptionsFlutterError);
                    }
                } else {
                    BackgroundNotification backgroundNotification2 = new BackgroundNotification(geolocatorLocationService2.getApplicationContext(), "geolocator_channel_01", 75415, foregroundNotificationOptionsFlutterError);
                    geolocatorLocationService2.IsEnabledMessage = backgroundNotification2;
                    if (Build.VERSION.SDK_INT >= 26) {
                        NotificationManagerCompat notificationManagerCompatFlutterError = NotificationManagerCompat.FlutterError(backgroundNotification2.ColorUtilsCompanion);
                        Util$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion();
                        NotificationChannel notificationChannelAp_ = ComponentDialog$$ExternalSyntheticApiModelOutline0.ap_(backgroundNotification2.IsEnabledMessageCompanion, "Background Location", 0);
                        notificationChannelAp_.setLockscreenVisibility(0);
                        notificationManagerCompatFlutterError.ie_(notificationChannelAp_);
                    }
                    geolocatorLocationService2.startForeground(75415, geolocatorLocationService2.IsEnabledMessage.ColorUtils.FlutterError());
                    geolocatorLocationService2.ColorUtilsCompanion = true;
                }
                geolocatorLocationService2.IsEnabledMessageCompanion(foregroundNotificationOptionsFlutterError);
                return;
            }
            LocationClient locationClientFlutterError2 = GeolocationManager.FlutterError(this.IsEnabledMessageCompanion, Boolean.TRUE.equals(Boolean.valueOf(zBooleanValue)), locationOptionsColorUtilsCompanion);
            this.ColorUtils = locationClientFlutterError2;
            GeolocationManager geolocationManager2 = this.Messages_gKt;
            Activity activity2 = this.ColorUtilsCompanion;
            PositionChangedCallback positionChangedCallback2 = new PositionChangedCallback() { // from class: com.baseflow.geolocator.StreamHandlerImpl$$ExternalSyntheticLambda0
                @Override // com.baseflow.geolocator.location.PositionChangedCallback
                public final void IsEnabledMessage(Location location) {
                    eventSink.success(LocationMapper.ColorUtils(location));
                }
            };
            ErrorCallback errorCallback2 = new ErrorCallback() { // from class: com.baseflow.geolocator.StreamHandlerImpl$$ExternalSyntheticLambda1
                @Override // com.baseflow.geolocator.errors.ErrorCallback
                public final void ColorUtils(ErrorCodes errorCodes) {
                    eventSink.error(errorCodes.toString(), errorCodes.FlutterError(), null);
                }
            };
            geolocationManager2.FlutterError.add(locationClientFlutterError2);
            locationClientFlutterError2.ColorUtils(activity2, positionChangedCallback2, errorCallback2);
        } catch (PermissionUndefinedException unused) {
            eventSink.error(ErrorCodes.permissionDefinitionsNotFound.toString(), ErrorCodes.permissionDefinitionsNotFound.FlutterError(), null);
        }
    }
}
