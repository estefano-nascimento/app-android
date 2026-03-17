package com.auth0.android.request.internal;

import android.util.Base64;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\b\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0007¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a8\u0007¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007"}, d2 = {"Lcom/auth0/android/request/internal/Jwt;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "", "Ljava/util/List;", "Ljava/util/Date;", "ColorUtils", "Ljava/util/Date;", "FlutterError", "ColorUtilsCompanion", "", "WakelockPlusApiCompanioncodec2", "Ljava/util/Map;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCodec", "", "[Ljava/lang/String;", "ArtificialStackFrames"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Jwt {
    public final String ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final Date FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Date Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final List<String> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public final String ToggleMessageCompanion;
    public final String ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public final String WakelockPlusApiCompanioncodec2;
    public final Date WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    public final String[] WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public final String WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Map<String, Object> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Map<String, Object> ColorUtils;

    public Jwt(String str) throws IOException {
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(str, "");
        Object[] array = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (array != null) {
            String[] strArr = (String[]) array;
            if (strArr.length == 2 && StringsKt.endsWith$default(str, ".", false, 2, (Object) null)) {
                strArr = new String[]{strArr[0], strArr[1], ""};
            }
            if (strArr.length == 3) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = strArr;
                byte[] bArrDecode = Base64.decode(strArr[0], 11);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "");
                String str2 = new String(bArrDecode, Charsets.UTF_8);
                byte[] bArrDecode2 = Base64.decode(strArr[1], 11);
                Intrinsics.checkNotNullExpressionValue(bArrDecode2, "");
                String str3 = new String(bArrDecode2, Charsets.UTF_8);
                GsonProvider gsonProvider = GsonProvider.INSTANCE;
                TypeAdapter adapter = GsonProvider.IsEnabledMessageCompanion().getAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: com.auth0.android.request.internal.Jwt$mapAdapter$1
                });
                Object objFromJson = adapter.fromJson(str2);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "");
                Map<String, Object> map = (Map) objFromJson;
                this.ColorUtils = map;
                Object objFromJson2 = adapter.fromJson(str3);
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "");
                Map<String, Object> map2 = (Map) objFromJson2;
                this.WakelockPlusApiCompanion = map2;
                Object obj = map.get("alg");
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                this.IsEnabledMessageCompanion = (String) obj;
                this.ToggleMessage = (String) map.get("kid");
                this.ArtificialStackFrames = (String) map2.get("sub");
                this.ToggleMessageCompanion = (String) map2.get("iss");
                this.WakelockPlusApiCodec = (String) map2.get("nonce");
                this.WakelockPlusApiCompanioncodec2 = (String) map2.get("org_id");
                Object obj2 = map2.get("iat");
                Double d = obj2 instanceof Double ? (Double) obj2 : null;
                this.WakelockPlusApi = d == null ? null : new Date(((long) d.doubleValue()) * 1000);
                Object obj3 = map2.get("exp");
                Double d2 = obj3 instanceof Double ? (Double) obj3 : null;
                this.Messages_gKt = d2 == null ? null : new Date(((long) d2.doubleValue()) * 1000);
                this.ColorUtilsCompanion = (String) map2.get("azp");
                Object obj4 = map2.get("auth_time");
                Double d3 = obj4 instanceof Double ? (Double) obj4 : null;
                this.FlutterError = d3 != null ? new Date(((long) d3.doubleValue()) * 1000) : null;
                Object obj5 = map2.get("aud");
                if (obj5 instanceof String) {
                    listEmptyList = CollectionsKt.listOf(obj5);
                } else {
                    listEmptyList = obj5 instanceof List ? (List) obj5 : CollectionsKt.emptyList();
                }
                this.IsEnabledMessage = listEmptyList;
                return;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str4 = String.format("The token was expected to have 3 parts, but got %s.", Arrays.copyOf(new Object[]{Integer.valueOf(strArr.length)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "");
            throw new IllegalArgumentException(str4);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
