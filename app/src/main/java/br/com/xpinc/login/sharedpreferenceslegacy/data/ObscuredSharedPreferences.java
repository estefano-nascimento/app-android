package br.com.xpinc.login.sharedpreferenceslegacy.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Base64;
import br.com.xpinc.riskgenius.library.R;
import com.google.common.primitives.ImmutableDoubleArray;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\f\u0018\u0000 .2\u00020\u0001:\u0002/.B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0007R\u00020\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u000b\u0012\u0002\b\u00030\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010!J/\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#2\u0006\u0010\u0003\u001a\u00020\u000b2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0004¢\u0006\u0004\b(\u0010'R\u0016\u0010*\u001a\u00020\u00028\u0004@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\b\u0010)R\u001c\u0010(\u001a\u00020\u00018\u0005@\u0004X\u0084\f¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b&\u0010-"}, d2 = {"Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "Landroid/content/SharedPreferences;", "Landroid/content/Context;", "p0", "p1", "<init>", "(Landroid/content/Context;Landroid/content/SharedPreferences;)V", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "", "getAll", "()Ljava/util/Map;", "", "getBoolean", "(Ljava/lang/String;Z)Z", "", "getFloat", "(Ljava/lang/String;F)F", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "contains", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Landroid/content/Context;", "FlutterError", "ColorUtilsCompanion", "Landroid/content/SharedPreferences;", "()Landroid/content/SharedPreferences;", "Companion", "Editor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ObscuredSharedPreferences implements SharedPreferences {
    public static boolean ColorUtils = false;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static char[] FlutterError = null;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private SharedPreferences ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    protected Context FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i3;
        int i8 = ~((~i5) | i7 | i);
        int i9 = (~i) | i7;
        int i10 = i8 | (~(i9 | i5)) | (~(i3 | i5 | i));
        int i11 = ~i9;
        int i12 = (~(i | i3)) | i5 | i11;
        int i13 = (~(i7 | i5)) | i11;
        int i14 = i3 + i5 + i2 + (933655473 * i4) + ((-1037598838) * i6);
        int i15 = i14 * i14;
        int i16 = (((-1556109539) * i3) - 925892608) + (470833381 * i5) + (i10 * (-1134012188)) + (1134012188 * i12) + ((-1134012188) * i13) + (1604845568 * i2) + ((-1691877376) * i4) + ((-393216000) * i6) + ((-1633878016) * i15);
        int i17 = ((i3 * (-727610197)) - 1081761860) + (i5 * (-727608285)) + (i10 * 956) + (i12 * (-956)) + (i13 * 956) + (i2 * (-727609241)) + (i4 * 1532828727) + (i6 * (-747900794)) + (i15 * 556466176);
        int i18 = i16 + (i17 * i17 * (-1911357440));
        if (i18 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i18 != 2) {
            return ColorUtils(objArr);
        }
        int i19 = 2 % 2;
        Editor editor = ((ObscuredSharedPreferences) objArr[0]).new Editor();
        int i20 = ToggleMessage + 107;
        Messages_gKt = i20 % 128;
        int i21 = i20 % 2;
        return editor;
    }

    @Inject
    public ObscuredSharedPreferences(Context context, SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.FlutterError = context;
        this.ColorUtils = sharedPreferences;
        char[] charArray = "android_id".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "");
        FlutterError = charArray;
    }

    @Override // android.content.SharedPreferences
    public final /* synthetic */ SharedPreferences.Editor edit() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 99;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Editor editor = (Editor) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1368831369, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1368831371, ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this});
        int i4 = ToggleMessage + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return editor;
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\f\u001a\u00060\u0000R\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\f\u001a\u00060\u0000R\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\u00018\u0004@\u0004X\u0084\f¢\u0006\u0006\n\u0004\b\u000f\u0010 "}, d2 = {"Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;", "<init>", "(Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;)V", "", "p0", "", "p1", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "IsEnabledMessage", "(Ljava/lang/String;Z)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "FlutterError", "(Ljava/lang/String;F)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "ColorUtils", "(Ljava/lang/String;I)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;J)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "apply", "()V", "()Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "commit", "()Z", "(Ljava/lang/String;)Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Editor;", "", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class Editor implements SharedPreferences.Editor {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        protected SharedPreferences.Editor IsEnabledMessage;

        public static /* synthetic */ Object ColorUtils(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
            int i7 = ~i5;
            int i8 = ~((~i6) | i7 | i2);
            int i9 = (~(i7 | (~i2))) | (~(i2 | i6));
            int i10 = (~(i6 | i5)) | i2;
            int i11 = i2 + i5 + i3 + ((-407681510) * i4) + ((-298114539) * i);
            int i12 = i11 * i11;
            int i13 = ((-1498977624) * i2) + 672923648 + (2103481690 * i5) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i3) + ((-328728576) * i4) + ((-2108424192) * i) + ((-1296629760) * i12);
            int i14 = ((i2 * 57881544) - 1472685786) + (i5 * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i3 * 57881749) + (i4 * 289608994) + (i * 969284153) + (i12 * 813891584);
            int i15 = i13 + (i14 * i14 * 454098944);
            if (i15 == 1) {
                return IsEnabledMessage(objArr);
            }
            if (i15 != 2) {
                return ColorUtils(objArr);
            }
            Editor editor = (Editor) objArr[0];
            String str = (String) objArr[1];
            boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
            int i16 = 2 % 2;
            int i17 = FlutterError + 119;
            IsEnabledMessage = i17 % 128;
            int i18 = i17 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            editor.IsEnabledMessage.putString(str, ObscuredSharedPreferences.this.IsEnabledMessage(Boolean.toString(zBooleanValue)));
            int i19 = FlutterError + 45;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            return editor;
        }

        public Editor() {
            SharedPreferences.Editor editorEdit = ((SharedPreferences) ObscuredSharedPreferences.ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 72395728, ImmutableDoubleArray.Builder.IsEnabledMessage(), -72395728, ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{ObscuredSharedPreferences.this})).edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "");
            this.IsEnabledMessage = editorEdit;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor clear() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Editor editorFlutterError = FlutterError();
            if (i3 != 0) {
                int i4 = 15 / 0;
            }
            return editorFlutterError;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor putBoolean(String str, boolean z) {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Editor editor = (Editor) ColorUtils(R.drawable.ColorUtils(), -1515734155, new Object[]{this, str, Boolean.valueOf(z)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1515734157, R.drawable.ColorUtils());
            int i4 = IsEnabledMessage + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return editor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor putFloat(String str, float f) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Editor editorFlutterError = FlutterError(str, f);
            int i4 = FlutterError + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return editorFlutterError;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor putInt(String str, int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Object obj = null;
            Editor editorColorUtils = ColorUtils(str, i);
            if (i4 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = IsEnabledMessage + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return editorColorUtils;
            }
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor putLong(String str, long j) {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Editor editor = (Editor) ColorUtils(R.drawable.ColorUtils(), 8183049, new Object[]{this, str, Long.valueOf(j)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -8183049, R.drawable.ColorUtils());
            int i4 = FlutterError + 97;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return editor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor putString(String str, String str2) {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return (Editor) ColorUtils(R.drawable.ColorUtils(), -1551505695, new Object[]{this, str, str2}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1551505696, R.drawable.ColorUtils());
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final /* synthetic */ SharedPreferences.Editor remove(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Editor editorFlutterError = FlutterError(str);
            int i4 = IsEnabledMessage + 85;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return editorFlutterError;
            }
            throw null;
        }

        private Editor FlutterError(String p0, float p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 29;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.putString(p0, ObscuredSharedPreferences.this.IsEnabledMessage(Float.toString(p1)));
                int i3 = 67 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.putString(p0, ObscuredSharedPreferences.this.IsEnabledMessage(Float.toString(p1)));
            }
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        private Editor ColorUtils(String p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.putString(p0, ObscuredSharedPreferences.this.IsEnabledMessage(Integer.toString(p1)));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.putString(p0, ObscuredSharedPreferences.this.IsEnabledMessage(Integer.toString(p1)));
            int i3 = FlutterError + 99;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            Editor editor = (Editor) objArr[0];
            String str = (String) objArr[1];
            long jLongValue = ((Number) objArr[2]).longValue();
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                editor.IsEnabledMessage.putString(str, ObscuredSharedPreferences.this.IsEnabledMessage(Long.toString(jLongValue)));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(str, "");
            editor.IsEnabledMessage.putString(str, ObscuredSharedPreferences.this.IsEnabledMessage(Long.toString(jLongValue)));
            int i3 = FlutterError + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return editor;
        }

        private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
            Editor editor = (Editor) objArr[0];
            String str = (String) objArr[1];
            String str2 = (String) objArr[2];
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                editor.IsEnabledMessage.putString(str, ObscuredSharedPreferences.this.IsEnabledMessage(str2));
                int i3 = 60 / 0;
            } else {
                Intrinsics.checkNotNullParameter(str, "");
                editor.IsEnabledMessage.putString(str, ObscuredSharedPreferences.this.IsEnabledMessage(str2));
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessage.commit();
            int i4 = IsEnabledMessage + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        private Editor FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessage.clear();
                int i3 = 37 / 0;
            } else {
                this.IsEnabledMessage.clear();
            }
            int i4 = IsEnabledMessage + 85;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zCommit = this.IsEnabledMessage.commit();
            int i4 = FlutterError + 37;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return zCommit;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private Editor FlutterError(String p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 89;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.IsEnabledMessage.remove(p0);
                return this;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessage.remove(p0);
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String p0, Set<String> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            throw new RuntimeException("This class does not work with String Sets.");
        }

        private Editor ColorUtilsCompanion(String p0, String p1) {
            return (Editor) ColorUtils(R.drawable.ColorUtils(), -1551505695, new Object[]{this, p0, p1}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1551505696, R.drawable.ColorUtils());
        }

        private Editor IsEnabledMessageCompanion(String p0, long p1) {
            return (Editor) ColorUtils(R.drawable.ColorUtils(), 8183049, new Object[]{this, p0, Long.valueOf(p1)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -8183049, R.drawable.ColorUtils());
        }

        private Editor IsEnabledMessage(String p0, boolean p1) {
            return (Editor) ColorUtils(R.drawable.ColorUtils(), -1515734155, new Object[]{this, p0, Boolean.valueOf(p1)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1515734157, R.drawable.ColorUtils());
        }
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        int i = 2 % 2;
        throw new UnsupportedOperationException();
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            String string = this.ColorUtils.getString(p0, null);
            if (string != null) {
                int i2 = ToggleMessage + 81;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                p1 = Boolean.parseBoolean(ColorUtils(string));
            }
            int i4 = Messages_gKt + 25;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return p1;
        } catch (ClassCastException unused) {
            return this.ColorUtils.getBoolean(p0, p1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Float, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [float] */
    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Exception {
        float f;
        ObscuredSharedPreferences obscuredSharedPreferences = (ObscuredSharedPreferences) objArr[0];
        String string = (String) objArr[1];
        float fFloatValue = ((Number) objArr[2]).floatValue();
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        Messages_gKt = i2 % 128;
        try {
            try {
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(string, "");
                    string = obscuredSharedPreferences.ColorUtils.getString(string, null);
                    String strColorUtils = obscuredSharedPreferences.ColorUtils(string);
                    Intrinsics.checkNotNull(strColorUtils);
                    f = Float.parseFloat(strColorUtils);
                    obscuredSharedPreferences = 38 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(string, "");
                    try {
                        String strColorUtils2 = obscuredSharedPreferences.ColorUtils(obscuredSharedPreferences.ColorUtils.getString(string, null));
                        Intrinsics.checkNotNull(strColorUtils2);
                        f = Float.parseFloat(strColorUtils2);
                        obscuredSharedPreferences = obscuredSharedPreferences;
                    } catch (Exception e) {
                        throw e;
                    }
                }
                fFloatValue = Float.valueOf(f);
                return fFloatValue;
            } catch (NumberFormatException e2) {
                ColorUtils = true;
                e2.getMessage();
                return Float.valueOf(fFloatValue);
            }
        } catch (ClassCastException unused) {
            return Float.valueOf(obscuredSharedPreferences.ColorUtils.getFloat(string, fFloatValue));
        }
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            Object obj = null;
            try {
                String strColorUtils = ColorUtils(this.ColorUtils.getString(p0, null));
                Intrinsics.checkNotNull(strColorUtils);
                int i4 = Integer.parseInt(strColorUtils);
                int i5 = ToggleMessage + 121;
                Messages_gKt = i5 % 128;
                if (i5 % 2 == 0) {
                    return i4;
                }
                obj.hashCode();
                throw null;
            } catch (NumberFormatException e) {
                ColorUtils = true;
                e.getMessage();
                return p1;
            }
        } catch (ClassCastException unused) {
            return this.ColorUtils.getInt(p0, p1);
        }
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String p0, long p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        Messages_gKt = i2 % 128;
        try {
            try {
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    String strColorUtils = ColorUtils(this.ColorUtils.getString(p0, null));
                    Intrinsics.checkNotNull(strColorUtils);
                    Long.parseLong(strColorUtils);
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                String strColorUtils2 = ColorUtils(this.ColorUtils.getString(p0, null));
                Intrinsics.checkNotNull(strColorUtils2);
                long j = Long.parseLong(strColorUtils2);
                int i3 = Messages_gKt + 119;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                return j;
            } catch (ClassCastException unused) {
                return this.ColorUtils.getLong(p0, p1);
            }
        } catch (NumberFormatException e) {
            ColorUtils = true;
            e.getMessage();
            return p1;
        }
    }

    @Override // android.content.SharedPreferences
    public final String getString(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        String string = this.ColorUtils.getString(p0, null);
        if (string == null) {
            return p1;
        }
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(string);
            obj.hashCode();
            throw null;
        }
        String strColorUtils = ColorUtils(string);
        if (strColorUtils != null) {
            return strColorUtils;
        }
        int i3 = Messages_gKt + 29;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return p1;
        }
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zContains = this.ColorUtils.contains(p0);
        int i4 = ToggleMessage + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return zContains;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.registerOnSharedPreferenceChangeListener(p0);
            int i3 = 94 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.registerOnSharedPreferenceChangeListener(p0);
        }
        int i4 = Messages_gKt + 75;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils.unregisterOnSharedPreferenceChangeListener(p0);
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String p0, Set<String> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        throw new RuntimeException("This class does not work with String Sets.");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[Catch: Exception -> 0x009f, TRY_LEAVE, TryCatch #0 {Exception -> 0x009f, blocks: (B:6:0x0017, B:14:0x0046, B:10:0x002b, B:12:0x003b), top: B:19:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final java.lang.String IsEnabledMessage(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "PBEWithMD5AndDES"
            r1 = 2
            int r2 = r1 % r1
            r2 = 0
            java.lang.String r3 = "UTF-8"
            java.lang.String r4 = ""
            if (r9 == 0) goto L3b
            int r5 = br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.Messages_gKt
            int r5 = r5 + 91
            int r6 = r5 % 128
            br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.ToggleMessage = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L2b
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Exception -> L9f
            byte[] r9 = r9.getBytes(r5)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r4)     // Catch: java.lang.Exception -> L9f
            r5 = 94
            int r5 = r5 / r2
            if (r9 != 0) goto L46
            goto L3b
        L2b:
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r4)     // Catch: java.lang.Exception -> L9f
            byte[] r9 = r9.getBytes(r5)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r4)     // Catch: java.lang.Exception -> L9f
            if (r9 != 0) goto L46
        L3b:
            byte[] r9 = new byte[r2]     // Catch: java.lang.Exception -> L9f
            int r2 = br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.ToggleMessage
            int r2 = r2 + 5
            int r5 = r2 % 128
            br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.Messages_gKt = r5
            int r2 = r2 % r1
        L46:
            javax.crypto.SecretKeyFactory r2 = javax.crypto.SecretKeyFactory.getInstance(r0)     // Catch: java.lang.Exception -> L9f
            javax.crypto.spec.PBEKeySpec r5 = new javax.crypto.spec.PBEKeySpec     // Catch: java.lang.Exception -> L9f
            char[] r6 = br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.FlutterError     // Catch: java.lang.Exception -> L9f
            r5.<init>(r6)     // Catch: java.lang.Exception -> L9f
            java.security.spec.KeySpec r5 = (java.security.spec.KeySpec) r5     // Catch: java.lang.Exception -> L9f
            javax.crypto.SecretKey r2 = r2.generateSecret(r5)     // Catch: java.lang.Exception -> L9f
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Exception -> L9f
            java.security.Key r2 = (java.security.Key) r2     // Catch: java.lang.Exception -> L9f
            javax.crypto.spec.PBEParameterSpec r5 = new javax.crypto.spec.PBEParameterSpec     // Catch: java.lang.Exception -> L9f
            android.content.Context r6 = r8.FlutterError     // Catch: java.lang.Exception -> L9f
            android.content.ContentResolver r6 = r6.getContentResolver()     // Catch: java.lang.Exception -> L9f
            java.lang.String r7 = "android_id"
            java.lang.String r6 = android.provider.Settings.Secure.getString(r6, r7)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)     // Catch: java.lang.Exception -> L9f
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r4)     // Catch: java.lang.Exception -> L9f
            byte[] r6 = r6.getBytes(r7)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)     // Catch: java.lang.Exception -> L9f
            r7 = 20
            r5.<init>(r6, r7)     // Catch: java.lang.Exception -> L9f
            java.security.spec.AlgorithmParameterSpec r5 = (java.security.spec.AlgorithmParameterSpec) r5     // Catch: java.lang.Exception -> L9f
            r6 = 1
            r0.init(r6, r2, r5)     // Catch: java.lang.Exception -> L9f
            byte[] r9 = r0.doFinal(r9)     // Catch: java.lang.Exception -> L9f
            byte[] r9 = android.util.Base64.encode(r9, r1)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r4)     // Catch: java.lang.Exception -> L9f
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r3)     // Catch: java.lang.Exception -> L9f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)     // Catch: java.lang.Exception -> L9f
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L9f
            r1.<init>(r9, r0)     // Catch: java.lang.Exception -> L9f
            return r1
        L9f:
            r9 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences.IsEnabledMessage(java.lang.String):java.lang.String");
    }

    private String ColorUtils(String p0) {
        byte[] bArrDecode;
        int i = 2 % 2;
        try {
            if (p0 != null) {
                int i2 = Messages_gKt + 37;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                bArrDecode = Base64.decode(p0, 0);
            } else {
                bArrDecode = new byte[0];
                int i4 = ToggleMessage + 125;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("PBEWithMD5AndDES").generateSecret(new PBEKeySpec(FlutterError));
            Cipher cipher = Cipher.getInstance("PBEWithMD5AndDES");
            String string = Settings.Secure.getString(this.FlutterError.getContentResolver(), "android_id");
            Intrinsics.checkNotNullExpressionValue(string, "");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "");
            byte[] bytes = string.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            cipher.init(2, secretKeyGenerateSecret, new PBEParameterSpec(bytes, 20));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "");
            Charset charsetForName2 = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName2, "");
            p0 = new String(bArrDoFinal, charsetForName2);
        } catch (Exception e) {
            e.getMessage();
        }
        int i6 = Messages_gKt + 99;
        ToggleMessage = i6 % 128;
        int i7 = i6 % 2;
        return p0;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences$Companion;", "", "<init>", "()V", "", "FlutterError", "[C", "", "ColorUtils", "Z", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ObscuredSharedPreferences obscuredSharedPreferences = (ObscuredSharedPreferences) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 55;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SharedPreferences sharedPreferences = obscuredSharedPreferences.ColorUtils;
        int i5 = i2 + 99;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return sharedPreferences;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String p0, float p1) {
        return ((Float) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1927346039, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1927346040, ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this, p0, Float.valueOf(p1)})).floatValue();
    }

    protected final SharedPreferences IsEnabledMessage() {
        return (SharedPreferences) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 72395728, ImmutableDoubleArray.Builder.IsEnabledMessage(), -72395728, ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this});
    }

    private Editor IsEnabledMessageCompanion() {
        return (Editor) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1368831369, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1368831371, ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this});
    }

    static {
        int i = WakelockPlusApiCompanion + 17;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
