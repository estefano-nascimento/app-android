package br.com.xpinc.mobile.commons.extensions;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/CPFUtils;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CPFUtils {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long[] ColorUtils = {0, 11111111111L, 22222222222L, 33333333333L, 44444444444L, 55555555555L, 66666666666L, 77777777777L, 88888888888L, 99999999999L, 191, 12345678909L};

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/CPFUtils$Companion;", "", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "", "ColorUtils", "[J"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static boolean ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strColorUtils = MasksUtilsKt.ColorUtils(p0);
            if (strColorUtils.length() != 11) {
                int i2 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            try {
                if (!(!ArraysKt.contains(CPFUtils.IsEnabledMessageCompanion(), Long.parseLong(strColorUtils)))) {
                    int i4 = ColorUtilsCompanion + 99;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                int iColorUtilsCompanion = CharExtKt.ColorUtilsCompanion(strColorUtils.charAt(9));
                int iColorUtilsCompanion2 = CharExtKt.ColorUtilsCompanion(strColorUtils.charAt(10));
                int[] iArr = new int[9];
                for (int i6 = 0; i6 < 9; i6++) {
                    int i7 = ColorUtilsCompanion + 23;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    iArr[i6] = CharExtKt.ColorUtilsCompanion(strColorUtils.charAt(i6));
                }
                int[] iArr2 = new int[9];
                int i9 = 0;
                int i10 = 10;
                while (i10 >= 2) {
                    iArr2[i9] = iArr[i9] * i10;
                    i10--;
                    i9++;
                }
                int iSum = 11 - (ArraysKt.sum(iArr2) % 11);
                if (iSum > 9) {
                    iSum = 0;
                }
                if (iSum != iColorUtilsCompanion) {
                    return false;
                }
                int[] iArrCopyOf = Arrays.copyOf(iArr, 10);
                Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
                iArrCopyOf[9] = iColorUtilsCompanion;
                int[] iArr3 = new int[10];
                int i11 = 11;
                int i12 = 0;
                while (i11 >= 2) {
                    iArr3[i12] = iArrCopyOf[i12] * i11;
                    i11--;
                    i12++;
                }
                int iSum2 = 11 - (ArraysKt.sum(iArr3) % 11);
                if (iSum2 > 9) {
                    iSum2 = 0;
                }
                return iSum2 == iColorUtilsCompanion2;
            } catch (Exception unused) {
                return false;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ long[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long[] jArr = ColorUtils;
        int i4 = i2 + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return jArr;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
