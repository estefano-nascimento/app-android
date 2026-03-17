package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.Constants;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.qualtrics.digital.RequestInterceptor;
import com.tencent.cloud.ai.network.okhttp3.internal.http2.s;
import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    public static final Map<ByteString, Integer> FlutterError;
    public static final c[] IsEnabledMessageCompanion = {new c(c.ToggleMessage, ByteString.IsEnabledMessageCompanion("")), new c(c.IsEnabledMessage, ByteString.IsEnabledMessageCompanion("GET")), new c(c.IsEnabledMessage, ByteString.IsEnabledMessageCompanion("POST")), new c(c.FlutterError, ByteString.IsEnabledMessageCompanion("/")), new c(c.FlutterError, ByteString.IsEnabledMessageCompanion("/index.html")), new c(c.ColorUtilsCompanion, ByteString.IsEnabledMessageCompanion("http")), new c(c.ColorUtilsCompanion, ByteString.IsEnabledMessageCompanion("https")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("200")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("204")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("206")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("304")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("400")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("404")), new c(c.IsEnabledMessageCompanion, ByteString.IsEnabledMessageCompanion("500")), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c(RequestInterceptor.CONTENT_LENGTH, ""), new c("content-location", ""), new c("content-range", ""), new c(RequestInterceptor.CONTENT_TYPE, ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c(Constants.MessagePayloadKeys.FROM, ""), new c(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c(DynamicLink.Builder.KEY_LINK, ""), new c(FirebaseAnalytics.Param.LOCATION, ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};

    public static final class a {
        public int ColorUtils;
        public final int ColorUtilsCompanion;
        public c[] FlutterError;
        public final List<c> IsEnabledMessage;
        public final com.tencent.cloud.ai.network.okio.g IsEnabledMessageCompanion;
        public int ToggleMessage;
        public int ToggleMessageCompanion;
        public int WakelockPlusApi;

        public a(w wVar) {
            this(4096, 4096, wVar);
        }

        public final int ColorUtils(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.FlutterError.length;
                while (true) {
                    length--;
                    i2 = this.ToggleMessage;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c[] cVarArr = this.FlutterError;
                    i -= cVarArr[length].WakelockPlusApiCompanion;
                    this.ToggleMessageCompanion -= cVarArr[length].WakelockPlusApiCompanion;
                    this.WakelockPlusApi--;
                    i3++;
                }
                c[] cVarArr2 = this.FlutterError;
                int i4 = i2 + 1;
                System.arraycopy(cVarArr2, i4, cVarArr2, i4 + i3, this.WakelockPlusApi);
                this.ToggleMessage += i3;
            }
            return i3;
        }

        public final void ColorUtils() {
            Arrays.fill(this.FlutterError, (Object) null);
            this.ToggleMessage = this.FlutterError.length - 1;
            this.WakelockPlusApi = 0;
            this.ToggleMessageCompanion = 0;
        }

        public final ByteString IsEnabledMessage(int i) throws IOException {
            if (i >= 0 && i <= d.IsEnabledMessageCompanion.length - 1) {
                return d.IsEnabledMessageCompanion[i].WakelockPlusApi;
            }
            int length = this.ToggleMessage + 1 + (i - d.IsEnabledMessageCompanion.length);
            if (length >= 0) {
                c[] cVarArr = this.FlutterError;
                if (length < cVarArr.length) {
                    return cVarArr[length].WakelockPlusApi;
                }
            }
            StringBuilder sb = new StringBuilder("Header index too large ");
            sb.append(i + 1);
            throw new IOException(sb.toString());
        }

        private a(int i, int i2, w wVar) {
            this.IsEnabledMessage = new ArrayList();
            this.FlutterError = new c[8];
            this.ToggleMessage = 7;
            this.WakelockPlusApi = 0;
            this.ToggleMessageCompanion = 0;
            this.ColorUtilsCompanion = 4096;
            this.ColorUtils = 4096;
            this.IsEnabledMessageCompanion = com.tencent.cloud.ai.network.okio.n.IsEnabledMessage(wVar);
        }

        public final void FlutterError(c cVar) {
            this.IsEnabledMessage.add(cVar);
            int i = cVar.WakelockPlusApiCompanion;
            int i2 = this.ColorUtils;
            if (i > i2) {
                ColorUtils();
                return;
            }
            ColorUtils((this.ToggleMessageCompanion + i) - i2);
            int i3 = this.WakelockPlusApi;
            c[] cVarArr = this.FlutterError;
            if (i3 + 1 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.ToggleMessage = this.FlutterError.length - 1;
                this.FlutterError = cVarArr2;
            }
            int i4 = this.ToggleMessage;
            this.ToggleMessage = i4 - 1;
            this.FlutterError[i4] = cVar;
            this.WakelockPlusApi++;
            this.ToggleMessageCompanion += i;
        }

        public final ByteString IsEnabledMessageCompanion() throws IOException {
            byte bWakelockPlusApiCompanioncodec2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2();
            int i = 0;
            boolean z = (bWakelockPlusApiCompanioncodec2 & 128) == 128;
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(bWakelockPlusApiCompanioncodec2 & 255, 127);
            if (z) {
                s sVar = s.FlutterError;
                byte[] bArrMessages_gKt = this.IsEnabledMessageCompanion.Messages_gKt(iIsEnabledMessageCompanion);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i2 = 0;
                s.a aVar = sVar.ColorUtils;
                for (byte b : bArrMessages_gKt) {
                    i2 = (i2 << 8) | (b & 255);
                    i += 8;
                    while (i >= 8) {
                        aVar = aVar.IsEnabledMessage[(i2 >>> (i - 8)) & 255];
                        if (aVar.IsEnabledMessage == null) {
                            byteArrayOutputStream.write(aVar.ColorUtilsCompanion);
                            i -= aVar.IsEnabledMessageCompanion;
                            aVar = sVar.ColorUtils;
                        } else {
                            i -= 8;
                        }
                    }
                }
                while (i > 0) {
                    s.a aVar2 = aVar.IsEnabledMessage[(i2 << (8 - i)) & 255];
                    if (aVar2.IsEnabledMessage != null || aVar2.IsEnabledMessageCompanion > i) {
                        break;
                    }
                    byteArrayOutputStream.write(aVar2.ColorUtilsCompanion);
                    i -= aVar2.IsEnabledMessageCompanion;
                    aVar = sVar.ColorUtils;
                }
                return ByteString.IsEnabledMessageCompanion(byteArrayOutputStream.toByteArray());
            }
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(iIsEnabledMessageCompanion);
        }

        public final int IsEnabledMessageCompanion(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte bWakelockPlusApiCompanioncodec2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2();
                if ((bWakelockPlusApiCompanioncodec2 & 128) == 0) {
                    return i2 + ((bWakelockPlusApiCompanioncodec2 & 255) << i4);
                }
                i2 += (bWakelockPlusApiCompanioncodec2 & 127) << i4;
                i4 += 7;
            }
        }
    }

    public static final class b {
        public int ColorUtils;
        public boolean ColorUtilsCompanion;
        public final com.tencent.cloud.ai.network.okio.e FlutterError;
        public int IsEnabledMessage;
        public final boolean IsEnabledMessageCompanion;
        public c[] Messages_gKt;
        public int ToggleMessage;
        public int ToggleMessageCompanion;
        public int WakelockPlusApi;

        public b(com.tencent.cloud.ai.network.okio.e eVar) {
            this(eVar, (byte) 0);
        }

        public final void IsEnabledMessageCompanion() {
            Arrays.fill(this.Messages_gKt, (Object) null);
            this.WakelockPlusApi = this.Messages_gKt.length - 1;
            this.ToggleMessageCompanion = 0;
            this.ToggleMessage = 0;
        }

        private b(com.tencent.cloud.ai.network.okio.e eVar, byte b) {
            this.ColorUtils = Integer.MAX_VALUE;
            this.Messages_gKt = new c[8];
            this.WakelockPlusApi = 7;
            this.ToggleMessageCompanion = 0;
            this.ToggleMessage = 0;
            this.IsEnabledMessage = 4096;
            this.IsEnabledMessageCompanion = true;
            this.FlutterError = eVar;
        }

        public final int IsEnabledMessageCompanion(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.Messages_gKt.length;
                while (true) {
                    length--;
                    i2 = this.WakelockPlusApi;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    c[] cVarArr = this.Messages_gKt;
                    i -= cVarArr[length].WakelockPlusApiCompanion;
                    this.ToggleMessage -= cVarArr[length].WakelockPlusApiCompanion;
                    this.ToggleMessageCompanion--;
                    i3++;
                }
                c[] cVarArr2 = this.Messages_gKt;
                int i4 = i2 + 1;
                System.arraycopy(cVarArr2, i4, cVarArr2, i4 + i3, this.ToggleMessageCompanion);
                c[] cVarArr3 = this.Messages_gKt;
                int i5 = this.WakelockPlusApi + 1;
                Arrays.fill(cVarArr3, i5, i5 + i3, (Object) null);
                this.WakelockPlusApi += i3;
            }
            return i3;
        }

        public final void ColorUtilsCompanion(c cVar) {
            int i = cVar.WakelockPlusApiCompanion;
            int i2 = this.IsEnabledMessage;
            if (i > i2) {
                IsEnabledMessageCompanion();
                return;
            }
            IsEnabledMessageCompanion((this.ToggleMessage + i) - i2);
            int i3 = this.ToggleMessageCompanion;
            c[] cVarArr = this.Messages_gKt;
            if (i3 + 1 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.WakelockPlusApi = this.Messages_gKt.length - 1;
                this.Messages_gKt = cVarArr2;
            }
            int i4 = this.WakelockPlusApi;
            this.WakelockPlusApi = i4 - 1;
            this.Messages_gKt[i4] = cVar;
            this.ToggleMessageCompanion++;
            this.ToggleMessage += i;
        }

        public final void ColorUtils(int i, int i2, int i3) {
            if (i < i2) {
                this.FlutterError.IsEnabledMessage(i | i3);
                return;
            }
            this.FlutterError.IsEnabledMessage(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.FlutterError.IsEnabledMessage(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.FlutterError.IsEnabledMessage(i4);
        }

        public final void ColorUtils(ByteString byteString) {
            if (this.IsEnabledMessageCompanion) {
                s sVar = s.FlutterError;
                long j = 0;
                for (int i = 0; i < byteString.FlutterError(); i++) {
                    j += (long) s.IsEnabledMessage[byteString.ColorUtilsCompanion(i) & 255];
                }
                if (((int) ((j + 7) >> 3)) < byteString.FlutterError()) {
                    com.tencent.cloud.ai.network.okio.e eVar = new com.tencent.cloud.ai.network.okio.e();
                    s sVar2 = s.FlutterError;
                    long j2 = 0;
                    int i2 = 0;
                    for (int i3 = 0; i3 < byteString.FlutterError(); i3++) {
                        int iColorUtilsCompanion = byteString.ColorUtilsCompanion(i3) & 255;
                        int i4 = s.IsEnabledMessageCompanion[iColorUtilsCompanion];
                        byte b = s.IsEnabledMessage[iColorUtilsCompanion];
                        j2 = (j2 << b) | ((long) i4);
                        i2 += b;
                        while (i2 >= 8) {
                            i2 -= 8;
                            eVar.IsEnabledMessage((int) (j2 >> i2));
                        }
                    }
                    if (i2 > 0) {
                        eVar.IsEnabledMessage((int) ((j2 << (8 - i2)) | ((long) (255 >>> i2))));
                    }
                    ByteString byteString2 = new ByteString(eVar.ToggleMessage());
                    ColorUtils(byteString2.FlutterError(), 127, 128);
                    byteString2.ColorUtils(this.FlutterError);
                    return;
                }
            }
            ColorUtils(byteString.FlutterError(), 127, 0);
            com.tencent.cloud.ai.network.okio.e eVar2 = this.FlutterError;
            if (byteString != null) {
                byteString.ColorUtils(eVar2);
                return;
            }
            throw new IllegalArgumentException("byteString == null");
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        int i = 0;
        while (true) {
            c[] cVarArr = IsEnabledMessageCompanion;
            if (i >= cVarArr.length) {
                FlutterError = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(cVarArr[i].WakelockPlusApi)) {
                    linkedHashMap.put(cVarArr[i].WakelockPlusApi, Integer.valueOf(i));
                }
                i++;
            }
        }
    }

    public static ByteString IsEnabledMessageCompanion(ByteString byteString) throws IOException {
        int iFlutterError = byteString.FlutterError();
        for (int i = 0; i < iFlutterError; i++) {
            byte bColorUtilsCompanion = byteString.ColorUtilsCompanion(i);
            if (bColorUtilsCompanion >= 65 && bColorUtilsCompanion <= 90) {
                StringBuilder sb = new StringBuilder("PROTOCOL_ERROR response malformed: mixed case name: ");
                sb.append(byteString.WakelockPlusApiCompanion());
                throw new IOException(sb.toString());
            }
        }
        return byteString;
    }
}
