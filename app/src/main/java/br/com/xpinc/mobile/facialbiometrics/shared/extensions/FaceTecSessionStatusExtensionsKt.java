package br.com.xpinc.mobile.facialbiometrics.shared.extensions;

import com.facetec.sdk.FaceTecSessionStatus;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/facetec/sdk/FaceTecSessionStatus;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;", "ColorUtils", "(Lcom/facetec/sdk/FaceTecSessionStatus;)Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserStatusReasonEnum;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FaceTecSessionStatusExtensionsKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum ColorUtils(com.facetec.sdk.FaceTecSessionStatus r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.ColorUtilsCompanion
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 98
            int r1 = r1 / 0
            if (r3 != 0) goto L19
            goto L17
        L15:
            if (r3 != 0) goto L19
        L17:
            r3 = -1
            goto L21
        L19:
            int[] r1 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r1[r3]
        L21:
            switch(r3) {
                case 1: goto L2d;
                case 2: goto L2d;
                case 3: goto L2a;
                case 4: goto L2a;
                case 5: goto L2a;
                case 6: goto L27;
                default: goto L24;
            }
        L24:
            br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum r3 = br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum.DEVICE_FAILURES_BY_FACETEC_SDK
            goto L38
        L27:
            br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum r3 = br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum.MISSING_PERMISSION_IN_APP
            goto L38
        L2a:
            br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum r3 = br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum.CUSTOMER_ABANDONED_EXPERIENCE
            goto L38
        L2d:
            br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum r3 = br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum.DEVICE_FAILURES_BY_FACIAL_BIOMETRICS_SDK
            int r1 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
        L38:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.shared.extensions.FaceTecSessionStatusExtensionsKt.ColorUtils(com.facetec.sdk.FaceTecSessionStatus):br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserStatusReasonEnum");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[FaceTecSessionStatus.values().length];
            try {
                iArr[FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FaceTecSessionStatus.ENCRYPTION_KEY_INVALID.ordinal()] = 2;
                int i = ColorUtilsCompanion + 111;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED_VIA_CLICKABLE_READY_SCREEN_SUBTEXT.ordinal()] = 3;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 55;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
