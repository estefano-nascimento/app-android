package br.com.xpinc.mobile.commons.keystore;

import android.content.Context;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Date;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/commons/keystore/KeystoreImp;", "Lbr/com/xpinc/mobile/commons/keystore/Keystore;", "Ljavax/crypto/KeyGenerator;", "p0", "Ljava/security/KeyPairGenerator;", "p1", "Ljavax/crypto/Cipher;", "p2", "Ljava/security/KeyStore;", "p3", "Landroid/content/Context;", "p4", "Ljava/util/Date;", "p5", "p6", "<init>", "(Ljavax/crypto/KeyGenerator;Ljava/security/KeyPairGenerator;Ljavax/crypto/Cipher;Ljava/security/KeyStore;Landroid/content/Context;Ljava/util/Date;Ljava/util/Date;)V", "ColorUtilsCompanion", "Ljavax/crypto/KeyGenerator;", "IsEnabledMessage", "ColorUtils", "Ljava/security/KeyPairGenerator;", "FlutterError", "Ljavax/crypto/Cipher;", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Ljava/security/KeyStore;", "Landroid/content/Context;", "WakelockPlusApiCompanion", "Ljava/util/Date;", "WakelockPlusApi", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeystoreImp implements Keystore {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final KeyPairGenerator FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KeyGenerator IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Cipher IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Date Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final KeyStore ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Date WakelockPlusApi;

    @Inject
    public KeystoreImp(KeyGenerator keyGenerator, KeyPairGenerator keyPairGenerator, Cipher cipher, KeyStore keyStore, Context context, Date date, Date date2) {
        Intrinsics.checkNotNullParameter(keyPairGenerator, "");
        Intrinsics.checkNotNullParameter(cipher, "");
        Intrinsics.checkNotNullParameter(keyStore, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(date2, "");
        this.IsEnabledMessage = keyGenerator;
        this.FlutterError = keyPairGenerator;
        this.IsEnabledMessageCompanion = cipher;
        this.ColorUtils = keyStore;
        this.ColorUtilsCompanion = context;
        this.WakelockPlusApi = date;
        this.Messages_gKt = date2;
    }
}
