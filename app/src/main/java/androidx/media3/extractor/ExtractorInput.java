package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ExtractorInput extends DataReader {
    long ColorUtils();

    boolean ColorUtils(byte[] bArr, int i, int i2, boolean z) throws IOException;

    @Override // androidx.media3.common.DataReader
    int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException;

    long ColorUtilsCompanion();

    boolean ColorUtilsCompanion(byte[] bArr, int i, int i2, boolean z) throws IOException;

    int FlutterError(int i) throws IOException;

    int FlutterError(byte[] bArr, int i, int i2) throws IOException;

    long FlutterError();

    boolean FlutterError(int i, boolean z) throws IOException;

    void IsEnabledMessage(int i) throws IOException;

    void IsEnabledMessage(byte[] bArr, int i, int i2) throws IOException;

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int i) throws IOException;

    void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) throws IOException;
}
