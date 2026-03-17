package br.com.xpinc.flutter.secure_storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences;
import br.com.xpinc.flutter.secure_storage.crypto.MasterKey;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR%\u0010\u0016\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001c"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStorageImpl;", "Lbr/com/xpinc/flutter/secure_storage/SecureStorage;", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/flutter/secure_storage/OptionsEnum;", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "<init>", "(Landroid/content/Context;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "FlutterError", "IsEnabledMessageCompanion", "()V", "Landroid/content/SharedPreferences;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/content/Context;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/Map;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SecureStorageImpl extends SecureStorage {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<OptionsEnum, String> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<String, Unit> ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SecureStorageImpl(Context context, Map map, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ToggleMessage + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            function1 = new Function1<String, Unit>() { // from class: br.com.xpinc.flutter.secure_storage.SecureStorageImpl.1
                private static int $ColorUtilsCompanion = 0;
                private static int $FlutterError = 1;
                private static int $IsEnabledMessage = 1;
                private static int $IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(String str) {
                    int i4 = 2 % 2;
                    int i5 = $IsEnabledMessage + 55;
                    $ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    ColorUtilsCompanion(str);
                    Unit unit = Unit.INSTANCE;
                    if (i6 == 0) {
                        return unit;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final void ColorUtilsCompanion(String str) {
                    int i4 = 2 % 2;
                    int i5 = $IsEnabledMessage + 107;
                    $ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Intrinsics.checkNotNullParameter(str, "");
                    int i7 = $IsEnabledMessage + 25;
                    $ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                }

                static {
                    int i4 = $IsEnabledMessageCompanion + 71;
                    $FlutterError = i4 % 128;
                    if (i4 % 2 == 0) {
                        throw null;
                    }
                }
            };
            int i4 = IsEnabledMessageCompanion + 83;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        this(context, map, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private SecureStorageImpl(Context context, Map<OptionsEnum, String> map, Function1<? super String, Unit> function1) {
        super(context, map, function1);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtilsCompanion = context;
        this.FlutterError = map;
        this.ColorUtils = function1;
        IsEnabledMessageCompanion();
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        try {
            String str = this.FlutterError.get(OptionsEnum.ColorUtils);
            if (str != null) {
                int i2 = IsEnabledMessageCompanion + 13;
                ToggleMessage = i2 % 128;
                int i3 = i2 % 2;
                if (str.length() > 0) {
                    int i4 = IsEnabledMessageCompanion + 9;
                    ToggleMessage = i4 % 128;
                    if (i4 % 2 == 0) {
                        IsEnabledMessageCompanion(str);
                        int i5 = 41 / 0;
                    } else {
                        IsEnabledMessageCompanion(str);
                    }
                }
            }
            Context applicationContext = this.ColorUtilsCompanion.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "");
            IsEnabledMessage(FlutterError(applicationContext));
        } catch (Exception unused) {
            this.ColorUtils.invoke("EncryptedSharedPreferences initialization failed");
        }
    }

    private final SharedPreferences FlutterError(Context p0) throws GeneralSecurityException, IOException {
        int i = 2 % 2;
        MasterKey.Builder builder = new MasterKey.Builder(p0);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setEncryptionPaddings("NoPadding").setBlockModes(CodePackage.GCM).setKeySize(256).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "");
        MasterKey masterKeyIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(keyGenParameterSpecBuild).IsEnabledMessageCompanion();
        EncryptedSharedPreferences.Companion companion = EncryptedSharedPreferences.INSTANCE;
        SharedPreferences sharedPreferencesIsEnabledMessage = EncryptedSharedPreferences.Companion.IsEnabledMessage(p0, FlutterError(), masterKeyIsEnabledMessageCompanion, EncryptedSharedPreferences.PrefKeyEncryptionScheme.ColorUtils, EncryptedSharedPreferences.PrefValueEncryptionScheme.ColorUtilsCompanion);
        int i2 = IsEnabledMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return sharedPreferencesIsEnabledMessage;
    }

    @Override // br.com.xpinc.flutter.secure_storage.SecureStorage
    public final boolean ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return IsEnabledMessage().contains(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage().contains(p0);
        throw null;
    }

    @Override // br.com.xpinc.flutter.secure_storage.SecureStorage
    public final String ColorUtils(String p0) throws Exception {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessage().getString(p0, null);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String string = IsEnabledMessage().getString(p0, null);
        int i3 = ToggleMessage + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    @Override // br.com.xpinc.flutter.secure_storage.SecureStorage
    public final boolean IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SharedPreferences.Editor editorEdit = IsEnabledMessage().edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "");
            editorEdit.putString(p0, p1);
            return editorEdit.commit();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SharedPreferences.Editor editorEdit2 = IsEnabledMessage().edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit2, "");
        editorEdit2.putString(p0, p1);
        int i3 = 29 / 0;
        return editorEdit2.commit();
    }

    @Override // br.com.xpinc.flutter.secure_storage.SecureStorage
    public final boolean FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            SharedPreferences.Editor editorEdit = IsEnabledMessage().edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "");
            editorEdit.remove(p0);
            return editorEdit.commit();
        }
        Intrinsics.checkNotNullParameter(p0, "");
        SharedPreferences.Editor editorEdit2 = IsEnabledMessage().edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit2, "");
        editorEdit2.remove(p0);
        editorEdit2.commit();
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
