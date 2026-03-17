package br.com.xpinc.mobile.commons.network.interceptor;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor;
import br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUnauthorizedInterceptor;", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "p1", "Landroid/content/Context;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;Landroid/content/Context;)V", "Lokhttp3/Interceptor$Chain;", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "ColorUtilsCompanion", "()Z", "FlutterError", "", "ColorUtils", "(Lokhttp3/Response;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xpinc/mobile/commons/network/interceptor/unauthorized/UnauthorizedMutex;", "IsEnabledMessage", "Landroid/content/Context;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsUnauthorizedInterceptor implements Interceptor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UnauthorizedMutex IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RemoteConfig FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    @Inject
    public CommonsUnauthorizedInterceptor(RemoteConfig remoteConfig, UnauthorizedMutex unauthorizedMutex, Context context) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(unauthorizedMutex, "");
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = remoteConfig;
        this.IsEnabledMessage = unauthorizedMutex;
        this.ColorUtilsCompanion = context;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain p0) throws IOException {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!ColorUtilsCompanion()) {
            Response responseProceed = p0.proceed(p0.request());
            Intrinsics.checkNotNull(responseProceed);
            return responseProceed;
        }
        int i4 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return FlutterError(p0);
    }

    private final boolean ColorUtilsCompanion() {
        Object objValueOf;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.FlutterError;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objValueOf = null;
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("unauthorized_logout_native_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("unauthorized_logout_native_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i2 = ToggleMessageCompanion + 107;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    remoteConfig.IsEnabledMessageCompanion().getString("unauthorized_logout_native_enabled");
                    objValueOf.hashCode();
                    throw null;
                }
                remoteConfig.IsEnabledMessageCompanion().getString("unauthorized_logout_native_enabled");
                int i3 = ToggleMessageCompanion + 13;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("unauthorized_logout_native_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objValueOf = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                }
            }
        } else {
            objValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("unauthorized_logout_native_enabled"));
        }
        return Intrinsics.areEqual(objValueOf, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final okhttp3.Response FlutterError(okhttp3.Interceptor.Chain r6) throws java.io.IOException {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.WakelockPlusApiCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L8b
            br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex r1 = r5.IsEnabledMessage
            boolean r1 = r1.ColorUtilsCompanion()
            if (r1 == 0) goto L6d
            okhttp3.Response$Builder r1 = new okhttp3.Response$Builder
            r1.<init>()
            okhttp3.Request r3 = r6.request()
            okhttp3.Response$Builder r1 = r1.request(r3)
            r3 = 401(0x191, float:5.62E-43)
            okhttp3.Response$Builder r1 = r1.code(r3)
            java.lang.String r3 = "Cannot execute the request, client is blocked."
            okhttp3.Response$Builder r1 = r1.message(r3)
            okhttp3.Connection r6 = r6.connection()
            if (r6 == 0) goto L4c
            int r3 = br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.WakelockPlusApiCompanion
            int r3 = r3 + 125
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L48
            okhttp3.Protocol r6 = r6.protocol()
            if (r6 != 0) goto L4e
            goto L4c
        L48:
            r6.protocol()
            throw r2
        L4c:
            okhttp3.Protocol r6 = okhttp3.Protocol.HTTP_1_1
        L4e:
            okhttp3.Response$Builder r6 = r1.protocol(r6)
            java.lang.String r1 = ""
            okhttp3.ResponseBody r2 = okhttp3.ResponseBody.create(r2, r1)
            okhttp3.Response$Builder r6 = r6.body(r2)
            okhttp3.Response r6 = r6.build()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            int r1 = br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.ToggleMessageCompanion
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return r6
        L6d:
            okhttp3.Request r1 = r6.request()
            okhttp3.Response r6 = r6.proceed(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r5.ColorUtils(r6)
            int r1 = br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.WakelockPlusApiCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L8a
            r0 = 12
            int r0 = r0 / 0
        L8a:
            return r6
        L8b:
            br.com.xpinc.mobile.commons.network.interceptor.unauthorized.UnauthorizedMutex r6 = r5.IsEnabledMessage
            r6.ColorUtilsCompanion()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor.FlutterError(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    private final void ColorUtils(Response p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (p0.code() != 1048) {
                return;
            }
        } else if (p0.code() != 401) {
            return;
        }
        Set<String> setNames = p0.headers().names();
        Intrinsics.checkNotNullExpressionValue(setNames, "");
        Set<String> set = setNames;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (!(!it.hasNext())) {
            String str = (String) it.next();
            Intrinsics.checkNotNull(str);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            arrayList.add(lowerCase);
        }
        Intrinsics.checkNotNullExpressionValue("Unauthorized401".toLowerCase(Locale.ROOT), "");
        if (!arrayList.contains(r1)) {
            return;
        }
        int i3 = WakelockPlusApiCompanion + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils();
            Context context = this.ColorUtilsCompanion;
            String string = p0.request().url().url().toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Companion.FlutterError(context, string);
            return;
        }
        this.IsEnabledMessage.ColorUtils();
        Context context2 = this.ColorUtilsCompanion;
        String string2 = p0.request().url().url().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        Companion.FlutterError(context2, string2);
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/interceptor/CommonsUnauthorizedInterceptor$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static void FlutterError(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Uri uriBuild = DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://unauthorized_session").buildUpon().appendQueryParameter("url", p1).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(uriBuild, (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xpinc.mobile.commons.network.interceptor.CommonsUnauthorizedInterceptor$Companion$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 49;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = CommonsUnauthorizedInterceptor.Companion.ColorUtils((Intent) obj);
                    int i5 = ColorUtilsCompanion + 47;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    return unitColorUtils;
                }
            }), p0);
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 8 / 0;
            }
        }

        private static final Unit IsEnabledMessageCompanion(Intent intent) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(intent, "");
            intent.addFlags(268435456);
            Unit unit = Unit.INSTANCE;
            int i4 = IsEnabledMessageCompanion + 35;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unit;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Unit ColorUtils(Intent intent) {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(intent);
            int i4 = IsEnabledMessageCompanion + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return unitIsEnabledMessageCompanion;
        }
    }

    static {
        int i = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
