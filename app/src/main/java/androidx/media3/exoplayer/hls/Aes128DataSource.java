package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceInputStream;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
class Aes128DataSource implements DataSource {
    private final byte[] ColorUtils;
    private final DataSource ColorUtilsCompanion;
    private final byte[] IsEnabledMessage;
    private CipherInputStream IsEnabledMessageCompanion;

    public Aes128DataSource(DataSource dataSource, byte[] bArr, byte[] bArr2) {
        this.ColorUtilsCompanion = dataSource;
        this.IsEnabledMessage = bArr;
        this.ColorUtils = bArr2;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtils(TransferListener transferListener) {
        Assertions.FlutterError(transferListener);
        this.ColorUtilsCompanion.ColorUtils(transferListener);
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws IOException {
        Assertions.FlutterError(this.IsEnabledMessageCompanion);
        int i3 = this.IsEnabledMessageCompanion.read(bArr, i, i2);
        if (i3 < 0) {
            return -1;
        }
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.datasource.DataSource
    public final Map<String, List<String>> ColorUtils() {
        return this.ColorUtilsCompanion.ColorUtils();
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws IOException {
        if (this.IsEnabledMessageCompanion != null) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.IsEnabledMessage, "AES"), new IvParameterSpec(this.ColorUtils));
                DataSourceInputStream dataSourceInputStream = new DataSourceInputStream(this.ColorUtilsCompanion, dataSpec);
                this.IsEnabledMessageCompanion = new CipherInputStream(dataSourceInputStream, cipher);
                dataSourceInputStream.ColorUtils();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }
}
