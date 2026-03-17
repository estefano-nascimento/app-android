package io.grpc.okhttp.internal.framed;

import com.dynatrace.android.agent.Global;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.Constants;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.qualtrics.digital.RequestInterceptor;
import io.grpc.okhttp.internal.framed.Huffman;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.Buffer$outputStream$1;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Platform;
import okio.Source;

/* JADX INFO: loaded from: classes5.dex */
final class Hpack {
    private static final Header[] ColorUtils;
    private static final ByteString ColorUtilsCompanion = ByteString.ColorUtilsCompanion(Global.COLON);
    private static final Map<ByteString, Integer> FlutterError;

    static {
        int i = 0;
        Header[] headerArr = {new Header(Header.IsEnabledMessage, ""), new Header(Header.FlutterError, "GET"), new Header(Header.FlutterError, "POST"), new Header(Header.ColorUtils, "/"), new Header(Header.ColorUtils, "/index.html"), new Header(Header.WakelockPlusApiCompanion, "http"), new Header(Header.WakelockPlusApiCompanion, "https"), new Header(Header.IsEnabledMessageCompanion, "200"), new Header(Header.IsEnabledMessageCompanion, "204"), new Header(Header.IsEnabledMessageCompanion, "206"), new Header(Header.IsEnabledMessageCompanion, "304"), new Header(Header.IsEnabledMessageCompanion, "400"), new Header(Header.IsEnabledMessageCompanion, "404"), new Header(Header.IsEnabledMessageCompanion, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header(RequestInterceptor.CONTENT_LENGTH, ""), new Header("content-location", ""), new Header("content-range", ""), new Header(RequestInterceptor.CONTENT_TYPE, ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header(Constants.MessagePayloadKeys.FROM, ""), new Header(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header(DynamicLink.Builder.KEY_LINK, ""), new Header(FirebaseAnalytics.Param.LOCATION, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        ColorUtils = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(headerArr.length);
        while (true) {
            Header[] headerArr2 = ColorUtils;
            if (i >= headerArr2.length) {
                FlutterError = Collections.unmodifiableMap(linkedHashMap);
                return;
            } else {
                if (!linkedHashMap.containsKey(headerArr2[i].WakelockPlusApi)) {
                    linkedHashMap.put(headerArr2[i].WakelockPlusApi, Integer.valueOf(i));
                }
                i++;
            }
        }
    }

    private Hpack() {
    }

    static final class Reader {
        int ColorUtils;
        final List<Header> ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        Header[] IsEnabledMessageCompanion;
        int Messages_gKt;
        final BufferedSource ToggleMessage;
        int WakelockPlusApi;

        Reader(int i, Source source) {
            this(4096, 4096, source);
        }

        private Reader(int i, int i2, Source source) {
            this.ColorUtilsCompanion = new ArrayList();
            this.IsEnabledMessageCompanion = new Header[8];
            this.Messages_gKt = 7;
            this.FlutterError = 0;
            this.IsEnabledMessage = 0;
            this.ColorUtils = i;
            this.WakelockPlusApi = i2;
            this.ToggleMessage = Okio.IsEnabledMessage(source);
        }

        final void IsEnabledMessage() {
            int i = this.WakelockPlusApi;
            int i2 = this.IsEnabledMessage;
            if (i < i2) {
                if (i == 0) {
                    ColorUtilsCompanion();
                } else {
                    IsEnabledMessageCompanion(i2 - i);
                }
            }
        }

        private void ColorUtilsCompanion() {
            Arrays.fill(this.IsEnabledMessageCompanion, (Object) null);
            this.Messages_gKt = this.IsEnabledMessageCompanion.length - 1;
            this.FlutterError = 0;
            this.IsEnabledMessage = 0;
        }

        private int IsEnabledMessageCompanion(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.IsEnabledMessageCompanion.length;
                while (true) {
                    length--;
                    i2 = this.Messages_gKt;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    i -= this.IsEnabledMessageCompanion[length].ToggleMessageCompanion;
                    this.IsEnabledMessage -= this.IsEnabledMessageCompanion[length].ToggleMessageCompanion;
                    this.FlutterError--;
                    i3++;
                }
                Header[] headerArr = this.IsEnabledMessageCompanion;
                int i4 = i2 + 1;
                System.arraycopy(headerArr, i4, headerArr, i4 + i3, this.FlutterError);
                this.Messages_gKt += i3;
            }
            return i3;
        }

        static boolean ColorUtilsCompanion(int i) {
            return i >= 0 && i <= Hpack.ColorUtils.length - 1;
        }

        final void IsEnabledMessageCompanion(Header header) {
            this.ColorUtilsCompanion.add(header);
            int i = header.ToggleMessageCompanion;
            int i2 = this.WakelockPlusApi;
            if (i > i2) {
                ColorUtilsCompanion();
                return;
            }
            IsEnabledMessageCompanion((this.IsEnabledMessage + i) - i2);
            int i3 = this.FlutterError;
            Header[] headerArr = this.IsEnabledMessageCompanion;
            if (i3 + 1 > headerArr.length) {
                Header[] headerArr2 = new Header[headerArr.length * 2];
                System.arraycopy(headerArr, 0, headerArr2, headerArr.length, headerArr.length);
                this.Messages_gKt = this.IsEnabledMessageCompanion.length - 1;
                this.IsEnabledMessageCompanion = headerArr2;
            }
            int i4 = this.Messages_gKt;
            this.Messages_gKt = i4 - 1;
            this.IsEnabledMessageCompanion[i4] = header;
            this.FlutterError++;
            this.IsEnabledMessage += i;
        }

        final int IsEnabledMessageCompanion(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte bMessages_gKt = this.ToggleMessage.Messages_gKt();
                int i5 = bMessages_gKt & 255;
                if ((bMessages_gKt & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (bMessages_gKt & 127) << i4;
                i4 += 7;
            }
        }

        final ByteString IsEnabledMessageCompanion() throws IOException {
            byte bMessages_gKt = this.ToggleMessage.Messages_gKt();
            int i = bMessages_gKt & 255;
            int i2 = 0;
            boolean z = (bMessages_gKt & 128) == 128;
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, 127);
            if (z) {
                Huffman huffmanColorUtilsCompanion = Huffman.ColorUtilsCompanion();
                byte[] bArrIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(iIsEnabledMessageCompanion);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int i3 = 0;
                Huffman.Node node = huffmanColorUtilsCompanion.IsEnabledMessage;
                for (byte b : bArrIsEnabledMessage) {
                    i3 = (i3 << 8) | (b & 255);
                    i2 += 8;
                    while (i2 >= 8) {
                        node = node.ColorUtilsCompanion[(i3 >>> (i2 - 8)) & 255];
                        if (node.ColorUtilsCompanion == null) {
                            byteArrayOutputStream.write(node.FlutterError);
                            i2 -= node.ColorUtils;
                            node = huffmanColorUtilsCompanion.IsEnabledMessage;
                        } else {
                            i2 -= 8;
                        }
                    }
                }
                while (i2 > 0) {
                    Huffman.Node node2 = node.ColorUtilsCompanion[(i3 << (8 - i2)) & 255];
                    if (node2.ColorUtilsCompanion != null || node2.ColorUtils > i2) {
                        break;
                    }
                    byteArrayOutputStream.write(node2.FlutterError);
                    i2 -= node2.ColorUtils;
                    node = huffmanColorUtilsCompanion.IsEnabledMessage;
                }
                return ByteString.IsEnabledMessage(byteArrayOutputStream.toByteArray());
            }
            return this.ToggleMessage.ColorUtils(iIsEnabledMessageCompanion);
        }

        final ByteString ColorUtils(int i) throws IOException {
            if (i < 0 || i > Hpack.ColorUtils.length - 1) {
                int length = this.Messages_gKt + 1 + (i - Hpack.ColorUtils.length);
                if (length >= 0) {
                    Header[] headerArr = this.IsEnabledMessageCompanion;
                    if (length < headerArr.length) {
                        return headerArr[length].WakelockPlusApi;
                    }
                }
                StringBuilder sb = new StringBuilder("Header index too large ");
                sb.append(i + 1);
                throw new IOException(sb.toString());
            }
            return Hpack.ColorUtils[i].WakelockPlusApi;
        }
    }

    static final class Writer {
        Header[] ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        private boolean IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private int Messages_gKt;
        private final Buffer ToggleMessage;
        private int ToggleMessageCompanion;
        private int WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;

        Writer(Buffer buffer) {
            this(buffer, (byte) 0);
        }

        private Writer(Buffer buffer, byte b) {
            this.WakelockPlusApi = Integer.MAX_VALUE;
            this.ColorUtils = new Header[8];
            this.Messages_gKt = 7;
            this.ColorUtilsCompanion = 4096;
            this.ToggleMessageCompanion = 4096;
            this.WakelockPlusApiCompanion = false;
            this.ToggleMessage = buffer;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void ColorUtils(java.util.List<io.grpc.okhttp.internal.framed.Header> r13) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.framed.Hpack.Writer.ColorUtils(java.util.List):void");
        }

        private void IsEnabledMessage(int i, int i2, int i3) throws IOException {
            if (i < i2) {
                this.ToggleMessage.FlutterError(i | i3);
                return;
            }
            this.ToggleMessage.FlutterError(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.ToggleMessage.FlutterError(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.ToggleMessage.FlutterError(i4);
        }

        private void IsEnabledMessageCompanion(ByteString byteString) throws IOException {
            if (this.WakelockPlusApiCompanion) {
                Huffman.ColorUtilsCompanion();
                if (Huffman.ColorUtilsCompanion(byteString.WakelockPlusApiCompanion()) < byteString.ColorUtilsCompanion()) {
                    Buffer buffer = new Buffer();
                    Huffman.ColorUtilsCompanion();
                    Huffman.ColorUtils(byteString.WakelockPlusApiCompanion(), new Buffer$outputStream$1(buffer));
                    ByteString byteStringColorUtils = buffer.ColorUtils(buffer.size);
                    IsEnabledMessage(byteStringColorUtils.ColorUtilsCompanion(), 127, 128);
                    Buffer buffer2 = this.ToggleMessage;
                    Intrinsics.checkNotNullParameter(byteStringColorUtils, "");
                    byteStringColorUtils.ColorUtils(buffer2, 0, byteStringColorUtils.ColorUtilsCompanion());
                    return;
                }
            }
            IsEnabledMessage(byteString.ColorUtilsCompanion(), 127, 0);
            Buffer buffer3 = this.ToggleMessage;
            Intrinsics.checkNotNullParameter(byteString, "");
            byteString.ColorUtils(buffer3, 0, byteString.ColorUtilsCompanion());
        }

        private void IsEnabledMessageCompanion(Header header) {
            int i;
            int i2 = header.ToggleMessageCompanion;
            int i3 = this.ToggleMessageCompanion;
            if (i2 <= i3) {
                int i4 = (this.IsEnabledMessageCompanion + i2) - i3;
                if (i4 > 0) {
                    int length = this.ColorUtils.length - 1;
                    int i5 = 0;
                    while (true) {
                        i = this.Messages_gKt;
                        if (length < i || i4 <= 0) {
                            break;
                        }
                        i4 -= this.ColorUtils[length].ToggleMessageCompanion;
                        this.IsEnabledMessageCompanion -= this.ColorUtils[length].ToggleMessageCompanion;
                        this.FlutterError--;
                        i5++;
                        length--;
                    }
                    Header[] headerArr = this.ColorUtils;
                    int i6 = i + 1;
                    System.arraycopy(headerArr, i6, headerArr, i6 + i5, this.FlutterError);
                    this.Messages_gKt += i5;
                }
                int i7 = this.FlutterError;
                Header[] headerArr2 = this.ColorUtils;
                if (i7 + 1 > headerArr2.length) {
                    Header[] headerArr3 = new Header[headerArr2.length * 2];
                    System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                    this.Messages_gKt = this.ColorUtils.length - 1;
                    this.ColorUtils = headerArr3;
                }
                int i8 = this.Messages_gKt;
                this.Messages_gKt = i8 - 1;
                this.ColorUtils[i8] = header;
                this.FlutterError++;
                this.IsEnabledMessageCompanion += i2;
                return;
            }
            Arrays.fill(this.ColorUtils, (Object) null);
            this.Messages_gKt = this.ColorUtils.length - 1;
            this.FlutterError = 0;
            this.IsEnabledMessageCompanion = 0;
        }
    }

    static /* synthetic */ ByteString ColorUtilsCompanion(ByteString byteString) throws IOException {
        int iColorUtilsCompanion = byteString.ColorUtilsCompanion();
        for (int i = 0; i < iColorUtilsCompanion; i++) {
            byte bColorUtils = byteString.ColorUtils(i);
            if (bColorUtils >= 65 && bColorUtils <= 90) {
                StringBuilder sb = new StringBuilder("PROTOCOL_ERROR response malformed: mixed case name: ");
                String strColorUtils = byteString.utf8;
                if (strColorUtils == null) {
                    strColorUtils = Platform.ColorUtils(byteString.getData());
                    byteString.utf8 = strColorUtils;
                }
                sb.append(strColorUtils);
                throw new IOException(sb.toString());
            }
        }
        return byteString;
    }
}
