package io.grpc;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.io.BaseEncoding;
import io.grpc.Metadata;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalMetadata {
    public static final Charset ColorUtils = Charset.forName(C.ASCII_NAME);
    public static final BaseEncoding IsEnabledMessage = Metadata.ColorUtils;

    public interface TrustedAsciiMarshaller<T> extends Metadata.TrustedAsciiMarshaller<T> {
    }

    public static <T> Metadata.Key<T> ColorUtilsCompanion(String str, TrustedAsciiMarshaller<T> trustedAsciiMarshaller) {
        boolean z = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z = true;
        }
        return Metadata.Key.ColorUtilsCompanion(str, z, trustedAsciiMarshaller);
    }

    public static Metadata IsEnabledMessageCompanion(byte[]... bArr) {
        return new Metadata(bArr);
    }

    public static int FlutterError(Metadata metadata) {
        return metadata.FlutterError;
    }

    public static byte[][] IsEnabledMessage(Metadata metadata) {
        byte[] bArrColorUtils;
        byte[][] bArr = new byte[metadata.FlutterError * 2][];
        Object[] objArr = metadata.IsEnabledMessageCompanion;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, metadata.FlutterError * 2);
        } else {
            for (int i = 0; i < metadata.FlutterError; i++) {
                int i2 = i * 2;
                bArr[i2] = (byte[]) metadata.IsEnabledMessageCompanion[i2];
                int i3 = i2 + 1;
                Object obj = metadata.IsEnabledMessageCompanion[i3];
                if (obj instanceof byte[]) {
                    bArrColorUtils = (byte[]) obj;
                } else {
                    bArrColorUtils = ((Metadata.LazyValue) obj).ColorUtils();
                }
                bArr[i3] = bArrColorUtils;
            }
        }
        return bArr;
    }
}
