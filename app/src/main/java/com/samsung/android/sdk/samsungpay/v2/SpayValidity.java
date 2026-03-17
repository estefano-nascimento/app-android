package com.samsung.android.sdk.samsungpay.v2;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.BuildConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.card.GetCardListener;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.AmountBoxControl;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetControl;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.SheetItem;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class SpayValidity {
    public static final int ERROR_NONE_INTERNAL = -999;
    private static final String TAG = "SPAYSDK:SpayValidity";
    protected static SpaySdk.SdkApiLevel sPartnerManifestApiLevel = SpaySdk.SdkApiLevel.LEVEL_UNKNOWN;
    private final int MIN_SUPPORTED_CA_VERSION;
    private Context context;
    private String mBrand;
    private boolean mIsWatch;
    private String mManufacture;
    protected SpaySdk.SdkApiLevel mPartnerDefinedSdkApiLevel;
    private String mSpayPackageName;
    private String mSpayServiceName;
    protected PackageInfo spayPackageInfo;

    public SpayValidity(Context context) {
        this.MIN_SUPPORTED_CA_VERSION = 203710006;
        this.mIsWatch = false;
        this.mPartnerDefinedSdkApiLevel = SpaySdk.SdkApiLevel.LEVEL_UNKNOWN;
        this.spayPackageInfo = new PackageInfo();
        init(context);
    }

    public SpayValidity(Context context, boolean z) {
        this.MIN_SUPPORTED_CA_VERSION = 203710006;
        this.mIsWatch = false;
        this.mPartnerDefinedSdkApiLevel = SpaySdk.SdkApiLevel.LEVEL_UNKNOWN;
        this.spayPackageInfo = new PackageInfo();
        this.mIsWatch = z;
        init(context);
    }

    private void init(Context context) {
        this.context = context;
        this.mBrand = Build.BRAND;
        this.mManufacture = Build.MANUFACTURER;
        loadDefinedSdkApiLevelInManifest();
        boolean z = this.mIsWatch;
        this.mSpayPackageName = z ? "com.samsung.android.samsungpay.gear" : InternalConst.SERVICE_PACKAGE;
        this.mSpayServiceName = z ? "com.samsung.android.samsungpay.gear.sdk.v2.service.SPaySDKV2Service" : InternalConst.SERVICE_NAME;
    }

    public final int getSpayValidity(PartnerInfo partnerInfo, SpaySdk.SdkApiLevel sdkApiLevel, PartnerRequest partnerRequest) {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod("get", String.class).invoke(cls, "ro.csc.countryiso_code");
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        String upperCase = str.toUpperCase(Locale.US);
        if (!isSupportedSpay()) {
            return getSpayLocalValidity();
        }
        if (this.mIsWatch && !isSupportedCA()) {
            return SpaySdk.ERROR_SPAY_APP_NEED_TO_UPDATE;
        }
        if (!isIntactSpay()) {
            return SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL;
        }
        if (isNeedUpgradeSpay(upperCase, getSpayPackageInfo().versionCode / AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND)) {
            return SpaySdk.ERROR_SPAY_APP_NEED_TO_UPDATE;
        }
        if (!canFindSdkService(getSpayPackageName(), getSpayServiceName())) {
            return SpaySdk.ERROR_SPAY_SETUP_NOT_COMPLETED;
        }
        if (!isValidPartnerServiceType(partnerInfo.getData())) {
            return -11;
        }
        if (!isSupportedAndroidPlatform(upperCase, partnerInfo.getData())) {
            return SpaySdk.ERROR_ANDROID_PLATFORM_CHECK_FAIL;
        }
        if (isValidPartnerSdkApiLevel() && isValidUsingSdkApiLevel(sdkApiLevel) && !containsNotDefinedField(partnerRequest)) {
            return ERROR_NONE_INTERNAL;
        }
        return -10;
    }

    protected final int errorCodeToReadyStatus(int i) {
        if (i == -999) {
            return 2;
        }
        if (i == -361 || i == -360) {
            return 0;
        }
        if (i != -11 && i != -10) {
            switch (i) {
                case -358:
                    break;
                case SpaySdk.ERROR_SPAY_APP_NEED_TO_UPDATE /* -357 */:
                case SpaySdk.ERROR_SPAY_SETUP_NOT_COMPLETED /* -356 */:
                    break;
                default:
                    switch (i) {
                        case SpaySdk.ERROR_SPAY_SDK_SERVICE_NOT_AVAILABLE /* -352 */:
                        case SpaySdk.ERROR_SPAY_PKG_NOT_FOUND /* -351 */:
                        case SpaySdk.ERROR_DEVICE_NOT_SAMSUNG /* -350 */:
                            break;
                        default:
                            getSpayLocalValidity();
                            break;
                    }
                    break;
            }
            return 0;
        }
        return -99;
    }

    protected final void callbackResult(Object obj, int i) {
        int iErrorCodeToReadyStatus = errorCodeToReadyStatus(i);
        Bundle bundle = new Bundle();
        bundle.putInt(SpaySdk.EXTRA_ERROR_REASON, i);
        if (obj instanceof StatusListener) {
            ((StatusListener) obj).onSuccess(iErrorCodeToReadyStatus, bundle);
        } else if (obj instanceof GetCardListener) {
            ((GetCardListener) obj).onFail(iErrorCodeToReadyStatus, bundle);
        }
    }

    protected final boolean isSamsungDevice() {
        return "Samsung".compareToIgnoreCase(getBuildBrand()) == 0 || "Samsung".compareToIgnoreCase(getBuildManufacture()) == 0;
    }

    protected final int getSpayLocalValidity() {
        if (!this.mIsWatch && !isSamsungDevice()) {
            return SpaySdk.ERROR_DEVICE_NOT_SAMSUNG;
        }
        if (canFindSpayPackage(getSpayPackageName())) {
            return 999;
        }
        return SpaySdk.ERROR_SPAY_PKG_NOT_FOUND;
    }

    protected final boolean canFindSpayPackage(String str) {
        try {
            setSpayPackageInfo(this.context.getPackageManager().getPackageInfo(str, 1));
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    protected final boolean isSupportedSpay() {
        return getSpayLocalValidity() == 999;
    }

    protected final boolean canFindSdkService(String str, String str2) {
        try {
            this.context.getPackageManager().getServiceInfo(new ComponentName(str, str2), 4);
            return true;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return false;
        }
    }

    protected final boolean isNeedUpgradeSpay(String str, int i) {
        if (this.mIsWatch) {
            return 173000006 >= getSpayPackageInfo().versionCode;
        }
        VersionChecker versionChecker = new VersionChecker();
        return versionChecker.wasReleasedSpayAppExcludeVersionCheck(str) && !versionChecker.isIncludeVersionCheckingRule(str, i);
    }

    private boolean isIntactSpay() {
        if (this.mIsWatch) {
            return isValidWatchPlugInSignature();
        }
        return this.context.getPackageManager().checkSignatures(EventMetricsAggregator.TECHNOLOGY_TYPE, InternalConst.SERVICE_PACKAGE) == 0;
    }

    private boolean isSupportedCA() {
        PackageInfo packageInfo = this.spayPackageInfo;
        if (packageInfo == null) {
            return false;
        }
        int i = packageInfo.versionCode;
        return this.spayPackageInfo.versionCode >= 203710006;
    }

    protected final boolean isValidPartnerServiceType(Bundle bundle) {
        try {
            String string = bundle.getString(SpaySdk.PARTNER_SERVICE_TYPE, "");
            for (SpaySdk.ServiceType serviceType : SpaySdk.ServiceType.values()) {
                if (string.equals(serviceType.toString())) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        }
    }

    protected final boolean isSupportedAndroidPlatform(String str, Bundle bundle) {
        bundle.getString(SpaySdk.PARTNER_SERVICE_TYPE, "");
        return true;
    }

    protected final boolean isValidPartnerSdkApiLevel() {
        try {
            return new VersionChecker().isValidSdkApiLevel(this.mPartnerDefinedSdkApiLevel, SpaySdk.SdkApiLevel.findSdkApiLevel("2.22"));
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        }
    }

    protected final boolean isValidUsingSdkApiLevel(SpaySdk.SdkApiLevel sdkApiLevel) {
        try {
            return new VersionChecker().isValidSdkApiLevel(sdkApiLevel, this.mPartnerDefinedSdkApiLevel);
        } catch (NullPointerException e) {
            e.printStackTrace();
            return false;
        }
    }

    protected final boolean containsNotDefinedField(PartnerRequest partnerRequest) {
        if (partnerRequest.checkApiLevelParams == null) {
            return false;
        }
        for (Object obj : partnerRequest.checkApiLevelParams) {
            if (obj != null && notDefinedInPartnerApiLevel(obj)) {
                return true;
            }
        }
        return false;
    }

    private boolean notDefinedInPartnerApiLevel(Object obj) {
        if ((obj instanceof String) || (obj instanceof Bundle) || obj.getClass().isEnum()) {
            if (ApiLevelTable.getInstance().valueNotDefinedInPartnerApiLevel(obj)) {
                return true;
            }
        } else if (obj instanceof CustomSheet) {
            for (SheetControl sheetControl : ((CustomSheet) obj).getSheetControls()) {
                if (sheetControl instanceof AmountBoxControl) {
                    Iterator<SheetItem> it = ((AmountBoxControl) sheetControl).getItems().iterator();
                    while (it.hasNext()) {
                        if (ApiLevelTable.getInstance().valueNotDefinedInPartnerApiLevel(it.next().getSValue())) {
                            return true;
                        }
                    }
                }
            }
        } else if (obj.getClass().isArray()) {
            for (Object obj2 : (Object[]) obj) {
                if (notDefinedInPartnerApiLevel(obj2)) {
                    return true;
                }
            }
        } else if (ApiLevelTable.getInstance().findFieldContainsNotDefinedValue(obj)) {
            return true;
        }
        return false;
    }

    private void loadDefinedSdkApiLevelInManifest() {
        this.mPartnerDefinedSdkApiLevel = readPartnerApiLevelInManifest(this.context);
        ApiLevelTable.getInstance().setPartnerDefinedApiLevel(this.mPartnerDefinedSdkApiLevel);
    }

    public static SpaySdk.SdkApiLevel readPartnerApiLevelInManifest(Context context) {
        if (sPartnerManifestApiLevel != SpaySdk.SdkApiLevel.LEVEL_UNKNOWN) {
            return sPartnerManifestApiLevel;
        }
        try {
            SpaySdk.SdkApiLevel sdkApiLevelFindSdkApiLevel = SpaySdk.SdkApiLevel.findSdkApiLevel(String.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getFloat(InternalConst.SPAY_SDK_API_LEVEL)));
            sPartnerManifestApiLevel = sdkApiLevelFindSdkApiLevel;
            return sdkApiLevelFindSdkApiLevel;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            StringBuilder sb = new StringBuilder("Failed to load SDK API Level in Application Manifest");
            sb.append(e.toString());
            throw new IllegalStateException(sb.toString());
        }
    }

    private boolean isValidWatchPlugInSignature() {
        try {
            return TextUtils.equals(BuildConfig.STORED_WATCH_SIGNATURE, getWatchPlugInSignature());
        } catch (Exception unused) {
            return false;
        }
    }

    private String getWatchPlugInSignature() {
        try {
            return getSHA256Encode(this.context.getPackageManager().getPackageInfo("com.samsung.android.samsungpay.gear", 64).signatures[0].toByteArray());
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private static String getSHA256Encode(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr, 0, bArr.length);
        return convertToHex(messageDigest.digest());
    }

    private static String convertToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            int i = (b >>> 4) & 15;
            int i2 = 0;
            while (true) {
                sb.append((char) ((i < 0 || i > 9) ? i + 87 : i + 48));
                i = b & Ascii.SI;
                if (i2 > 0) {
                    break;
                }
                i2++;
            }
        }
        return sb.toString();
    }

    protected final void setSpayServiceName(String str) {
        this.mSpayServiceName = str;
    }

    protected final void setSpayPackageName(String str) {
        this.mSpayPackageName = str;
    }

    protected final void setSpayPackageInfo(PackageInfo packageInfo) {
        this.spayPackageInfo = packageInfo;
    }

    protected final void setBuildManufacture(String str) {
        this.mManufacture = str;
    }

    protected final void setBuildBrand(String str) {
        this.mBrand = str;
    }

    protected final String getSpayServiceName() {
        return this.mSpayServiceName;
    }

    protected final String getSpayPackageName() {
        return this.mSpayPackageName;
    }

    protected final PackageInfo getSpayPackageInfo() {
        return this.spayPackageInfo;
    }

    public final SpaySdk.SdkApiLevel getSdkApiLevelInManifest() {
        return this.mPartnerDefinedSdkApiLevel;
    }

    protected final String getBuildManufacture() {
        return this.mManufacture;
    }

    protected final String getBuildBrand() {
        return this.mBrand;
    }
}
