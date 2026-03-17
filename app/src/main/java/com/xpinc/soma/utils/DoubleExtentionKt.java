package com.xpinc.soma.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u001c\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u001a(\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u000b*\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u0001\u001a\u0019\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"isInt", "", "", "truncateValue", "decimal", "", "roundingMode", "Ljava/math/RoundingMode;", "roundedValue", "unitValue", "toMultipleOf", "Lkotlin/Pair;", "multiple", "rounded", "biggerThan", "value", "(Ljava/lang/Double;D)Z", "DEFAULT_DECIMAL", "core_ricoRelease"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DoubleExtentionKt {
    public static final boolean IsEnabledMessageCompanion(double d) {
        return d % 1.0d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double IsEnabledMessage(double d, int i, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(roundingMode, "");
        try {
            return new BigDecimal(d).setScale(i, roundingMode).doubleValue();
        } catch (Exception unused) {
            return d;
        }
    }

    public static final Pair<Boolean, Double> ColorUtilsCompanion(double d, double d2) {
        boolean z = d % d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (!z) {
            d = Math.floor(d / d2) * d2;
        }
        if (d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = d;
        }
        return new Pair<>(Boolean.valueOf(z), Double.valueOf(d2));
    }

    public static final boolean FlutterError(Double d) {
        return d != null && d.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static /* synthetic */ double ColorUtils(double d, double d2) {
        return (d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? d : IsEnabledMessage(d / d2, 2, RoundingMode.HALF_UP);
    }
}
