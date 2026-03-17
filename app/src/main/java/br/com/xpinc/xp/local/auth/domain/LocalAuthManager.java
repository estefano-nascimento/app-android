package br.com.xpinc.xp.local.auth.domain;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Parcel;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.text.TextUtils;
import androidx.biometric.AuthenticatorUtils;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import br.com.xpinc.xp.local.auth.model.AuthenticateParameters;
import br.com.xpinc.xp.local.auth.model.AuthenticateResult;
import br.com.xpinc.xp.local.auth.model.InfoException;
import br.com.xpinc.xp.local.auth.model.IsRegisteredResult;
import br.com.xpinc.xp.local.auth.model.RegisterParameters;
import br.com.xpinc.xp.local.auth.model.RegisterResult;
import br.com.xpinc.xp.local.auth.model.TypeResult;
import br.com.xpinc.xp.local.auth.model.UnregisterResult;
import br.com.xpinc.xp.local.auth.service.JsonService;
import br.com.xpinc.xp.local.auth.service.KeySecretManager;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u000e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u000e\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0004¢\u0006\u0004\b\u0015\u0010\bJ\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0007\u0010\u0017J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0007\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0003\u001a\u00020\u0001H\u0004¢\u0006\u0004\b\u0011\u0010 J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010!J\u0017\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0015\u0010\"J\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010#J\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010#J\u0017\u0010\u000e\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010 J\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010#R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R\u0016\u0010\u0015\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010'"}, d2 = {"Lbr/com/xpinc/xp/local/auth/domain/LocalAuthManager;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/xp/local/auth/model/AuthenticateParameters;", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Lbr/com/xpinc/xp/local/auth/model/AuthenticateParameters;", "Landroidx/fragment/app/FragmentActivity;", "p1", "Lio/flutter/plugin/common/MethodChannel$Result;", "p2", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Landroidx/fragment/app/FragmentActivity;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "FlutterError", "(Lbr/com/xpinc/xp/local/auth/model/AuthenticateParameters;Lio/flutter/plugin/common/MethodChannel$Result;)Landroidx/biometric/BiometricPrompt$AuthenticationCallback;", "Landroid/security/keystore/KeyGenParameterSpec$Builder;", "()Landroid/security/keystore/KeyGenParameterSpec$Builder;", "IsEnabledMessage", "Ljavax/crypto/Cipher;", "(Lio/flutter/plugin/common/MethodChannel$Result;)Ljavax/crypto/Cipher;", "", "()Ljava/lang/String;", "", "", "ColorUtils", "()Ljava/util/List;", "(Ljava/lang/Object;)Ljava/lang/String;", "Lbr/com/xpinc/xp/local/auth/model/RegisterParameters;", "(Ljava/lang/Object;)Lbr/com/xpinc/xp/local/auth/model/RegisterParameters;", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "(Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/Object;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LocalAuthManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private SharedPreferences IsEnabledMessage;
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i4)) | i8 | (~(i | i4));
        int i10 = (~((~i) | i3)) | (~(i3 | i4));
        int i11 = (~((~i4) | i7)) | i8;
        int i12 = i3 + i + i6 + (1821889583 * i2) + ((-349070011) * i5);
        int i13 = i12 * i12;
        int i14 = (575745661 * i3) + 325058560 + (1920428227 * i) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i6) + (473956352 * i2) + (1723858944 * i5) + ((-1436549120) * i13);
        int i15 = (i3 * 921699331) + 387174459 + (i * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i6 * 921699455) + (i2 * 347275089) + (i5 * 1925323067) + (i13 * 94371840);
        int i16 = i14 + (i15 * i15 * (-174063616));
        return i16 != 1 ? i16 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public LocalAuthManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("xp_local_auth", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        this.IsEnabledMessage = sharedPreferences;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws NoSuchAlgorithmException {
        LocalAuthManager localAuthManager = (LocalAuthManager) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = localAuthManager.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    public static final /* synthetic */ String ColorUtilsCompanion(LocalAuthManager localAuthManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = localAuthManager.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ SharedPreferences IsEnabledMessage(LocalAuthManager localAuthManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        SharedPreferences sharedPreferences = localAuthManager.IsEnabledMessage;
        int i5 = i3 + 47;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
        return sharedPreferences;
    }

    public final void ColorUtilsCompanion(Object p0, FragmentActivity p1, MethodChannel.Result p2) {
        boolean zColorUtilsCompanion;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        try {
            AuthenticateParameters authenticateParametersIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
            Cipher cipher = (Cipher) IsEnabledMessageCompanion(345157508, new Object[]{this, p2}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -345157508, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
            if (cipher == null) {
                return;
            }
            BiometricPrompt biometricPrompt = new BiometricPrompt(p1, FlutterError(authenticateParametersIsEnabledMessageCompanion, p2));
            BiometricPrompt.PromptInfo.Builder builder = new BiometricPrompt.PromptInfo.Builder();
            builder.ColorUtilsCompanion = LocalAuthValues.IsEnabledMessageCompanion.FlutterError();
            builder.Messages_gKt = authenticateParametersIsEnabledMessageCompanion.getTitle();
            builder.ToggleMessageCompanion = authenticateParametersIsEnabledMessageCompanion.getSubtitle();
            builder.IsEnabledMessage = authenticateParametersIsEnabledMessageCompanion.getDescription();
            builder.IsEnabledMessageCompanion = authenticateParametersIsEnabledMessageCompanion.getNegative();
            builder.ColorUtils = true;
            if (TextUtils.isEmpty(builder.Messages_gKt)) {
                throw new IllegalArgumentException("Title must be set and non-empty.");
            }
            int i2 = WakelockPlusApiCompanion + 81;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            if (!AuthenticatorUtils.FlutterError(builder.ColorUtilsCompanion)) {
                StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
                sb.append(Build.VERSION.SDK_INT);
                sb.append(": ");
                sb.append(AuthenticatorUtils.IsEnabledMessage(builder.ColorUtilsCompanion));
                throw new IllegalArgumentException(sb.toString());
            }
            int i4 = builder.ColorUtilsCompanion;
            if (i4 != 0) {
                zColorUtilsCompanion = AuthenticatorUtils.ColorUtilsCompanion(i4);
                int i5 = WakelockPlusApiCompanion + 119;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
            } else {
                zColorUtilsCompanion = builder.FlutterError;
            }
            if (TextUtils.isEmpty(builder.IsEnabledMessageCompanion) && !zColorUtilsCompanion) {
                throw new IllegalArgumentException("Negative text must be set and non-empty.");
            }
            if (!TextUtils.isEmpty(builder.IsEnabledMessageCompanion) && zColorUtilsCompanion) {
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }
            biometricPrompt.ColorUtilsCompanion(new BiometricPrompt.PromptInfo(builder.Messages_gKt, builder.ToggleMessageCompanion, builder.IsEnabledMessage, builder.IsEnabledMessageCompanion, builder.ColorUtils, builder.FlutterError, builder.ColorUtilsCompanion), new BiometricPrompt.CryptoObject(cipher));
        } catch (InfoException e) {
            p2.error(e.getErrorCode(), e.getErrorMessage(), e.getErrorDetails());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        if (r1 == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
    
        r7 = IsEnabledMessage(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r7 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r1 = br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApi + 11;
        br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApiCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if ((r1 % 2) != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r7 = null;
        r7.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        throw new br.com.xpinc.xp.local.auth.model.InfoException("-123", br.com.xpinc.xp.local.auth.domain.Errors.ColorUtilsCompanion.ColorUtils(), br.com.xpinc.xp.local.auth.domain.Errors.ColorUtilsCompanion.ColorUtils());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
    
        throw new br.com.xpinc.xp.local.auth.model.InfoException("-123", "NotSupported", br.com.xpinc.xp.local.auth.domain.Errors.IsEnabledMessageCompanion.ColorUtils());
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if ((r1 % 2) == 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.xp.local.auth.model.AuthenticateParameters IsEnabledMessageCompanion(java.lang.Object r7) throws br.com.xpinc.xp.local.auth.model.InfoException {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApiCompanion
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApi = r2
            int r1 = r1 % r0
            android.content.Context r1 = r6.ColorUtilsCompanion
            androidx.biometric.BiometricManager r1 = androidx.biometric.BiometricManager.ColorUtils(r1)
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            br.com.xpinc.xp.local.auth.domain.LocalAuthValues r2 = br.com.xpinc.xp.local.auth.domain.LocalAuthValues.IsEnabledMessageCompanion
            int r2 = r2.FlutterError()
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 30
            java.lang.String r5 = "-123"
            if (r3 < r4) goto L3a
            android.hardware.biometrics.BiometricManager r1 = r1.IsEnabledMessageCompanion
            if (r1 != 0) goto L35
            int r1 = br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApiCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L72
            goto L49
        L35:
            int r1 = androidx.biometric.BiometricManager.Api30Impl.cu_(r1, r2)
            goto L47
        L3a:
            int r1 = r1.ColorUtilsCompanion(r2)
            int r2 = br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApiCompanion
            int r2 = r2 + 85
            int r3 = r2 % 128
            br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApi = r3
            int r2 = r2 % r0
        L47:
            if (r1 != 0) goto L72
        L49:
            br.com.xpinc.xp.local.auth.model.AuthenticateParameters r7 = r6.IsEnabledMessage(r7)
            if (r7 == 0) goto L60
            int r1 = br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApi
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.xp.local.auth.domain.LocalAuthManager.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5b
            return r7
        L5b:
            r7 = 0
            r7.hashCode()
            throw r7
        L60:
            br.com.xpinc.xp.local.auth.domain.Errors r7 = br.com.xpinc.xp.local.auth.domain.Errors.ColorUtilsCompanion
            java.lang.String r7 = r7.ColorUtils()
            br.com.xpinc.xp.local.auth.domain.Errors r0 = br.com.xpinc.xp.local.auth.domain.Errors.ColorUtilsCompanion
            java.lang.String r0 = r0.ColorUtils()
            br.com.xpinc.xp.local.auth.model.InfoException r1 = new br.com.xpinc.xp.local.auth.model.InfoException
            r1.<init>(r5, r7, r0)
            throw r1
        L72:
            br.com.xpinc.xp.local.auth.model.InfoException r7 = new br.com.xpinc.xp.local.auth.model.InfoException
            br.com.xpinc.xp.local.auth.domain.Errors r0 = br.com.xpinc.xp.local.auth.domain.Errors.IsEnabledMessageCompanion
            java.lang.String r0 = r0.ColorUtils()
            java.lang.String r1 = "NotSupported"
            r7.<init>(r5, r1, r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xp.local.auth.domain.LocalAuthManager.IsEnabledMessageCompanion(java.lang.Object):br.com.xpinc.xp.local.auth.model.AuthenticateParameters");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Object objM1872constructorimpl;
        String message;
        LocalAuthManager localAuthManager = (LocalAuthManager) objArr[0];
        MethodChannel.Result result = (MethodChannel.Result) objArr[1];
        int i = 2 % 2;
        KeySecretManager keySecretManager = new KeySecretManager("signature_xp_local_auth");
        KeyGenParameterSpec keyGenParameterSpecBuild = ColorUtilsCompanion().build();
        String str = "";
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "");
        SecretKey secretKeyColorUtilsCompanion = keySecretManager.ColorUtilsCompanion(keyGenParameterSpecBuild);
        try {
            Result.Companion companion = Result.INSTANCE;
            Cipher cipherFlutterError = KeySecretManager.FlutterError();
            cipherFlutterError.init(1, secretKeyColorUtilsCompanion);
            objM1872constructorimpl = Result.m1872constructorimpl(cipherFlutterError);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i2 = WakelockPlusApi + 87;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                boolean z = Result.m1875exceptionOrNullimpl(objM1872constructorimpl) instanceof KeyPermanentlyInvalidatedException;
                throw null;
            }
            if (Result.m1875exceptionOrNullimpl(objM1872constructorimpl) instanceof KeyPermanentlyInvalidatedException) {
                KeyGenParameterSpec keyGenParameterSpecBuild2 = ColorUtilsCompanion().build();
                Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild2, "");
                KeySecretManager.ColorUtils(keyGenParameterSpecBuild2);
                result.error("-123", Errors.ColorUtils.ColorUtils(), Errors.ColorUtils.ColorUtils());
            } else {
                String strColorUtils = Errors.IsEnabledMessageCompanion.ColorUtils();
                Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
                if (thM1875exceptionOrNullimpl != null && (message = thM1875exceptionOrNullimpl.getMessage()) != null) {
                    str = message;
                }
                result.error("-123", strColorUtils, str);
            }
            int i3 = WakelockPlusApi + 9;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw null;
        }
        ResultKt.throwOnFailure(objM1872constructorimpl);
        return (Cipher) objM1872constructorimpl;
    }

    private static KeyGenParameterSpec.Builder ColorUtilsCompanion() {
        int i = 2 % 2;
        KeyGenParameterSpec.Builder userAuthenticationRequired = new KeyGenParameterSpec.Builder("signature_xp_local_auth", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true);
        Intrinsics.checkNotNullExpressionValue(userAuthenticationRequired, "");
        int i2 = WakelockPlusApiCompanion + 63;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return userAuthenticationRequired;
        }
        throw null;
    }

    public final void ColorUtilsCompanion(Object p0, MethodChannel.Result p1) throws Exception {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            String strColorUtils = ColorUtils(p0);
            List<Integer> listColorUtils = ColorUtils();
            if (listColorUtils == null || listColorUtils.isEmpty()) {
                p1.error("-123", Errors.ColorUtilsCompanion.ColorUtils(), Errors.ColorUtilsCompanion.ColorUtils());
                return;
            }
            boolean zContains = this.IsEnabledMessage.contains(strColorUtils);
            JsonService jsonService = JsonService.INSTANCE;
            IsRegisteredResult isRegisteredResult = new IsRegisteredResult(zContains);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(isRegisteredResult));
                int i4 = WakelockPlusApi + 97;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = null;
            }
            p1.success((String) objM1872constructorimpl);
        } catch (InfoException e) {
            p1.error(e.getErrorCode(), e.getErrorMessage(), e.getErrorDetails());
        } catch (Exception e2) {
            throw e2;
        }
    }

    private final String ColorUtils(Object p0) throws InfoException {
        String str;
        Object objM1872constructorimpl;
        Object objM1872constructorimpl2;
        int i = 2 % 2;
        if (p0 instanceof String) {
            int i2 = WakelockPlusApiCompanion + 99;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            str = (String) p0;
        } else {
            str = null;
        }
        if (str == null) {
            throw new InfoException("-123", Errors.ColorUtilsCompanion.ColorUtils(), Errors.ColorUtilsCompanion.ColorUtils());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalAuthManager localAuthManager = this;
            JsonService jsonService = JsonService.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().fromJson(str, Map.class));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
                int i4 = WakelockPlusApi + 81;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 4 / 4;
                }
                objM1872constructorimpl2 = null;
            }
            objM1872constructorimpl = Result.m1872constructorimpl((Map) objM1872constructorimpl2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i6 = WakelockPlusApiCompanion + 17;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            objM1872constructorimpl = null;
        }
        Map map = (Map) objM1872constructorimpl;
        if (map != null) {
            int i8 = WakelockPlusApiCompanion + 35;
            WakelockPlusApi = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            String str2 = (String) map.get(Constants.KEY);
            if (str2 != null) {
                return str2;
            }
        }
        throw new InfoException("-123", Errors.ColorUtilsCompanion.ColorUtils(), Errors.ColorUtilsCompanion.ColorUtils());
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws NoSuchAlgorithmException {
        Object objM1872constructorimpl;
        LocalAuthManager localAuthManager = (LocalAuthManager) objArr[0];
        Object obj = objArr[1];
        MethodChannel.Result result = (MethodChannel.Result) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(result, "");
        try {
            RegisterParameters registerParametersColorUtilsCompanion = localAuthManager.ColorUtilsCompanion(obj);
            List<Integer> listColorUtils = localAuthManager.ColorUtils();
            if (listColorUtils == null || listColorUtils.isEmpty()) {
                result.error("-123", Errors.ColorUtilsCompanion.ColorUtils(), Errors.ColorUtilsCompanion.ColorUtils());
                return null;
            }
            String strIsEnabledMessageCompanion = localAuthManager.IsEnabledMessageCompanion();
            if (strIsEnabledMessageCompanion == null) {
                result.error("-123", "Falha ao obter informações biométricas.", Errors.ColorUtilsCompanion.ColorUtils());
                return null;
            }
            localAuthManager.IsEnabledMessageCompanion = strIsEnabledMessageCompanion;
            localAuthManager.IsEnabledMessage.edit().putString("biometric_hash", localAuthManager.IsEnabledMessageCompanion).apply();
            int i2 = WakelockPlusApi + 17;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 % 5;
            }
            for (Map.Entry<String, String> entry : registerParametersColorUtilsCompanion.getRegister().entrySet()) {
                int i4 = WakelockPlusApiCompanion + 101;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                SharedPreferences.Editor editorEdit = localAuthManager.IsEnabledMessage.edit();
                editorEdit.putString(entry.getKey(), entry.getValue());
                editorEdit.apply();
            }
            JsonService jsonService = JsonService.INSTANCE;
            RegisterResult registerResult = new RegisterResult(true);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(registerResult));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = null;
            }
            result.success((String) objM1872constructorimpl);
            return null;
        } catch (InfoException e) {
            result.error(e.getErrorCode(), e.getErrorMessage(), e.getErrorDetails());
            return null;
        }
    }

    public final void IsEnabledMessage(Object p0, MethodChannel.Result p1) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        try {
            String strColorUtils = ColorUtils(p0);
            if (!(!this.IsEnabledMessage.contains(strColorUtils))) {
                int i4 = WakelockPlusApiCompanion + 73;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                this.IsEnabledMessage.edit().remove(strColorUtils).apply();
            }
            JsonService jsonService = JsonService.INSTANCE;
            UnregisterResult unregisterResult = new UnregisterResult(true);
            try {
                Result.Companion companion = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(unregisterResult));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                int i6 = WakelockPlusApiCompanion + 105;
                WakelockPlusApi = i6 % 128;
                int i7 = i6 % 2;
                objM1872constructorimpl = null;
            }
            p1.success((String) objM1872constructorimpl);
        } catch (InfoException e) {
            p1.error(e.getErrorCode(), e.getErrorMessage(), e.getErrorDetails());
        }
    }

    private final RegisterParameters ColorUtilsCompanion(Object p0) throws InfoException {
        int iColorUtilsCompanion;
        int i = 2 % 2;
        BiometricManager biometricManagerColorUtils = BiometricManager.ColorUtils(this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(biometricManagerColorUtils, "");
        int iFlutterError = LocalAuthValues.IsEnabledMessageCompanion.FlutterError();
        if (Build.VERSION.SDK_INT >= 30) {
            android.hardware.biometrics.BiometricManager biometricManager = biometricManagerColorUtils.IsEnabledMessageCompanion;
            if (biometricManager == null) {
                int i2 = WakelockPlusApiCompanion + 11;
                WakelockPlusApi = i2 % 128;
                iColorUtilsCompanion = i2 % 2 == 0 ? 0 : 1;
            } else {
                iColorUtilsCompanion = BiometricManager.Api30Impl.cu_(biometricManager, iFlutterError);
                int i3 = WakelockPlusApi + 89;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        } else {
            iColorUtilsCompanion = biometricManagerColorUtils.ColorUtilsCompanion(iFlutterError);
        }
        if (iColorUtilsCompanion != 0) {
            throw new InfoException("-123", "NotSupported", Errors.IsEnabledMessageCompanion.ColorUtils());
        }
        RegisterParameters registerParametersFlutterError = FlutterError(p0);
        if (registerParametersFlutterError == null) {
            throw new InfoException("-123", Errors.ColorUtilsCompanion.ColorUtils(), Errors.ColorUtilsCompanion.ColorUtils());
        }
        int i5 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
        return registerParametersFlutterError;
    }

    private RegisterParameters FlutterError(Object p0) {
        Object objM1872constructorimpl;
        Object objM1872constructorimpl2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = p0 instanceof String ? (String) p0 : null;
        if (str == null) {
            int i4 = WakelockPlusApiCompanion + 103;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 94 / 0;
            }
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalAuthManager localAuthManager = this;
            JsonService jsonService = JsonService.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().fromJson(str, RegisterParameters.class));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
                int i6 = WakelockPlusApi + 117;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 46 / 0;
                }
                objM1872constructorimpl2 = null;
            }
            objM1872constructorimpl = Result.m1872constructorimpl((RegisterParameters) objM1872constructorimpl2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            return null;
        }
        int i8 = WakelockPlusApiCompanion + 115;
        WakelockPlusApi = i8 % 128;
        int i9 = i8 % 2;
        RegisterParameters registerParameters = (RegisterParameters) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
        if (registerParameters == null || !registerParameters.isEmpty()) {
            return (RegisterParameters) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
        }
        return null;
    }

    private List<Integer> ColorUtils() {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalAuthManager localAuthManager = this;
            ArrayList arrayList = new ArrayList();
            Object systemService = this.ColorUtilsCompanion.getSystemService("fingerprint");
            Intrinsics.checkNotNull(systemService, "");
            Object objInvoke = FingerprintManager.class.getDeclaredMethod("getEnrolledFingerprints", new Class[0]).invoke((FingerprintManager) systemService, new Object[0]);
            if (objInvoke != null) {
                Class<?> cls = Class.forName("android.hardware.fingerprint.Fingerprint");
                int size = ((List) objInvoke).size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = ((List) objInvoke).get(i2);
                    if (obj != null) {
                        int i3 = WakelockPlusApi + 51;
                        WakelockPlusApiCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        if (Build.VERSION.SDK_INT > 28) {
                            Parcel parcelObtain = Parcel.obtain();
                            Intrinsics.checkNotNullExpressionValue(parcelObtain, "");
                            parcelObtain.setDataPosition(0);
                            cls.getDeclaredMethods()[1].invoke(obj, parcelObtain, 0);
                            parcelObtain.setDataPosition(0);
                            arrayList.add(new Pair(parcelObtain.readString(), Integer.valueOf(parcelObtain.readInt())).getSecond());
                        } else {
                            Method declaredMethod = cls.getDeclaredMethod("getFingerId", new Class[0]);
                            Intrinsics.checkNotNullExpressionValue(declaredMethod, "");
                            Object objInvoke2 = declaredMethod.invoke(obj, new Object[0]);
                            Intrinsics.checkNotNull(objInvoke2, "");
                            arrayList.add((Integer) objInvoke2);
                        }
                    }
                    i2++;
                    int i5 = WakelockPlusApiCompanion + 7;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
            objM1872constructorimpl = Result.m1872constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i7 = WakelockPlusApiCompanion + 115;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 23 / 0;
            }
            objM1872constructorimpl = null;
        }
        List list = (List) objM1872constructorimpl;
        if (list != null) {
            return CollectionsKt.toList(list);
        }
        return null;
    }

    public final void IsEnabledMessage(MethodChannel.Result p0) {
        int iColorUtilsCompanion;
        LocalAuthValues localAuthValues;
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BiometricManager biometricManagerColorUtils = BiometricManager.ColorUtils(this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(biometricManagerColorUtils, "");
        int iFlutterError = LocalAuthValues.IsEnabledMessageCompanion.FlutterError();
        if (Build.VERSION.SDK_INT >= 30) {
            int i2 = WakelockPlusApiCompanion + 93;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            android.hardware.biometrics.BiometricManager biometricManager = biometricManagerColorUtils.IsEnabledMessageCompanion;
            if (biometricManager == null) {
                int i4 = WakelockPlusApiCompanion + 111;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                iColorUtilsCompanion = 1;
            } else {
                iColorUtilsCompanion = BiometricManager.Api30Impl.cu_(biometricManager, iFlutterError);
            }
        } else {
            iColorUtilsCompanion = biometricManagerColorUtils.ColorUtilsCompanion(iFlutterError);
        }
        Object obj = null;
        if (iColorUtilsCompanion == 0) {
            localAuthValues = LocalAuthValues.IsEnabledMessageCompanion;
        } else if (iColorUtilsCompanion != 11) {
            int i6 = WakelockPlusApiCompanion + 7;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                LocalAuthValues localAuthValues2 = LocalAuthValues.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }
            localAuthValues = LocalAuthValues.IsEnabledMessage;
        } else {
            localAuthValues = LocalAuthValues.ColorUtilsCompanion;
        }
        JsonService jsonService = JsonService.INSTANCE;
        TypeResult typeResult = new TypeResult(localAuthValues.ColorUtilsCompanion());
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(typeResult));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i7 = WakelockPlusApiCompanion + 55;
            int i8 = i7 % 128;
            WakelockPlusApi = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 45;
            WakelockPlusApiCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            obj = objM1872constructorimpl;
        }
        p0.success((String) obj);
    }

    private AuthenticateParameters IsEnabledMessage(Object p0) {
        Object objM1872constructorimpl;
        Object obj;
        Object objM1872constructorimpl2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String str = (p0 instanceof String) ^ true ? null : (String) p0;
        if (str == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalAuthManager localAuthManager = this;
            JsonService jsonService = JsonService.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().fromJson(str, AuthenticateParameters.class));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
                int i2 = WakelockPlusApiCompanion + 125;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                objM1872constructorimpl2 = null;
            }
            AuthenticateParameters authenticateParameters = (AuthenticateParameters) objM1872constructorimpl2;
            if (authenticateParameters == null) {
                return null;
            }
            objM1872constructorimpl = Result.m1872constructorimpl(authenticateParameters);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            return null;
        }
        if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
            int i4 = WakelockPlusApi + 17;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            obj = null;
        } else {
            obj = objM1872constructorimpl;
        }
        AuthenticateParameters authenticateParameters2 = (AuthenticateParameters) obj;
        if (authenticateParameters2 != null) {
            int i6 = WakelockPlusApiCompanion + 93;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            if (authenticateParameters2.isEmpty()) {
                return null;
            }
        }
        return (AuthenticateParameters) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl);
    }

    private BiometricPrompt.AuthenticationCallback FlutterError(final AuthenticateParameters p0, final MethodChannel.Result p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        BiometricPrompt.AuthenticationCallback authenticationCallback = new BiometricPrompt.AuthenticationCallback() { // from class: br.com.xpinc.xp.local.auth.domain.LocalAuthManager$createCallback$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void FlutterError(BiometricPrompt.AuthenticationResult p02) {
                Object objM1872constructorimpl;
                Object objM1872constructorimpl2;
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                String str = (String) LocalAuthManager.IsEnabledMessageCompanion(-842981408, new Object[]{this.ColorUtils}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 842981410, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
                HashMap map = new HashMap();
                List<String> restore = p0.getRestore();
                LocalAuthManager localAuthManager = this.ColorUtils;
                Iterator<T> it = restore.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str2 = (String) it.next();
                    String string = LocalAuthManager.IsEnabledMessage(localAuthManager).getString(str2, null);
                    if (string != null) {
                        map.put(str2, string);
                    }
                }
                if (Intrinsics.areEqual(str, LocalAuthManager.ColorUtilsCompanion(this.ColorUtils))) {
                    MethodChannel.Result result = p1;
                    JsonService jsonService = JsonService.INSTANCE;
                    AuthenticateResult authenticateResult = new AuthenticateResult(true, map);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM1872constructorimpl = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(authenticateResult));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
                    }
                    result.success((String) (Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl));
                    int i3 = IsEnabledMessageCompanion + 51;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    return;
                }
                LocalAuthManager.IsEnabledMessage(this.ColorUtils).edit().clear().apply();
                MethodChannel.Result result2 = p1;
                JsonService jsonService2 = JsonService.INSTANCE;
                AuthenticateResult authenticateResult2 = new AuthenticateResult(true, map);
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM1872constructorimpl2 = Result.m1872constructorimpl(JsonService.IsEnabledMessageCompanion().toJson(authenticateResult2));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th2));
                }
                result2.success((String) (Result.m1878isFailureimpl(objM1872constructorimpl2) ? null : objM1872constructorimpl2));
                int i5 = FlutterError + 25;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 94 / 0;
                }
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void FlutterError(int p02, CharSequence p12) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p12, "");
                    p1.error(String.valueOf(p02), p12.toString(), Errors.IsEnabledMessageCompanion.ColorUtils());
                    int i4 = 92 / 0;
                } else {
                    Intrinsics.checkNotNullParameter(p12, "");
                    p1.error(String.valueOf(p02), p12.toString(), Errors.IsEnabledMessageCompanion.ColorUtils());
                }
                int i5 = FlutterError + 63;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public final void ColorUtils() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 35;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 88 / 0;
                }
            }
        };
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return authenticationCallback;
    }

    private final String IsEnabledMessageCompanion() throws NoSuchAlgorithmException {
        List<Integer> listColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            listColorUtils = ColorUtils();
            int i3 = 71 / 0;
            if (listColorUtils == null) {
                return null;
            }
        } else {
            listColorUtils = ColorUtils();
            if (listColorUtils == null) {
                return null;
            }
        }
        String strIsEnabledMessage = IsEnabledMessage(CollectionsKt.joinToString$default(listColorUtils, ",", null, null, 0, null, null, 62, null));
        int i4 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(String p0) throws NoSuchAlgorithmException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = p0.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        String strJoinToString$default = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: br.com.xpinc.xp.local.auth.domain.LocalAuthManager$hashBiometricId$1
            private static int $ColorUtils = 0;
            private static int $ColorUtilsCompanion = 0;
            private static int $FlutterError = 1;
            private static int $IsEnabledMessageCompanion = 1;

            public final CharSequence IsEnabledMessageCompanion(byte b) {
                int i4 = 2 % 2;
                int i5 = $ColorUtilsCompanion + 33;
                $FlutterError = i5 % 128;
                int i6 = i5 % 2;
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "");
                String str2 = str;
                int i7 = $ColorUtilsCompanion + 109;
                $FlutterError = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 96 / 0;
                }
                return str2;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ CharSequence invoke(Byte b) {
                int i4 = 2 % 2;
                int i5 = $ColorUtilsCompanion + 11;
                $FlutterError = i5 % 128;
                int i6 = i5 % 2;
                byte bByteValue = b.byteValue();
                if (i6 != 0) {
                    return IsEnabledMessageCompanion(bByteValue);
                }
                IsEnabledMessageCompanion(bByteValue);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            static {
                int i4 = $ColorUtils + 103;
                $IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, 30, (Object) null);
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strJoinToString$default;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/xp/local/auth/domain/LocalAuthManager$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void FlutterError(Object p0, MethodChannel.Result p1) {
        IsEnabledMessageCompanion(745473206, new Object[]{this, p0, p1}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -745473205, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    private final Cipher IsEnabledMessageCompanion(MethodChannel.Result p0) {
        return (Cipher) IsEnabledMessageCompanion(345157508, new Object[]{this, p0}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -345157508, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    public static final /* synthetic */ String ColorUtils(LocalAuthManager localAuthManager) {
        return (String) IsEnabledMessageCompanion(-842981408, new Object[]{localAuthManager}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 842981410, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
