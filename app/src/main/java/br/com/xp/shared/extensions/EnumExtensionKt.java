package br.com.xp.shared.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a2\u0010\u0005\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a,\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0007"}, d2 = {"", "T", "", "name", "default", "enumValueOrNull", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "(Ljava/lang/String;)Ljava/lang/Enum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnumExtensionKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(String str, T t) {
        Enum r5;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(t, "");
        String lowerCase = StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        if (enumArr != null) {
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int length = enumArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    r5 = null;
                    break;
                }
                r5 = enumArr[i4];
                String lowerCase2 = StringExtensionsKt.ColorUtilsCompanion(r5.name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    break;
                }
                int i5 = IsEnabledMessageCompanion + 121;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                i4++;
            }
            if (r5 != null) {
                return (T) r5;
            }
        }
        int i7 = ColorUtils + 113;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return t;
    }

    public static final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(String str) {
        int length;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullExpressionValue(StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase(), "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        T t = null;
        if (enumArr != null) {
            int i5 = ColorUtils + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                length = enumArr.length;
                i = 1;
            } else {
                length = enumArr.length;
                i = 0;
            }
            while (true) {
                if (i >= length) {
                    break;
                }
                int i6 = IsEnabledMessageCompanion + 63;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                Enum r7 = enumArr[i];
                Intrinsics.checkNotNullExpressionValue(StringExtensionsKt.ColorUtilsCompanion(r7.name()).toLowerCase(), "");
                if (!(!Intrinsics.areEqual(r8, r9))) {
                    t = (T) r7;
                    break;
                }
                i++;
            }
        }
        int i8 = IsEnabledMessageCompanion + 5;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return t;
    }
}
