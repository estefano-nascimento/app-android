package br.com.xp.shared.legacy.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a2\u0010\u0005\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0007"}, d2 = {"", "T", "", "name", "default", "enumValueOrNull", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "(Ljava/lang/String;)Ljava/lang/Enum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnumExtensionKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(String str, T t) {
        Enum r5;
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(t, "");
        String lowerCase = StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        if (enumArr != null) {
            int length = enumArr.length;
            int i4 = 0;
            while (true) {
                r5 = null;
                if (i4 >= length) {
                    break;
                }
                int i5 = FlutterError + 75;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    String lowerCase2 = StringExtensionsKt.ColorUtilsCompanion(enumArr[i4].name()).toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                    Intrinsics.areEqual(lowerCase2, lowerCase);
                    throw null;
                }
                r5 = enumArr[i4];
                String lowerCase3 = StringExtensionsKt.ColorUtilsCompanion(r5.name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
                if (Intrinsics.areEqual(lowerCase3, lowerCase)) {
                    break;
                }
                i4++;
            }
            if (r5 != null) {
                return (T) r5;
            }
        }
        return t;
    }

    public static final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String lowerCase = StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        T t = null;
        if (enumArr != null) {
            int length = enumArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                int i3 = IsEnabledMessageCompanion + 97;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Enum r6 = enumArr[i2];
                String lowerCase2 = StringExtensionsKt.ColorUtilsCompanion(r6.name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    t = (T) r6;
                    break;
                }
                int i5 = FlutterError + 71;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                i2++;
            }
        }
        return t;
    }
}
