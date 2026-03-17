package br.com.xp.shared.legacy.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "", "name", "default", "enumValueOrNull", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnumValueOrNullKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final /* synthetic */ <T extends Enum<T>> T enumValueOrNull(String str, T t) {
        int length;
        int i;
        Enum r7;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullExpressionValue(StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase(), "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        if (enumArr != null) {
            int i3 = ColorUtils + 37;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                length = enumArr.length;
                i = 1;
            } else {
                length = enumArr.length;
                i = 0;
            }
            while (true) {
                if (i >= length) {
                    r7 = null;
                    break;
                }
                r7 = enumArr[i];
                Intrinsics.checkNotNullExpressionValue(StringExtensionsKt.ColorUtilsCompanion(r7.name()).toLowerCase(), "");
                if (!(!Intrinsics.areEqual(r8, r10))) {
                    break;
                }
                int i4 = IsEnabledMessage;
                int i5 = i4 + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                i++;
                int i7 = i4 + 97;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 4 % 3;
                }
            }
            if (r7 != null) {
                int i9 = ColorUtils + 115;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return (T) r7;
            }
        }
        int i11 = IsEnabledMessage + 91;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return t;
    }

    public static /* synthetic */ Enum enumValueOrNull$default(String str, Enum r7, int i, Object obj) {
        Enum r4;
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            r7 = null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        String lowerCase = StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        if (enumArr != null) {
            int length = enumArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    r4 = null;
                    break;
                }
                r4 = enumArr[i3];
                String lowerCase2 = StringExtensionsKt.ColorUtilsCompanion(r4.name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    break;
                }
                int i4 = ColorUtils + 65;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                i3++;
            }
            if (r4 != null) {
                int i6 = ColorUtils + 47;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return r4;
                }
                throw null;
            }
        }
        return r7;
    }
}
