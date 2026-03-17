package com.facetec.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class FaceTecCustomization {
    public static int activityThemeId;
    public static String overrideResultScreenSuccessMessage;
    static HashMap<dt, String> q;
    static HashMap<cz, String> t;
    boolean a;
    boolean b;
    boolean c;
    boolean d;
    boolean e;
    public boolean enableOfficialIDPhoto;
    public int exitAnimationSuccessResourceID;
    public int exitAnimationUnsuccessResourceID;
    FaceTecOCRConfirmationCustomization f;
    FaceTecGuidanceCustomization g;
    FaceTecResultScreenCustomization h;
    FaceTecIDScanCustomization i;
    FaceTecOverlayCustomization j;
    FaceTecOvalCustomization k;
    FaceTecFeedbackCustomization l;
    FaceTecInitialLoadingAnimationCustomization m;
    FaceTecFrameCustomization n;

    /* JADX INFO: renamed from: o */
    FaceTecCancelButtonCustomization f123o;
    Map<String, String> p;
    FaceTecExitAnimationStyle r;
    FaceTecExitAnimationStyle s;
    public FaceTecSecurityWatermarkImage securityWatermarkImage;
    public FaceTecVocalGuidanceCustomization vocalGuidanceCustomization;

    public final FaceTecCancelButtonCustomization getCancelButtonCustomization() {
        return this.f123o;
    }

    public final FaceTecExitAnimationStyle getExitAnimationSuccessCustom() {
        return this.s;
    }

    public final FaceTecExitAnimationStyle getExitAnimationUnsuccessCustom() {
        return this.r;
    }

    public final FaceTecFeedbackCustomization getFeedbackCustomization() {
        return this.l;
    }

    public final FaceTecFrameCustomization getFrameCustomization() {
        return this.n;
    }

    public final FaceTecGuidanceCustomization getGuidanceCustomization() {
        return this.g;
    }

    public final FaceTecIDScanCustomization getIdScanCustomization() {
        return this.i;
    }

    public final FaceTecInitialLoadingAnimationCustomization getInitialLoadingAnimationCustomization() {
        return this.m;
    }

    public final FaceTecOCRConfirmationCustomization getOcrConfirmationCustomization() {
        return this.f;
    }

    public final FaceTecOvalCustomization getOvalCustomization() {
        return this.k;
    }

    public final FaceTecOverlayCustomization getOverlayCustomization() {
        return this.j;
    }

    public final FaceTecResultScreenCustomization getResultScreenCustomization() {
        return this.h;
    }

    public static void setIDScanResultScreenMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        HashMap<cz, String> map = new HashMap<>();
        t = map;
        map.put(cz.IDSCAN_RETRY_FACE_DID_NOT_MATCH, str11);
        t.put(cz.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE, str12);
        t.put(cz.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH, str13);
        t.put(cz.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED, str14);
        t.put(cz.IDSCAN_SKIP_OR_ERROR_NFC, str15);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE, str);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT, str2);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT, str3);
        t.put(cz.IDSCAN_SUCCESS_BACK_SIDE, str4);
        t.put(cz.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT, str5);
        t.put(cz.IDSCAN_SUCCESS_PASSPORT, str6);
        t.put(cz.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT, str7);
        t.put(cz.IDSCAN_SUCCESS_USER_CONFIRMATION, str8);
        t.put(cz.IDSCAN_SUCCESS_NFC, str9);
        t.put(cz.IDSCAN_SUCCESS_ADDITIONAL_REVIEW, str10);
    }

    @Deprecated
    public static void setIDScanResultScreenMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        at.a(String.format("FaceTec SDK Deprecated Method Warning:  The %s function with these arguments is deprecated, please use the updated overload in order to customize all available strings.", "setIDScanResultScreenMessageOverrides"));
        HashMap<cz, String> map = new HashMap<>();
        t = map;
        map.put(cz.IDSCAN_RETRY_FACE_DID_NOT_MATCH, str10);
        t.put(cz.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE, str11);
        t.put(cz.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH, str12);
        t.put(cz.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED, str13);
        t.put(cz.IDSCAN_SKIP_OR_ERROR_NFC, str14);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE, str);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT, str2);
        t.put(cz.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT, str3);
        t.put(cz.IDSCAN_SUCCESS_BACK_SIDE, str4);
        t.put(cz.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT, str5);
        t.put(cz.IDSCAN_SUCCESS_PASSPORT, str6);
        t.put(cz.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT, str7);
        t.put(cz.IDSCAN_SUCCESS_USER_CONFIRMATION, str8);
        t.put(cz.IDSCAN_SUCCESS_NFC, str9);
    }

    public static void setIDScanUploadMessageOverrides(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        HashMap<dt, String> map = new HashMap<>();
        q = map;
        map.put(dt.IDSCAN_FRONT_SIDE_UPLOAD_STARTED, str);
        q.put(dt.IDSCAN_FRONT_SIDE_STILL_UPLOADING, str2);
        q.put(dt.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE, str3);
        q.put(dt.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING, str4);
        q.put(dt.IDSCAN_BACK_SIDE_UPLOAD_STARTED, str5);
        q.put(dt.IDSCAN_BACK_SIDE_STILL_UPLOADING, str6);
        q.put(dt.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE, str7);
        q.put(dt.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING, str8);
        q.put(dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_STARTED, str9);
        q.put(dt.IDSCAN_USER_CONFIRMED_INFO_STILL_UPLOADING, str10);
        q.put(dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_RESPONSE, str11);
        q.put(dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_PROCESSING, str12);
        q.put(dt.NFC_UPLOAD_STARTED, str13);
        q.put(dt.NFC_STILL_UPLOADING, str14);
        q.put(dt.NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE, str15);
        q.put(dt.NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING, str16);
        q.put(dt.SKIPPED_NFC_UPLOAD_STARTED, str17);
        q.put(dt.SKIPPED_NFC_STILL_UPLOADING, str18);
        q.put(dt.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE, str19);
        q.put(dt.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING, str20);
    }

    public FaceTecCustomization(Map<String, String> map) {
        this.c = true;
        this.a = false;
        this.e = false;
        this.b = false;
        this.d = false;
        this.enableOfficialIDPhoto = false;
        this.n = new FaceTecFrameCustomization();
        this.l = new FaceTecFeedbackCustomization();
        this.k = new FaceTecOvalCustomization();
        this.f123o = new FaceTecCancelButtonCustomization();
        this.g = new FaceTecGuidanceCustomization();
        this.h = new FaceTecResultScreenCustomization();
        this.j = new FaceTecOverlayCustomization();
        this.i = new FaceTecIDScanCustomization();
        this.f = new FaceTecOCRConfirmationCustomization();
        this.m = new FaceTecInitialLoadingAnimationCustomization();
        this.s = FaceTecExitAnimationStyle.RIPPLE_OUT;
        this.r = FaceTecExitAnimationStyle.NONE;
        this.exitAnimationUnsuccessResourceID = -1;
        this.exitAnimationSuccessResourceID = -1;
        this.p = map;
        this.securityWatermarkImage = FaceTecSecurityWatermarkImage.FACETEC_ZOOM;
        this.vocalGuidanceCustomization = new FaceTecVocalGuidanceCustomization();
    }

    public FaceTecCustomization() {
        this(new HashMap());
    }

    public final void setExitAnimationSuccessCustom(FaceTecExitAnimationStyle faceTecExitAnimationStyle) {
        if (faceTecExitAnimationStyle == null) {
            faceTecExitAnimationStyle = FaceTecExitAnimationStyle.CIRCLE_FADE;
        }
        this.s = faceTecExitAnimationStyle;
        FaceTecExitAnimationStyle faceTecExitAnimationStyle2 = FaceTecExitAnimationStyle.CIRCLE_FADE;
    }

    public final void setExitAnimationUnsuccessCustom(FaceTecExitAnimationStyle faceTecExitAnimationStyle) {
        if (faceTecExitAnimationStyle == null) {
            faceTecExitAnimationStyle = FaceTecExitAnimationStyle.CIRCLE_FADE;
        }
        this.r = faceTecExitAnimationStyle;
        FaceTecExitAnimationStyle faceTecExitAnimationStyle2 = FaceTecExitAnimationStyle.CIRCLE_FADE;
    }

    public final void setFrameCustomization(FaceTecFrameCustomization faceTecFrameCustomization) {
        if (faceTecFrameCustomization == null) {
            faceTecFrameCustomization = new FaceTecFrameCustomization();
        }
        this.n = faceTecFrameCustomization;
    }

    public final void setFeedbackCustomization(FaceTecFeedbackCustomization faceTecFeedbackCustomization) {
        if (faceTecFeedbackCustomization == null) {
            faceTecFeedbackCustomization = new FaceTecFeedbackCustomization();
        }
        this.l = faceTecFeedbackCustomization;
    }

    public final void setOvalCustomization(FaceTecOvalCustomization faceTecOvalCustomization) {
        if (faceTecOvalCustomization == null) {
            faceTecOvalCustomization = new FaceTecOvalCustomization();
        }
        this.k = faceTecOvalCustomization;
    }

    public final void setCancelButtonCustomization(FaceTecCancelButtonCustomization faceTecCancelButtonCustomization) {
        if (faceTecCancelButtonCustomization == null) {
            faceTecCancelButtonCustomization = new FaceTecCancelButtonCustomization();
        }
        this.f123o = faceTecCancelButtonCustomization;
    }

    public final void setGuidanceCustomization(FaceTecGuidanceCustomization faceTecGuidanceCustomization) {
        if (faceTecGuidanceCustomization == null) {
            faceTecGuidanceCustomization = new FaceTecGuidanceCustomization();
        }
        this.g = faceTecGuidanceCustomization;
    }

    public final void setResultScreenCustomization(FaceTecResultScreenCustomization faceTecResultScreenCustomization) {
        if (faceTecResultScreenCustomization == null) {
            faceTecResultScreenCustomization = new FaceTecResultScreenCustomization();
        }
        this.h = faceTecResultScreenCustomization;
    }

    public final void setOverlayCustomization(FaceTecOverlayCustomization faceTecOverlayCustomization) {
        if (faceTecOverlayCustomization == null) {
            faceTecOverlayCustomization = new FaceTecOverlayCustomization();
        }
        this.j = faceTecOverlayCustomization;
    }

    public final void setIdScanCustomization(FaceTecIDScanCustomization faceTecIDScanCustomization) {
        if (faceTecIDScanCustomization == null) {
            faceTecIDScanCustomization = new FaceTecIDScanCustomization();
        }
        this.i = faceTecIDScanCustomization;
    }

    public final void setOcrConfirmationCustomization(FaceTecOCRConfirmationCustomization faceTecOCRConfirmationCustomization) {
        if (faceTecOCRConfirmationCustomization == null) {
            faceTecOCRConfirmationCustomization = new FaceTecOCRConfirmationCustomization();
        }
        this.f = faceTecOCRConfirmationCustomization;
    }

    public final void setInitialLoadingAnimationCustomization(FaceTecInitialLoadingAnimationCustomization faceTecInitialLoadingAnimationCustomization) {
        if (faceTecInitialLoadingAnimationCustomization == null) {
            faceTecInitialLoadingAnimationCustomization = new FaceTecInitialLoadingAnimationCustomization();
        }
        this.m = faceTecInitialLoadingAnimationCustomization;
    }
}
