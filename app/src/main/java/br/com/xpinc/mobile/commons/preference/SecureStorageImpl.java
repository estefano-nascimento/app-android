package br.com.xpinc.mobile.commons.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences;
import br.com.xpinc.mobile.commons.preference.crypto.MasterKey;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR%\u0010\u0011\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/SecureStorageImpl;", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/mobile/commons/preference/OptionsEnum;", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "<init>", "(Landroid/content/Context;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "()V", "Landroid/content/SharedPreferences;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "(Ljava/lang/String;)Z", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Z", "IsEnabledMessage", "Landroid/content/Context;", "Ljava/util/Map;", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SecureStorageImpl extends SecureStorage {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<OptionsEnum, String> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtilsCompanion;

    public /* synthetic */ SecureStorageImpl(Context context, Map map, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.preference.SecureStorageImpl$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 77;
                    IsEnabledMessage = i3 % 128;
                    String str = (String) obj;
                    if (i3 % 2 != 0) {
                        return SecureStorageImpl.WakelockPlusApiCompanion(str);
                    }
                    SecureStorageImpl.WakelockPlusApiCompanion(str);
                    throw null;
                }
            };
            int i2 = ToggleMessageCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        this(context, map, function1);
    }

    private static final Unit ToggleMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SecureStorageImpl(Context context, Map<OptionsEnum, String> map, Function1<? super String, Unit> function1) {
        super(context, map, function1);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = map;
        this.ColorUtilsCompanion = function1;
        ColorUtils();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        try {
            String str = this.IsEnabledMessageCompanion.get(OptionsEnum.FlutterError);
            if (str != null && str.length() > 0) {
                int i2 = ToggleMessageCompanion + 13;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtils(str);
                    int i3 = 41 / 0;
                } else {
                    ColorUtils(str);
                }
            }
            Context applicationContext = this.FlutterError.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            IsEnabledMessage(ColorUtilsCompanion(applicationContext));
            int i4 = ToggleMessageCompanion + 71;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception unused) {
            this.ColorUtilsCompanion.invoke("EncryptedSharedPreferences initialization failed");
        }
    }

    private final SharedPreferences ColorUtilsCompanion(Context p0) throws GeneralSecurityException, IOException {
        int i = 2 % 2;
        MasterKey.Builder builder = new MasterKey.Builder(p0);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes(CodePackage.GCM).setKeySize(256).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "");
        MasterKey masterKeyColorUtilsCompanion = builder.ColorUtils(keyGenParameterSpecBuild).ColorUtilsCompanion();
        EncryptedSharedPreferences.Companion companion = EncryptedSharedPreferences.INSTANCE;
        SharedPreferences sharedPreferencesFlutterError = EncryptedSharedPreferences.Companion.FlutterError(p0, IsEnabledMessage(), masterKeyColorUtilsCompanion, EncryptedSharedPreferences.PrefKeyEncryptionScheme.FlutterError, EncryptedSharedPreferences.PrefValueEncryptionScheme.FlutterError);
        int i2 = ColorUtils + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sharedPreferencesFlutterError;
    }

    @Override // br.com.xpinc.mobile.commons.preference.SecureStorage
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return IsEnabledMessageCompanion().contains(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        int i3 = 14 / 0;
        return IsEnabledMessageCompanion().contains(p0);
    }

    @Override // br.com.xpinc.mobile.commons.preference.SecureStorage
    public final String IsEnabledMessageCompanion(String p0) throws Exception {
        String string;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            string = IsEnabledMessageCompanion().getString(p0, null);
            int i3 = 52 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            string = IsEnabledMessageCompanion().getString(p0, null);
        }
        int i4 = ColorUtils + 63;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    @Override // br.com.xpinc.mobile.commons.preference.SecureStorage
    public final boolean FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SharedPreferences.Editor editorEdit = IsEnabledMessageCompanion().edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        editorEdit.putString(p0, p1);
        boolean zCommit = editorEdit.commit();
        int i4 = ToggleMessageCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return zCommit;
    }

    @Override // br.com.xpinc.mobile.commons.preference.SecureStorage
    public final boolean IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SharedPreferences.Editor editorEdit = IsEnabledMessageCompanion().edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        editorEdit.remove(p0);
        boolean zCommit = editorEdit.commit();
        int i4 = ToggleMessageCompanion + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zCommit;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(str);
        int i4 = ColorUtils + 121;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }
}
