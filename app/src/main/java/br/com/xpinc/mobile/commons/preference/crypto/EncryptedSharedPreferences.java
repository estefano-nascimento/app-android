package br.com.xpinc.mobile.commons.preference.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.recaptcha.internal.zzmp;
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
import io.grpc.SynchronizationContext;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 >2\u00020\u0001:\u0005>?@ABB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\u00020\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J\u001b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u0010.J\u0019\u00100\u001a\u00020\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b0\u0010!J+\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u000201H\u0002¢\u0006\u0004\b/\u00103R\u0011\u0010/\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b0\u00104R\u0011\u00100\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00105\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010+\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010:R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020%0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010<R\u0014\u0010=\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u00104"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences;", "Landroid/content/SharedPreferences;", "", "p0", "p1", "p2", "Lcom/google/crypto/tink/Aead;", "p3", "Lcom/google/crypto/tink/DeterministicAead;", "p4", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/SharedPreferences;Lcom/google/crypto/tink/Aead;Lcom/google/crypto/tink/DeterministicAead;)V", "", "getAll", "()Ljava/util/Map;", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;F)F", "", "getBoolean", "(Ljava/lang/String;Z)Z", "contains", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences$Editor;", "edit", "()Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "IsEnabledMessage", "", "Landroid/util/Pair;", "(Ljava/lang/String;[B)Landroid/util/Pair;", "Ljava/lang/String;", "FlutterError", "ToggleMessage", "Landroid/content/SharedPreferences;", "WakelockPlusApiCompanion", "Lcom/google/crypto/tink/Aead;", "Lcom/google/crypto/tink/DeterministicAead;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Messages_gKt", "Companion", "PrefKeyEncryptionScheme", "PrefValueEncryptionScheme", "EncryptedType", "Editor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EncryptedSharedPreferences implements SharedPreferences {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DeterministicAead ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final SharedPreferences FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Aead IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = (~(i3 | i6)) | i4;
        int i8 = (~((~i6) | i3)) | i4;
        int i9 = (~i4) | i3;
        int i10 = i4 + i3 + i5 + (440753341 * i) + ((-634449194) * i2);
        int i11 = i10 * i10;
        int i12 = ((-907101825) * i4) + 1075183616 + ((-1421434046) * i3) + (i7 * (-1603099839)) + ((-1603099839) * i8) + (1603099839 * i9) + (181665792 * i5) + (780402688 * i) + ((-180879360) * i2) + (353763328 * i11);
        int i13 = (i4 * 892202253) + 1676176333 + (i3 * 892200102) + (i7 * (-717)) + (i8 * (-717)) + (i9 * 717) + (i5 * 892200819) + (i * (-770690073)) + (i2 * 448958498) + (i11 * 1390542848);
        int i14 = i12 + (i13 * i13 * (-1042677760));
        if (i14 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i14 != 2) {
            return i14 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr);
        }
        String str = (String) objArr[0];
        int i15 = 2 % 2;
        int i16 = WakelockPlusApiCompanioncodec2 + 93;
        ToggleMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(str);
        int i18 = WakelockPlusApiCompanioncodec2 + 17;
        ToggleMessageCompanion = i18 % 128;
        int i19 = i18 % 2;
        return Boolean.valueOf(zIsEnabledMessage);
    }

    public EncryptedSharedPreferences(String str, String str2, SharedPreferences sharedPreferences, Aead aead, DeterministicAead deterministicAead) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        Intrinsics.checkNotNullParameter(aead, "");
        Intrinsics.checkNotNullParameter(deterministicAead, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = str2;
        this.FlutterError = sharedPreferences;
        this.IsEnabledMessageCompanion = aead;
        this.ColorUtilsCompanion = deterministicAead;
        this.ToggleMessage = new CopyOnWriteArrayList<>();
        this.Messages_gKt = "__NULL__";
    }

    public static final /* synthetic */ Pair ColorUtils(EncryptedSharedPreferences encryptedSharedPreferences, String str, byte[] bArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            encryptedSharedPreferences.ColorUtils(str, bArr);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Pair<String, String> pairColorUtils = encryptedSharedPreferences.ColorUtils(str, bArr);
        int i3 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return pairColorUtils;
    }

    public static final /* synthetic */ String ColorUtilsCompanion(EncryptedSharedPreferences encryptedSharedPreferences) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        Object obj = null;
        String str = encryptedSharedPreferences.Messages_gKt;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 103;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        CopyOnWriteArrayList<SharedPreferences.OnSharedPreferenceChangeListener> copyOnWriteArrayList = encryptedSharedPreferences.ToggleMessage;
        int i5 = i3 + 119;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return copyOnWriteArrayList;
    }

    public static final /* synthetic */ String IsEnabledMessageCompanion(EncryptedSharedPreferences encryptedSharedPreferences, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = encryptedSharedPreferences.IsEnabledMessageCompanion(str);
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;", "p2", "Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;", "p3", "Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;", "p4", "Landroid/content/SharedPreferences;", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKey;Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences;", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;)Landroid/content/SharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static SharedPreferences FlutterError(Context p0, String p1, MasterKey p2, PrefKeyEncryptionScheme p3, PrefValueEncryptionScheme p4) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            SharedPreferences sharedPreferencesFlutterError = FlutterError(p1, p2.ColorUtilsCompanion(), p0, p3, p4);
            int i4 = IsEnabledMessageCompanion + 15;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return sharedPreferencesFlutterError;
        }

        private static SharedPreferences FlutterError(String p0, String p1, Context p2, PrefKeyEncryptionScheme p3, PrefValueEncryptionScheme p4) throws GeneralSecurityException, IOException {
            int i = 2 % 2;
            DeterministicAeadConfig.register();
            AeadConfig.register();
            Context applicationContext = p2.getApplicationContext();
            AndroidKeysetManager.Builder builderWithSharedPref = new AndroidKeysetManager.Builder().withKeyTemplate(p3.ColorUtils()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_key_keyset__", p0);
            StringBuilder sb = new StringBuilder(AndroidKeystoreKmsClient.PREFIX);
            sb.append(p1);
            KeysetHandle keysetHandle = builderWithSharedPref.withMasterKeyUri(sb.toString()).build().getKeysetHandle();
            AndroidKeysetManager.Builder builderWithSharedPref2 = new AndroidKeysetManager.Builder().withKeyTemplate(p4.FlutterError()).withSharedPref(applicationContext, "__androidx_security_crypto_encrypted_prefs_value_keyset__", p0);
            StringBuilder sb2 = new StringBuilder(AndroidKeystoreKmsClient.PREFIX);
            sb2.append(p1);
            KeysetHandle keysetHandle2 = builderWithSharedPref2.withMasterKeyUri(sb2.toString()).build().getKeysetHandle();
            DeterministicAead deterministicAead = (DeterministicAead) keysetHandle.getPrimitive(DeterministicAead.class);
            Aead aead = (Aead) keysetHandle2.getPrimitive(Aead.class);
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(p0, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
            Intrinsics.checkNotNull(aead);
            Intrinsics.checkNotNull(deterministicAead);
            EncryptedSharedPreferences encryptedSharedPreferences = new EncryptedSharedPreferences(p0, p1, sharedPreferences, aead, deterministicAead);
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return encryptedSharedPreferences;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefKeyEncryptionScheme;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "Lcom/google/crypto/tink/KeyTemplate;", "()Lcom/google/crypto/tink/KeyTemplate;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PrefKeyEncryptionScheme {
        private static final /* synthetic */ PrefKeyEncryptionScheme[] ColorUtilsCompanion;
        public static final PrefKeyEncryptionScheme FlutterError = new PrefKeyEncryptionScheme("AES256_SIV", "AES256_SIV");
        private static int IsEnabledMessage = 0;
        private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
        private static int Messages_gKt = 1;
        private static int WakelockPlusApi = 0;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        private PrefKeyEncryptionScheme(String str, String str2) {
            this.ColorUtilsCompanion = str2;
        }

        static {
            PrefKeyEncryptionScheme[] prefKeyEncryptionSchemeArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            ColorUtilsCompanion = prefKeyEncryptionSchemeArrIsEnabledMessageCompanion;
            IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(prefKeyEncryptionSchemeArrIsEnabledMessageCompanion);
            int i = WakelockPlusApi + 43;
            WakelockPlusApiCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final KeyTemplate ColorUtils() throws GeneralSecurityException {
            KeyTemplate keyTemplate;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 95;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                keyTemplate = KeyTemplates.get(this.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
                int i3 = 34 / 0;
            } else {
                keyTemplate = KeyTemplates.get(this.ColorUtilsCompanion);
                Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
            }
            int i4 = Messages_gKt + 117;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return keyTemplate;
            }
            throw null;
        }

        public static PrefKeyEncryptionScheme valueOf(String str) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 43;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            PrefKeyEncryptionScheme prefKeyEncryptionScheme = (PrefKeyEncryptionScheme) Enum.valueOf(PrefKeyEncryptionScheme.class, str);
            int i3 = Messages_gKt + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 45 / 0;
            }
            return prefKeyEncryptionScheme;
        }

        public static PrefKeyEncryptionScheme[] values() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return (PrefKeyEncryptionScheme[]) ColorUtilsCompanion.clone();
            }
            int i3 = 89 / 0;
            return (PrefKeyEncryptionScheme[]) ColorUtilsCompanion.clone();
        }

        private static final /* synthetic */ PrefKeyEncryptionScheme[] IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 73;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            PrefKeyEncryptionScheme[] prefKeyEncryptionSchemeArr = {FlutterError};
            int i5 = i2 + 71;
            Messages_gKt = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 24 / 0;
            }
            return prefKeyEncryptionSchemeArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$PrefValueEncryptionScheme;", "", "", "p0", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "Ljava/lang/String;", "Lcom/google/crypto/tink/KeyTemplate;", "FlutterError", "()Lcom/google/crypto/tink/KeyTemplate;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PrefValueEncryptionScheme {
        private static int ColorUtils = 0;
        private static final /* synthetic */ PrefValueEncryptionScheme[] ColorUtilsCompanion;
        public static final PrefValueEncryptionScheme FlutterError = new PrefValueEncryptionScheme("AES256_GCM", "AES256_GCM");
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int WakelockPlusApiCompanion = 1;
        private final String IsEnabledMessageCompanion;

        private PrefValueEncryptionScheme(String str, String str2) {
            this.IsEnabledMessageCompanion = str2;
        }

        static {
            PrefValueEncryptionScheme[] prefValueEncryptionSchemeArrColorUtils = ColorUtils();
            ColorUtilsCompanion = prefValueEncryptionSchemeArrColorUtils;
            IsEnabledMessage = EnumEntriesKt.enumEntries(prefValueEncryptionSchemeArrColorUtils);
            int i = Messages_gKt + 103;
            ToggleMessage = i % 128;
            int i2 = i % 2;
        }

        public final KeyTemplate FlutterError() throws GeneralSecurityException {
            KeyTemplate keyTemplate;
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                keyTemplate = KeyTemplates.get(this.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
                int i3 = 30 / 0;
            } else {
                keyTemplate = KeyTemplates.get(this.IsEnabledMessageCompanion);
                Intrinsics.checkNotNullExpressionValue(keyTemplate, "");
            }
            int i4 = ColorUtils + 39;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return keyTemplate;
        }

        public static PrefValueEncryptionScheme valueOf(String str) {
            PrefValueEncryptionScheme prefValueEncryptionScheme;
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                prefValueEncryptionScheme = (PrefValueEncryptionScheme) Enum.valueOf(PrefValueEncryptionScheme.class, str);
                int i3 = 23 / 0;
            } else {
                prefValueEncryptionScheme = (PrefValueEncryptionScheme) Enum.valueOf(PrefValueEncryptionScheme.class, str);
            }
            int i4 = WakelockPlusApiCompanion + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return prefValueEncryptionScheme;
        }

        public static PrefValueEncryptionScheme[] values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            PrefValueEncryptionScheme[] prefValueEncryptionSchemeArr = (PrefValueEncryptionScheme[]) ColorUtilsCompanion.clone();
            int i4 = WakelockPlusApiCompanion + 107;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return prefValueEncryptionSchemeArr;
            }
            throw null;
        }

        private static final /* synthetic */ PrefValueEncryptionScheme[] ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 105;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            PrefValueEncryptionScheme[] prefValueEncryptionSchemeArr = {FlutterError};
            int i5 = i2 + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return prefValueEncryptionSchemeArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        int i = 2 % 2;
        HashMap map = new HashMap();
        Map<String, ?> all = this.FlutterError.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "");
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanioncodec2 + 43;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String key = it.next().getKey();
            if (!IsEnabledMessage(key)) {
                int i4 = ToggleMessageCompanion + 7;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNull(key);
                String strColorUtils = ColorUtils(key);
                map.put(strColorUtils, ColorUtilsCompanion(strColorUtils));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
            if (!(objColorUtilsCompanion instanceof String)) {
                return p1;
            }
            int i3 = ToggleMessageCompanion + 75;
            int i4 = i3 % 128;
            WakelockPlusApiCompanioncodec2 = i4;
            int i5 = i3 % 2;
            String str = (String) objColorUtilsCompanion;
            int i6 = i4 + 21;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return str;
        }
        boolean z = ColorUtilsCompanion(p0) instanceof String;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String p0, Set<String> p1) {
        ArraySet arraySet;
        int i;
        int i2 = 2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (!(!(objColorUtilsCompanion instanceof Set))) {
            arraySet = (Set) objColorUtilsCompanion;
            i = ToggleMessageCompanion + 105;
            WakelockPlusApiCompanioncodec2 = i % 128;
        } else {
            arraySet = new ArraySet();
            i = WakelockPlusApiCompanioncodec2 + 41;
            ToggleMessageCompanion = i % 128;
        }
        int i3 = i % 2;
        Set<String> set = arraySet;
        if (!set.isEmpty()) {
            int i4 = WakelockPlusApiCompanioncodec2 + 79;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            p1 = set;
        }
        return p1;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        String str = (String) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Object objColorUtilsCompanion = encryptedSharedPreferences.ColorUtilsCompanion(str);
            if (objColorUtilsCompanion instanceof Integer) {
                int i3 = ToggleMessageCompanion + 49;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                iIntValue = ((Number) objColorUtilsCompanion).intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        boolean z = encryptedSharedPreferences.ColorUtilsCompanion(str) instanceof Integer;
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String p0, long p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (!(objColorUtilsCompanion instanceof Long)) {
            return p1;
        }
        int i4 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return ((Number) objColorUtilsCompanion).longValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String p0, float p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (!(objColorUtilsCompanion instanceof Float)) {
            return p1;
        }
        float fFloatValue = ((Number) objColorUtilsCompanion).floatValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 21;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fFloatValue;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(p0);
            if (objColorUtilsCompanion instanceof Boolean) {
                int i3 = ToggleMessageCompanion + 107;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                p1 = ((Boolean) objColorUtilsCompanion).booleanValue();
                int i5 = WakelockPlusApiCompanioncodec2 + 15;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 % 4;
                }
            }
            return p1;
        }
        boolean z = ColorUtilsCompanion(p0) instanceof Boolean;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (IsEnabledMessage(p0)) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" is a reserved key for the encryption keyset.");
            throw new SecurityException(sb.toString());
        }
        int i4 = ToggleMessageCompanion + 99;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        boolean zContains = this.FlutterError.contains(IsEnabledMessageCompanion(p0));
        int i6 = WakelockPlusApiCompanioncodec2 + 23;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return zContains;
        }
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        int i = 2 % 2;
        SharedPreferences.Editor editorEdit = this.FlutterError.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "");
        Editor editor = new Editor(this, this, editorEdit);
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return editor;
        }
        throw null;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ToggleMessage.add(p0);
        int i4 = WakelockPlusApiCompanioncodec2 + 119;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        EncryptedSharedPreferences encryptedSharedPreferences = (EncryptedSharedPreferences) objArr[0];
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "");
            encryptedSharedPreferences.ToggleMessage.remove(onSharedPreferenceChangeListener);
            throw null;
        }
        Intrinsics.checkNotNullParameter(onSharedPreferenceChangeListener, "");
        encryptedSharedPreferences.ToggleMessage.remove(onSharedPreferenceChangeListener);
        int i3 = ToggleMessageCompanion + 17;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\nj\u0002\b\bj\u0002\b\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$EncryptedType;", "", "", "p0", "<init>", "(Ljava/lang/String;II)V", "WakelockPlusApiCompanion", "I", "ColorUtils", "()I", "ColorUtilsCompanion", "Companion", "FlutterError", "Messages_gKt", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EncryptedType {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static int ToggleMessage = 0;
        private static final /* synthetic */ EncryptedType[] ToggleMessageCompanion;
        private static final /* synthetic */ EnumEntries WakelockPlusApi;
        private static int WakelockPlusApiCodec = 1;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        private static int WakelockPlusApiCompanioncodec2;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;
        public static final EncryptedType FlutterError = new EncryptedType("STRING", 0, 0);
        public static final EncryptedType Messages_gKt = new EncryptedType("STRING_SET", 1, 1);
        public static final EncryptedType IsEnabledMessage = new EncryptedType("INT", 2, 2);
        public static final EncryptedType ColorUtilsCompanion = new EncryptedType("LONG", 3, 3);
        public static final EncryptedType ColorUtils = new EncryptedType("FLOAT", 4, 4);
        public static final EncryptedType IsEnabledMessageCompanion = new EncryptedType("BOOLEAN", 5, 5);

        private EncryptedType(String str, int i, int i2) {
            this.ColorUtilsCompanion = i2;
        }

        static {
            EncryptedType[] encryptedTypeArrIsEnabledMessage = IsEnabledMessage();
            ToggleMessageCompanion = encryptedTypeArrIsEnabledMessage;
            WakelockPlusApi = EnumEntriesKt.enumEntries(encryptedTypeArrIsEnabledMessage);
            INSTANCE = new Companion(null);
            int i = WakelockPlusApiCompanioncodec2 + 1;
            WakelockPlusApiCodec = i % 128;
            int i2 = i % 2;
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$EncryptedType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$EncryptedType;", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$EncryptedType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private Companion() {
            }

            public static EncryptedType ColorUtilsCompanion(int p0) {
                int i = 2 % 2;
                int i2 = ColorUtils + 79;
                FlutterError = i2 % 128;
                EncryptedType encryptedType = null;
                if (i2 % 2 == 0) {
                    EncryptedType.IsEnabledMessageCompanion().iterator();
                    throw null;
                }
                Iterator<EncryptedType> it = EncryptedType.IsEnabledMessageCompanion().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i3 = FlutterError + 31;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        it.next().ColorUtils();
                        throw null;
                    }
                    EncryptedType next = it.next();
                    if (next.ColorUtils() == p0) {
                        encryptedType = next;
                        break;
                    }
                }
                return encryptedType;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public static EncryptedType valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 23;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            EncryptedType encryptedType = (EncryptedType) Enum.valueOf(EncryptedType.class, str);
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return encryptedType;
        }

        public static EncryptedType[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 125;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            EncryptedType[] encryptedTypeArr = (EncryptedType[]) ToggleMessageCompanion.clone();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return encryptedTypeArr;
        }

        public final int ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 53;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        public static EnumEntries<EncryptedType> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 99;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                return WakelockPlusApi;
            }
            throw null;
        }

        private static final /* synthetic */ EncryptedType[] IsEnabledMessage() {
            EncryptedType[] encryptedTypeArr;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = i2 + 103;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                encryptedTypeArr = new EncryptedType[66];
                encryptedTypeArr[0] = FlutterError;
                encryptedTypeArr[0] = Messages_gKt;
                encryptedTypeArr[2] = IsEnabledMessage;
                encryptedTypeArr[2] = ColorUtilsCompanion;
                encryptedTypeArr[5] = ColorUtils;
                encryptedTypeArr[3] = IsEnabledMessageCompanion;
            } else {
                encryptedTypeArr = new EncryptedType[]{FlutterError, Messages_gKt, IsEnabledMessage, ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion};
            }
            int i4 = i2 + 37;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return encryptedTypeArr;
        }
    }

    private final Object ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(p0);
            obj.hashCode();
            throw null;
        }
        if (IsEnabledMessage(p0)) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" is a reserved key for the encryption keyset.");
            throw new SecurityException(sb.toString());
        }
        int i3 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (p0 == null) {
            p0 = this.Messages_gKt;
        }
        try {
            String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
            String string = this.FlutterError.getString(strIsEnabledMessageCompanion, null);
            if (string == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(string, 0);
            Aead aead = this.IsEnabledMessageCompanion;
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            byte[] bytes = strIsEnabledMessageCompanion.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(aead.decrypt(bArrDecode, bytes));
            byteBufferWrap.position(0);
            int i4 = byteBufferWrap.getInt();
            EncryptedType.Companion companion = EncryptedType.INSTANCE;
            EncryptedType encryptedTypeColorUtilsCompanion = EncryptedType.Companion.ColorUtilsCompanion(i4);
            if (encryptedTypeColorUtilsCompanion == null) {
                StringBuilder sb2 = new StringBuilder("Unknown type ID for encrypted pref value: ");
                sb2.append(i4);
                throw new SecurityException(sb2.toString());
            }
            switch (WhenMappings.$EnumSwitchMapping$0[encryptedTypeColorUtilsCompanion.ordinal()]) {
                case 1:
                    int i5 = byteBufferWrap.getInt();
                    ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                    byteBufferWrap.limit(i5);
                    String string2 = StandardCharsets.UTF_8.decode(byteBufferSlice).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    if (Intrinsics.areEqual(string2, this.Messages_gKt)) {
                        return null;
                    }
                    return string2;
                case 2:
                    return Integer.valueOf(byteBufferWrap.getInt());
                case 3:
                    return Long.valueOf(byteBufferWrap.getLong());
                case 4:
                    return Float.valueOf(byteBufferWrap.getFloat());
                case 5:
                    return Boolean.valueOf(byteBufferWrap.get() != 0);
                case 6:
                    ArraySet arraySet = new ArraySet();
                    while (byteBufferWrap.hasRemaining()) {
                        int i6 = WakelockPlusApiCompanioncodec2 + 21;
                        ToggleMessageCompanion = i6 % 128;
                        int i7 = i6 % 2;
                        int i8 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                        byteBufferWrap.position(byteBufferWrap.position() + i8);
                        arraySet.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                    }
                    if (arraySet.size() == 1 && Intrinsics.areEqual(this.Messages_gKt, arraySet.valueAt(0))) {
                        return null;
                    }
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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String IsEnabledMessageCompanion(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = ""
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.ToggleMessageCompanion = r3
            int r2 = r2 % r1
            if (r2 == 0) goto L17
            r2 = 58
            int r2 = r2 / 0
            if (r5 != 0) goto L22
            goto L19
        L17:
            if (r5 != 0) goto L22
        L19:
            java.lang.String r5 = r4.Messages_gKt
            int r3 = r3 + 103
            int r2 = r3 % 128
            br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.WakelockPlusApiCompanioncodec2 = r2
            int r3 = r3 % r1
        L22:
            com.google.crypto.tink.DeterministicAead r1 = r4.ColorUtilsCompanion     // Catch: java.security.GeneralSecurityException -> L44
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.security.GeneralSecurityException -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.security.GeneralSecurityException -> L44
            byte[] r5 = r5.getBytes(r2)     // Catch: java.security.GeneralSecurityException -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.security.GeneralSecurityException -> L44
            java.lang.String r2 = r4.ColorUtils     // Catch: java.security.GeneralSecurityException -> L44
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8     // Catch: java.security.GeneralSecurityException -> L44
            byte[] r2 = r2.getBytes(r3)     // Catch: java.security.GeneralSecurityException -> L44
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.security.GeneralSecurityException -> L44
            byte[] r5 = r1.encryptDeterministically(r5, r2)     // Catch: java.security.GeneralSecurityException -> L44
            java.lang.String r5 = com.google.crypto.tink.subtle.Base64.encode(r5)     // Catch: java.security.GeneralSecurityException -> L44
            return r5
        L44:
            r5 = move-exception
            java.lang.String r0 = r5.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not encrypt key. "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.String r1 = r1.toString()
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r0.<init>(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.IsEnabledMessageCompanion(java.lang.String):java.lang.String");
    }

    private final String ColorUtils(String p0) {
        int i = 2 % 2;
        try {
            DeterministicAead deterministicAead = this.ColorUtilsCompanion;
            byte[] bArrDecode = Base64.decode(p0, 0);
            byte[] bytes = this.ColorUtils.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            byte[] bArrDecryptDeterministically = deterministicAead.decryptDeterministically(bArrDecode, bytes);
            Intrinsics.checkNotNull(bArrDecryptDeterministically);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            String str = new String(bArrDecryptDeterministically, charset);
            int i2 = ToggleMessageCompanion + 61;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 35 / 0;
            }
            return str;
        } catch (GeneralSecurityException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder("Could not decrypt key. ");
            sb.append(message);
            throw new SecurityException(sb.toString(), e);
        }
    }

    private static boolean IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 107;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.areEqual("__androidx_security_crypto_encrypted_prefs_key_keyset__", p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(!Intrinsics.areEqual("__androidx_security_crypto_encrypted_prefs_key_keyset__", p0)) || !(!Intrinsics.areEqual("__androidx_security_crypto_encrypted_prefs_value_keyset__", p0))) {
            return true;
        }
        int i3 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private final Pair<String, String> ColorUtils(String p0, byte[] p1) {
        int i = 2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
        Aead aead = this.IsEnabledMessageCompanion;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "");
        byte[] bytes = strIsEnabledMessageCompanion.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        Pair<String, String> pair = new Pair<>(strIsEnabledMessageCompanion, Base64.encode(aead.encrypt(p1, bytes)));
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010$\u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010!R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u0014\u0010$\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010."}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;", "Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences;", "p0", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences;Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences;Landroid/content/SharedPreferences$Editor;)V", "", "putString", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;", "", "putInt", "(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;", "", "putLong", "(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;", "", "putFloat", "(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;", "", "putBoolean", "(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;", ProductAction.ACTION_REMOVE, "(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "clear", "()Landroid/content/SharedPreferences$Editor;", "commit", "()Z", "", "apply", "()V", "IsEnabledMessageCompanion", "", "FlutterError", "(Ljava/lang/String;[B)V", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/preference/crypto/EncryptedSharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "ColorUtilsCompanion", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class Editor implements SharedPreferences.Editor {
        private static int Messages_gKt = 0;
        private static int ToggleMessageCompanion = 1;
        final /* synthetic */ EncryptedSharedPreferences ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final CopyOnWriteArrayList<String> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SharedPreferences.Editor ColorUtilsCompanion;
        private final EncryptedSharedPreferences IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final AtomicBoolean FlutterError;

        public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
            int i7 = ~i6;
            int i8 = ~i5;
            int i9 = ~(i7 | i8);
            int i10 = ~i3;
            int i11 = i9 | (~(i10 | i5));
            int i12 = (~(i5 | i7)) | (~(i8 | i10));
            int i13 = ~(i6 | i3);
            int i14 = i12 | i13;
            int i15 = i13 | i11;
            int i16 = i6 + i3 + i + ((-1585779005) * i4) + (640148872 * i2);
            int i17 = i16 * i16;
            int i18 = (i6 * 308833806) + 153878528 + (308833806 * i3) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i) + (1159200768 * i4) + ((-734003200) * i2) + (2089549824 * i17);
            int i19 = (i6 * (-1291220770)) + 263398195 + (i3 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i * (-1291221671)) + (i4 * (-1079815989)) + (i2 * 669414472) + (i17 * 145489920);
            return i18 + ((i19 * i19) * (-1699479552)) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
        }

        public Editor(EncryptedSharedPreferences encryptedSharedPreferences, EncryptedSharedPreferences encryptedSharedPreferences2, SharedPreferences.Editor editor) {
            Intrinsics.checkNotNullParameter(encryptedSharedPreferences2, "");
            Intrinsics.checkNotNullParameter(editor, "");
            this.ColorUtils = encryptedSharedPreferences;
            this.IsEnabledMessage = encryptedSharedPreferences2;
            this.ColorUtilsCompanion = editor;
            this.IsEnabledMessageCompanion = new CopyOnWriteArrayList<>();
            this.FlutterError = new AtomicBoolean(false);
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            Editor editor = (Editor) objArr[0];
            String str = (String) objArr[1];
            String strColorUtilsCompanion = (String) objArr[2];
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 123;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            if (strColorUtilsCompanion == null) {
                int i4 = ToggleMessageCompanion + 51;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
                strColorUtilsCompanion = EncryptedSharedPreferences.ColorUtilsCompanion(editor.ColorUtils);
                int i6 = Messages_gKt + 61;
                ToggleMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "");
            byte[] bytes = strColorUtilsCompanion.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "");
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(EncryptedType.FlutterError.ColorUtils());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            editor.FlutterError(str, bArrArray);
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String p0, Set<String> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                ArraySet arraySet = new ArraySet();
                arraySet.add(EncryptedSharedPreferences.ColorUtilsCompanion(this.ColorUtils));
                p1 = arraySet;
                int i2 = ToggleMessageCompanion + 65;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
            }
            ArrayList arrayList = new ArrayList(p1.size());
            int size = p1.size() * 4;
            for (String str : p1) {
                int i4 = Messages_gKt + 105;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "");
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "");
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(EncryptedType.Messages_gKt.ColorUtils());
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "");
            while (it.hasNext()) {
                int i6 = Messages_gKt + 99;
                ToggleMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "");
                    byte[] bArr = (byte[]) next;
                    byteBufferAllocate.putInt(bArr.length);
                    byteBufferAllocate.put(bArr);
                    throw null;
                }
                Object next2 = it.next();
                Intrinsics.checkNotNullExpressionValue(next2, "");
                byte[] bArr2 = (byte[]) next2;
                byteBufferAllocate.putInt(bArr2.length);
                byteBufferAllocate.put(bArr2);
            }
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            FlutterError(p0, bArrArray);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String p0, int p1) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 125;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.IsEnabledMessage.ColorUtils());
            byteBufferAllocate.putInt(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            FlutterError(p0, bArrArray);
            Editor editor = this;
            int i4 = ToggleMessageCompanion + 43;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                return editor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String p0, long p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 123;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(EncryptedType.ColorUtilsCompanion.ColorUtils());
            byteBufferAllocate.putLong(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            FlutterError(p0, bArrArray);
            Editor editor = this;
            int i4 = Messages_gKt + 51;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String p0, float p1) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 19;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(EncryptedType.ColorUtils.ColorUtils());
            byteBufferAllocate.putFloat(p1);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            FlutterError(p0, bArrArray);
            Editor editor = this;
            int i4 = Messages_gKt + 63;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return editor;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String p0, boolean p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(EncryptedType.IsEnabledMessageCompanion.ColorUtils());
            byteBufferAllocate.put(p1 ? (byte) 1 : (byte) 0);
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "");
            FlutterError(p0, bArrArray);
            Editor editor = this;
            int i4 = Messages_gKt + 39;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return editor;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x007c, code lost:
        
            return r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x007d, code lost:
        
            r0 = new java.lang.StringBuilder();
            r0.append(r12);
            r0.append(" is a reserved key for the encryption keyset.");
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
        
            throw new java.lang.SecurityException(r0.toString());
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0037, code lost:
        
            if (((java.lang.Boolean) br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.ColorUtils(com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), -1065278645, new java.lang.Object[]{r12}, 1065278647, com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), com.google.android.recaptcha.internal.zzmp.IsEnabledMessage())).booleanValue() == false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x005e, code lost:
        
            if (((java.lang.Boolean) br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.ColorUtils(com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), -1065278645, new java.lang.Object[]{r12}, 1065278647, com.google.android.recaptcha.internal.zzmp.IsEnabledMessage(), com.google.android.recaptcha.internal.zzmp.IsEnabledMessage())).booleanValue() == false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0060, code lost:
        
            r11.ColorUtilsCompanion.remove(br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.IsEnabledMessageCompanion(r11.IsEnabledMessage, r12));
            r11.IsEnabledMessageCompanion.add(r12);
            r12 = r11;
            r1 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.ToggleMessageCompanion + 17;
            br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.Messages_gKt = r1 % 128;
            r1 = r1 % 2;
         */
        @Override // android.content.SharedPreferences.Editor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final android.content.SharedPreferences.Editor remove(java.lang.String r12) {
            /*
                r11 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.Messages_gKt
                int r1 = r1 + 57
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.ToggleMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L3a
                java.lang.Object[] r7 = new java.lang.Object[r2]
                r7[r3] = r12
                int r10 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r9 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r4 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r5 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                r8 = 1065278647(0x3f7edcb7, float:0.99555534)
                r6 = -1065278645(0xffffffffc081234b, float:-4.035558)
                java.lang.Object r1 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r2 = 85
                int r2 = r2 / r3
                if (r1 != 0) goto L7d
                goto L60
            L3a:
                java.lang.Object[] r6 = new java.lang.Object[r2]
                r6[r3] = r12
                int r9 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r8 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r3 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                int r4 = com.google.android.recaptcha.internal.zzmp.IsEnabledMessage()
                r7 = 1065278647(0x3f7edcb7, float:0.99555534)
                r5 = -1065278645(0xffffffffc081234b, float:-4.035558)
                java.lang.Object r1 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.ColorUtils(r3, r4, r5, r6, r7, r8, r9)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L7d
            L60:
                android.content.SharedPreferences$Editor r1 = r11.ColorUtilsCompanion
                br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences r2 = r11.IsEnabledMessage
                java.lang.String r2 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.IsEnabledMessageCompanion(r2, r12)
                r1.remove(r2)
                java.util.concurrent.CopyOnWriteArrayList<java.lang.String> r1 = r11.IsEnabledMessageCompanion
                r1.add(r12)
                r12 = r11
                android.content.SharedPreferences$Editor r12 = (android.content.SharedPreferences.Editor) r12
                int r1 = br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.ToggleMessageCompanion
                int r1 = r1 + 17
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.Messages_gKt = r2
                int r1 = r1 % r0
                return r12
            L7d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r12)
                java.lang.String r12 = " is a reserved key for the encryption keyset."
                r0.append(r12)
                java.lang.SecurityException r12 = new java.lang.SecurityException
                java.lang.String r0 = r0.toString()
                r12.<init>(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.crypto.EncryptedSharedPreferences.Editor.remove(java.lang.String):android.content.SharedPreferences$Editor");
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 125;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            this.FlutterError.set(true);
            Editor editor = this;
            int i4 = ToggleMessageCompanion + 41;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                return editor;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 105;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int iFlutterError = SynchronizationContext.AnonymousClass2.FlutterError();
                ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this}, 906172401, SynchronizationContext.AnonymousClass2.FlutterError(), iFlutterError, -906172400);
                boolean zCommit = this.ColorUtilsCompanion.commit();
                ColorUtils();
                this.IsEnabledMessageCompanion.clear();
                return zCommit;
            }
            int iFlutterError2 = SynchronizationContext.AnonymousClass2.FlutterError();
            ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this}, 906172401, SynchronizationContext.AnonymousClass2.FlutterError(), iFlutterError2, -906172400);
            this.ColorUtilsCompanion.commit();
            ColorUtils();
            this.IsEnabledMessageCompanion.clear();
            throw null;
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 79;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int iFlutterError = SynchronizationContext.AnonymousClass2.FlutterError();
                ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this}, 906172401, SynchronizationContext.AnonymousClass2.FlutterError(), iFlutterError, -906172400);
                this.ColorUtilsCompanion.apply();
                ColorUtils();
                this.IsEnabledMessageCompanion.clear();
                return;
            }
            int iFlutterError2 = SynchronizationContext.AnonymousClass2.FlutterError();
            ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this}, 906172401, SynchronizationContext.AnonymousClass2.FlutterError(), iFlutterError2, -906172400);
            this.ColorUtilsCompanion.apply();
            ColorUtils();
            this.IsEnabledMessageCompanion.clear();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            Editor editor = (Editor) objArr[0];
            int i = 2 % 2;
            int i2 = Messages_gKt + 85;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (editor.FlutterError.getAndSet(false)) {
                for (String str : editor.IsEnabledMessage.getAll().keySet()) {
                    if (!editor.IsEnabledMessageCompanion.contains(str)) {
                        EncryptedSharedPreferences encryptedSharedPreferences = editor.IsEnabledMessage;
                        if (!((Boolean) EncryptedSharedPreferences.ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), -1065278645, new Object[]{str}, 1065278647, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).booleanValue()) {
                            editor.ColorUtilsCompanion.remove(EncryptedSharedPreferences.IsEnabledMessageCompanion(editor.IsEnabledMessage, str));
                        }
                    }
                }
            }
            int i4 = Messages_gKt + 121;
            ToggleMessageCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        }

        private final void FlutterError(String p0, byte[] p1) {
            int i = 2 % 2;
            int i2 = Messages_gKt + 23;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ((Boolean) EncryptedSharedPreferences.ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), -1065278645, new Object[]{p0}, 1065278647, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).booleanValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (((Boolean) EncryptedSharedPreferences.ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), -1065278645, new Object[]{p0}, 1065278647, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).booleanValue()) {
                StringBuilder sb = new StringBuilder();
                sb.append(p0);
                sb.append(" is a reserved key for the encryption keyset.");
                throw new SecurityException(sb.toString());
            }
            this.IsEnabledMessageCompanion.add(p0);
            try {
                Pair pairColorUtils = EncryptedSharedPreferences.ColorUtils(this.IsEnabledMessage, p0, p1);
                this.ColorUtilsCompanion.putString((String) pairColorUtils.first, (String) pairColorUtils.second);
                int i3 = ToggleMessageCompanion + 21;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
            } catch (GeneralSecurityException e) {
                String message = e.getMessage();
                StringBuilder sb2 = new StringBuilder("Could not encrypt data: ");
                sb2.append(message);
                throw new SecurityException(sb2.toString(), e);
            }
        }

        private final void ColorUtils() {
            int i = 2 % 2;
            int i2 = Messages_gKt + 119;
            ToggleMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(((CopyOnWriteArrayList) EncryptedSharedPreferences.ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), 1868538981, new Object[]{this.IsEnabledMessage}, -1868538981, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).iterator(), "");
                obj.hashCode();
                throw null;
            }
            Iterator it = ((CopyOnWriteArrayList) EncryptedSharedPreferences.ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), 1868538981, new Object[]{this.IsEnabledMessage}, -1868538981, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "");
            while (it.hasNext()) {
                int i3 = Messages_gKt + 51;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = (SharedPreferences.OnSharedPreferenceChangeListener) it.next();
                Iterator<String> it2 = this.IsEnabledMessageCompanion.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "");
                while (it2.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.IsEnabledMessage, it2.next());
                }
            }
            int i5 = Messages_gKt + 15;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String p0, String p1) {
            return (SharedPreferences.Editor) ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this, p0, p1}, -1612774799, SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), 1612774799);
        }

        private final void IsEnabledMessageCompanion() {
            int iFlutterError = SynchronizationContext.AnonymousClass2.FlutterError();
            ColorUtilsCompanion(SynchronizationContext.AnonymousClass2.FlutterError(), SynchronizationContext.AnonymousClass2.FlutterError(), new Object[]{this}, 906172401, SynchronizationContext.AnonymousClass2.FlutterError(), iFlutterError, -906172400);
        }
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener p0) {
        ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), 1106339247, new Object[]{this, p0}, -1106339244, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage());
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String p0, int p1) {
        return ((Integer) ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), 1912609831, new Object[]{this, p0, Integer.valueOf(p1)}, -1912609830, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage())).intValue();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[EncryptedType.values().length];
            try {
                iArr[EncryptedType.FlutterError.ordinal()] = 1;
                int i = ColorUtilsCompanion + 41;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EncryptedType.IsEnabledMessage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EncryptedType.ColorUtilsCompanion.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EncryptedType.ColorUtils.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EncryptedType.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EncryptedType.Messages_gKt.ordinal()] = 6;
                int i4 = ColorUtils + 111;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ CopyOnWriteArrayList IsEnabledMessageCompanion(EncryptedSharedPreferences encryptedSharedPreferences) {
        return (CopyOnWriteArrayList) ColorUtils(zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage(), 1868538981, new Object[]{encryptedSharedPreferences}, -1868538981, zzmp.IsEnabledMessage(), zzmp.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApi + 63;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }
}
