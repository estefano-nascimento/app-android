package androidx.media3.extractor.metadata.dvbsi;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    public final Metadata FlutterError(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            ParsableBitArray parsableBitArray = new ParsableBitArray(byteBuffer.array(), byteBuffer.limit());
            int i = 12;
            parsableBitArray.ColorUtils(12);
            int iIsEnabledMessage = parsableBitArray.IsEnabledMessage(12);
            Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
            int i2 = parsableBitArray.FlutterError;
            parsableBitArray.ColorUtils(44);
            parsableBitArray.IsEnabledMessageCompanion(parsableBitArray.IsEnabledMessage(12));
            parsableBitArray.ColorUtils(16);
            ArrayList arrayList = new ArrayList();
            while (true) {
                Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
                if (parsableBitArray.FlutterError >= (i2 + iIsEnabledMessage) - 4) {
                    break;
                }
                parsableBitArray.ColorUtils(48);
                int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(8);
                parsableBitArray.ColorUtils(4);
                int iIsEnabledMessage3 = parsableBitArray.IsEnabledMessage(i);
                Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
                int i3 = parsableBitArray.FlutterError + iIsEnabledMessage3;
                String str = null;
                String str2 = null;
                while (true) {
                    Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
                    if (parsableBitArray.FlutterError >= i3) {
                        break;
                    }
                    int iIsEnabledMessage4 = parsableBitArray.IsEnabledMessage(8);
                    int iIsEnabledMessage5 = parsableBitArray.IsEnabledMessage(8);
                    Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
                    int i4 = parsableBitArray.FlutterError + iIsEnabledMessage5;
                    if (iIsEnabledMessage4 == 2) {
                        int iIsEnabledMessage6 = parsableBitArray.IsEnabledMessage(16);
                        parsableBitArray.ColorUtils(8);
                        if (iIsEnabledMessage6 == 3) {
                            while (true) {
                                Assertions.FlutterError(parsableBitArray.IsEnabledMessage == 0);
                                if (parsableBitArray.FlutterError < i4) {
                                    int iIsEnabledMessage7 = parsableBitArray.IsEnabledMessage(8);
                                    Charset charset = Charsets.US_ASCII;
                                    byte[] bArr = new byte[iIsEnabledMessage7];
                                    parsableBitArray.FlutterError(bArr, iIsEnabledMessage7);
                                    String str3 = new String(bArr, charset);
                                    int iIsEnabledMessage8 = parsableBitArray.IsEnabledMessage(8);
                                    for (int i5 = 0; i5 < iIsEnabledMessage8; i5++) {
                                        parsableBitArray.IsEnabledMessageCompanion(parsableBitArray.IsEnabledMessage(8));
                                    }
                                    str = str3;
                                }
                            }
                        }
                    } else if (iIsEnabledMessage4 == 21) {
                        Charset charset2 = Charsets.US_ASCII;
                        byte[] bArr2 = new byte[iIsEnabledMessage5];
                        parsableBitArray.FlutterError(bArr2, iIsEnabledMessage5);
                        str2 = new String(bArr2, charset2);
                    }
                    int i6 = i4 * 8;
                    int i7 = i6 / 8;
                    parsableBitArray.FlutterError = i7;
                    parsableBitArray.IsEnabledMessage = i6 - (i7 * 8);
                    parsableBitArray.FlutterError();
                }
                int i8 = i3 * 8;
                int i9 = i8 / 8;
                parsableBitArray.FlutterError = i9;
                parsableBitArray.IsEnabledMessage = i8 - (i9 * 8);
                parsableBitArray.FlutterError();
                if (str != null && str2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(str2);
                    arrayList.add(new AppInfoTable(iIsEnabledMessage2, sb.toString()));
                }
                i = 12;
            }
            if (!arrayList.isEmpty()) {
                return new Metadata(arrayList);
            }
        }
        return null;
    }
}
