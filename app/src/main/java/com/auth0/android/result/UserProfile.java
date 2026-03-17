package com.auth0.android.result;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0018\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0013\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0013\u0010$\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\u0006\n\u0004\b!\u0010&R\u0013\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0013\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0013\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b(\u0010\u001eR\"\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0019"}, d2 = {"Lcom/auth0/android/result/UserProfile;", "Ljava/io/Serializable;", "", "p0", "p1", "p2", "p3", "p4", "", "p5", "p6", "Ljava/util/Date;", "p7", "", "Lcom/auth0/android/result/UserIdentity;", "p8", "", "", "p9", "p10", "p11", "p12", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/util/Map;", "FlutterError", "ColorUtilsCompanion", "Ljava/util/Date;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "Ljava/util/List;", "Ljava/lang/Boolean;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class UserProfile implements Serializable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Date ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<String, Object> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<String, Object> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<UserIdentity> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanioncodec2;
    private final Map<String, Object> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanionExternalSyntheticLambda0;

    public UserProfile(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Date date, List<UserIdentity> list, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, String str7) {
        this.ToggleMessageCompanion = str;
        this.WakelockPlusApi = str2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str3;
        this.WakelockPlusApiCompanioncodec2 = str4;
        this.IsEnabledMessage = str5;
        this.Messages_gKt = bool;
        this.ColorUtilsCompanion = str6;
        this.ColorUtils = date;
        this.ToggleMessage = list;
        this.IsEnabledMessageCompanion = map;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = map2;
        this.FlutterError = map3;
        this.WakelockPlusApiCompanion = str7;
    }
}
