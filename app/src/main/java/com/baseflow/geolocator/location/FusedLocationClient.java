package com.baseflow.geolocator.location;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.baseflow.geolocator.errors.ErrorCallback;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.location.LocationClient;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.LocationSettingsStates;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.security.SecureRandom;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
class FusedLocationClient implements LocationClient {
    private final Context ColorUtils;
    private ErrorCallback ColorUtilsCompanion;
    final LocationOptions FlutterError;
    private final FusedLocationProviderClient IsEnabledMessage;
    final int IsEnabledMessageCompanion = ColorUtilsCompanion();
    private final NmeaClient ToggleMessageCompanion;
    private PositionChangedCallback WakelockPlusApi;
    private final LocationCallback WakelockPlusApiCompanion;

    public FusedLocationClient(Context context, LocationOptions locationOptions) {
        this.ColorUtils = context;
        this.IsEnabledMessage = LocationServices.getFusedLocationProviderClient(context);
        this.FlutterError = locationOptions;
        this.ToggleMessageCompanion = new NmeaClient(context, locationOptions);
        this.WakelockPlusApiCompanion = new LocationCallback() { // from class: com.baseflow.geolocator.location.FusedLocationClient.1
            final /* synthetic */ Context ColorUtilsCompanion;

            AnonymousClass1(Context context2) {
                context = context2;
            }

            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationResult(LocationResult locationResult) {
                synchronized (this) {
                    if (FusedLocationClient.this.WakelockPlusApi == null) {
                        FusedLocationClient.this.IsEnabledMessage.removeLocationUpdates(FusedLocationClient.this.WakelockPlusApiCompanion);
                        if (FusedLocationClient.this.ColorUtilsCompanion != null) {
                            FusedLocationClient.this.ColorUtilsCompanion.ColorUtils(ErrorCodes.errorWhileAcquiringPosition);
                        }
                    } else {
                        Location lastLocation = locationResult.getLastLocation();
                        FusedLocationClient.this.ToggleMessageCompanion.FlutterError(lastLocation);
                        FusedLocationClient.this.WakelockPlusApi.IsEnabledMessage(lastLocation);
                    }
                }
            }

            @Override // com.google.android.gms.location.LocationCallback
            public void onLocationAvailability(LocationAvailability locationAvailability) {
                synchronized (this) {
                    if (!locationAvailability.isLocationAvailable() && !LocationClient.CC.IsEnabledMessageCompanion(context) && FusedLocationClient.this.ColorUtilsCompanion != null) {
                        FusedLocationClient.this.ColorUtilsCompanion.ColorUtils(ErrorCodes.locationServicesDisabled);
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: com.baseflow.geolocator.location.FusedLocationClient$1 */
    class AnonymousClass1 extends LocationCallback {
        final /* synthetic */ Context ColorUtilsCompanion;

        AnonymousClass1(Context context2) {
            context = context2;
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult) {
            synchronized (this) {
                if (FusedLocationClient.this.WakelockPlusApi == null) {
                    FusedLocationClient.this.IsEnabledMessage.removeLocationUpdates(FusedLocationClient.this.WakelockPlusApiCompanion);
                    if (FusedLocationClient.this.ColorUtilsCompanion != null) {
                        FusedLocationClient.this.ColorUtilsCompanion.ColorUtils(ErrorCodes.errorWhileAcquiringPosition);
                    }
                } else {
                    Location lastLocation = locationResult.getLastLocation();
                    FusedLocationClient.this.ToggleMessageCompanion.FlutterError(lastLocation);
                    FusedLocationClient.this.WakelockPlusApi.IsEnabledMessage(lastLocation);
                }
            }
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationAvailability(LocationAvailability locationAvailability) {
            synchronized (this) {
                if (!locationAvailability.isLocationAvailable() && !LocationClient.CC.IsEnabledMessageCompanion(context) && FusedLocationClient.this.ColorUtilsCompanion != null) {
                    FusedLocationClient.this.ColorUtilsCompanion.ColorUtils(ErrorCodes.locationServicesDisabled);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baseflow.geolocator.location.FusedLocationClient$2 */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[LocationAccuracy.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[LocationAccuracy.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[LocationAccuracy.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static int ColorUtils(LocationAccuracy locationAccuracy) {
        int i = AnonymousClass2.IsEnabledMessage[locationAccuracy.ordinal()];
        if (i == 1) {
            return 105;
        }
        if (i != 2) {
            return i != 3 ? 100 : 102;
        }
        return 104;
    }

    private int ColorUtilsCompanion() {
        int iNextInt;
        synchronized (this) {
            iNextInt = new SecureRandom().nextInt(C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        return iNextInt;
    }

    final void ColorUtils(LocationOptions locationOptions) {
        LocationRequest locationRequestIsEnabledMessageCompanion = IsEnabledMessageCompanion(locationOptions);
        this.ToggleMessageCompanion.IsEnabledMessage();
        this.IsEnabledMessage.requestLocationUpdates(locationRequestIsEnabledMessageCompanion, this.WakelockPlusApiCompanion, Looper.getMainLooper());
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void ColorUtils(final LocationServiceListener locationServiceListener) {
        LocationServices.getSettingsClient(this.ColorUtils).checkLocationSettings(new LocationSettingsRequest.Builder().build()).addOnCompleteListener(new OnCompleteListener() { // from class: com.baseflow.geolocator.location.FusedLocationClient$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                FusedLocationClient.IsEnabledMessageCompanion(locationServiceListener, task);
            }
        });
    }

    static /* synthetic */ void IsEnabledMessageCompanion(LocationServiceListener locationServiceListener, Task task) {
        if (!task.isSuccessful()) {
            locationServiceListener.IsEnabledMessageCompanion(ErrorCodes.locationServicesDisabled);
        }
        LocationSettingsResponse locationSettingsResponse = (LocationSettingsResponse) task.getResult();
        if (locationSettingsResponse != null) {
            LocationSettingsStates locationSettingsStates = locationSettingsResponse.getLocationSettingsStates();
            locationServiceListener.ColorUtilsCompanion((locationSettingsStates != null && locationSettingsStates.isGpsUsable()) || (locationSettingsStates != null && locationSettingsStates.isNetworkLocationUsable()));
        } else {
            locationServiceListener.IsEnabledMessageCompanion(ErrorCodes.locationServicesDisabled);
        }
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void IsEnabledMessageCompanion(final PositionChangedCallback positionChangedCallback, final ErrorCallback errorCallback) {
        Task<Location> lastLocation = this.IsEnabledMessage.getLastLocation();
        Objects.requireNonNull(positionChangedCallback);
        lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.baseflow.geolocator.location.FusedLocationClient$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                positionChangedCallback.IsEnabledMessage((Location) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.baseflow.geolocator.location.FusedLocationClient$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                FusedLocationClient.FlutterError(errorCallback);
            }
        });
    }

    static /* synthetic */ void FlutterError(ErrorCallback errorCallback) {
        if (errorCallback != null) {
            errorCallback.ColorUtils(ErrorCodes.errorWhileAcquiringPosition);
        }
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final boolean IsEnabledMessageCompanion(int i, int i2) {
        if (i == this.IsEnabledMessageCompanion) {
            if (i2 == -1) {
                LocationOptions locationOptions = this.FlutterError;
                if (locationOptions == null || this.WakelockPlusApi == null || this.ColorUtilsCompanion == null) {
                    return false;
                }
                ColorUtils(locationOptions);
                return true;
            }
            ErrorCallback errorCallback = this.ColorUtilsCompanion;
            if (errorCallback != null) {
                errorCallback.ColorUtils(ErrorCodes.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void ColorUtils(final Activity activity, PositionChangedCallback positionChangedCallback, final ErrorCallback errorCallback) {
        this.WakelockPlusApi = positionChangedCallback;
        this.ColorUtilsCompanion = errorCallback;
        LocationRequest locationRequestIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(locationRequestIsEnabledMessageCompanion);
        LocationServices.getSettingsClient(this.ColorUtils).checkLocationSettings(builder.build()).addOnSuccessListener(new OnSuccessListener() { // from class: com.baseflow.geolocator.location.FusedLocationClient$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FusedLocationClient fusedLocationClient = this.ColorUtils;
                fusedLocationClient.ColorUtils(fusedLocationClient.FlutterError);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.baseflow.geolocator.location.FusedLocationClient$$ExternalSyntheticLambda3
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                FusedLocationClient fusedLocationClient = this.ColorUtilsCompanion;
                Activity activity2 = activity;
                ErrorCallback errorCallback2 = errorCallback;
                if (exc instanceof ResolvableApiException) {
                    if (activity2 == null) {
                        errorCallback2.ColorUtils(ErrorCodes.locationServicesDisabled);
                        return;
                    }
                    ResolvableApiException resolvableApiException = (ResolvableApiException) exc;
                    if (resolvableApiException.getStatusCode() != 6) {
                        errorCallback2.ColorUtils(ErrorCodes.locationServicesDisabled);
                        return;
                    } else {
                        try {
                            resolvableApiException.startResolutionForResult(activity2, fusedLocationClient.IsEnabledMessageCompanion);
                            return;
                        } catch (IntentSender.SendIntentException unused) {
                        }
                    }
                } else if (((ApiException) exc).getStatusCode() == 8502) {
                    fusedLocationClient.ColorUtils(fusedLocationClient.FlutterError);
                    return;
                }
                errorCallback2.ColorUtils(ErrorCodes.locationServicesDisabled);
            }
        });
    }

    @Override // com.baseflow.geolocator.location.LocationClient
    public final void FlutterError() {
        this.ToggleMessageCompanion.IsEnabledMessageCompanion();
        this.IsEnabledMessage.removeLocationUpdates(this.WakelockPlusApiCompanion);
    }

    private static LocationRequest IsEnabledMessageCompanion(LocationOptions locationOptions) {
        if (Build.VERSION.SDK_INT >= 33) {
            LocationRequest.Builder builder = new LocationRequest.Builder(0L);
            if (locationOptions != null) {
                builder.setPriority(ColorUtils(locationOptions.FlutterError));
                builder.setIntervalMillis(locationOptions.ColorUtilsCompanion);
                builder.setMinUpdateIntervalMillis(locationOptions.ColorUtilsCompanion);
                builder.setMinUpdateDistanceMeters(locationOptions.ColorUtils);
            }
            return builder.build();
        }
        LocationRequest locationRequestCreate = LocationRequest.create();
        if (locationOptions != null) {
            locationRequestCreate.setPriority(ColorUtils(locationOptions.FlutterError));
            locationRequestCreate.setInterval(locationOptions.ColorUtilsCompanion);
            locationRequestCreate.setFastestInterval(locationOptions.ColorUtilsCompanion / 2);
            locationRequestCreate.setSmallestDisplacement(locationOptions.ColorUtils);
        }
        return locationRequestCreate;
    }
}
