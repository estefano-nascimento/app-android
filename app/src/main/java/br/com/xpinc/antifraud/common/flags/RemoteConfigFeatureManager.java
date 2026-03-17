package br.com.xpinc.antifraud.common.flags;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0010\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\nR\u0014\u0010\t\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0015\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\nR\u0014\u0010\u0018\u001a\u00020\u00168WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0017R\u0014\u0010\f\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\n"}, d2 = {"Lbr/com/xpinc/antifraud/common/flags/RemoteConfigFeatureManager;", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "", "WakelockPlusApiCompanion", "()Z", "FlutterError", "Messages_gKt", "IsEnabledMessageCompanion", "", "()I", "IsEnabledMessage", "ToggleMessageCompanion", "ColorUtilsCompanion", "", "()J", "WakelockPlusApi", "", "()Ljava/lang/String;", "ToggleMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigFeatureManager implements FeatureManager {
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RemoteConfig ColorUtils;

    public RemoteConfigFeatureManager(RemoteConfig remoteConfig) {
        this.ColorUtils = remoteConfig;
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final boolean WakelockPlusApiCompanion() {
        Object objValueOf;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig != null) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objValueOf = null;
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    int i2 = IsEnabledMessageCompanion + 55;
                    FlutterError = i2 % 128;
                    if (i2 % 2 != 0) {
                        remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_pre_transaction_enabled");
                        objValueOf.hashCode();
                        throw null;
                    }
                    remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_pre_transaction_enabled");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_pre_transaction_enabled");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("antifraud_pre_transaction_enabled");
                } else {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("antifraud_pre_transaction_enabled");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objValueOf = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused) {
                    }
                }
            } else {
                objValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("antifraud_pre_transaction_enabled"));
            }
            Boolean bool = (Boolean) objValueOf;
            if (bool != null) {
                int i3 = IsEnabledMessageCompanion + 123;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return bool.booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean Messages_gKt() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig r1 = r6.ColorUtils
            if (r1 == 0) goto La0
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            java.lang.String r4 = "antifraud_mfa_pre_transaction_enabled"
            if (r3 == 0) goto L28
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            boolean r1 = r1.getBoolean(r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L8e
        L28:
            java.lang.Class r3 = java.lang.Long.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r5 = 0
            if (r3 == 0) goto L47
            int r2 = br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.IsEnabledMessageCompanion
            int r2 = r2 + 13
            int r3 = r2 % 128
            br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.FlutterError = r3
            int r2 = r2 % r0
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getLong(r4)
        L45:
            r1 = r5
            goto L8e
        L47:
            java.lang.Class r3 = java.lang.Double.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L5b
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getDouble(r4)
            goto L45
        L5b:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L6f
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getString(r4)
            goto L45
        L6f:
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Exception -> L45
            java.lang.String r1 = r1.getString(r4)     // Catch: java.lang.Exception -> L45
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L45
            com.squareup.moshi.Moshi r2 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L45
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L45
            com.squareup.moshi.JsonAdapter r2 = r2.lenient()     // Catch: java.lang.Exception -> L45
            java.lang.Object r1 = r2.fromJson(r1)     // Catch: java.lang.Exception -> L45
        L8e:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto La0
            boolean r1 = r1.booleanValue()
            int r2 = br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.IsEnabledMessageCompanion
            int r2 = r2 + 67
            int r3 = r2 % 128
            br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.FlutterError = r3
            int r2 = r2 % r0
            goto La1
        La0:
            r1 = 0
        La1:
            int r2 = br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.FlutterError
            int r2 = r2 + 97
            int r3 = r2 % 128
            br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.Messages_gKt():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig) = 
      (r1v4 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
      (r1v14 br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig)
     binds: [B:43:0x0019, B:40:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.FlutterError
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 69
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig r1 = r5.ColorUtils
            int r4 = r3 / 0
            if (r1 == 0) goto Lb7
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig r1 = r5.ColorUtils
            if (r1 == 0) goto Lb7
        L1b:
            int r2 = r2 + r3
            int r3 = r2 % 128
            br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.FlutterError = r3
            int r2 = r2 % r0
            r0 = 0
            if (r2 != 0) goto La4
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            java.lang.String r4 = "antifraud_pre_transaction_number_of_mfa_encouragement_shown_per_day"
            if (r3 == 0) goto L40
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getBoolean(r4)
            goto L9b
        L40:
            java.lang.Class r3 = java.lang.Long.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L54
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getLong(r4)
            goto L9b
        L54:
            java.lang.Class r3 = java.lang.Double.TYPE
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L68
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getDouble(r4)
            goto L9b
        L68:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L7c
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()
            r1.getString(r4)
            goto L9b
        L7c:
            com.google.firebase.remoteconfig.FirebaseRemoteConfig r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Exception -> L9b
            java.lang.String r1 = r1.getString(r4)     // Catch: java.lang.Exception -> L9b
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Exception -> L9b
            com.squareup.moshi.Moshi r2 = br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError()     // Catch: java.lang.Exception -> L9b
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            com.squareup.moshi.JsonAdapter r2 = r2.adapter(r3)     // Catch: java.lang.Exception -> L9b
            com.squareup.moshi.JsonAdapter r2 = r2.lenient()     // Catch: java.lang.Exception -> L9b
            java.lang.Object r0 = r2.fromJson(r1)     // Catch: java.lang.Exception -> L9b
        L9b:
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb7
            int r0 = r0.intValue()
            goto Lb8
        La4:
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            kotlin.reflect.KClass r1 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r1)
            java.lang.Class r2 = java.lang.Boolean.TYPE
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r0.hashCode()
            throw r0
        Lb7:
            r0 = 1
        Lb8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.ColorUtils():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0053 A[PHI: r2
      0x0053: PHI (r2v6 kotlin.reflect.KClass) = (r2v5 kotlin.reflect.KClass), (r2v16 kotlin.reflect.KClass) binds: [B:42:0x0044, B:39:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ToggleMessageCompanion() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.antifraud.common.flags.RemoteConfigFeatureManager.ToggleMessageCompanion():boolean");
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final boolean IsEnabledMessage() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig == null) {
            return false;
        }
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("antifraud_is_enabled_can_enroll_mfa_method"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i4 = IsEnabledMessageCompanion + 107;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_is_enabled_can_enroll_mfa_method");
                int i6 = IsEnabledMessageCompanion + 7;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_is_enabled_can_enroll_mfa_method");
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enabled_can_enroll_mfa_method");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            } else {
                int i8 = FlutterError + 69;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enabled_can_enroll_mfa_method");
                    int i9 = 31 / 0;
                } else {
                    remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enabled_can_enroll_mfa_method");
                }
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final long ColorUtilsCompanion() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig != null) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Long.class);
            Object objFromJson = null;
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getBoolean("antifraud_mfa_enrollment_encourage_timeout_millis");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i2 = IsEnabledMessageCompanion + 105;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                objFromJson = Long.valueOf(remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_mfa_enrollment_encourage_timeout_millis"));
                int i4 = IsEnabledMessageCompanion + 25;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                int i6 = FlutterError + 15;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_mfa_enrollment_encourage_timeout_millis");
                    int i7 = 20 / 0;
                } else {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_mfa_enrollment_encourage_timeout_millis");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("antifraud_mfa_enrollment_encourage_timeout_millis");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("antifraud_mfa_enrollment_encourage_timeout_millis");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Long.class).lenient().fromJson(string);
                } catch (Exception unused) {
                }
            }
            Long l = (Long) objFromJson;
            if (l != null) {
                int i8 = FlutterError + 63;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return l.longValue();
            }
        }
        return 5000L;
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final boolean WakelockPlusApi() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig != null) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("antifraud_is_enabled_mfa_enrollment_encourage_timeout"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    int i4 = IsEnabledMessageCompanion + 69;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_is_enabled_mfa_enrollment_encourage_timeout");
                    int i6 = IsEnabledMessageCompanion + 103;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    int i8 = FlutterError + 113;
                    IsEnabledMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_is_enabled_mfa_enrollment_encourage_timeout");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enabled_mfa_enrollment_encourage_timeout");
                } else {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enabled_mfa_enrollment_encourage_timeout");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused) {
                        objFromJson = null;
                    }
                }
                objFromJson = null;
            }
            Boolean bool = (Boolean) objFromJson;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final String FlutterError() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig == null) {
            return "";
        }
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        Object objFromJson = null;
        if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE)))) {
            int i2 = IsEnabledMessageCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            remoteConfig.IsEnabledMessageCompanion().getBoolean("app_name");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("app_name");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i4 = FlutterError + 71;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("app_name");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i6 = FlutterError + 47;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            String string = remoteConfig.IsEnabledMessageCompanion().getString("app_name");
            if (string instanceof String) {
                int i8 = IsEnabledMessageCompanion + 15;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                objFromJson = string;
            }
        } else {
            try {
                String string2 = remoteConfig.IsEnabledMessageCompanion().getString("app_name");
                Intrinsics.checkNotNullExpressionValue(string2, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(String.class).lenient().fromJson(string2);
            } catch (Exception unused) {
            }
        }
        String str = (String) objFromJson;
        return str == null ? "" : str;
    }

    @Override // br.com.xpinc.antifraud.common.flags.FeatureManager
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig == null) {
            return false;
        }
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            throw null;
        }
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("antifraud_is_enable_new_motor"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            int i3 = IsEnabledMessageCompanion + 73;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_is_enable_new_motor");
                int i4 = 46 / 0;
            } else {
                remoteConfig.IsEnabledMessageCompanion().getLong("antifraud_is_enable_new_motor");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getDouble("antifraud_is_enable_new_motor");
        } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enable_new_motor");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        } else {
            int i5 = FlutterError + 83;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enable_new_motor");
                int i6 = 18 / 0;
            } else {
                remoteConfig.IsEnabledMessageCompanion().getString("antifraud_is_enable_new_motor");
            }
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/common/flags/RemoteConfigFeatureManager$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 99;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
