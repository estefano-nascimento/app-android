package br.com.xpinc.flutter.secure_storage.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import br.com.topaz.g0.f;
import br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.crypto.tink.Aead;
import com.google.crypto.tink.DeterministicAead;
import com.google.crypto.tink.KeyTemplate;
import com.google.crypto.tink.KeyTemplates;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.aead.AeadConfig;
import com.google.crypto.tink.daead.DeterministicAeadConfig;
import com.google.crypto.tink.integration.android.AndroidKeysetManager;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ?2\u00020\u0001:\u0005?@ABCB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0010J+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020!2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020$2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020'2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J%\u0010*\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b*\u0010+J1\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010,2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b/\u0010\u000eJ\u0017\u00102\u001a\u0002012\u0006\u0010\u0003\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0002012\u0006\u0010\u0003\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u00105R\u0014\u0010\u0014\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00106R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u000200078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00108R\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b/\u00105R\u0011\u0010/\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010;\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010="}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences;", "Landroid/content/SharedPreferences;", "", "p0", "p1", "p2", "Lcom/google/crypto/tink/Aead;", "p3", "Lcom/google/crypto/tink/DeterministicAead;", "p4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Lcom/google/crypto/tink/Aead;Lcom/google/crypto/tink/DeterministicAead;)V", "", "contains", "(Ljava/lang/String;)Z", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/SharedPreferences$Editor;", "edit", "()Landroid/content/SharedPreferences$Editor;", "IsEnabledMessage", "", "Landroid/util/Pair;", "IsEnabledMessageCompanion", "(Ljava/lang/String;[B)Landroid/util/Pair;", "", "getAll", "()Ljava/util/Map;", "getBoolean", "(Ljava/lang/String;Z)Z", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/Object;", "", "getFloat", "(Ljava/lang/String;F)F", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "FlutterError", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "Ljava/lang/String;", "Lcom/google/crypto/tink/DeterministicAead;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Messages_gKt", "Landroid/content/SharedPreferences;", "WakelockPlusApiCompanion", "ToggleMessage", "Lcom/google/crypto/tink/Aead;", "ToggleMessageCompanion", "Companion", "Editor", "EncryptedType", "PrefKeyEncryptionScheme", "PrefValueEncryptionScheme"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptedSharedPreferences implements SharedPreferences {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DeterministicAead IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> ColorUtilsCompanion;
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SharedPreferences WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Aead ToggleMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8 | i5)) | (~(i4 | i | i5));
        int i10 = ~i5;
        int i11 = (~(i8 | i4)) | (~(i8 | i10));
        int i12 = (~(i5 | i)) | (~(i7 | i10));
        int i13 = i4 + i + i6 + ((-564018846) * i3) + (483938512 * i2);
        int i14 = i13 * i13;
        int i15 = (1473915126 * i4) + 752877568 + ((-1516524009) * i) + (996813045 * i9) + (1993626090 * i11) + ((-996813045) * i12) + (477102080 * i6) + (1390411776 * i3) + (452984832 * i2) + ((-1135738880) * i14);
        int i16 = ((i4 * 1456092922) - 824780772) + (i * 1456095553) + (i9 * (-877)) + (i11 * (-1754)) + (i12 * 877) + (i6 * 1456093799) + (i3 * 578355822) + (i2 * 1098359728) + (i14 * 1868693504);
        int i17 = i15 + (i16 * i16 * 2110914560);
        if (i17 == 1) {
            return FlutterError(objArr);
        }
        if (i17 == 2) {
            return ColorUtils(objArr);
        }
        if (i17 != 3) {
            return IsEnabledMessageCompanion(objArr);
        }
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        String str = (String) objArr[1];
        byte[] bArr = (byte[]) objArr[2];
        int i18 = 2 % 2;
        int i19 = ArtificialStackFrames + 77;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        Pair<String, String> pairIsEnabledMessageCompanion = encryptedSharedPreferences.IsEnabledMessageCompanion(str, bArr);
        int i21 = ArtificialStackFrames + 77;
        ToggleMessageCompanion = i21 % 128;
        int i22 = i21 % 2;
        return pairIsEnabledMessageCompanion;
    }

    public EncryptedSharedPreferences(String str, String str2, SharedPreferences sharedPreferences, Aead aead, DeterministicAead deterministicAead) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(aead, "");
        Intrinsics.checkNotNullParameter(deterministicAead, "");
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.WakelockPlusApiCompanion = sharedPreferences;
        this.ToggleMessageCompanion = aead;
        this.IsEnabledMessage = deterministicAead;
        this.ColorUtilsCompanion = new CopyOnWriteArrayList<>();
        this.IsEnabledMessageCompanion = "__NULL__";
    }

    public static final /* synthetic */ String ColorUtils(EncryptedSharedPreferences encryptedSharedPreferences) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 33;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = encryptedSharedPreferences.IsEnabledMessageCompanion;
        int i5 = i2 + 57;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = encryptedSharedPreferences.IsEnabledMessage(str);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return strIsEnabledMessage;
    }

    public static final /* synthetic */ CopyOnWriteArrayList FlutterError(EncryptedSharedPreferences encryptedSharedPreferences) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 79;
        int i3 = i2 % 128;
        ArtificialStackFrames = i3;
        int i4 = i2 % 2;
        CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> copyOnWriteArrayList = encryptedSharedPreferences.ColorUtilsCompanion;
        int i5 = i3 + 105;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return copyOnWriteArrayList;
    }

    public static final /* synthetic */ boolean IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = FlutterError(str);
        int i4 = ToggleMessageCompanion + 67;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return zFlutterError;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;", "p2", "Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;", "p3", "Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;", "p4", "Landroid/content/SharedPreferences;", "IsEnabledMessage", "(Landroid/content/Context;Ljava/lang/String;Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKey;Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static SharedPreferences IsEnabledMessage(Context p0, String p1, MasterKey p2, PrefKeyEncryptionScheme p3, PrefValueEncryptionScheme p4) throws GeneralSecurityException, IOException {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p2, "");
                Intrinsics.checkNotNullParameter(p3, "");
                Intrinsics.checkNotNullParameter(p4, "");
                return ColorUtils(p1, p2.IsEnabledMessage(), p0, p3, p4);
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            ColorUtils(p1, p2.IsEnabledMessage(), p0, p3, p4);
            throw null;
        }

        private static SharedPreferences ColorUtils(String p0, String p1, Context p2, PrefKeyEncryptionScheme p3, PrefValueEncryptionScheme p4) throws GeneralSecurityException, IOException {
            int i = 2 % 2;
            DeterministicAeadConfig.register();
            AeadConfig.register();
            Context applicationContext = p2.getApplicationContext();
            AndroidKeysetManager.Builder builderWithSharedPref = new AndroidKeysetManager.Builder().withKeyTemplate(p3.ColorUtils()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", p0);
            StringBuilder sb = new StringBuilder(AndroidKeystoreKmsClient.PREFIX);
            sb.append(p1);
            KeysetHandle keysetHandle = builderWithSharedPref.withMasterKeyUri(sb.toString()).build().getKeysetHandle();
            AndroidKeysetManager.Builder builderWithSharedPref2 = new AndroidKeysetManager.Builder().withKeyTemplate(p4.ColorUtils()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", p0);
            StringBuilder sb2 = new StringBuilder(AndroidKeystoreKmsClient.PREFIX);
            sb2.append(p1);
            KeysetHandle keysetHandle2 = builderWithSharedPref2.withMasterKeyUri(sb2.toString()).build().getKeysetHandle();
            DeterministicAead deterministicAead = (DeterministicAead) keysetHandle.getPrimitive(DeterministicAead.class);
            Aead aead = (Aead) keysetHandle2.getPrimitive(Aead.class);
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(p0, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
            Intrinsics.checkNotNullExpressionValue(aead, "");
            Intrinsics.checkNotNullExpressionValue(deterministicAead, "");
            EncryptedSharedPreferences encryptedSharedPreferences = new EncryptedSharedPreferences(p0, p1, sharedPreferences, aead, deterministicAead);
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return encryptedSharedPreferences;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bj\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/crypto/tink/KeyTemplate;", "ColorUtils", "()Lcom/google/crypto/tink/KeyTemplate;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PrefKeyEncryptionScheme {
        public static final PrefKeyEncryptionScheme ColorUtils = new PrefKeyEncryptionScheme("AES256_SIV", "AES256_SIV");
        private static final /* synthetic */ PrefKeyEncryptionScheme[] ColorUtilsCompanion = IsEnabledMessageCompanion();
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int Messages_gKt = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        private PrefKeyEncryptionScheme(String str, String str2) {
            this.ColorUtils = str2;
        }

        static {
            int i = WakelockPlusApiCompanion + 67;
            Messages_gKt = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        public final KeyTemplate ColorUtils() throws GeneralSecurityException {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            KeyTemplate keyTemplate = KeyTemplates.get(this.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
            int i4 = IsEnabledMessage + 39;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return keyTemplate;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static PrefKeyEncryptionScheme[] values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            PrefKeyEncryptionScheme[] prefKeyEncryptionSchemeArr = (PrefKeyEncryptionScheme[]) ColorUtilsCompanion.clone();
            int i4 = FlutterError + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return prefKeyEncryptionSchemeArr;
        }

        public static PrefKeyEncryptionScheme valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            PrefKeyEncryptionScheme prefKeyEncryptionScheme = (PrefKeyEncryptionScheme) Enum.valueOf(PrefKeyEncryptionScheme.class, str);
            int i4 = FlutterError + 83;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return prefKeyEncryptionScheme;
            }
            throw null;
        }

        private static final /* synthetic */ PrefKeyEncryptionScheme[] IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            PrefKeyEncryptionScheme[] prefKeyEncryptionSchemeArr = {ColorUtils};
            int i5 = i3 + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return prefKeyEncryptionSchemeArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/crypto/tink/KeyTemplate;", "ColorUtils", "()Lcom/google/crypto/tink/KeyTemplate;", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PrefValueEncryptionScheme {
        public static final PrefValueEncryptionScheme ColorUtilsCompanion = new PrefValueEncryptionScheme("AES256_GCM", "AES256_GCM");
        private static final /* synthetic */ PrefValueEncryptionScheme[] FlutterError = IsEnabledMessage();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private static int ToggleMessage = 1;
        private static int WakelockPlusApiCompanion;
        private final String ColorUtils;

        private PrefValueEncryptionScheme(String str, String str2) {
            this.ColorUtils = str2;
        }

        static {
            int i = ToggleMessage + 103;
            WakelockPlusApiCompanion = i % 128;
            int i2 = i % 2;
        }

        public final KeyTemplate ColorUtils() throws GeneralSecurityException {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                KeyTemplate keyTemplate = KeyTemplates.get(this.ColorUtils);
                Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
                return keyTemplate;
            }
            KeyTemplate keyTemplate2 = KeyTemplates.get(this.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(keyTemplate2, "");
            int i3 = 82 / 0;
            return keyTemplate2;
        }

        public static PrefValueEncryptionScheme[] values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PrefValueEncryptionScheme[] prefValueEncryptionSchemeArr = (PrefValueEncryptionScheme[]) FlutterError.clone();
            int i4 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return prefValueEncryptionSchemeArr;
        }

        public static PrefValueEncryptionScheme valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PrefValueEncryptionScheme prefValueEncryptionScheme = (PrefValueEncryptionScheme) Enum.valueOf(PrefValueEncryptionScheme.class, str);
            if (i3 == 0) {
                return prefValueEncryptionScheme;
            }
            throw null;
        }

        private static final /* synthetic */ PrefValueEncryptionScheme[] IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            PrefValueEncryptionScheme[] prefValueEncryptionSchemeArr = {ColorUtilsCompanion};
            int i5 = i3 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return prefValueEncryptionSchemeArr;
        }
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        int i = 2 % 2;
        HashMap map = new HashMap();
        Map<String, ?> all = this.WakelockPlusApiCompanion.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "");
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            int i2 = ToggleMessageCompanion + 15;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            String key = it.next().getKey();
            if (!FlutterError(key)) {
                Intrinsics.checkNotNullExpressionValue(key, "");
                String strColorUtils = ColorUtils(key);
                map.put(strColorUtils, ColorUtilsCompanion(strColorUtils));
            }
        }
        HashMap map2 = map;
        int i4 = ToggleMessageCompanion + 39;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return map2;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String p0, String p1) {
        Object objColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            objColorUtilsCompanion = ColorUtilsCompanion(p0);
            int i3 = 92 / 0;
            if (!(objColorUtilsCompanion instanceof String)) {
                return p1;
            }
        } else {
            objColorUtilsCompanion = ColorUtilsCompanion(p0);
            if (!(objColorUtilsCompanion instanceof String)) {
                return p1;
            }
        }
        int i4 = ArtificialStackFrames + 21;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return (String) objColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String p0, Set<String> p1) {
        ArraySet arraySet;
        int i = 2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (objColorUtilsCompanion instanceof Set) {
            arraySet = (Set) objColorUtilsCompanion;
        } else {
            arraySet = new ArraySet();
            int i2 = ArtificialStackFrames + 97;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        Collection collection = arraySet;
        Collection collection2 = p1;
        if (!collection.isEmpty()) {
            collection2 = collection;
        }
        Set<String> set = (Set) collection2;
        int i4 = ToggleMessageCompanion + 39;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return set;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        String str = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 93;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = encryptedSharedPreferences.ColorUtilsCompanion(str);
        if (objColorUtilsCompanion instanceof Integer) {
            iIntValue = ((Number) objColorUtilsCompanion).intValue();
            int i4 = ArtificialStackFrames + 11;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Integer.valueOf(iIntValue);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String p0, long p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
            if (objColorUtilsCompanion instanceof Long) {
                p1 = ((Number) objColorUtilsCompanion).longValue();
            }
            int i3 = ToggleMessageCompanion + 37;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            return p1;
        }
        boolean z = ColorUtilsCompanion(p0) instanceof Long;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String p0, float p1) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
            if (!(objColorUtilsCompanion instanceof Float)) {
                return p1;
            }
            int i3 = ToggleMessageCompanion + 31;
            ArtificialStackFrames = i3 % 128;
            Number number = (Number) objColorUtilsCompanion;
            if (i3 % 2 != 0) {
                return number.floatValue();
            }
            float fFloatValue = number.floatValue();
            int i4 = 89 / 0;
            return fFloatValue;
        }
        boolean z = ColorUtilsCompanion(p0) instanceof Float;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (!(objColorUtilsCompanion instanceof Boolean)) {
            return p1;
        }
        int i4 = ToggleMessageCompanion + 7;
        ArtificialStackFrames = i4 % 128;
        Boolean bool = (Boolean) objColorUtilsCompanion;
        if (i4 % 2 != 0) {
            return bool.booleanValue();
        }
        bool.booleanValue();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 47;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(str);
            throw null;
        }
        if (FlutterError(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" is a reserved key for the encryption keyset.");
            throw new SecurityException(sb.toString());
        }
        int i3 = ToggleMessageCompanion + 13;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            return Boolean.valueOf(encryptedSharedPreferences.WakelockPlusApiCompanion.contains(encryptedSharedPreferences.IsEnabledMessage(str)));
        }
        encryptedSharedPreferences.WakelockPlusApiCompanion.contains(encryptedSharedPreferences.IsEnabledMessage(str));
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        int i = 2 % 2;
        SharedPreferences.Editor editorEdit = this.WakelockPlusApiCompanion.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        Editor editor = new Editor(this, this, editorEdit);
        int i2 = ToggleMessageCompanion + 51;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return editor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.add(p0);
        int i4 = ToggleMessageCompanion + 69;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.remove(p0);
        int i4 = ToggleMessageCompanion + 101;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0082\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\fj\u0002\b\rj\u0002\b\bj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$EncryptedType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "ToggleMessage", "I", "FlutterError", "()I", "IsEnabledMessageCompanion", "Companion", "Messages_gKt", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class EncryptedType {
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion = 0;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        private static int WakelockPlusApiCompanioncodec2 = 1;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;
        public static final EncryptedType IsEnabledMessageCompanion = new EncryptedType("STRING", 0, 0);
        public static final EncryptedType Messages_gKt = new EncryptedType("STRING_SET", 1, 1);
        public static final EncryptedType ColorUtilsCompanion = new EncryptedType("INT", 2, 2);
        public static final EncryptedType FlutterError = new EncryptedType("LONG", 3, 3);
        public static final EncryptedType ColorUtils = new EncryptedType("FLOAT", 4, 4);
        public static final EncryptedType IsEnabledMessage = new EncryptedType("BOOLEAN", 5, 5);
        private static final /* synthetic */ EncryptedType[] ToggleMessageCompanion = ColorUtilsCompanion();

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        private EncryptedType(String str, int i, int i2) {
            this.IsEnabledMessageCompanion = i2;
        }

        static {
            int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
            WakelockPlusApiCompanioncodec2 = i % 128;
            if (i % 2 == 0) {
                int i2 = 77 / 0;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$EncryptedType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$EncryptedType;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$EncryptedType;"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private Companion() {
            }

            public static EncryptedType ColorUtilsCompanion(int p0) {
                int i = 2 % 2;
                for (EncryptedType encryptedType : EncryptedType.values()) {
                    int i2 = IsEnabledMessageCompanion + 19;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    if (encryptedType.FlutterError() == p0) {
                        return encryptedType;
                    }
                    int i4 = IsEnabledMessageCompanion + 119;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                }
                return null;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final int FlutterError() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 125;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.IsEnabledMessageCompanion;
            int i5 = i2 + 89;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public static EncryptedType[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 39;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            EncryptedType[] encryptedTypeArr = ToggleMessageCompanion;
            if (i3 != 0) {
                return (EncryptedType[]) encryptedTypeArr.clone();
            }
            throw null;
        }

        public static EncryptedType valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 113;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            EncryptedType encryptedType = (EncryptedType) Enum.valueOf(EncryptedType.class, str);
            if (i3 != 0) {
                return encryptedType;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ EncryptedType[] ColorUtilsCompanion() {
            EncryptedType[] encryptedTypeArr;
            int i = 2 % 2;
            int i2 = WakelockPlusApi;
            int i3 = i2 + 55;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                encryptedTypeArr = new EncryptedType[107];
                encryptedTypeArr[0] = IsEnabledMessageCompanion;
                encryptedTypeArr[1] = Messages_gKt;
                encryptedTypeArr[4] = ColorUtilsCompanion;
                encryptedTypeArr[5] = FlutterError;
                encryptedTypeArr[2] = ColorUtils;
                encryptedTypeArr[3] = IsEnabledMessage;
            } else {
                encryptedTypeArr = new EncryptedType[]{IsEnabledMessageCompanion, Messages_gKt, ColorUtilsCompanion, FlutterError, ColorUtils, IsEnabledMessage};
            }
            int i4 = i2 + 91;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return encryptedTypeArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final Object ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (FlutterError(p0)) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" is a reserved key for the encryption keyset.");
            throw new SecurityException(sb.toString());
        }
        int i4 = ArtificialStackFrames;
        int i5 = i4 + 59;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if (p0 == null) {
            int i7 = i4 + 117;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            p0 = this.IsEnabledMessageCompanion;
        }
        try {
            String strIsEnabledMessage = IsEnabledMessage(p0);
            String string = this.WakelockPlusApiCompanion.getString(strIsEnabledMessage, null);
            if (string == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            Aead aead = this.ToggleMessageCompanion;
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            byte[] bytes = strIsEnabledMessage.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aead.decrypt(bArrDecode, bytes));
            byteBufferWrap.position(0);
            int i9 = byteBufferWrap.getInt();
            EncryptedType.Companion companion = EncryptedType.INSTANCE;
            EncryptedType encryptedTypeColorUtilsCompanion = EncryptedType.Companion.ColorUtilsCompanion(i9);
            if (encryptedTypeColorUtilsCompanion == null) {
                StringBuilder sb2 = new StringBuilder("Unknown type ID for encrypted pref value: ");
                sb2.append(i9);
                throw new SecurityException(sb2.toString());
            }
            switch (WhenMappings.$EnumSwitchMapping$0[encryptedTypeColorUtilsCompanion.ordinal()]) {
                case 1:
                    int i10 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i10);
                    String string2 = StandardCharsets.UTF_8.decode(byteBufferSlice).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    if (Intrinsics.areEqual(string2, this.IsEnabledMessageCompanion)) {
                        return null;
                    }
                    return string2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    Float fValueOf = Float.valueOf(byteBufferWrap.getFloat());
                    int i11 = ArtificialStackFrames + 97;
                    ToggleMessageCompanion = i11 % 128;
                    int i12 = i11 % 2;
                    return fValueOf;
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                case 6:
                    ArraySet arraySet = new ArraySet();
                    while (byteBufferWrap.hasRemaining()) {
                        int i13 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferWrap.position(byteBufferWrap.position() + i13);
                        arraySet.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                    }
                    if (arraySet.size() == 1) {
                        int i14 = ToggleMessageCompanion + 59;
                        ArtificialStackFrames = i14 % 128;
                        if (i14 % 2 == 0) {
                            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, arraySet.valueAt(1))) {
                                return null;
                            }
                        } else if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, arraySet.valueAt(0))) {
                            return null;
                        }
                    }
                    int i15 = ToggleMessageCompanion + 5;
                    ArtificialStackFrames = i15 % 128;
                    int i16 = i15 % 2;
                    return arraySet;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (GeneralSecurityException e) {
            String message = e.getMessage();
            StringBuilder sb3 = new StringBuilder("Could not decrypt value. ");
            sb3.append(message);
            throw new SecurityException(sb3.toString(), e);
        }
    }

    private final String IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        if (p0 == null) {
            int i5 = i3 + 31;
            ArtificialStackFrames = i5 % 128;
            if (i5 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            p0 = this.IsEnabledMessageCompanion;
        }
        try {
            DeterministicAead deterministicAead = this.IsEnabledMessage;
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            byte[] bytes = p0.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            byte[] bytes2 = this.FlutterError.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "");
            String strEncode = Base64.encode(deterministicAead.encryptDeterministically(bytes, bytes2));
            Intrinsics.checkNotNullExpressionValue(strEncode, "");
            return strEncode;
        } catch (GeneralSecurityException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("Could not encrypt key. ");
            sb.append(message);
            throw new SecurityException(sb.toString(), e);
        }
    }

    private final String ColorUtils(String p0) {
        int i = 2 % 2;
        try {
            DeterministicAead deterministicAead = this.IsEnabledMessage;
            byte[] bArrDecode = Base64.decode(p0, 0);
            byte[] bytes = this.FlutterError.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            byte[] bArrDecryptDeterministically = deterministicAead.decryptDeterministically(bArrDecode, bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDecryptDeterministically, "");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            String str = new String(bArrDecryptDeterministically, charset);
            int i2 = ArtificialStackFrames + 33;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return str;
        } catch (GeneralSecurityException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("Could not decrypt key. ");
            sb.append(message);
            throw new SecurityException(sb.toString(), e);
        }
    }

    private static boolean FlutterError(String p0) {
        int i = 2 % 2;
        if (Intrinsics.areEqual("__androidx_security_crypto_encrypted_prefs_key_keyset__", p0) || !(!Intrinsics.areEqual("__androidx_security_crypto_encrypted_prefs_value_keyset__", p0))) {
            int i2 = ToggleMessageCompanion + 109;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = ArtificialStackFrames + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private final Pair<String, String> IsEnabledMessageCompanion(String p0, byte[] p1) {
        int i = 2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(p0);
        Aead aead = this.ToggleMessageCompanion;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "");
        byte[] bytes = strIsEnabledMessage.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        Pair<String, String> pair = new Pair<>(strIsEnabledMessage, Base64.encode(aead.encrypt(p1, bytes)));
        int i2 = ToggleMessageCompanion + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return pair;
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\f\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00112\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010'R\u0014\u0010*\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010."}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;", "Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences;", "p0", "p1", "<init>", "(Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences;Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences;Landroid/content/SharedPreferences$Editor;)V", "", "apply", "()V", "clear", "()Landroid/content/SharedPreferences$Editor;", "FlutterError", "", "commit", "()Z", "IsEnabledMessage", "", "putBoolean", "(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;", "", "(Ljava/lang/String;[B)V", "", "putFloat", "(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;", "", "putInt", "(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;", "", "putLong", "(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;", "putString", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;", ProductAction.ACTION_REMOVE, "(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtilsCompanion", "Landroid/content/SharedPreferences$Editor;", "IsEnabledMessageCompanion", "ColorUtils", "Lbr/com/xpinc/flutter/secure_storage/crypto/EncryptedSharedPreferences;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    final class Editor implements SharedPreferences.Editor {
        private static int Messages_gKt = 0;
        private static int ToggleMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final EncryptedSharedPreferences IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SharedPreferences.Editor IsEnabledMessageCompanion;
        private final AtomicBoolean FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final CopyOnWriteArrayList<String> ColorUtilsCompanion;
        final /* synthetic */ EncryptedSharedPreferences IsEnabledMessageCompanion;

        public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
            int i7 = ~i4;
            int i8 = ~i6;
            int i9 = ~(i7 | i8 | i2);
            int i10 = ~i2;
            int i11 = (~(i7 | i10)) | (~(i8 | i4 | i2));
            int i12 = (~(i2 | i7)) | (~(i8 | i10));
            int i13 = i4 + i6 + i + ((-1255669517) * i3) + (533247121 * i5);
            int i14 = i13 * i13;
            int i15 = ((i4 * (-1895547823)) - 858849280) + ((-1895547823) * i6) + (i9 * (-204618832)) + (i11 * (-204618832)) + ((-204618832) * i12) + ((-2100166656) * i) + (760610816 * i3) + ((-1057882112) * i5) + (1344208896 * i14);
            int i16 = ((i4 * (-122328301)) - 2132886715) + (i6 * (-122328301)) + (i9 * 272) + (i11 * 272) + (i12 * 272) + (i * (-122328029)) + (i3 * (-1196579527)) + (i5 * 656595923) + (i14 * 138215424);
            return i15 + ((i16 * i16) * (-833028096)) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
        }

        public Editor(EncryptedSharedPreferences encryptedSharedPreferences, EncryptedSharedPreferences encryptedSharedPreferences2, SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(encryptedSharedPreferences2, "");
            Intrinsics.checkNotNullParameter(editor, "");
            this.IsEnabledMessageCompanion = encryptedSharedPreferences;
            this.IsEnabledMessage = encryptedSharedPreferences2;
            this.IsEnabledMessageCompanion = editor;
            this.ColorUtilsCompanion = new CopyOnWriteArrayList<>();
            this.FlutterError = new AtomicBoolean(false);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
        @Override // android.content.SharedPreferences.Editor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.content.SharedPreferences.Editor putString(java.lang.String r11, java.lang.String r12) {
            /*
                r10 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.Editor.Messages_gKt
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.Editor.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                if (r1 != 0) goto L1a
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
                r1 = 54
                int r1 = r1 / r2
                if (r12 != 0) goto L2e
                goto L1f
            L1a:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
                if (r12 != 0) goto L2e
            L1f:
                br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences r12 = r10.IsEnabledMessageCompanion
                java.lang.String r12 = br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.ColorUtils(r12)
                int r1 = br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.Editor.Messages_gKt
                int r1 = r1 + 53
                int r4 = r1 % 128
                br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.Editor.ToggleMessageCompanion = r4
                int r1 = r1 % r0
            L2e:
                java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                byte[] r12 = r12.getBytes(r1)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
                int r1 = r12.length
                int r4 = r1 + 8
                java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
                br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences$EncryptedType r5 = br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.EncryptedType.IsEnabledMessageCompanion
                int r5 = r5.FlutterError()
                r4.putInt(r5)
                r4.putInt(r1)
                r4.put(r12)
                byte[] r12 = r4.array()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
                r1 = 3
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r3[r2] = r10
                r1 = 1
                r3[r1] = r11
                r3[r0] = r12
                int r5 = br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()
                int r4 = br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()
                int r6 = br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()
                int r8 = br.com.xpinc.financecomponenents.comingsoon.analytics.ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError()
                r7 = 1550632318(0x5c6cc57e, float:2.6658096E17)
                r9 = -1550632317(0xffffffffa3933a83, float:-1.5962553E-17)
                IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8, r9)
                r11 = r10
                android.content.SharedPreferences$Editor r11 = (android.content.SharedPreferences.Editor) r11
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.flutter.secure_storage.crypto.EncryptedSharedPreferences.Editor.putString(java.lang.String, java.lang.String):android.content.SharedPreferences$Editor");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String p0, Set<String> p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 27;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                ArraySet arraySet = new ArraySet();
                arraySet.add(EncryptedSharedPreferences.ColorUtils(this.IsEnabledMessageCompanion));
                p1 = arraySet;
            }
            ArrayList<byte[]> arrayList = new ArrayList(p1.size());
            int size = p1.size() * 4;
            for (String str : p1) {
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "");
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "");
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(EncryptedType.Messages_gKt.FlutterError());
            for (byte[] bArr : arrayList) {
                int i4 = ToggleMessageCompanion + 5;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
                int i6 = Messages_gKt + 101;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            IsEnabledMessageCompanion(new Object[]{this, p0, bArrArray}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String p0, int p1) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 17;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.ColorUtilsCompanion.FlutterError());
            byteBufferAllocate.putInt(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            IsEnabledMessageCompanion(new Object[]{this, p0, bArrArray}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
            Editor editor = this;
            int i4 = Messages_gKt + 57;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String p0, long p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 107;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(EncryptedType.FlutterError.FlutterError());
            byteBufferAllocate.putLong(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            IsEnabledMessageCompanion(new Object[]{this, p0, bArrArray}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
            Editor editor = this;
            int i4 = Messages_gKt + 103;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 19 / 0;
            }
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String p0, float p1) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 61;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.ColorUtils.FlutterError());
            byteBufferAllocate.putFloat(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            IsEnabledMessageCompanion(new Object[]{this, p0, bArrArray}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
            Editor editor = this;
            int i4 = Messages_gKt + 55;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return editor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String p0, boolean p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 15;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(EncryptedType.IsEnabledMessage.FlutterError());
            byteBufferAllocate.put(p1 ? (byte) 1 : (byte) 0);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            IsEnabledMessageCompanion(new Object[]{this, p0, bArrArray}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
            Editor editor = this;
            int i4 = ToggleMessageCompanion + 103;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String p0) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 49;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (EncryptedSharedPreferences.IsEnabledMessageCompanion(p0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(p0);
                sb.append(" is a reserved key for the encryption keyset.");
                throw new SecurityException(sb.toString());
            }
            int i4 = ToggleMessageCompanion + 15;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            SharedPreferences.Editor editor = this.IsEnabledMessageCompanion;
            Object[] objArr = {this.IsEnabledMessage, p0};
            editor.remove((String) EncryptedSharedPreferences.IsEnabledMessage(-708454485, f.ColorUtils(), f.ColorUtils(), 708454486, f.ColorUtils(), f.ColorUtils(), objArr));
            this.ColorUtilsCompanion.add(p0);
            Editor editor2 = this;
            int i6 = Messages_gKt + 35;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return editor2;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            AtomicBoolean atomicBoolean;
            boolean z;
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 19;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                atomicBoolean = this.FlutterError;
                z = false;
            } else {
                atomicBoolean = this.FlutterError;
                z = true;
            }
            atomicBoolean.set(z);
            Editor editor = this;
            int i3 = Messages_gKt + 123;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return editor;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            Editor editor = (Editor) objArr[0];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 15;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                editor.FlutterError();
                boolean zCommit = editor.IsEnabledMessageCompanion.commit();
                editor.IsEnabledMessage();
                editor.ColorUtilsCompanion.clear();
                return Boolean.valueOf(zCommit);
            }
            editor.FlutterError();
            editor.IsEnabledMessageCompanion.commit();
            editor.IsEnabledMessage();
            editor.ColorUtilsCompanion.clear();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 31;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError();
                this.IsEnabledMessageCompanion.apply();
                IsEnabledMessage();
                this.ColorUtilsCompanion.clear();
                int i3 = Messages_gKt + 119;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                return;
            }
            FlutterError();
            this.IsEnabledMessageCompanion.apply();
            IsEnabledMessage();
            this.ColorUtilsCompanion.clear();
            throw null;
        }

        private final void FlutterError() {
            int i = 2 % 2;
            if (this.FlutterError.getAndSet(false)) {
                int i2 = ToggleMessageCompanion + 29;
                Messages_gKt = i2 % 128;
                if (i2 % 2 != 0) {
                    this.IsEnabledMessage.getAll().keySet().iterator();
                    throw null;
                }
                for (String str : this.IsEnabledMessage.getAll().keySet()) {
                    if (!this.ColorUtilsCompanion.contains(str)) {
                        int i3 = Messages_gKt + 115;
                        ToggleMessageCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        if (!EncryptedSharedPreferences.IsEnabledMessageCompanion(str)) {
                            int i5 = Messages_gKt + 43;
                            ToggleMessageCompanion = i5 % 128;
                            if (i5 % 2 == 0) {
                                SharedPreferences.Editor editor = this.IsEnabledMessageCompanion;
                                Object[] objArr = {this.IsEnabledMessage, str};
                                editor.remove((String) EncryptedSharedPreferences.IsEnabledMessage(-708454485, f.ColorUtils(), f.ColorUtils(), 708454486, f.ColorUtils(), f.ColorUtils(), objArr));
                                int i6 = 2 / 0;
                            } else {
                                SharedPreferences.Editor editor2 = this.IsEnabledMessageCompanion;
                                Object[] objArr2 = {this.IsEnabledMessage, str};
                                editor2.remove((String) EncryptedSharedPreferences.IsEnabledMessage(-708454485, f.ColorUtils(), f.ColorUtils(), 708454486, f.ColorUtils(), f.ColorUtils(), objArr2));
                            }
                        }
                    }
                }
            }
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) throws Exception {
            Editor editor = (Editor) objArr[0];
            String str = (String) objArr[1];
            byte[] bArr = (byte[]) objArr[2];
            int i = 2 % 2;
            int i2 = Messages_gKt + 15;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                EncryptedSharedPreferences encryptedSharedPreferences = editor.IsEnabledMessage;
                EncryptedSharedPreferences.IsEnabledMessageCompanion(str);
                throw null;
            }
            EncryptedSharedPreferences encryptedSharedPreferences2 = editor.IsEnabledMessage;
            if (EncryptedSharedPreferences.IsEnabledMessageCompanion(str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(" is a reserved key for the encryption keyset.");
                throw new SecurityException(sb.toString());
            }
            int i3 = Messages_gKt + 69;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            editor.ColorUtilsCompanion.add(str);
            try {
                Object[] objArr2 = {editor.IsEnabledMessage, str, bArr};
                Pair pair = (Pair) EncryptedSharedPreferences.IsEnabledMessage(556490260, f.ColorUtils(), f.ColorUtils(), -556490257, f.ColorUtils(), f.ColorUtils(), objArr2);
                editor.IsEnabledMessageCompanion.putString((String) pair.first, (String) pair.second);
                int i5 = Messages_gKt + 79;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return null;
                }
                throw null;
            } catch (GeneralSecurityException e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder("Could not encrypt data: ");
                sb2.append(message);
                throw new SecurityException(sb2.toString(), e);
            } catch (Exception e2) {
                throw e2;
            }
        }

        private final void IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 95;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : EncryptedSharedPreferences.FlutterError(this.IsEnabledMessage)) {
                Iterator<String> it = this.ColorUtilsCompanion.iterator();
                int i4 = Messages_gKt + 9;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.IsEnabledMessage, it.next());
                }
            }
            int i6 = Messages_gKt + 93;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            return ((Boolean) IsEnabledMessageCompanion(new Object[]{this}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -513677459, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 513677459)).booleanValue();
        }

        private final void FlutterError(String p0, byte[] p1) {
            IsEnabledMessageCompanion(new Object[]{this, p0, p1}, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), 1550632318, ComingSoonAnalytics$$ExternalSyntheticLambda0.FlutterError(), -1550632317);
        }
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String p0, int p1) {
        Object[] objArr = {this, p0, Integer.valueOf(p1)};
        return ((Integer) IsEnabledMessage(-651848117, f.ColorUtils(), f.ColorUtils(), 651848119, f.ColorUtils(), f.ColorUtils(), objArr)).intValue();
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String p0) {
        Object[] objArr = {this, p0};
        return ((Boolean) IsEnabledMessage(-1305588354, f.ColorUtils(), f.ColorUtils(), 1305588354, f.ColorUtils(), f.ColorUtils(), objArr)).booleanValue();
    }

    public static final /* synthetic */ Pair FlutterError(EncryptedSharedPreferences encryptedSharedPreferences, String str, byte[] bArr) {
        Object[] objArr = {encryptedSharedPreferences, str, bArr};
        return (Pair) IsEnabledMessage(556490260, f.ColorUtils(), f.ColorUtils(), -556490257, f.ColorUtils(), f.ColorUtils(), objArr);
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[EncryptedType.values().length];
            iArr[EncryptedType.IsEnabledMessageCompanion.ordinal()] = 1;
            iArr[EncryptedType.ColorUtilsCompanion.ordinal()] = 2;
            iArr[EncryptedType.FlutterError.ordinal()] = 3;
            iArr[EncryptedType.ColorUtils.ordinal()] = 4;
            iArr[EncryptedType.IsEnabledMessage.ordinal()] = 5;
            iArr[EncryptedType.Messages_gKt.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
            int i = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public static final /* synthetic */ String IsEnabledMessage(EncryptedSharedPreferences encryptedSharedPreferences, String str) {
        Object[] objArr = {encryptedSharedPreferences, str};
        return (String) IsEnabledMessage(-708454485, f.ColorUtils(), f.ColorUtils(), 708454486, f.ColorUtils(), f.ColorUtils(), objArr);
    }

    static {
        int i = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
    }
}
