package br.com.xp.carteira.domain;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import com.dynatrace.android.agent.Dynatrace;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u0012\u0004\b\u0018\u0010\u0012R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\f\n\u0004\b\b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0012R\u001c\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u0012\u0004\b\u001e\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0014\u0010\u001a\u001a\u00020\u001f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0014\u0010#\u001a\u00020\u001f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010!"}, d2 = {"Lbr/com/xp/carteira/domain/AppPerformanceMonitor;", "", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "p1", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;J)V", "IsEnabledMessageCompanion", "ColorUtils", "()V", "(J)V", "FlutterError", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "J", "getOverallStartTime$annotations", "", "ToggleMessage", "Ljava/util/Map;", "Ljava/lang/String;", "getOverallName$annotations", "getDomain$annotations", "", "Ljava/lang/Boolean;", "()Z", "Messages_gKt", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppPerformanceMonitor {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Boolean Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion;
    public String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public long FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Map<String, Long> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i7 | i4));
        int i10 = ~(i | i4);
        int i11 = ~i4;
        int i12 = (~(i3 | i7 | i11)) | i10;
        int i13 = i7 | (~(i8 | i11));
        int i14 = i + i4 + i5 + ((-1570926368) * i6) + ((-1409401439) * i2);
        int i15 = i14 * i14;
        int i16 = (((-543990125) * i) - 657981440) + (821186744 * i4) + ((-1953193618) * i9) + ((-976596809) * i12) + (976596809 * i13) + (1797783552 * i5) + (1124073472 * i6) + ((-332922880) * i2) + ((-1182662656) * i15);
        int i17 = (i * 1410161459) + 847508490 + (i4 * 1410159032) + (i9 * (-1618)) + (i12 * (-809)) + (i13 * 809) + (i5 * 1410159841) + (i6 * 1126552800) + (i2 * (-1948647807)) + (i15 * (-1287520256));
        return i16 + ((i17 * i17) * (-1577189376)) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public AppPerformanceMonitor(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtilsCompanion = remoteConfig;
        this.ColorUtils = new LinkedHashMap();
        this.IsEnabledMessage = "android_app";
        this.IsEnabledMessageCompanion = "";
    }

    private final boolean IsEnabledMessage() {
        Object objFromJson;
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (this.ToggleMessageCompanion == null) {
            int i5 = i3 + 43;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            RemoteConfig remoteConfig = this.ColorUtilsCompanion;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            boolean zBooleanValue = false;
            Object obj = null;
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_app_start_tracker_enabled"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getLong("is_app_start_tracker_enabled");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    int i7 = Messages_gKt + 65;
                    WakelockPlusApi = i7 % 128;
                    if (i7 % 2 != 0) {
                        remoteConfig.IsEnabledMessageCompanion().getDouble("is_app_start_tracker_enabled");
                        int i8 = 62 / 0;
                    } else {
                        remoteConfig.IsEnabledMessageCompanion().getDouble("is_app_start_tracker_enabled");
                    }
                } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("is_app_start_tracker_enabled");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused) {
                        objFromJson = null;
                    }
                } else {
                    remoteConfig.IsEnabledMessageCompanion().getString("is_app_start_tracker_enabled");
                }
                objFromJson = null;
            }
            Boolean bool = (Boolean) objFromJson;
            if (bool != null) {
                int i9 = Messages_gKt + 105;
                WakelockPlusApi = i9 % 128;
                if (i9 % 2 != 0) {
                    bool.booleanValue();
                    obj.hashCode();
                    throw null;
                }
                zBooleanValue = bool.booleanValue();
            }
            this.ToggleMessageCompanion = Boolean.valueOf(zBooleanValue);
        }
        Boolean bool2 = this.ToggleMessageCompanion;
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    private final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this.Messages_gKt == null) {
            RemoteConfig remoteConfig = this.ColorUtilsCompanion;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("enable_biz_events_log"));
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i3 = Messages_gKt + 39;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                remoteConfig.IsEnabledMessageCompanion().getLong("enable_biz_events_log");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("enable_biz_events_log");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i5 = Messages_gKt + 123;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    remoteConfig.IsEnabledMessageCompanion().getString("enable_biz_events_log");
                    objFromJson.hashCode();
                    throw null;
                }
                remoteConfig.IsEnabledMessageCompanion().getString("enable_biz_events_log");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("enable_biz_events_log");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                }
            }
            Boolean bool = (Boolean) objFromJson;
            boolean zBooleanValue = false;
            if (bool != null) {
                int i6 = WakelockPlusApi + 79;
                Messages_gKt = i6 % 128;
                if (i6 % 2 == 0) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    int i7 = 43 / 0;
                    zBooleanValue = zBooleanValue2;
                } else {
                    zBooleanValue = bool.booleanValue();
                }
            }
            this.Messages_gKt = Boolean.valueOf(zBooleanValue);
        }
        Boolean bool2 = this.Messages_gKt;
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        this.FlutterError = System.currentTimeMillis();
        int i4 = WakelockPlusApi + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(java.lang.String r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            long r1 = java.lang.System.currentTimeMillis()
            r7.invoke()
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            boolean r7 = r5.IsEnabledMessage()
            r1 = 1
            r7 = r7 ^ r1
            if (r7 == r1) goto L3e
            int r7 = br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi
            int r7 = r7 + 33
            int r1 = r7 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt = r1
            int r7 = r7 % r0
            if (r7 != 0) goto L35
            boolean r7 = r5.IsEnabledMessageCompanion()
            r1 = 75
            int r1 = r1 / 0
            if (r7 == 0) goto L3e
            goto L3b
        L35:
            boolean r7 = r5.IsEnabledMessageCompanion()
            if (r7 == 0) goto L3e
        L3b:
            r5.ColorUtils(r6, r3)
        L3e:
            int r6 = br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt
            int r6 = r6 + 103
            int r7 = r6 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L4d
            r6 = 40
            int r6 = r6 / 0
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.domain.AppPerformanceMonitor.IsEnabledMessage(java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    public final void ColorUtilsCompanion(String p0, long p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (IsEnabledMessage()) {
            int i2 = WakelockPlusApi + 79;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            if (IsEnabledMessageCompanion()) {
                int i4 = Messages_gKt + 49;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                ColorUtils(p0, p1);
            }
        }
        int i6 = Messages_gKt + 81;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        AppPerformanceMonitor appPerformanceMonitor = (AppPerformanceMonitor) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            appPerformanceMonitor.ColorUtils.put(str, Long.valueOf(System.currentTimeMillis()));
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        appPerformanceMonitor.ColorUtils.put(str, Long.valueOf(System.currentTimeMillis()));
        int i3 = WakelockPlusApi + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.util.Map<java.lang.String, java.lang.Long> r1 = r6.ColorUtils
            java.lang.Object r1 = r1.get(r7)
            if (r1 == 0) goto L3f
            r3 = 1
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            java.util.Map<java.lang.String, java.lang.Long> r1 = r6.ColorUtils
            java.lang.Object r1 = r1.get(r7)
            if (r1 == 0) goto L3f
        L2b:
            long r1 = java.lang.System.currentTimeMillis()
            java.util.Map<java.lang.String, java.lang.Long> r5 = r6.ColorUtils
            java.lang.Object r5 = r5.get(r7)
            java.lang.Long r5 = (java.lang.Long) r5
            if (r5 == 0) goto L3d
            long r3 = r5.longValue()
        L3d:
            long r3 = r1 - r3
        L3f:
            java.util.Map<java.lang.String, java.lang.Long> r1 = r6.ColorUtils
            r1.remove(r7)
            boolean r1 = r6.IsEnabledMessage()
            if (r1 == 0) goto L6a
            int r1 = br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt = r2
            int r1 = r1 % r0
            boolean r1 = r6.IsEnabledMessageCompanion()
            if (r1 == 0) goto L6a
            int r1 = br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi = r2
            int r1 = r1 % r0
            r6.ColorUtils(r7, r3)
            if (r1 != 0) goto L68
            goto L6a
        L68:
            r7 = 0
            throw r7
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.domain.AppPerformanceMonitor.ColorUtilsCompanion(java.lang.String):void");
    }

    private final void ColorUtils(String p0, long p1) {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("\n            {\n              \"type\": \"logs\",\n              \"dominio\": \"");
        sb.append(str);
        sb.append("\",\n              \"identifier\": \"app_start.component.");
        sb.append(p0);
        sb.append("\",\n              \"message\": ");
        sb.append(p1);
        sb.append(",\n              \"logType\": \"info\"\n            }\n            ");
        Dynatrace.sendBizEvent("Log", new JSONObject(StringsKt.trimIndent(sb.toString())));
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[PHI: r3
      0x002a: PHI (r3v3 long) = (r3v1 long), (r3v6 long) binds: [B:8:0x0028, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L1d
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r10.FlutterError
            long r3 = r3 | r5
            boolean r1 = r10.IsEnabledMessage()
            if (r1 == r2) goto L2a
            goto L36
        L1d:
            long r3 = java.lang.System.currentTimeMillis()
            long r5 = r10.FlutterError
            long r3 = r3 - r5
            boolean r1 = r10.IsEnabledMessage()
            if (r1 == 0) goto L36
        L2a:
            r10.ColorUtils(r3)
            int r1 = br.com.xp.carteira.domain.AppPerformanceMonitor.WakelockPlusApi
            int r1 = r1 + 17
            int r3 = r1 % 128
            br.com.xp.carteira.domain.AppPerformanceMonitor.Messages_gKt = r3
            int r1 = r1 % r0
        L36:
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r0 = 0
            r9[r0] = r10
            int r5 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r7 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r8 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            int r4 = com.adobe.marketing.mobile.services.ui.common.PresentationObserver.Companion.IsEnabledMessageCompanion()
            r3 = 655741981(0x2715d41d, float:2.079289E-15)
            r6 = -655741980(0xffffffffd8ea2be4, float:-2.0597938E15)
            ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.domain.AppPerformanceMonitor.ColorUtils():void");
    }

    private final void ColorUtils(long p0) {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        String str2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("\n            {\n              \"type\": \"logs\",\n              \"dominio\": \"");
        sb.append(str);
        sb.append("\",\n              \"identifier\": \"app_start.");
        sb.append(str2);
        sb.append("\",\n              \"message\": ");
        sb.append(p0);
        sb.append(",\n              \"logType\": \"info\"\n            }\n            ");
        Dynatrace.sendBizEvent("Log", new JSONObject(StringsKt.trimIndent(sb.toString())));
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        AppPerformanceMonitor appPerformanceMonitor = (AppPerformanceMonitor) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        appPerformanceMonitor.FlutterError = 0L;
        appPerformanceMonitor.ColorUtils.clear();
        int i4 = WakelockPlusApi + 109;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(String p0) {
        ColorUtilsCompanion(1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1641977173, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this, p0});
    }

    public static /* synthetic */ void getOverallStartTime$annotations() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void getOverallName$annotations() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void getDomain$annotations() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        ColorUtilsCompanion(655741981, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -655741980, PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), new Object[]{this});
    }
}
