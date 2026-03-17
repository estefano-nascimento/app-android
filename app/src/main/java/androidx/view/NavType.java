package androidx.view;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\b&\u0018\u0000 \u001a*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0006\u001a\u001b\u001c\u001d\u001e\u001fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH¦\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00028\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00038\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\b8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u0012"}, d2 = {"Landroidx/navigation/NavType;", "T", "", "", "p0", "<init>", "(Z)V", "Landroid/os/Bundle;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "(Ljava/lang/String;)Ljava/lang/Object;", "p2", "", "FlutterError", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "WakelockPlusApiCodec", "Z", "ColorUtils", "()Z", "ColorUtilsCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/String;", "Companion", "EnumType", "ParcelableArrayType", "ParcelableType", "SerializableArrayType", "SerializableType"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class NavType<T> {

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion = "nav_type";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final NavType<Integer> WakelockPlusApi = new NavType<Integer>() { // from class: androidx.navigation.NavType$Companion$IntType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Integer num) {
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putInt(str, iIntValue);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Integer IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Integer IsEnabledMessageCompanion(String str) {
            int i;
            Intrinsics.checkNotNullParameter(str, "");
            if (StringsKt.startsWith$default(str, "0x", false, 2, (Object) null)) {
                String strSubstring = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                i = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            } else {
                i = Integer.parseInt(str);
            }
            return Integer.valueOf(i);
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "integer";
        }
    };
    public static final NavType<Integer> Messages_gKt = new NavType<Integer>() { // from class: androidx.navigation.NavType$Companion$ReferenceType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Integer num) {
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putInt(str, iIntValue);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Integer IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Integer IsEnabledMessageCompanion(String str) {
            int i;
            Intrinsics.checkNotNullParameter(str, "");
            if (StringsKt.startsWith$default(str, "0x", false, 2, (Object) null)) {
                String strSubstring = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                i = Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
            } else {
                i = Integer.parseInt(str);
            }
            return Integer.valueOf(i);
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "reference";
        }
    };
    public static final NavType<int[]> IsEnabledMessage = new NavType<int[]>() { // from class: androidx.navigation.NavType$Companion$IntArrayType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, int[] iArr) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putIntArray(str, iArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ int[] IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (int[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ int[] IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "integer[]";
        }
    };
    public static final NavType<Long> WakelockPlusApiCompanion = new NavType<Long>() { // from class: androidx.navigation.NavType$Companion$LongType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Long l) {
            long jLongValue = l.longValue();
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putLong(str, jLongValue);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Long IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Long.valueOf(((Long) obj).longValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Long IsEnabledMessageCompanion(String str) {
            String strSubstring;
            long j;
            Intrinsics.checkNotNullParameter(str, "");
            if (StringsKt.endsWith$default(str, "L", false, 2, (Object) null)) {
                strSubstring = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            } else {
                strSubstring = str;
            }
            if (StringsKt.startsWith$default(str, "0x", false, 2, (Object) null)) {
                String strSubstring2 = strSubstring.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
                j = Long.parseLong(strSubstring2, CharsKt.checkRadix(16));
            } else {
                j = Long.parseLong(strSubstring);
            }
            return Long.valueOf(j);
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "long";
        }
    };
    public static final NavType<long[]> ToggleMessageCompanion = new NavType<long[]>() { // from class: androidx.navigation.NavType$Companion$LongArrayType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, long[] jArr) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putLongArray(str, jArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ long[] IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (long[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ long[] IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "long[]";
        }
    };
    public static final NavType<Float> ColorUtilsCompanion = new NavType<Float>() { // from class: androidx.navigation.NavType$Companion$FloatType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Float f) {
            float fFloatValue = f.floatValue();
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putFloat(str, fFloatValue);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Float IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = bundle.get(str);
            if (obj != null) {
                return Float.valueOf(((Float) obj).floatValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Float IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            return Float.valueOf(Float.parseFloat(str));
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "float";
        }
    };
    public static final NavType<float[]> FlutterError = new NavType<float[]>() { // from class: androidx.navigation.NavType$Companion$FloatArrayType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, float[] fArr) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putFloatArray(str, fArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ float[] IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (float[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ float[] IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "float[]";
        }
    };
    public static final NavType<Boolean> ColorUtils = new NavType<Boolean>() { // from class: androidx.navigation.NavType$Companion$BoolType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putBoolean(str, zBooleanValue);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Boolean IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (Boolean) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Boolean IsEnabledMessageCompanion(String str) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "");
            if (Intrinsics.areEqual(str, "true")) {
                z = true;
            } else {
                if (!Intrinsics.areEqual(str, "false")) {
                    throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "boolean";
        }
    };
    public static final NavType<boolean[]> IsEnabledMessageCompanion = new NavType<boolean[]>() { // from class: androidx.navigation.NavType$Companion$BoolArrayType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, boolean[] zArr) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putBooleanArray(str, zArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ boolean[] IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (boolean[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ boolean[] IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "boolean[]";
        }
    };
    public static final NavType<String> WakelockPlusApiCompanionExternalSyntheticLambda0 = new NavType<String>() { // from class: androidx.navigation.NavType$Companion$StringType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, String str2) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putString(str, str2);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ String IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (String) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ String IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            return str;
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "string";
        }
    };
    public static final NavType<String[]> ToggleMessage = new NavType<String[]>() { // from class: androidx.navigation.NavType$Companion$StringArrayType$1
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, String[] strArr) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            bundle.putStringArray(str, strArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ String[] IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (String[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ String[] IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            return "string[]";
        }
    };

    public abstract void FlutterError(Bundle p0, String p1, T p2);

    public abstract T IsEnabledMessageCompanion(Bundle p0, String p1);

    public abstract T IsEnabledMessageCompanion(String p0);

    public NavType(boolean z) {
        this.ColorUtilsCompanion = z;
    }

    public String toString() {
        return getIsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00078\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00078\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u00078\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00078\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00078\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00078\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00078\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001f\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001e0\u00078\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00078\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010\u000f"}, d2 = {"Landroidx/navigation/NavType$Companion;", "", "<init>", "()V", "", "p0", "p1", "Landroidx/navigation/NavType;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType;", "ColorUtils", "(Ljava/lang/String;)Landroidx/navigation/NavType;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Landroidx/navigation/NavType;", "", "Landroidx/navigation/NavType;", "", "IsEnabledMessage", "", "FlutterError", "", "", "", "WakelockPlusApi", "Messages_gKt", "", "ToggleMessageCompanion", "", "WakelockPlusApiCompanion", "ToggleMessage", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static NavType<?> ColorUtilsCompanion(String p0, String p1) {
            String strSubstring;
            if (Intrinsics.areEqual(NavType.WakelockPlusApi.getIsEnabledMessageCompanion(), p0)) {
                return NavType.WakelockPlusApi;
            }
            if (Intrinsics.areEqual(NavType.IsEnabledMessage.getIsEnabledMessageCompanion(), p0)) {
                return NavType.IsEnabledMessage;
            }
            if (Intrinsics.areEqual(NavType.WakelockPlusApiCompanion.getIsEnabledMessageCompanion(), p0)) {
                return NavType.WakelockPlusApiCompanion;
            }
            if (Intrinsics.areEqual(NavType.ToggleMessageCompanion.getIsEnabledMessageCompanion(), p0)) {
                return NavType.ToggleMessageCompanion;
            }
            if (Intrinsics.areEqual(NavType.ColorUtils.getIsEnabledMessageCompanion(), p0)) {
                return NavType.ColorUtils;
            }
            if (Intrinsics.areEqual(NavType.IsEnabledMessageCompanion.getIsEnabledMessageCompanion(), p0)) {
                return NavType.IsEnabledMessageCompanion;
            }
            if (Intrinsics.areEqual(NavType.WakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessageCompanion(), p0)) {
                return NavType.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (Intrinsics.areEqual(NavType.ToggleMessage.getIsEnabledMessageCompanion(), p0)) {
                return NavType.ToggleMessage;
            }
            if (Intrinsics.areEqual(NavType.ColorUtilsCompanion.getIsEnabledMessageCompanion(), p0)) {
                return NavType.ColorUtilsCompanion;
            }
            if (Intrinsics.areEqual(NavType.FlutterError.getIsEnabledMessageCompanion(), p0)) {
                return NavType.FlutterError;
            }
            if (Intrinsics.areEqual(NavType.Messages_gKt.getIsEnabledMessageCompanion(), p0)) {
                return NavType.Messages_gKt;
            }
            String str = p0;
            if (str != null && str.length() != 0) {
                try {
                    if (!StringsKt.startsWith$default(p0, ".", false, 2, (Object) null) || p1 == null) {
                        strSubstring = p0;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append(p1);
                        sb.append(p0);
                        strSubstring = sb.toString();
                    }
                    if (StringsKt.endsWith$default(p0, WeJson.EMPTY_ARR, false, 2, (Object) null)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                        Class<?> cls = Class.forName(strSubstring);
                        if (Parcelable.class.isAssignableFrom(cls)) {
                            if (cls != null) {
                                return new ParcelableArrayType(cls);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                        }
                        if (Serializable.class.isAssignableFrom(cls)) {
                            if (cls != null) {
                                return new SerializableArrayType(cls);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        }
                    } else {
                        Class<?> cls2 = Class.forName(strSubstring);
                        if (Parcelable.class.isAssignableFrom(cls2)) {
                            if (cls2 != null) {
                                return new ParcelableType(cls2);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Any?>");
                        }
                        if (Enum.class.isAssignableFrom(cls2)) {
                            if (cls2 != null) {
                                return new EnumType(cls2);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>>");
                        }
                        if (Serializable.class.isAssignableFrom(cls2)) {
                            if (cls2 != null) {
                                return new SerializableType(cls2);
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strSubstring);
                    sb2.append(" is not Serializable or Parcelable.");
                    throw new IllegalArgumentException(sb2.toString());
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            return NavType.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }

        @JvmStatic
        public static NavType<Object> ColorUtils(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            try {
                try {
                    try {
                        try {
                            NavType.WakelockPlusApi.IsEnabledMessageCompanion(p0);
                            return NavType.WakelockPlusApi;
                        } catch (IllegalArgumentException unused) {
                            NavType.WakelockPlusApiCompanion.IsEnabledMessageCompanion(p0);
                            return NavType.WakelockPlusApiCompanion;
                        }
                    } catch (IllegalArgumentException unused2) {
                        NavType.ColorUtils.IsEnabledMessageCompanion(p0);
                        return NavType.ColorUtils;
                    }
                } catch (IllegalArgumentException unused3) {
                    NavType.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
                    return NavType.ColorUtilsCompanion;
                }
            } catch (IllegalArgumentException unused4) {
                return NavType.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        }

        @JvmStatic
        public static NavType<Object> IsEnabledMessageCompanion(Object p0) {
            if (p0 instanceof Integer) {
                return NavType.WakelockPlusApi;
            }
            if (p0 instanceof int[]) {
                return NavType.IsEnabledMessage;
            }
            if (p0 instanceof Long) {
                return NavType.WakelockPlusApiCompanion;
            }
            if (p0 instanceof long[]) {
                return NavType.ToggleMessageCompanion;
            }
            if (p0 instanceof Float) {
                return NavType.ColorUtilsCompanion;
            }
            if (p0 instanceof float[]) {
                return NavType.FlutterError;
            }
            if (p0 instanceof Boolean) {
                return NavType.ColorUtils;
            }
            if (p0 instanceof boolean[]) {
                return NavType.IsEnabledMessageCompanion;
            }
            if ((p0 instanceof String) || p0 == null) {
                return NavType.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if ((p0 instanceof Object[]) && (((Object[]) p0) instanceof String[])) {
                return NavType.ToggleMessage;
            }
            if (p0.getClass().isArray()) {
                Class<?> componentType = p0.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Class<?> componentType2 = p0.getClass().getComponentType();
                    if (componentType2 != null) {
                        return new ParcelableArrayType(componentType2);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<android.os.Parcelable>");
                }
            }
            if (p0.getClass().isArray()) {
                Class<?> componentType3 = p0.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType3);
                if (Serializable.class.isAssignableFrom(componentType3)) {
                    Class<?> componentType4 = p0.getClass().getComponentType();
                    if (componentType4 != null) {
                        return new SerializableArrayType(componentType4);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<java.io.Serializable>");
                }
            }
            if (p0 instanceof Parcelable) {
                return new ParcelableType(p0.getClass());
            }
            if (p0 instanceof Enum) {
                return new EnumType(p0.getClass());
            }
            if (p0 instanceof Serializable) {
                return new SerializableType(p0.getClass());
            }
            StringBuilder sb = new StringBuilder("Object of type ");
            sb.append(p0.getClass().getName());
            sb.append(" is not supported for navigation arguments.");
            throw new IllegalArgumentException(sb.toString());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/navigation/NavType$ParcelableType;", "D", "Landroidx/navigation/NavType;", "Ljava/lang/Class;", "p0", "<init>", "(Ljava/lang/Class;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/os/Bundle;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "", "hashCode", "()I", "(Ljava/lang/String;)Ljava/lang/Object;", "p2", "", "FlutterError", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;)V", "ColorUtilsCompanion", "()Ljava/lang/String;", "WakelockPlusApiCodec", "Ljava/lang/Class;", "IsEnabledMessage"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ParcelableType<D> extends NavType<D> {

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        private final Class<D> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParcelableType(Class<D> cls) {
            super(true);
            Intrinsics.checkNotNullParameter(cls, "");
            if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
                this.IsEnabledMessage = cls;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(cls);
            sb.append(" does not implement Parcelable or Serializable.");
            throw new IllegalArgumentException(sb.toString().toString());
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            String name = this.IsEnabledMessage.getName();
            Intrinsics.checkNotNullExpressionValue(name, "");
            return name;
        }

        @Override // androidx.view.NavType
        public final void FlutterError(Bundle p0, String p1, D p2) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.IsEnabledMessage.cast(p2);
            if (p2 == null || (p2 instanceof Parcelable)) {
                p0.putParcelable(p1, (Parcelable) p2);
            } else if (p2 instanceof Serializable) {
                p0.putSerializable(p1, (Serializable) p2);
            }
        }

        @Override // androidx.view.NavType
        public final D IsEnabledMessageCompanion(Bundle p0, String p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return (D) p0.get(p1);
        }

        @Override // androidx.view.NavType
        public final D IsEnabledMessageCompanion(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 == null || !Intrinsics.areEqual(getClass(), p0.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.IsEnabledMessage, ((ParcelableType) p0).IsEnabledMessage);
        }

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/navigation/NavType$ParcelableArrayType;", "Landroid/os/Parcelable;", "D", "Landroidx/navigation/NavType;", "", "Ljava/lang/Class;", "p0", "<init>", "(Ljava/lang/Class;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ArtificialStackFrames", "Ljava/lang/Class;", "IsEnabledMessage", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ParcelableArrayType<D extends Parcelable> extends NavType<D[]> {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final Class<D[]> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParcelableArrayType(Class<D> cls) {
            super(true);
            Intrinsics.checkNotNullParameter(cls, "");
            if (!Parcelable.class.isAssignableFrom(cls)) {
                StringBuilder sb = new StringBuilder();
                sb.append(cls);
                sb.append(" does not implement Parcelable.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            try {
                StringBuilder sb2 = new StringBuilder("[L");
                sb2.append(cls.getName());
                sb2.append(';');
                Class<D[]> cls2 = (Class<D[]>) Class.forName(sb2.toString());
                if (cls2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.ParcelableArrayType>>");
                }
                this.IsEnabledMessage = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Object obj) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage.cast(parcelableArr);
            bundle.putParcelableArray(str, parcelableArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Object IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (Parcelable[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Object IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            String name = this.IsEnabledMessage.getName();
            Intrinsics.checkNotNullExpressionValue(name, "");
            return name;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 == null || !Intrinsics.areEqual(getClass(), p0.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.IsEnabledMessage, ((ParcelableArrayType) p0).IsEnabledMessage);
        }

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001f\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u001a\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00118WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/navigation/NavType$SerializableType;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/NavType;", "Ljava/lang/Class;", "p0", "<init>", "(Ljava/lang/Class;)V", "", "p1", "(Ljava/lang/Class;B)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "ColorUtils", "(Ljava/lang/String;)Ljava/io/Serializable;", "ColorUtilsCompanion", "()Ljava/lang/String;", "ArtificialStackFrames", "Ljava/lang/Class;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class SerializableType<D extends Serializable> extends NavType<D> {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final Class<D> FlutterError;

        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Object obj) {
            Serializable serializable = (Serializable) obj;
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(serializable, "");
            this.FlutterError.cast(serializable);
            bundle.putSerializable(str, serializable);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Object IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (Serializable) bundle.get(str);
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public String getIsEnabledMessageCompanion() {
            String name = this.FlutterError.getName();
            Intrinsics.checkNotNullExpressionValue(name, "");
            return name;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableType(Class<D> cls) {
            super(true);
            Intrinsics.checkNotNullParameter(cls, "");
            if (!Serializable.class.isAssignableFrom(cls)) {
                StringBuilder sb = new StringBuilder();
                sb.append(cls);
                sb.append(" does not implement Serializable.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            if (true ^ cls.isEnum()) {
                this.FlutterError = cls;
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls);
            sb2.append(" is an Enum. You should use EnumType instead.");
            throw new IllegalArgumentException(sb2.toString().toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableType(Class<D> cls, byte b) {
            super(false);
            Intrinsics.checkNotNullParameter(cls, "");
            if (Serializable.class.isAssignableFrom(cls)) {
                this.FlutterError = cls;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(cls);
            sb.append(" does not implement Serializable.");
            throw new IllegalArgumentException(sb.toString().toString());
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtils */
        public D IsEnabledMessageCompanion(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        public boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 instanceof SerializableType) {
                return Intrinsics.areEqual(this.FlutterError, ((SerializableType) p0).FlutterError);
            }
            return false;
        }

        public int hashCode() {
            return this.FlutterError.hashCode();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\f\b\u0001\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/navigation/NavType$EnumType;", "", "D", "Landroidx/navigation/NavType$SerializableType;", "Ljava/lang/Class;", "p0", "<init>", "(Ljava/lang/Class;)V", "", "FlutterError", "(Ljava/lang/String;)Ljava/lang/Enum;", "ColorUtilsCompanion", "()Ljava/lang/String;", "IsEnabledMessage", "WakelockPlusApiCodec", "Ljava/lang/Class;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class EnumType<D extends Enum<?>> extends SerializableType<D> {

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        private final Class<D> ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EnumType(Class<D> cls) {
            super(cls, (byte) 0);
            Intrinsics.checkNotNullParameter(cls, "");
            if (cls.isEnum()) {
                this.ColorUtilsCompanion = cls;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(cls);
            sb.append(" is not an Enum type.");
            throw new IllegalArgumentException(sb.toString().toString());
        }

        @Override // androidx.navigation.NavType.SerializableType, androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            String name = this.ColorUtilsCompanion.getName();
            Intrinsics.checkNotNullExpressionValue(name, "");
            return name;
        }

        @Override // androidx.navigation.NavType.SerializableType, androidx.view.NavType
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D IsEnabledMessageCompanion(String p0) {
            D d;
            Intrinsics.checkNotNullParameter(p0, "");
            D[] enumConstants = this.ColorUtilsCompanion.getEnumConstants();
            Intrinsics.checkNotNullExpressionValue(enumConstants, "");
            int length = enumConstants.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    d = null;
                    break;
                }
                d = enumConstants[i];
                if (StringsKt.equals(d.name(), p0, true)) {
                    break;
                }
                i++;
            }
            D d2 = d;
            if (d2 != null) {
                return d2;
            }
            StringBuilder sb = new StringBuilder("Enum value ");
            sb.append(p0);
            sb.append(" not found for type ");
            sb.append(this.ColorUtilsCompanion.getName());
            sb.append('.');
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00040\u0003B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/navigation/NavType$SerializableArrayType;", "Ljava/io/Serializable;", "D", "Landroidx/navigation/NavType;", "", "Ljava/lang/Class;", "p0", "<init>", "(Ljava/lang/Class;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ArtificialStackFrames", "Ljava/lang/Class;", "FlutterError", "", "ColorUtilsCompanion", "()Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class SerializableArrayType<D extends Serializable> extends NavType<D[]> {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final Class<D[]> FlutterError;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.NavType
        public final /* synthetic */ void FlutterError(Bundle bundle, String str, Object obj) {
            Serializable[] serializableArr = (Serializable[]) obj;
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError.cast(serializableArr);
            bundle.putSerializable(str, (Serializable) serializableArr);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Object IsEnabledMessageCompanion(Bundle bundle, String str) {
            Intrinsics.checkNotNullParameter(bundle, "");
            Intrinsics.checkNotNullParameter(str, "");
            return (Serializable[]) bundle.get(str);
        }

        @Override // androidx.view.NavType
        public final /* synthetic */ Object IsEnabledMessageCompanion(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SerializableArrayType(Class<D> cls) {
            super(true);
            Intrinsics.checkNotNullParameter(cls, "");
            if (!Serializable.class.isAssignableFrom(cls)) {
                StringBuilder sb = new StringBuilder();
                sb.append(cls);
                sb.append(" does not implement Serializable.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            try {
                StringBuilder sb2 = new StringBuilder("[L");
                sb2.append(cls.getName());
                sb2.append(';');
                Class<D[]> cls2 = (Class<D[]>) Class.forName(sb2.toString());
                if (cls2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<kotlin.Array<D of androidx.navigation.NavType.SerializableArrayType>>");
                }
                this.FlutterError = cls2;
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.view.NavType
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final String getIsEnabledMessageCompanion() {
            String name = this.FlutterError.getName();
            Intrinsics.checkNotNullExpressionValue(name, "");
            return name;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (p0 == null || !Intrinsics.areEqual(getClass(), p0.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.FlutterError, ((SerializableArrayType) p0).FlutterError);
        }

        public final int hashCode() {
            return this.FlutterError.hashCode();
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public boolean getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
