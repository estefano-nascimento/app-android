package br.com.xp.shared.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "", "name", "default", "enumValueOrNull", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class EnumValueOrNullKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0052 A[PHI: r1 r7
      0x0052: PHI (r1v10 java.lang.Enum[]) = (r1v9 java.lang.Enum[]), (r1v16 java.lang.Enum[]) binds: [B:8:0x0050, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v12 java.lang.String) binds: [B:8:0x0050, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ <T extends java.lang.Enum<T>> T enumValueOrNull(java.lang.String r7, T r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.extensions.EnumValueOrNullKt.FlutterError
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xp.shared.extensions.EnumValueOrNullKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = "T"
            java.lang.String r3 = ""
            if (r1 == 0) goto L32
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            java.lang.String r7 = br.com.xp.shared.extensions.StringExtensionsKt.ColorUtilsCompanion(r7)
            java.lang.String r7 = r7.toLowerCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r0, r2)
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            java.lang.Object[] r1 = r1.getEnumConstants()
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            if (r1 == 0) goto La3
            goto L52
        L32:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            java.lang.String r7 = br.com.xp.shared.extensions.StringExtensionsKt.ColorUtilsCompanion(r7)
            java.lang.String r7 = r7.toLowerCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            r1 = 4
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r1, r2)
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            java.lang.Class r1 = (java.lang.Class) r1
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            java.lang.Object[] r1 = r1.getEnumConstants()
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            if (r1 == 0) goto La3
        L52:
            int r2 = br.com.xp.shared.extensions.EnumValueOrNullKt.FlutterError
            int r4 = r2 + 29
            int r5 = r4 % 128
            br.com.xp.shared.extensions.EnumValueOrNullKt.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L60
            int r4 = r1.length
            r5 = 1
            goto L62
        L60:
            int r4 = r1.length
            r5 = 0
        L62:
            int r2 = r2 + 67
            int r6 = r2 % 128
            br.com.xp.shared.extensions.EnumValueOrNullKt.IsEnabledMessage = r6
            int r2 = r2 % r0
        L69:
            if (r5 >= r4) goto L92
            r2 = r1[r5]
            r6 = r2
            java.lang.Enum r6 = (java.lang.Enum) r6
            java.lang.String r6 = r2.name()
            java.lang.String r6 = br.com.xp.shared.extensions.StringExtensionsKt.ColorUtilsCompanion(r6)
            java.lang.String r6 = r6.toLowerCase()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L86
            goto L9c
        L86:
            int r2 = br.com.xp.shared.extensions.EnumValueOrNullKt.IsEnabledMessage
            int r2 = r2 + 7
            int r6 = r2 % 128
            br.com.xp.shared.extensions.EnumValueOrNullKt.FlutterError = r6
            int r2 = r2 % r0
            int r5 = r5 + 1
            goto L69
        L92:
            int r7 = br.com.xp.shared.extensions.EnumValueOrNullKt.FlutterError
            int r7 = r7 + 55
            int r1 = r7 % 128
            br.com.xp.shared.extensions.EnumValueOrNullKt.IsEnabledMessage = r1
            int r7 = r7 % r0
            r2 = 0
        L9c:
            r7 = r2
            java.lang.Enum r7 = (java.lang.Enum) r7
            if (r2 == 0) goto La3
            r8 = r2
            goto La6
        La3:
            r7 = r8
            java.lang.Enum r7 = (java.lang.Enum) r7
        La6:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.extensions.EnumValueOrNullKt.enumValueOrNull(java.lang.String, java.lang.Enum):java.lang.Enum");
    }

    public static /* synthetic */ Enum enumValueOrNull$default(String str, Enum r7, int i, Object obj) {
        int i2 = 2 % 2;
        Enum r0 = null;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            r7 = null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        String lowerCase = StringExtensionsKt.ColorUtilsCompanion(str).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        Enum[] enumArr = (Enum[]) Enum.class.getEnumConstants();
        if (enumArr != null) {
            int length = enumArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                Enum r4 = enumArr[i5];
                String lowerCase2 = StringExtensionsKt.ColorUtilsCompanion(r4.name()).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
                if (Intrinsics.areEqual(lowerCase2, lowerCase)) {
                    r0 = r4;
                    break;
                }
                i5++;
            }
            if (r0 != null) {
                return r0;
            }
        }
        int i6 = IsEnabledMessage + 37;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return r7;
    }
}
