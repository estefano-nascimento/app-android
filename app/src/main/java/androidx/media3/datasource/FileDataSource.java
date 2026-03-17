package androidx.media3.datasource;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes6.dex */
public final class FileDataSource extends BaseDataSource {
    private boolean ColorUtils;
    private RandomAccessFile ColorUtilsCompanion;
    private long FlutterError;
    private Uri IsEnabledMessageCompanion;

    public static class FileDataSourceException extends DataSourceException {
        public FileDataSourceException(Throwable th, int i) {
            super(th, i);
        }

        public FileDataSourceException(String str, Throwable th, int i) {
            super(str, th, i);
        }
    }

    public FileDataSource() {
        super(false);
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws FileDataSourceException {
        Uri uri = dataSpec.WakelockPlusApi;
        this.IsEnabledMessageCompanion = uri;
        FlutterError(dataSpec);
        RandomAccessFile randomAccessFileIsEnabledMessage = IsEnabledMessage(uri);
        this.ColorUtilsCompanion = randomAccessFileIsEnabledMessage;
        try {
            randomAccessFileIsEnabledMessage.seek(dataSpec.ToggleMessage);
            long length = dataSpec.ToggleMessageCompanion == -1 ? this.ColorUtilsCompanion.length() - dataSpec.ToggleMessage : dataSpec.ToggleMessageCompanion;
            this.FlutterError = length;
            if (length < 0) {
                throw new FileDataSourceException(null, null, 2008);
            }
            this.ColorUtils = true;
            ColorUtils(dataSpec);
            return this.FlutterError;
        } catch (IOException e) {
            throw new FileDataSourceException(e, 2000);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws FileDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.FlutterError == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).read(bArr, i, (int) Math.min(this.FlutterError, i2));
            if (i3 > 0) {
                this.FlutterError -= (long) i3;
                ColorUtilsCompanion(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new FileDataSourceException(e, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws FileDataSourceException {
        this.IsEnabledMessageCompanion = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.ColorUtilsCompanion;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new FileDataSourceException(e, 2000);
            }
        } finally {
            this.ColorUtilsCompanion = null;
            if (this.ColorUtils) {
                this.ColorUtils = false;
                B_();
            }
        }
    }

    private static RandomAccessFile IsEnabledMessage(Uri uri) throws FileDataSourceException {
        int i = PlaybackException.ERROR_CODE_IO_NO_PERMISSION;
        try {
            return new RandomAccessFile((String) Assertions.FlutterError(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new FileDataSourceException(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
            }
            if (Util.ToggleMessage < 21 || !Api21.IsEnabledMessage(e.getCause())) {
                i = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new FileDataSourceException(e, i);
        } catch (SecurityException e2) {
            throw new FileDataSourceException(e2, PlaybackException.ERROR_CODE_IO_NO_PERMISSION);
        } catch (RuntimeException e3) {
            throw new FileDataSourceException(e3, 2000);
        }
    }

    static final class Api21 {
        private Api21() {
        }

        public static boolean IsEnabledMessage(Throwable th) {
            return (th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.EACCES;
        }
    }

    public static final class Factory implements DataSource.Factory {
        private TransferListener ColorUtilsCompanion;

        @Override // androidx.media3.datasource.DataSource.Factory
        public final /* synthetic */ DataSource IsEnabledMessage() {
            FileDataSource fileDataSource = new FileDataSource();
            TransferListener transferListener = this.ColorUtilsCompanion;
            if (transferListener != null) {
                fileDataSource.ColorUtils(transferListener);
            }
            return fileDataSource;
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
