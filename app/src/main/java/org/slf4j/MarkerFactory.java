package org.slf4j;

import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMarkerBinder;

/* JADX INFO: loaded from: classes11.dex */
public class MarkerFactory {
    static IMarkerFactory IsEnabledMessage;

    private MarkerFactory() {
    }

    private static IMarkerFactory ColorUtilsCompanion() throws NoClassDefFoundError {
        try {
            return StaticMarkerBinder.IsEnabledMessage().ColorUtilsCompanion;
        } catch (NoSuchMethodError unused) {
            return StaticMarkerBinder.IsEnabledMessageCompanion.ColorUtilsCompanion;
        }
    }

    static {
        try {
            IsEnabledMessage = ColorUtilsCompanion();
        } catch (Exception e) {
            Util.FlutterError("Unexpected failure while binding MarkerFactory", e);
        } catch (NoClassDefFoundError unused) {
            IsEnabledMessage = new BasicMarkerFactory();
        }
    }
}
