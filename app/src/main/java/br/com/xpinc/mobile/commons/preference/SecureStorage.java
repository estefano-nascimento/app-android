package br.com.xpinc.mobile.commons.preference;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00068\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0013\u001a\u00020\u001a8\u0001@\u0001X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/mobile/commons/preference/OptionsEnum;", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "<init>", "(Landroid/content/Context;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Z", "IsEnabledMessage", "Ljava/lang/String;", "()Ljava/lang/String;", "ColorUtils", "(Ljava/lang/String;)V", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "()Landroid/content/SharedPreferences;", "(Landroid/content/SharedPreferences;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SecureStorage {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public SharedPreferences FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessage;

    public abstract boolean ColorUtilsCompanion(String p0);

    public abstract boolean FlutterError(String p0, String p1);

    public abstract boolean IsEnabledMessage(String p0);

    public abstract String IsEnabledMessageCompanion(String p0);

    public SecureStorage(Context context, Map<OptionsEnum, String> map, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = "SecureStorage";
    }

    private static final Unit ToggleMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(str, "");
        int i3 = 1 / 0;
        return Unit.INSTANCE;
    }

    public final SharedPreferences IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = this.FlutterError;
        if (sharedPreferences != null) {
            int i5 = i3 + 45;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 35 / 0;
            }
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = ColorUtils + 39;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessage(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.FlutterError = sharedPreferences;
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(str);
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return unitToggleMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
