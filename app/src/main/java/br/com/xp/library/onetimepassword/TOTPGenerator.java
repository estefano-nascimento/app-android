package br.com.xp.library.onetimepassword;

import android.os.Handler;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.binary.Base32;
import org.apache.commons.codec.binary.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016"}, d2 = {"Lbr/com/xp/library/onetimepassword/TOTPGenerator;", "", "", "p0", "Lbr/com/xp/library/onetimepassword/TOTPConfig;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xp/library/onetimepassword/TOTPConfig;)V", "Ljava/util/Date;", "ColorUtilsCompanion", "(Ljava/util/Date;)Ljava/lang/String;", "Lorg/apache/commons/codec/binary/Base32;", "FlutterError", "Lorg/apache/commons/codec/binary/Base32;", "ColorUtils", "Lbr/com/xp/library/onetimepassword/TOTPConfig;", "Landroid/os/Handler;", "IsEnabledMessage", "Landroid/os/Handler;", "Ljava/lang/Runnable;", "IsEnabledMessageCompanion", "Ljava/lang/Runnable;", "Ljava/lang/String;"}, k = 1, mv = {2, 2, 0})
public final class TOTPGenerator {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TOTPConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Base32 ColorUtils;
    private Handler IsEnabledMessage;
    private Runnable IsEnabledMessageCompanion;

    public TOTPGenerator(String str, TOTPConfig tOTPConfig) {
        this.FlutterError = str;
        this.ColorUtilsCompanion = tOTPConfig;
        this.ColorUtils = new Base32();
    }

    public /* synthetic */ TOTPGenerator(String str, TOTPConfig tOTPConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            tOTPConfig = new TOTPConfig(0, 0L, null, 7, null);
            int i2 = WakelockPlusApi + 27;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this(str, tOTPConfig);
    }

    public static final /* synthetic */ Handler access$getHandler$p(TOTPGenerator tOTPGenerator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Handler handler = tOTPGenerator.IsEnabledMessage;
        int i5 = i2 + 5;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
        return handler;
    }

    public static final /* synthetic */ Runnable access$getRunnable$p(TOTPGenerator tOTPGenerator) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 67;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Runnable runnable = tOTPGenerator.IsEnabledMessageCompanion;
        int i5 = i2 + 119;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return runnable;
        }
        throw null;
    }

    public static final /* synthetic */ void access$setHandler$p(TOTPGenerator tOTPGenerator, Handler handler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 95;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        tOTPGenerator.IsEnabledMessage = handler;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 71;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void access$setRunnable$p(TOTPGenerator tOTPGenerator, Runnable runnable) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        tOTPGenerator.IsEnabledMessageCompanion = runnable;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 9;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
    }

    public static /* synthetic */ String ColorUtilsCompanion$default(TOTPGenerator tOTPGenerator, Date date, int i, Object obj) throws NoSuchAlgorithmException, InvalidKeyException {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 3;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            date = new Date(System.currentTimeMillis() / 1000);
            int i5 = WakelockPlusApi + 65;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        String strColorUtilsCompanion = tOTPGenerator.ColorUtilsCompanion(date);
        int i7 = ToggleMessageCompanion + 27;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 74 / 0;
        }
        return strColorUtilsCompanion;
    }

    public final String ColorUtilsCompanion(Date p0) throws NoSuchAlgorithmException, InvalidKeyException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        long jColorUtilsCompanion = 0;
        if (this.ColorUtilsCompanion.ColorUtilsCompanion() != 0) {
            int i4 = WakelockPlusApi + 7;
            ToggleMessageCompanion = i4 % 128;
            jColorUtilsCompanion = i4 % 2 == 0 ? this.ColorUtilsCompanion.ColorUtilsCompanion() ^ p0.getTime() : p0.getTime() / this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
        ByteBuffer byteBufferPutLong = ByteBuffer.allocate(8).putLong(0, jColorUtilsCompanion);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferPutLong, "");
        Mac mac = Mac.getInstance(this.ColorUtilsCompanion.ColorUtils());
        mac.init(new SecretKeySpec(this.ColorUtils.FlutterError(StringUtils.IsEnabledMessageCompanion(this.FlutterError)), this.ColorUtilsCompanion.ColorUtils()));
        byte[] bArrDoFinal = mac.doFinal(byteBufferPutLong.array());
        Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "");
        byte bLast = (byte) (ArraysKt.last(bArrDoFinal) & Ascii.SI);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        for (int i5 = 0; i5 <= 3; i5++) {
            int i6 = WakelockPlusApi + 73;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            byteBufferAllocate.put(i5, bArrDoFinal[i5 + bLast]);
        }
        byteBufferAllocate.put(0, (byte) (byteBufferAllocate.get(0) & 127));
        Intrinsics.checkExpressionValueIsNotNull(byteBufferAllocate, "");
        String strPadStart = StringsKt.padStart(String.valueOf(byteBufferAllocate.getInt() % ((int) Math.pow(10.0d, this.ColorUtilsCompanion.IsEnabledMessageCompanion()))), this.ColorUtilsCompanion.IsEnabledMessageCompanion(), '0');
        int i8 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i8 % 128;
        int i9 = i8 % 2;
        return strPadStart;
    }
}
