package com.google.rpc;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes10.dex */
public final class RequestInfo extends GeneratedMessageLite<RequestInfo, Builder> implements RequestInfoOrBuilder {
    private static final RequestInfo DEFAULT_INSTANCE;
    private static volatile Parser<RequestInfo> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    public static final int SERVING_DATA_FIELD_NUMBER = 2;
    private String requestId_ = "";
    private String servingData_ = "";

    private RequestInfo() {
    }

    @Override // com.google.rpc.RequestInfoOrBuilder
    public final ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestId(String str) {
        this.requestId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestIdBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.requestId_ = byteString.toStringUtf8();
    }

    @Override // com.google.rpc.RequestInfoOrBuilder
    public final ByteString getServingDataBytes() {
        return ByteString.copyFromUtf8(this.servingData_);
    }

    public static final class Builder extends GeneratedMessageLite.Builder<RequestInfo, Builder> implements RequestInfoOrBuilder {
        private static short[] ColorUtils;
        private static final byte[] $$c = {111, -96, -2, 115};
        private static final int $$d = 174;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {118, 116, 82, -64, -44, 44, -43, Ascii.VT, -3, -12, 5, -1, Ascii.NAK, -26, -16, -2, 16, -8, 0, 32, -46, 0, -5, Ascii.CR, -15, 3, -8, -1, -46, 1, -5, -5, Ascii.ESC, -33, 9, -5, -9, 46, -46, 0, -5, Ascii.CR, -15, 3, -8, -1, -25, 3, Ascii.VT, 2, -5};
        private static final int $$b = 237;
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 1;
        private static int ColorUtilsCompanion = -515788206;
        private static int IsEnabledMessage = 486320585;
        private static int FlutterError = -1996835344;
        private static byte[] IsEnabledMessageCompanion = {-75, 71, -72, 73, -117, 99, 65, 71, -101, -90, 7, -66, 67, -8, 117, 83, -83, 79, 75, ByteSourceJsonBootstrapper.UTF8_BOM_2, 67, -103, 98, -84, -94, 95, 67, 66, 69, -74, 78, -107, 75, ByteSourceJsonBootstrapper.UTF8_BOM_2, 67, -103, 98, -84, -94, -91, Ascii.CR, -67, -77, 79, 69, -86, 70, 74, -3, 117, 83, -83, 79, -72, ByteSourceJsonBootstrapper.UTF8_BOM_2, -71, ByteSourceJsonBootstrapper.UTF8_BOM_2, -67, 84, 65, 77, -67, -80, 65, -99, 102, 73, -85, 70, 66, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, 77, -70, -75, -102, 119, -73, 70, -79, 67, ByteSourceJsonBootstrapper.UTF8_BOM_3, 110, 73, -85, 70, 66, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, 77, -70, -75, -102, -83, 2, -70, -75, -70, -115, Ascii.CR, -67, -77, 79, 69, -86, 70, 74, -3, 117, 83, -83, 79, 71, -71, 77, -76, 77, -111, 105, -73, 70, -66, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, ByteSourceJsonBootstrapper.UTF8_BOM_2, 68, PSSSigner.TRAILER_IMPLICIT, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, -71, -72, -72, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, ByteSourceJsonBootstrapper.UTF8_BOM_2, 66, -66, 69, ByteSourceJsonBootstrapper.UTF8_BOM_2, SignedBytes.MAX_POWER_OF_TWO, -80, 67, -67, 69, -75, 71, -72, 73, -117, 101, 73, 67, -113, -84, 7, -66, 67, -8, 117, 83, -83, 79, -75, 71, -72, 73, -117, 99, 65, 71, -101, 97, -86, -77, 68, PSSSigner.TRAILER_IMPLICIT, 69, 65, 71, -101, -90, 127, 65, -75, 77, -122, 117, 83, -83, 79, 65, -67, 79, 70, -103, 99, -85, -91, 97, 67, 75, 69, -71, -85, 75, ByteSourceJsonBootstrapper.UTF8_BOM_3, 70, -82, -99, 121, 69, -6, 2, -66, -79, 73, -66, 71, -76, -115, 114, 67, 66, 69, -74, 78, -75, -96, 87, -72, -119, 100, 73, 67, -113, 107, 67, -79, SignedBytes.MAX_POWER_OF_TWO, -99, 92, 70, -66, 78, -80, -70, -87, 100, -73, 70, SignedBytes.MAX_POWER_OF_TWO, -76, -85, 81, 70, -66, 78, -80, -70, -87, 100, -73, 70, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, 76, -73, -96, -89, 2, -87, 70, 65, -66, -71, 75, -4, 127, 65, -75, 77, -122, 117, 83, -83, 79, -71, -75, 68, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, -67, 77, -102, 97, -73, 70, -116, -75, 68, ByteSourceJsonBootstrapper.UTF8_BOM_2, 69, -67, 77, -102, -89, 2, -87, 70, 65, -66, -71, 75, -4, 127, 65, -75, 77, -122, 117, 83, -83, 79, 77, 79, -99, 94, 68, 69, -71, -73, -85, 102, -73, 70, -75, 70, -66, 75, -75, -84, 80, 70, -66, 78, -80, -70, -87, -102, 121, 69, -6, 2, -66, -79, 73, -66, 71, -76, -115, 114, 67, 66, 69, -74, 78, -75, 73, 79, -79, SignedBytes.MAX_POWER_OF_TWO, -99, 92, 70, -66, 78, -80, -70, -87, -102, 121, 69, -6, 2, -66, -79, 73, -66, 71, -76, -115, 114, 67, 66, 69, -74, 78, -75, -71, -74, 70, 70, -99, 103, 70, -66, 86, -72, -74, -96, -89, Ascii.CR, -67, -77, 79, 69, -86, 70, 74, -3, 117, 83, -83, 79, -70, -70, 87, -90, 81, -80, -70, 85, -103, 103, -66, -67, 79, -70, 70, -66, 86, -72, -74, -96, 97, -73, 70, 74, 70, -84, -90, 119, -73, 70, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72, -72};
        private static long WakelockPlusApi = 4626249980785337113L;
        private static int WakelockPlusApiCompanion = -1800125322;
        private static char Messages_gKt = 8985;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(int r7, byte r8, int r9) {
            /*
                int r9 = r9 * 3
                int r9 = 3 - r9
                int r8 = r8 * 3
                int r8 = 1 - r8
                int r7 = r7 + 65
                byte[] r0 = com.google.rpc.RequestInfo.Builder.$$c
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r9
                r4 = r2
                goto L2d
            L14:
                r3 = r2
            L15:
                r6 = r9
                r9 = r7
                r7 = r6
                int r4 = r3 + 1
                byte r5 = (byte) r9
                int r7 = r7 + 1
                r1[r3] = r5
                if (r4 != r8) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L27:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r6
            L2d:
                int r7 = -r7
                int r7 = r7 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.rpc.RequestInfo.Builder.$$e(int, byte, int):java.lang.String");
        }

        private static void c(short s, byte b, byte b2, Object[] objArr) {
            int i = b2 + 4;
            byte[] bArr = $$a;
            int i2 = 114 - s;
            byte[] bArr2 = new byte[b + 1];
            int i3 = -1;
            if (bArr == null) {
                i2 = (i2 + (-b)) - 2;
            }
            while (true) {
                i3++;
                bArr2[i3] = (byte) i2;
                i++;
                if (i3 == b) {
                    objArr[0] = new String(bArr2, 0);
                    return;
                }
                i2 = (i2 + (-bArr[i])) - 2;
            }
        }

        private static void a(char[] cArr, char[] cArr2, int i, char[] cArr3, char c, Object[] objArr) throws Throwable {
            int i2;
            int i3 = 2;
            int i4 = 2 % 2;
            ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
            int length = cArr2.length;
            char[] cArr4 = new char[length];
            int length2 = cArr.length;
            char[] cArr5 = new char[length2];
            System.arraycopy(cArr2, 0, cArr4, 0, length);
            System.arraycopy(cArr, 0, cArr5, 0, length2);
            cArr4[0] = (char) (cArr4[0] ^ c);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length3 = cArr3.length;
            char[] cArr6 = new char[length3];
            iCustomTabsCallbackDefault.FlutterError = 0;
            int i5 = 1;
            int i6 = $11 + 1;
            $10 = i6 % 128;
            int i7 = i6 % 2;
            while (iCustomTabsCallbackDefault.FlutterError < length3) {
                int i8 = $11 + 77;
                $10 = i8 % 128;
                int i9 = i8 % i3;
                try {
                    Object[] objArr2 = new Object[i5];
                    objArr2[0] = iCustomTabsCallbackDefault;
                    Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                    if (objColorUtils == null) {
                        char c2 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        int iRgb = (-16776409) - Color.rgb(0, 0, 0);
                        int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                        byte b = (byte) (-$$c[i3]);
                        byte b2 = (byte) (b - 2);
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[i5];
                        clsArr[0] = Object.class;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, iRgb, offsetAfter, -1047576528, false, str$$e, clsArr);
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    try {
                        Object[] objArr3 = new Object[i5];
                        objArr3[0] = iCustomTabsCallbackDefault;
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                        if (objColorUtils2 == null) {
                            char pressedStateDuration = (char) (46053 - (ViewConfiguration.getPressedStateDuration() >> 16));
                            int iAlpha = Color.alpha(0) + 3120;
                            int i10 = 64 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            String str$$e2 = $$e(b3, b4, b4);
                            Class[] clsArr2 = new Class[i5];
                            clsArr2[0] = Object.class;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iAlpha, i10, -1368802314, false, str$$e2, clsArr2);
                        }
                        int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                        int i11 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                        try {
                            Object[] objArr4 = new Object[3];
                            objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                            objArr4[i5] = Integer.valueOf(i11);
                            objArr4[0] = iCustomTabsCallbackDefault;
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                            if (objColorUtils3 == null) {
                                byte b5 = (byte) 3;
                                byte b6 = (byte) (b5 - 3);
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 27399), 1247 - (ViewConfiguration.getJumpTapTimeout() >> 16), 6 - View.getDefaultSize(0, 0), 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                            }
                            ((Method) objColorUtils3).invoke(null, objArr4);
                            try {
                                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                                if (objColorUtils4 == null) {
                                    char c3 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 64822);
                                    int size = 1221 - View.MeasureSpec.getSize(0);
                                    int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 26;
                                    byte b7 = (byte) 1;
                                    byte b8 = (byte) (b7 - 1);
                                    String str$$e3 = $$e(b7, b8, b8);
                                    i2 = 2;
                                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(c3, size, threadPriority, -1308901185, false, str$$e3, new Class[]{Integer.TYPE, Integer.TYPE});
                                } else {
                                    i2 = 2;
                                }
                                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (WakelockPlusApi ^ 4626249980785337113L)) ^ ((long) ((int) (((long) WakelockPlusApiCompanion) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) Messages_gKt) ^ 4626249980785337113L))));
                                iCustomTabsCallbackDefault.FlutterError++;
                                i3 = i2;
                                i5 = 1;
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause == null) {
                                    throw th;
                                }
                                throw cause;
                            }
                        } catch (Throwable th2) {
                            Throwable cause2 = th2.getCause();
                            if (cause2 == null) {
                                throw th2;
                            }
                            throw cause2;
                        }
                    } catch (Throwable th3) {
                        Throwable cause3 = th3.getCause();
                        if (cause3 == null) {
                            throw th3;
                        }
                        throw cause3;
                    }
                } catch (Throwable th4) {
                    Throwable cause4 = th4.getCause();
                    if (cause4 == null) {
                        throw th4;
                    }
                    throw cause4;
                }
            }
            objArr[0] = new String(cArr6);
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x01cc A[PHI: r0
          0x01cc: PHI (r0v43 int) = (r0v8 int), (r0v46 int) binds: [B:47:0x01ca, B:44:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01ce A[PHI: r0
          0x01ce: PHI (r0v9 int) = (r0v8 int), (r0v46 int) binds: [B:47:0x01ca, B:44:0x01b8] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void b(short r25, int r26, byte r27, int r28, int r29, java.lang.Object[] r30) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 774
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.rpc.RequestInfo.Builder.b(short, int, byte, int, int, java.lang.Object[]):void");
        }

        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(RequestInfo.DEFAULT_INSTANCE);
        }

        @Override // com.google.rpc.RequestInfoOrBuilder
        public final String getRequestId() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 73;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            String requestId = ((RequestInfo) this.instance).getRequestId();
            int i4 = ToggleMessage + 117;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return requestId;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // com.google.rpc.RequestInfoOrBuilder
        public final ByteString getRequestIdBytes() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 7;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ByteString requestIdBytes = ((RequestInfo) this.instance).getRequestIdBytes();
            int i4 = ToggleMessageCompanion + 69;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return requestIdBytes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Builder setRequestId(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 105;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                copyOnWrite();
                ((RequestInfo) this.instance).setRequestId(str);
                int i3 = ToggleMessageCompanion + 85;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                return this;
            }
            copyOnWrite();
            ((RequestInfo) this.instance).setRequestId(str);
            throw null;
        }

        public final Builder clearRequestId() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 9;
            ToggleMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                copyOnWrite();
                ((RequestInfo) this.instance).clearRequestId();
                int i3 = ToggleMessage + 55;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return this;
                }
                obj.hashCode();
                throw null;
            }
            copyOnWrite();
            ((RequestInfo) this.instance).clearRequestId();
            throw null;
        }

        public final Builder setRequestIdBytes(ByteString byteString) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 19;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            copyOnWrite();
            ((RequestInfo) this.instance).setRequestIdBytes(byteString);
            int i4 = ToggleMessage + 123;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        @Override // com.google.rpc.RequestInfoOrBuilder
        public final String getServingData() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 1;
            ToggleMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                ((RequestInfo) this.instance).getServingData();
                obj.hashCode();
                throw null;
            }
            String servingData = ((RequestInfo) this.instance).getServingData();
            int i3 = ToggleMessage + 125;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return servingData;
            }
            throw null;
        }

        @Override // com.google.rpc.RequestInfoOrBuilder
        public final ByteString getServingDataBytes() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 75;
            ToggleMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                ((RequestInfo) this.instance).getServingDataBytes();
                throw null;
            }
            ByteString servingDataBytes = ((RequestInfo) this.instance).getServingDataBytes();
            int i3 = ToggleMessageCompanion + 17;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return servingDataBytes;
            }
            obj.hashCode();
            throw null;
        }

        public final Builder setServingData(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 125;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                copyOnWrite();
                ((RequestInfo) this.instance).setServingData(str);
                int i3 = ToggleMessage + 115;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return this;
            }
            copyOnWrite();
            ((RequestInfo) this.instance).setServingData(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Builder clearServingData() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 115;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                copyOnWrite();
                ((RequestInfo) this.instance).clearServingData();
                int i3 = 66 / 0;
            } else {
                copyOnWrite();
                ((RequestInfo) this.instance).clearServingData();
            }
            int i4 = ToggleMessageCompanion + 101;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        public final Builder setServingDataBytes(ByteString byteString) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 99;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            copyOnWrite();
            ((RequestInfo) this.instance).setServingDataBytes(byteString);
            int i4 = ToggleMessageCompanion + 33;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return this;
        }

        /* JADX WARN: Multi-variable search skipped. Vars limit reached: 8589 (expected less than 5000) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v495, types: [java.lang.Object, java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r10v636, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r12v179, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v104, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r1v121, types: [android.security.keystore.KeyGenParameterSpec$Builder] */
        /* JADX WARN: Type inference failed for: r1v132, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r1v55, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r24v11 */
        /* JADX WARN: Type inference failed for: r2v1121, types: [java.nio.LongBuffer[]] */
        /* JADX WARN: Type inference failed for: r2v1122 */
        /* JADX WARN: Type inference failed for: r2v1128 */
        /* JADX WARN: Type inference failed for: r2v1129 */
        /* JADX WARN: Type inference failed for: r2v1142 */
        /* JADX WARN: Type inference failed for: r2v1410 */
        /* JADX WARN: Type inference failed for: r2v1411 */
        /* JADX WARN: Type inference failed for: r2v937, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v950, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r2v954, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r35v1 */
        /* JADX WARN: Type inference failed for: r35v22 */
        /* JADX WARN: Type inference failed for: r35v23 */
        /* JADX WARN: Type inference failed for: r35v27 */
        /* JADX WARN: Type inference failed for: r35v28 */
        /* JADX WARN: Type inference failed for: r35v29 */
        /* JADX WARN: Type inference failed for: r35v36 */
        /* JADX WARN: Type inference failed for: r35v39 */
        /* JADX WARN: Type inference failed for: r35v40 */
        /* JADX WARN: Type inference failed for: r35v41 */
        /* JADX WARN: Type inference failed for: r35v42 */
        /* JADX WARN: Type inference failed for: r35v43 */
        /* JADX WARN: Type inference failed for: r35v44 */
        /* JADX WARN: Type inference failed for: r35v47 */
        /* JADX WARN: Type inference failed for: r35v48 */
        /* JADX WARN: Type inference failed for: r35v49 */
        /* JADX WARN: Type inference failed for: r35v52 */
        /* JADX WARN: Type inference failed for: r35v53 */
        /* JADX WARN: Type inference failed for: r35v54 */
        /* JADX WARN: Type inference failed for: r35v55 */
        /* JADX WARN: Type inference failed for: r35v56 */
        /* JADX WARN: Type inference failed for: r35v57 */
        /* JADX WARN: Type inference failed for: r35v58 */
        /* JADX WARN: Type inference failed for: r35v59 */
        /* JADX WARN: Type inference failed for: r36v21 */
        /* JADX WARN: Type inference failed for: r36v22 */
        /* JADX WARN: Type inference failed for: r36v23 */
        /* JADX WARN: Type inference failed for: r36v24 */
        /* JADX WARN: Type inference failed for: r36v26 */
        /* JADX WARN: Type inference failed for: r36v5 */
        /* JADX WARN: Type inference failed for: r38v1 */
        /* JADX WARN: Type inference failed for: r38v16 */
        /* JADX WARN: Type inference failed for: r38v2 */
        /* JADX WARN: Type inference failed for: r38v25 */
        /* JADX WARN: Type inference failed for: r38v26 */
        /* JADX WARN: Type inference failed for: r38v27 */
        /* JADX WARN: Type inference failed for: r38v28 */
        /* JADX WARN: Type inference failed for: r38v3 */
        /* JADX WARN: Type inference failed for: r38v31 */
        /* JADX WARN: Type inference failed for: r38v32 */
        /* JADX WARN: Type inference failed for: r38v33 */
        /* JADX WARN: Type inference failed for: r38v34 */
        /* JADX WARN: Type inference failed for: r38v35 */
        /* JADX WARN: Type inference failed for: r38v36 */
        /* JADX WARN: Type inference failed for: r38v41, types: [byte[]] */
        /* JADX WARN: Type inference failed for: r38v46 */
        /* JADX WARN: Type inference failed for: r38v48 */
        /* JADX WARN: Type inference failed for: r38v49 */
        /* JADX WARN: Type inference failed for: r38v50 */
        /* JADX WARN: Type inference failed for: r38v51 */
        /* JADX WARN: Type inference failed for: r38v52 */
        /* JADX WARN: Type inference failed for: r38v53 */
        /* JADX WARN: Type inference failed for: r38v54 */
        /* JADX WARN: Type inference failed for: r38v55 */
        /* JADX WARN: Type inference failed for: r38v56 */
        /* JADX WARN: Type inference failed for: r38v59 */
        /* JADX WARN: Type inference failed for: r38v60 */
        /* JADX WARN: Type inference failed for: r38v61 */
        /* JADX WARN: Type inference failed for: r38v63 */
        /* JADX WARN: Type inference failed for: r38v64 */
        /* JADX WARN: Type inference failed for: r38v65 */
        /* JADX WARN: Type inference failed for: r38v66 */
        /* JADX WARN: Type inference failed for: r38v67 */
        /* JADX WARN: Type inference failed for: r38v68 */
        /* JADX WARN: Type inference failed for: r38v69 */
        /* JADX WARN: Type inference failed for: r38v70 */
        /* JADX WARN: Type inference failed for: r38v71 */
        /* JADX WARN: Type inference failed for: r38v72 */
        /* JADX WARN: Type inference failed for: r38v73 */
        /* JADX WARN: Type inference failed for: r38v8 */
        /* JADX WARN: Type inference failed for: r38v9 */
        /* JADX WARN: Type inference failed for: r3v120 */
        /* JADX WARN: Type inference failed for: r3v121 */
        /* JADX WARN: Type inference failed for: r3v124 */
        /* JADX WARN: Type inference failed for: r3v143 */
        /* JADX WARN: Type inference failed for: r3v144 */
        /* JADX WARN: Type inference failed for: r3v216 */
        /* JADX WARN: Type inference failed for: r3v217 */
        /* JADX WARN: Type inference failed for: r3v253 */
        /* JADX WARN: Type inference failed for: r3v254 */
        /* JADX WARN: Type inference failed for: r3v255 */
        /* JADX WARN: Type inference failed for: r3v258 */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v265 */
        /* JADX WARN: Type inference failed for: r3v266 */
        /* JADX WARN: Type inference failed for: r3v268 */
        /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.CharSequence, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v270 */
        /* JADX WARN: Type inference failed for: r3v271 */
        /* JADX WARN: Type inference failed for: r3v272 */
        /* JADX WARN: Type inference failed for: r3v273, types: [java.lang.CharSequence, java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v274, types: [java.lang.CharSequence] */
        /* JADX WARN: Type inference failed for: r3v446 */
        /* JADX WARN: Type inference failed for: r3v51 */
        /* JADX WARN: Type inference failed for: r3v52 */
        /* JADX WARN: Type inference failed for: r3v54 */
        /* JADX WARN: Type inference failed for: r3v623 */
        /* JADX WARN: Type inference failed for: r3v624 */
        /* JADX WARN: Type inference failed for: r3v625 */
        /* JADX WARN: Type inference failed for: r3v626 */
        /* JADX WARN: Type inference failed for: r3v627 */
        /* JADX WARN: Type inference failed for: r3v628 */
        /* JADX WARN: Type inference failed for: r3v629 */
        /* JADX WARN: Type inference failed for: r3v72, types: [java.util.ArrayList, java.util.List] */
        /* JADX WARN: Type inference failed for: r42v63 */
        /* JADX WARN: Type inference failed for: r45v11 */
        /* JADX WARN: Type inference failed for: r45v12 */
        /* JADX WARN: Type inference failed for: r45v13 */
        /* JADX WARN: Type inference failed for: r45v14 */
        /* JADX WARN: Type inference failed for: r45v15 */
        /* JADX WARN: Type inference failed for: r45v16 */
        /* JADX WARN: Type inference failed for: r45v17 */
        /* JADX WARN: Type inference failed for: r45v18 */
        /* JADX WARN: Type inference failed for: r45v19 */
        /* JADX WARN: Type inference failed for: r45v20 */
        /* JADX WARN: Type inference failed for: r45v21 */
        /* JADX WARN: Type inference failed for: r45v22 */
        /* JADX WARN: Type inference failed for: r45v23 */
        /* JADX WARN: Type inference failed for: r45v24 */
        /* JADX WARN: Type inference failed for: r45v33 */
        /* JADX WARN: Type inference failed for: r45v34 */
        /* JADX WARN: Type inference failed for: r45v35 */
        /* JADX WARN: Type inference failed for: r45v37 */
        /* JADX WARN: Type inference failed for: r45v4 */
        /* JADX WARN: Type inference failed for: r45v43 */
        /* JADX WARN: Type inference failed for: r45v5 */
        /* JADX WARN: Type inference failed for: r4v128, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r4v51 */
        /* JADX WARN: Type inference failed for: r4v645, types: [java.lang.String[]] */
        /* JADX WARN: Type inference failed for: r4v659, types: [java.lang.reflect.Field] */
        /* JADX WARN: Type inference failed for: r4v741, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r4v743 */
        /* JADX WARN: Type inference failed for: r4v746 */
        /* JADX WARN: Type inference failed for: r4v747 */
        /* JADX WARN: Type inference failed for: r4v758, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v12 */
        /* JADX WARN: Type inference failed for: r5v129 */
        /* JADX WARN: Type inference failed for: r5v473 */
        /* JADX WARN: Type inference failed for: r5v476 */
        /* JADX WARN: Type inference failed for: r5v477 */
        /* JADX WARN: Type inference failed for: r5v479 */
        /* JADX WARN: Type inference failed for: r5v488 */
        /* JADX WARN: Type inference failed for: r5v490 */
        /* JADX WARN: Type inference failed for: r5v502, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v506, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r5v509, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r5v51 */
        /* JADX WARN: Type inference failed for: r5v527 */
        /* JADX WARN: Type inference failed for: r5v542, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v552, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v567, types: [java.lang.Class] */
        /* JADX WARN: Type inference failed for: r5v589 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v674, types: [java.lang.Object, java.nio.LongBuffer] */
        /* JADX WARN: Type inference failed for: r5v679, types: [java.lang.Object, java.nio.LongBuffer] */
        /* JADX WARN: Type inference failed for: r5v7 */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9, types: [int] */
        /* JADX WARN: Type inference failed for: r5v958 */
        /* JADX WARN: Type inference failed for: r5v959 */
        /* JADX WARN: Type inference failed for: r5v960 */
        /* JADX WARN: Type inference failed for: r5v961 */
        /* JADX WARN: Type inference failed for: r5v962 */
        /* JADX WARN: Type inference failed for: r5v963 */
        /* JADX WARN: Type inference failed for: r5v964 */
        /* JADX WARN: Type inference failed for: r5v965 */
        /* JADX WARN: Type inference failed for: r64v2 */
        /* JADX WARN: Type inference failed for: r6v1032 */
        /* JADX WARN: Type inference failed for: r6v1033 */
        /* JADX WARN: Type inference failed for: r6v1034 */
        /* JADX WARN: Type inference failed for: r6v1035 */
        /* JADX WARN: Type inference failed for: r6v1036 */
        /* JADX WARN: Type inference failed for: r6v1037 */
        /* JADX WARN: Type inference failed for: r6v1038 */
        /* JADX WARN: Type inference failed for: r6v1039 */
        /* JADX WARN: Type inference failed for: r6v1040 */
        /* JADX WARN: Type inference failed for: r6v1041 */
        /* JADX WARN: Type inference failed for: r6v1042 */
        /* JADX WARN: Type inference failed for: r6v28 */
        /* JADX WARN: Type inference failed for: r6v553 */
        /* JADX WARN: Type inference failed for: r6v554 */
        /* JADX WARN: Type inference failed for: r6v573 */
        /* JADX WARN: Type inference failed for: r6v588, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r6v610 */
        /* JADX WARN: Type inference failed for: r6v611, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v616 */
        /* JADX WARN: Type inference failed for: r6v617 */
        /* JADX WARN: Type inference failed for: r6v618, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v648, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r6v712 */
        /* JADX WARN: Type inference failed for: r6v735 */
        /* JADX WARN: Type inference failed for: r6v736 */
        /* JADX WARN: Type inference failed for: r6v737 */
        /* JADX WARN: Type inference failed for: r6v740 */
        /* JADX WARN: Type inference failed for: r6v90 */
        /* JADX WARN: Type inference failed for: r7v319 */
        /* JADX WARN: Type inference failed for: r7v320 */
        /* JADX WARN: Type inference failed for: r7v321, types: [java.security.KeyStore] */
        /* JADX WARN: Type inference failed for: r7v323, types: [java.security.KeyStore] */
        /* JADX WARN: Type inference failed for: r7v343, types: [java.lang.Object, java.security.KeyStore] */
        /* JADX WARN: Type inference failed for: r7v344 */
        /* JADX WARN: Type inference failed for: r7v345 */
        /* JADX WARN: Type inference failed for: r7v346 */
        /* JADX WARN: Type inference failed for: r7v350, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v364, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v371, types: [char[]] */
        /* JADX WARN: Type inference failed for: r7v372 */
        /* JADX WARN: Type inference failed for: r7v373 */
        /* JADX WARN: Type inference failed for: r7v377, types: [int] */
        /* JADX WARN: Type inference failed for: r7v383, types: [java.lang.Class] */
        /* JADX WARN: Type inference failed for: r7v388 */
        /* JADX WARN: Type inference failed for: r7v396, types: [java.lang.Object, java.security.KeyStore] */
        /* JADX WARN: Type inference failed for: r7v599 */
        /* JADX WARN: Type inference failed for: r8v231, types: [java.lang.Object, java.nio.LongBuffer] */
        /* JADX WARN: Type inference failed for: r8v333, types: [java.nio.LongBuffer] */
        /* JADX WARN: Type inference failed for: r8v400 */
        /* JADX WARN: Type inference failed for: r8v401 */
        /* JADX WARN: Type inference failed for: r8v402 */
        /* JADX WARN: Type inference failed for: r8v403, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v404 */
        /* JADX WARN: Type inference failed for: r8v405 */
        /* JADX WARN: Type inference failed for: r8v406 */
        /* JADX WARN: Type inference failed for: r8v423 */
        /* JADX WARN: Type inference failed for: r8v424 */
        /* JADX WARN: Type inference failed for: r8v425, types: [java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r8v430, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r8v588 */
        /* JADX WARN: Type inference failed for: r9v285 */
        /* JADX WARN: Type inference failed for: r9v287 */
        /* JADX WARN: Type inference failed for: r9v292 */
        /* JADX WARN: Type inference failed for: r9v320, types: [java.lang.reflect.Method] */
        /* JADX WARN: Type inference failed for: r9v410, types: [java.lang.Object, java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r9v455, types: [java.lang.Object, java.nio.LongBuffer] */
        /*  JADX ERROR: NoSuchElementException in pass: ReplaceNewArray
            java.util.NoSuchElementException
            	at java.base/java.util.TreeMap.key(TreeMap.java:1638)
            	at java.base/java.util.TreeMap.lastKey(TreeMap.java:310)
            	at jadx.core.dex.visitors.ReplaceNewArray.processNewArray(ReplaceNewArray.java:171)
            	at jadx.core.dex.visitors.ReplaceNewArray.processInsn(ReplaceNewArray.java:72)
            	at jadx.core.dex.visitors.ReplaceNewArray.visit(ReplaceNewArray.java:53)
            */
        public static java.lang.Object[] IsEnabledMessageCompanion(android.content.Context r64, java.lang.String[] r65, int r66, int r67, int r68) {
            /*
                Method dump skipped, instruction units count: 30671
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.rpc.RequestInfo.Builder.IsEnabledMessageCompanion(android.content.Context, java.lang.String[], int, int, int):java.lang.Object[]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServingData(String str) {
        this.servingData_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearServingData() {
        this.servingData_ = getDefaultInstance().getServingData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setServingDataBytes(ByteString byteString) {
        checkByteStringIsUtf8(byteString);
        this.servingData_ = byteString.toStringUtf8();
    }

    public static RequestInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static RequestInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static RequestInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static RequestInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static RequestInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static RequestInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static RequestInfo parseFrom(InputStream inputStream) throws IOException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RequestInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RequestInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RequestInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static RequestInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RequestInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static RequestInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static RequestInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RequestInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(RequestInfo requestInfo) {
        return DEFAULT_INSTANCE.createBuilder(requestInfo);
    }

    /* JADX INFO: renamed from: com.google.rpc.RequestInfo$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        AnonymousClass1 anonymousClass1 = null;
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new RequestInfo();
            case 2:
                return new Builder(anonymousClass1);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"requestId_", "servingData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<RequestInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (RequestInfo.class) {
                    defaultInstanceBasedParser = PARSER;
                    if (defaultInstanceBasedParser == null) {
                        defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                        PARSER = defaultInstanceBasedParser;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        RequestInfo requestInfo = new RequestInfo();
        DEFAULT_INSTANCE = requestInfo;
        GeneratedMessageLite.registerDefaultInstance(RequestInfo.class, requestInfo);
    }

    public static Parser<RequestInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.rpc.RequestInfoOrBuilder
    public final String getServingData() {
        return this.servingData_;
    }

    @Override // com.google.rpc.RequestInfoOrBuilder
    public final String getRequestId() {
        return this.requestId_;
    }

    public static RequestInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }
}
