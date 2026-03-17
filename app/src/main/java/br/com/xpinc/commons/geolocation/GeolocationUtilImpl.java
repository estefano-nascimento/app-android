package br.com.xpinc.commons.geolocation;

import android.content.Context;
import android.location.Location;
import androidx.core.app.ActivityCompat;
import br.com.xpinc.commons.geolocation.model.GeolocationReport;
import br.com.xpinc.finance.loading.domain.usecase.NavigationUseCase$$ExternalSyntheticLambda6;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ*\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0003\u001a\u0015\u0012\u000b\u0012\t\u0018\u00010\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010"}, d2 = {"Lbr/com/xpinc/commons/geolocation/GeolocationUtilImpl;", "Lbr/com/xpinc/commons/geolocation/GeolocationUtil;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "Lkotlin/Function1;", "Lbr/com/xpinc/commons/geolocation/model/GeolocationReport;", "Lkotlin/ParameterName;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeolocationUtilImpl implements GeolocationUtil {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i6) | i4);
        int i8 = (~((~i4) | (~i5))) | i7;
        int i9 = i4 | i5;
        int i10 = i4 + i5 + i + ((-39394691) * i3) + ((-2104995841) * i2);
        int i11 = i10 * i10;
        int i12 = (i4 * (-1880913482)) + 198443008 + ((-1880913482) * i5) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i) + ((-1529085952) * i3) + ((-319553536) * i2) + ((-289079296) * i11);
        int i13 = ((i4 * 1773844906) - 1404835566) + (i5 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i * 1773845519) + (i3 * 1055723859) + (i2 * 1996616689) + (i11 * (-1450508288));
        return i12 + ((i13 * i13) * (-778371072)) != 1 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public GeolocationUtilImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = context;
    }

    private boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ActivityCompat.checkSelfPermission(this.ColorUtils, "android.permission.ACCESS_COARSE_LOCATION");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (ActivityCompat.checkSelfPermission(this.ColorUtils, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            return false;
        }
        int i3 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return true;
    }

    private boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (ActivityCompat.checkSelfPermission(this.ColorUtils, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return false;
        }
        int i4 = IsEnabledMessage + 29;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 81;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // br.com.xpinc.commons.geolocation.GeolocationUtil
    public final void IsEnabledMessage(final Function1<? super GeolocationReport, Unit> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!ColorUtilsCompanion()) {
            int i4 = IsEnabledMessage + 59;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!IsEnabledMessageCompanion()) {
                p0.invoke(null);
                int i6 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return;
            }
        }
        Task<Location> lastLocation = LocationServices.getFusedLocationProviderClient(this.ColorUtils).getLastLocation();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.commons.geolocation.GeolocationUtilImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 3;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Function1 function12 = p0;
                Location location = (Location) obj;
                if (i10 != 0) {
                    return GeolocationUtilImpl.IsEnabledMessageCompanion(function12, location);
                }
                GeolocationUtilImpl.IsEnabledMessageCompanion(function12, location);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Intrinsics.checkNotNull(lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: br.com.xpinc.commons.geolocation.GeolocationUtilImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 101;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                GeolocationUtilImpl.IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{function1, obj}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -664130964, 664130964, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                int i11 = IsEnabledMessage + 7;
                ColorUtils = i11 % 128;
                if (i11 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: br.com.xpinc.commons.geolocation.GeolocationUtilImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 43;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                GeolocationUtilImpl.FlutterError(p0, exc);
                int i11 = ColorUtilsCompanion + 3;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: br.com.xpinc.commons.geolocation.GeolocationUtilImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i9 % 128;
                if (i9 % 2 != 0) {
                    GeolocationUtilImpl.IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{p0}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 925060956, -925060955, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                } else {
                    GeolocationUtilImpl.IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{p0}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 925060956, -925060955, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError());
                    int i10 = 7 / 0;
                }
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(kotlin.jvm.functions.Function1 r3, android.location.Location r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.geolocation.GeolocationUtilImpl.ColorUtilsCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.commons.geolocation.GeolocationUtilImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r1 = 95
            int r1 = r1 / 0
            if (r4 == 0) goto L24
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            if (r4 == 0) goto L24
        L1f:
            br.com.xpinc.commons.geolocation.model.GeolocationReport r4 = br.com.xpinc.commons.geolocation.model.GeolocationReportKt.FlutterError(r4)
            goto L2e
        L24:
            int r4 = br.com.xpinc.commons.geolocation.GeolocationUtilImpl.ColorUtilsCompanion
            int r4 = r4 + 97
            int r1 = r4 % 128
            br.com.xpinc.commons.geolocation.GeolocationUtilImpl.IsEnabledMessage = r1
            int r4 = r4 % r0
            r4 = 0
        L2e:
            r3.invoke(r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.geolocation.GeolocationUtilImpl.IsEnabledMessage(kotlin.jvm.functions.Function1, android.location.Location):kotlin.Unit");
    }

    private static final void ColorUtils(Function1 function1, Exception exc) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(exc, "");
            function1.invoke(null);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(exc, "");
            function1.invoke(null);
            throw null;
        }
    }

    private static final void FlutterError(Function1 function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(null);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(null);
        int i3 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1);
        int i4 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Function1 function1, Location location) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(function1, location);
        }
        IsEnabledMessage(function1, location);
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Exception exc) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, exc);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1) {
        int iFlutterError = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{function1}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), 925060956, -925060955, iFlutterError);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int iFlutterError = NavigationUseCase$$ExternalSyntheticLambda6.FlutterError();
        IsEnabledMessage(NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), new Object[]{function1, obj}, NavigationUseCase$$ExternalSyntheticLambda6.FlutterError(), -664130964, 664130964, iFlutterError);
    }
}
