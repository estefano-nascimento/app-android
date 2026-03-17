package br.com.xp.notificationcenter.network;

import br.com.xp.notificationcenter.domain.model.AppName;
import br.com.xp.notificationcenter.domain.model.BuildType;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.KotlinJsonAdapterFactory;
import com.squareup.moshi.Moshi;
import com.xpinc.soma.progress.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lbr/com/xp/notificationcenter/network/Environment;", "", "baseUrl", "", "subscriptionKey", "appName", "Lbr/com/xp/notificationcenter/domain/model/AppName;", "buildType", "Lbr/com/xp/notificationcenter/domain/model/BuildType;", "customInterceptors", "", "Lokhttp3/Interceptor;", "requestMoshi", "Lcom/squareup/moshi/Moshi;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/AppName;Lbr/com/xp/notificationcenter/domain/model/BuildType;Ljava/util/List;Lcom/squareup/moshi/Moshi;)V", "getBaseUrl", "()Ljava/lang/String;", "getSubscriptionKey", "getAppName", "()Lbr/com/xp/notificationcenter/domain/model/AppName;", "getBuildType", "()Lbr/com/xp/notificationcenter/domain/model/BuildType;", "getCustomInterceptors", "()Ljava/util/List;", "getRequestMoshi", "()Lcom/squareup/moshi/Moshi;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "notificationcenter_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Environment {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private final Moshi ColorUtils;
    private final AppName ColorUtilsCompanion;
    private final String FlutterError;
    private final BuildType IsEnabledMessage;
    private final List<Interceptor> IsEnabledMessageCompanion;
    private final String ToggleMessageCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = ~(i7 | i8 | i5);
        int i10 = ~((~i5) | i8 | i2);
        int i11 = i9 | i10;
        int i12 = ~(i8 | i2);
        int i13 = (~(i5 | i7)) | (~(i7 | i3)) | i10;
        int i14 = i2 + i3 + i6 + (1787548100 * i4) + (1101416392 * i);
        int i15 = i14 * i14;
        int i16 = (((-61410478) * i2) - 623378432) + (561581232 * i3) + (i11 * (-311495855)) + ((-311495855) * i12) + (311495855 * i13) + (250085376 * i6) + ((-778043392) * i4) + ((-46137344) * i) + (324403200 * i15);
        int i17 = (i2 * (-930662234)) + 656878810 + (i3 * (-930660720)) + (i11 * (-757)) + (i12 * (-757)) + (i13 * 757) + (i6 * (-930661477)) + (i4 * 2052861356) + (i * 749768216) + (i15 * (-2028863488));
        return i16 + ((i17 * i17) * (-1850081280)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Environment(String str, String str2, AppName appName, BuildType buildType, List<? extends Interceptor> list, Moshi moshi) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(appName, "");
        Intrinsics.checkNotNullParameter(buildType, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        this.FlutterError = str;
        this.ToggleMessageCompanion = str2;
        this.ColorUtilsCompanion = appName;
        this.IsEnabledMessage = buildType;
        this.IsEnabledMessageCompanion = list;
        this.ColorUtils = moshi;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Environment(String str, String str2, AppName appName, BuildType buildType, List list, Moshi moshi, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            int i2 = WakelockPlusApi + 47;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                CollectionsKt.emptyList();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        if ((i & 32) != 0) {
            moshi = new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build();
            int i3 = WakelockPlusApi + 67;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
        }
        this(str, str2, appName, buildType, list2, moshi);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Environment environment = (Environment) objArr[0];
        int i = 2 % 2;
        String str = environment.FlutterError;
        String str2 = environment.ToggleMessageCompanion;
        AppName appName = environment.ColorUtilsCompanion;
        BuildType buildType = environment.IsEnabledMessage;
        List<Interceptor> list = environment.IsEnabledMessageCompanion;
        Moshi moshi = environment.ColorUtils;
        StringBuilder sb = new StringBuilder("Environment(baseUrl=");
        sb.append(str);
        sb.append(", subscriptionKey=");
        sb.append(str2);
        sb.append(", appName=");
        sb.append(appName);
        sb.append(", buildType=");
        sb.append(buildType);
        sb.append(", customInterceptors=");
        sb.append(list);
        sb.append(", requestMoshi=");
        sb.append(moshi);
        sb.append(")");
        String string = sb.toString();
        int i2 = Messages_gKt + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Environment environment = (Environment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        Moshi moshi = environment.ColorUtils;
        int i5 = i3 + 89;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return moshi;
    }

    public final String toString() {
        Object[] objArr = {this};
        return (String) ColorUtilsCompanion(R.ColorUtilsCompanion(), 1633165635, -1633165634, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), objArr, R.ColorUtilsCompanion());
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.FlutterError.hashCode() * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
        int i4 = WakelockPlusApi + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ToggleMessageCompanion;
        int i4 = i3 + 107;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Moshi IsEnabledMessageCompanion() {
        Object[] objArr = {this};
        return (Moshi) ColorUtilsCompanion(R.ColorUtilsCompanion(), -716574318, 716574318, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), objArr, R.ColorUtilsCompanion());
    }

    public final List<Interceptor> FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 105;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<Interceptor> list = this.IsEnabledMessageCompanion;
        int i4 = i2 + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final BuildType IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        BuildType buildType = this.IsEnabledMessage;
        int i5 = i2 + 87;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return buildType;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final AppName ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AppName appName = this.ColorUtilsCompanion;
        int i4 = i3 + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return appName;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = Messages_gKt + 61;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 0;
            }
            return true;
        }
        if (!(other instanceof Environment)) {
            int i4 = WakelockPlusApi + 7;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        Environment environment = (Environment) other;
        if (!Intrinsics.areEqual(this.FlutterError, environment.FlutterError)) {
            int i6 = WakelockPlusApi + 71;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ToggleMessageCompanion, environment.ToggleMessageCompanion) || this.ColorUtilsCompanion != environment.ColorUtilsCompanion || this.IsEnabledMessage != environment.IsEnabledMessage || (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, environment.IsEnabledMessageCompanion))) {
            return false;
        }
        if (Intrinsics.areEqual(this.ColorUtils, environment.ColorUtils)) {
            return true;
        }
        int i8 = WakelockPlusApi + 119;
        Messages_gKt = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    private static Environment IsEnabledMessageCompanion(String str, String str2, AppName appName, BuildType buildType, List<? extends Interceptor> list, Moshi moshi) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(appName, "");
        Intrinsics.checkNotNullParameter(buildType, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(moshi, "");
        Environment environment = new Environment(str, str2, appName, buildType, list, moshi);
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return environment;
    }

    public static /* synthetic */ Environment copy$default(Environment environment, String str, String str2, AppName appName, BuildType buildType, List list, Moshi moshi, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 63;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i4 + 101;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = environment.FlutterError;
                obj2.hashCode();
                throw null;
            }
            str = environment.FlutterError;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 83;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
            str2 = environment.ToggleMessageCompanion;
        }
        if ((i & 4) != 0) {
            appName = environment.ColorUtilsCompanion;
        }
        if ((i & 8) != 0) {
            buildType = environment.IsEnabledMessage;
        }
        if ((i & 16) != 0) {
            list = environment.IsEnabledMessageCompanion;
        }
        if ((i & 32) != 0) {
            moshi = environment.ColorUtils;
        }
        Environment environmentIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2, appName, buildType, list, moshi);
        int i9 = WakelockPlusApi + 117;
        Messages_gKt = i9 % 128;
        if (i9 % 2 == 0) {
            return environmentIsEnabledMessageCompanion;
        }
        obj2.hashCode();
        throw null;
    }
}
