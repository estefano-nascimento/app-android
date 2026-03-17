package com.baseflow.geolocator.location;

import com.baseflow.geolocator.errors.ErrorCodes;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes9.dex */
public class FlutterLocationServiceListener implements LocationServiceListener {
    private MethodChannel.Result FlutterError;

    public FlutterLocationServiceListener(MethodChannel.Result result) {
        this.FlutterError = result;
    }

    @Override // com.baseflow.geolocator.location.LocationServiceListener
    public final void ColorUtilsCompanion(boolean z) {
        this.FlutterError.success(Boolean.valueOf(z));
    }

    @Override // com.baseflow.geolocator.location.LocationServiceListener
    public final void IsEnabledMessageCompanion(ErrorCodes errorCodes) {
        this.FlutterError.error(errorCodes.toString(), errorCodes.FlutterError(), null);
    }
}
