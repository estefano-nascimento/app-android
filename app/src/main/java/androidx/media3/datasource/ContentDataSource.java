package androidx.media3.datasource;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes6.dex */
public final class ContentDataSource extends BaseDataSource {
    private FileInputStream ColorUtils;
    private AssetFileDescriptor ColorUtilsCompanion;
    private final ContentResolver FlutterError;
    private boolean IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private Uri WakelockPlusApi;

    public static class ContentDataSourceException extends DataSourceException {
        public ContentDataSourceException(IOException iOException, int i) {
            super(iOException, i);
        }
    }

    public ContentDataSource(Context context) {
        super(false);
        this.FlutterError = context.getContentResolver();
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws ContentDataSourceException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = dataSpec.WakelockPlusApi.normalizeScheme();
            this.WakelockPlusApi = uriNormalizeScheme;
            FlutterError(dataSpec);
            if ("content".equals(uriNormalizeScheme.getScheme())) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.FlutterError.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.FlutterError.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.ColorUtilsCompanion = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                StringBuilder sb = new StringBuilder("Could not open file descriptor for: ");
                sb.append(uriNormalizeScheme);
                throw new ContentDataSourceException(new IOException(sb.toString()), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.ColorUtils = fileInputStream;
            if (length != -1 && dataSpec.ToggleMessage > length) {
                throw new ContentDataSourceException(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(dataSpec.ToggleMessage + startOffset) - startOffset;
            if (jSkip != dataSpec.ToggleMessage) {
                throw new ContentDataSourceException(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.IsEnabledMessageCompanion = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.IsEnabledMessageCompanion = jPosition;
                    if (jPosition < 0) {
                        throw new ContentDataSourceException(null, 2008);
                    }
                }
            } else {
                long j = length - jSkip;
                this.IsEnabledMessageCompanion = j;
                if (j < 0) {
                    throw new ContentDataSourceException(null, 2008);
                }
            }
            if (dataSpec.ToggleMessageCompanion != -1) {
                long j2 = this.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion = j2 == -1 ? dataSpec.ToggleMessageCompanion : Math.min(j2, dataSpec.ToggleMessageCompanion);
            }
            this.IsEnabledMessage = true;
            ColorUtils(dataSpec);
            return dataSpec.ToggleMessageCompanion != -1 ? dataSpec.ToggleMessageCompanion : this.IsEnabledMessageCompanion;
        } catch (ContentDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new ContentDataSourceException(e2, e2 instanceof FileNotFoundException ? PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws ContentDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.IsEnabledMessageCompanion;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new ContentDataSourceException(e, 2000);
            }
        }
        int i3 = ((FileInputStream) Util.ColorUtilsCompanion(this.ColorUtils)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.IsEnabledMessageCompanion;
        if (j2 != -1) {
            this.IsEnabledMessageCompanion = j2 - ((long) i3);
        }
        ColorUtilsCompanion(i3);
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws ContentDataSourceException {
        this.WakelockPlusApi = null;
        try {
            try {
                FileInputStream fileInputStream = this.ColorUtils;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.ColorUtils = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.ColorUtilsCompanion;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSourceException(e, 2000);
                    }
                } finally {
                    this.ColorUtilsCompanion = null;
                    if (this.IsEnabledMessage) {
                        this.IsEnabledMessage = false;
                        B_();
                    }
                }
            } catch (Throwable th) {
                this.ColorUtils = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.ColorUtilsCompanion;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.ColorUtilsCompanion = null;
                        if (this.IsEnabledMessage) {
                            this.IsEnabledMessage = false;
                            B_();
                        }
                        throw th;
                    } finally {
                        this.ColorUtilsCompanion = null;
                        if (this.IsEnabledMessage) {
                            this.IsEnabledMessage = false;
                            B_();
                        }
                    }
                } catch (IOException e2) {
                    throw new ContentDataSourceException(e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new ContentDataSourceException(e3, 2000);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        return this.WakelockPlusApi;
    }
}
