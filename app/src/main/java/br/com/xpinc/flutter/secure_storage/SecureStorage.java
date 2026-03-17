package br.com.xpinc.flutter.secure_storage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B>\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0019\b\u0002\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u000f\u001a\u00020\u00168\u0001@\u0001X\u0080.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018\"\u0004\b\u0014\u0010\u0019R\"\u0010\u0011\u001a\u00020\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u001a\u0010\u001d"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/SecureStorage;", "", "Landroid/content/Context;", "p0", "", "Lbr/com/xpinc/flutter/secure_storage/OptionsEnum;", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "<init>", "(Landroid/content/Context;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "FlutterError", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "()Landroid/content/SharedPreferences;", "(Landroid/content/SharedPreferences;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "()Ljava/lang/String;", "(Ljava/lang/String;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SecureStorage {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public SharedPreferences ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String FlutterError;

    public abstract String ColorUtils(String p0);

    public abstract boolean ColorUtilsCompanion(String p0);

    public abstract boolean FlutterError(String p0);

    public abstract boolean IsEnabledMessage(String p0, String p1);

    /* JADX INFO: renamed from: br.com.xpinc.flutter.secure_storage.SecureStorage$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<String, Unit> {
        private static int $ColorUtils = 1;
        private static int $ColorUtilsCompanion = 1;
        private static int $IsEnabledMessage;
        private static int $IsEnabledMessageCompanion;
        public static final AnonymousClass1 FlutterError = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(String str) {
            Unit unit;
            int i = 2 % 2;
            int i2 = $IsEnabledMessage + 21;
            $ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(str);
            if (i3 == 0) {
                unit = Unit.INSTANCE;
                int i4 = 51 / 0;
            } else {
                unit = Unit.INSTANCE;
            }
            int i5 = $ColorUtilsCompanion + 59;
            $IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return unit;
        }

        public final void IsEnabledMessageCompanion(String str) {
            int i = 2 % 2;
            int i2 = $IsEnabledMessage + 9;
            $ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            int i4 = $ColorUtilsCompanion + 111;
            $IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 66 / 0;
            }
        }

        AnonymousClass1() {
            super(1);
        }

        static {
            int i = $ColorUtils + 33;
            $IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 89 / 0;
            }
        }
    }

    public SecureStorage(Context context, Map<OptionsEnum, String> map, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.FlutterError = "SecureStorage";
    }

    public final SharedPreferences IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SharedPreferences sharedPreferences = this.ColorUtilsCompanion;
        Object obj = null;
        if (sharedPreferences != null) {
            int i5 = i2 + 5;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return sharedPreferences;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = ColorUtils + 69;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 90 / 0;
        }
        return null;
    }

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
        int i4 = IsEnabledMessage + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessage(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.ColorUtilsCompanion = sharedPreferences;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
