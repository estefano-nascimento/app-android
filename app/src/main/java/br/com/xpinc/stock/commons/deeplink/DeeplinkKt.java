package br.com.xpinc.stock.commons.deeplink;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import io.grpc.SynchronizationContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\r\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u0004\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u0004\u0010\n"}, d2 = {"", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "()Ljava/lang/String;", "Landroid/content/Context;", "", "FlutterError", "(Landroid/content/Context;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = (~(i7 | i2)) | i9 | (~(i8 | i2));
        int i11 = ~i2;
        int i12 = (~(i8 | i11)) | i9;
        int i13 = (~(i11 | i7)) | i4;
        int i14 = i + i4 + i5 + ((-700610695) * i3) + ((-1151578525) * i6);
        int i15 = i14 * i14;
        int i16 = (1165304685 * i) + 1030029312 + ((-1366800679) * i4) + (i10 * (-1762861932)) + (i12 * (-1762861932)) + ((-1762861932) * i13) + ((-597557248) * i5) + ((-665714688) * i3) + (367394816 * i6) + (374145024 * i15);
        int i17 = ((i * 323709325) - 650539883) + (i4 * 323709049) + (i10 * 276) + (i12 * 276) + (i13 * 276) + (i5 * 323709601) + (i3 * (-499299047)) + (i6 * 1568885315) + (i15 * (-395509760));
        if (i16 + (i17 * i17 * (-772603904)) == 1) {
            return ColorUtils(objArr);
        }
        String str = (String) objArr[0];
        int i18 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("stock-tabbar?index=0");
        String string = sb.toString();
        int i19 = ColorUtils + 109;
        ColorUtilsCompanion = i19 % 128;
        int i20 = i19 % 2;
        return string;
    }

    public static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("stock-tabbar?index=2");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public static final void FlutterError(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(DeeplinkExtensionsKt.IsEnabledMessageCompanion(FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xpinc.stock.commons.deeplink.DeeplinkKt$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 61;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DeeplinkKt.ColorUtilsCompanion((Intent) obj);
                int i5 = IsEnabledMessageCompanion + 49;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }), context);
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 21 / 0;
        }
    }

    private static final Unit IsEnabledMessageCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.setFlags(268468224);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public static final void IsEnabledMessage(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(DeeplinkExtensionsKt.IsEnabledMessageCompanion("appxpinvestimentos://stock-tabbar?index=0"), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xpinc.stock.commons.deeplink.DeeplinkKt$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) DeeplinkKt.ColorUtilsCompanion(new Object[]{(Intent) obj}, 1436521476, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1436521475, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError());
                int i5 = IsEnabledMessageCompanion + 27;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }), context);
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.setFlags(268468224);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Intent intent = (Intent) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(intent);
            throw null;
        }
        Unit unitFlutterError = FlutterError(intent);
        int i3 = ColorUtilsCompanion + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static final String IsEnabledMessage(String str) {
        return (String) ColorUtilsCompanion(new Object[]{str}, -1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), 1758213318, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError());
    }

    public static final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return "appxpinvestimentos://stocks/positions";
    }

    public static final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return "appxpinvestimentos://stocks/orders?isInternalDeeplink=true";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(Intent intent) {
        return (Unit) ColorUtilsCompanion(new Object[]{intent}, 1436521476, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), -1436521475, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(intent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(intent);
        int i3 = ColorUtilsCompanion + 41;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
