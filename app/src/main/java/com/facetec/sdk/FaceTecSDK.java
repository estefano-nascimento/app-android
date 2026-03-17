package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.gj;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class FaceTecSDK {
    public static final String EXTRA_ID_SCAN_RESULTS = "facetecsdk.signup.idScanResult";
    public static final String EXTRA_SESSION_RESULTS = "facetecsdk.signup.sessionResult";
    public static final int REQUEST_CODE_SESSION = 1002;
    private static final boolean isMinimalLibrary = bj.d();
    static FaceTecCustomization a = new FaceTecCustomization();
    static FaceTecCustomization d = null;
    static FaceTecCustomization c = null;
    static b e = b.NORMAL;
    protected static int b = 0;
    protected static int h = 0;
    protected static int j = 0;

    public interface InitializeCallback {
        void onCompletion(boolean z);
    }

    enum b {
        NORMAL,
        LOW_LIGHT_FROM_PHX_FACE,
        LOW_LIGHT_FROM_PHX_ENV,
        LOW_LIGHT_FROM_SENSOR,
        BRIGHT_LIGHT
    }

    public static void setDynamicDimmingCustomization(FaceTecCustomization faceTecCustomization) {
        c = faceTecCustomization;
    }

    public static void setLowLightCustomization(FaceTecCustomization faceTecCustomization) {
        d = faceTecCustomization;
    }

    public static String version() {
        return "9.7.108";
    }

    public enum CameraPermissionStatus {
        GRANTED("Authorized"),
        NOT_YET_REQUESTED("Not Yet Requested"),
        DENIED("Denied");

        private final String c;

        @Override // java.lang.Enum
        public final String toString() {
            return this.c;
        }

        CameraPermissionStatus(String str) {
            this.c = str;
        }
    }

    static boolean b() {
        return e == b.LOW_LIGHT_FROM_PHX_FACE || e == b.LOW_LIGHT_FROM_PHX_ENV || e == b.LOW_LIGHT_FROM_SENSOR;
    }

    static boolean e() {
        return b() && d != null;
    }

    static boolean a() {
        return e == b.BRIGHT_LIGHT && c != null;
    }

    private FaceTecSDK() {
    }

    public static void initializeInDevelopmentMode(Context context, String str, String str2, InitializeCallback initializeCallback) throws Throwable {
        bj.c(context, str, str2, null, initializeCallback);
    }

    public static void initializeInProductionMode(Context context, String str, String str2, String str3, InitializeCallback initializeCallback) throws Throwable {
        bj.d(context, str, str2, str3, initializeCallback);
    }

    public static void deinitialize() throws Throwable {
        bj.a();
    }

    public static void setCustomization(FaceTecCustomization faceTecCustomization) {
        if (faceTecCustomization != null) {
            for (int i = 0; i < du.e.length(); i++) {
                try {
                    JSONObject jSONObject = du.e.getJSONObject(i);
                    String string = jSONObject.getString("overrideKey");
                    Cdo cdo = (Cdo) jSONObject.get("type");
                    if (faceTecCustomization.p.get(string) != null && faceTecCustomization.p.get(string).equals(jSONObject.getString("overrideValue"))) {
                        int i2 = AnonymousClass3.a[cdo.ordinal()];
                        if (i2 == 1) {
                            faceTecCustomization.a = true;
                        } else if (i2 == 2) {
                            faceTecCustomization.c = false;
                        } else if (i2 == 3) {
                            faceTecCustomization.e = true;
                        } else if (i2 == 4) {
                            faceTecCustomization.b = true;
                        } else if (i2 == 5) {
                            faceTecCustomization.d = true;
                            du.e(cdo);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (!d(faceTecCustomization.g.buttonBorderWidth)) {
                faceTecCustomization.g.buttonBorderWidth = -1;
            }
            if (!d(faceTecCustomization.i.buttonBorderWidth)) {
                faceTecCustomization.i.buttonBorderWidth = -1;
            }
            if (!d(faceTecCustomization.n.borderWidth)) {
                faceTecCustomization.n.borderWidth = -1;
            }
            if (!d(faceTecCustomization.i.captureScreenTextBackgroundBorderWidth)) {
                faceTecCustomization.i.captureScreenTextBackgroundBorderWidth = -1;
            }
            if (!d(faceTecCustomization.i.reviewScreenTextBackgroundBorderWidth)) {
                faceTecCustomization.i.reviewScreenTextBackgroundBorderWidth = -1;
            }
            if (!d(faceTecCustomization.g.retryScreenImageBorderWidth)) {
                faceTecCustomization.g.retryScreenImageBorderWidth = -1;
            }
            if (!d(faceTecCustomization.f.mainHeaderDividerLineWidth)) {
                faceTecCustomization.f.mainHeaderDividerLineWidth = -1;
            }
            if (!d(faceTecCustomization.f.inputFieldBorderWidth)) {
                faceTecCustomization.f.inputFieldBorderWidth = -1;
            }
            int i3 = faceTecCustomization.n.cornerRadius;
            boolean z = (i3 >= 0 && i3 <= 30) || i3 == -1;
            if (!z) {
                at.a("An error occurred while setting FaceTecCustomization due to a corner radius value set outside allowed range. Reverting corner radius value to default.");
            }
            if (!z) {
                faceTecCustomization.n.cornerRadius = -1;
            }
            if (!e(faceTecCustomization.l.cornerRadius)) {
                faceTecCustomization.l.cornerRadius = -1;
            }
            if (!e(faceTecCustomization.g.buttonCornerRadius)) {
                faceTecCustomization.g.buttonCornerRadius = -1;
            }
            if (!e(faceTecCustomization.i.buttonCornerRadius)) {
                faceTecCustomization.i.buttonCornerRadius = -1;
            }
            if (!e(faceTecCustomization.i.captureScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.i.captureScreenTextBackgroundCornerRadius = -1;
            }
            if (!e(faceTecCustomization.i.reviewScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.i.reviewScreenTextBackgroundCornerRadius = -1;
            }
            if (!e(faceTecCustomization.g.readyScreenTextBackgroundCornerRadius)) {
                faceTecCustomization.g.readyScreenTextBackgroundCornerRadius = -1;
            }
            if (!e(faceTecCustomization.g.retryScreenImageCornerRadius)) {
                faceTecCustomization.g.retryScreenImageCornerRadius = -1;
            }
            if (!e(faceTecCustomization.f.inputFieldCornerRadius)) {
                faceTecCustomization.f.inputFieldCornerRadius = -1;
            }
            if (!a(faceTecCustomization.k.strokeWidth)) {
                faceTecCustomization.k.strokeWidth = -1;
            }
            if (!a(faceTecCustomization.k.progressStrokeWidth)) {
                faceTecCustomization.k.progressStrokeWidth = -1;
            }
            int i4 = faceTecCustomization.k.progressRadialOffset;
            boolean z2 = (i4 >= 2 && i4 <= 20) || i4 == -1;
            if (!z2) {
                at.a("An error occurred while setting FaceTecCustomization due to a radial offset value set outside allowed range. Reverting radial offset value to default.");
            }
            if (!z2) {
                faceTecCustomization.k.progressRadialOffset = -1;
            }
            if (faceTecCustomization.g.retryScreenHeaderAttributedString != null && !faceTecCustomization.g.retryScreenHeaderAttributedString.isEmpty()) {
                dm.i(true);
            }
            if (faceTecCustomization.g.retryScreenSubtextAttributedString != null && !faceTecCustomization.g.retryScreenSubtextAttributedString.isEmpty()) {
                dm.j(true);
            }
            if (faceTecCustomization.g.readyScreenHeaderAttributedString != null && !faceTecCustomization.g.readyScreenHeaderAttributedString.isEmpty()) {
                dm.b(gj.AnonymousClass19.a(), -1814743289, gj.AnonymousClass19.a(), new Object[]{true}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1814743322);
            }
            if (faceTecCustomization.g.readyScreenSubtextAttributedString != null && !faceTecCustomization.g.readyScreenSubtextAttributedString.isEmpty()) {
                dm.h(true);
            }
            a = faceTecCustomization;
            bd.a();
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.FaceTecSDK$3, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Cdo.values().length];
            a = iArr;
            try {
                iArr[Cdo.CLICKABLE_READY_SCREEN_SUBTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Cdo.DEV_MODE_TAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Cdo.UNCONSTRAINED_GUIDANCE_STRING_LENGTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Cdo.STANDALONE_IDSCAN_WATERMARK_CUSTOMIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Cdo.ENABLE_SCREEN_CAPTURING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private static boolean d(int i) {
        boolean z = (i >= 0 && i <= 20) || i == -1;
        if (!z) {
            at.a("An error occurred while setting FaceTecCustomization due to a border width value set outside allowed range. Reverting border width value to default.");
        }
        return z;
    }

    private static boolean e(int i) {
        boolean z = (i >= 0 && i <= 40) || i == -1;
        if (!z) {
            at.a("An error occurred while setting FaceTecCustomization due to a corner radius value set outside allowed range. Reverting corner radius value to default.");
        }
        return z;
    }

    private static boolean a(int i) {
        boolean z = (i >= 2 && i <= 20) || i == -1;
        if (!z) {
            at.a("An error occurred while setting FaceTecCustomization due to a stroke width value set outside allowed range. Reverting stroke width value to default.");
        }
        return z;
    }

    public static FaceTecSDKStatus getStatus(Context context) {
        return (FaceTecSDKStatus) bj.e(new Object[]{context}, -1332564622, 1332564630, ft.c(), ft.c(), ft.c(), ft.c());
    }

    public static Long getLockoutEndTime(Context context) {
        return bj.a(context);
    }

    public static boolean isLockedOut(Context context) {
        return bj.b(context);
    }

    public static void preload(Context context) {
        bj.e(context, false);
    }

    @Deprecated
    public static void unload() throws Throwable {
        bj.a();
    }

    public static CameraPermissionStatus getCameraPermissionStatus(Context context) {
        return bj.d(context);
    }

    public static void setAuditTrailType(FaceTecAuditTrailType faceTecAuditTrailType) {
        bj.e(faceTecAuditTrailType);
    }

    public static void setMaxAuditTrailImages(FaceTecAuditTrailImagesToReturn faceTecAuditTrailImagesToReturn) {
        bj.c = faceTecAuditTrailImagesToReturn;
    }

    public static String createFaceTecAPIUserAgentString(String str) {
        return (String) bj.e(new Object[]{str}, -1029329835, 1029329840, ft.c(), ft.c(), ft.c(), ft.c());
    }

    public static void setDynamicStrings(Map<Integer, String> map) {
        dl.c(map);
    }

    public static void configureOCRLocalization(JSONObject jSONObject) {
        bj.d(jSONObject);
    }
}
