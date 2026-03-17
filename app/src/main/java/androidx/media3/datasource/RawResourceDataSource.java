package androidx.media3.datasource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.dynatrace.android.agent.Global;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class RawResourceDataSource extends BaseDataSource {
    private InputStream ColorUtils;
    private DataSpec ColorUtilsCompanion;
    private long FlutterError;
    private AssetFileDescriptor IsEnabledMessage;
    private final Context IsEnabledMessageCompanion;
    private boolean WakelockPlusApiCompanion;

    public static class RawResourceDataSourceException extends DataSourceException {
        @Deprecated
        public RawResourceDataSourceException(String str) {
            super(str, null, 2000);
        }

        public RawResourceDataSourceException(String str, Throwable th, int i) {
            super(str, th, i);
        }
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.IsEnabledMessageCompanion = context.getApplicationContext();
    }

    @Override // androidx.media3.datasource.DataSource
    public final long ColorUtilsCompanion(DataSpec dataSpec) throws RawResourceDataSourceException {
        this.ColorUtilsCompanion = dataSpec;
        FlutterError(dataSpec);
        AssetFileDescriptor assetFileDescriptorColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, dataSpec);
        this.IsEnabledMessage = assetFileDescriptorColorUtilsCompanion;
        long length = assetFileDescriptorColorUtilsCompanion.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.IsEnabledMessage.getFileDescriptor());
        this.ColorUtils = fileInputStream;
        if (length != -1) {
            try {
                if (dataSpec.ToggleMessage > length) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            } catch (RawResourceDataSourceException e) {
                throw e;
            } catch (IOException e2) {
                throw new RawResourceDataSourceException(null, e2, 2000);
            }
        }
        long startOffset = this.IsEnabledMessage.getStartOffset();
        long jSkip = fileInputStream.skip(dataSpec.ToggleMessage + startOffset) - startOffset;
        if (jSkip != dataSpec.ToggleMessage) {
            throw new RawResourceDataSourceException(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.FlutterError = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.FlutterError = size;
                if (size < 0) {
                    throw new RawResourceDataSourceException(null, null, 2008);
                }
            }
        } else {
            long j = length - jSkip;
            this.FlutterError = j;
            if (j < 0) {
                throw new DataSourceException(2008);
            }
        }
        if (dataSpec.ToggleMessageCompanion != -1) {
            long j2 = this.FlutterError;
            this.FlutterError = j2 == -1 ? dataSpec.ToggleMessageCompanion : Math.min(j2, dataSpec.ToggleMessageCompanion);
        }
        this.WakelockPlusApiCompanion = true;
        ColorUtils(dataSpec);
        return dataSpec.ToggleMessageCompanion != -1 ? dataSpec.ToggleMessageCompanion : this.FlutterError;
    }

    private static AssetFileDescriptor ColorUtilsCompanion(Context context, DataSpec dataSpec) throws RawResourceDataSourceException {
        String host;
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = dataSpec.WakelockPlusApi.normalizeScheme();
        if (TextUtils.equals(com.appsamurai.storyly.exoplayer2.datasource.upstream.RawResourceDataSource.RAW_RESOURCE_SCHEME, uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() == 1) {
                identifier = IsEnabledMessage(pathSegments.get(0));
            } else {
                StringBuilder sb = new StringBuilder("rawresource:// URI must have exactly one path element, found ");
                sb.append(pathSegments.size());
                throw new RawResourceDataSourceException(sb.toString());
            }
        } else if (TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
            String strSubstring = (String) Assertions.FlutterError(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            if (TextUtils.isEmpty(uriNormalizeScheme.getHost())) {
                host = context.getPackageName();
            } else {
                host = uriNormalizeScheme.getHost();
            }
            if (host.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(host);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new RawResourceDataSourceException("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = IsEnabledMessage(strSubstring);
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(host);
                sb2.append(Global.COLON);
                sb2.append(strSubstring);
                identifier = resourcesForApplication.getIdentifier(sb2.toString(), "raw", null);
                if (identifier == 0) {
                    throw new RawResourceDataSourceException("Resource not found.", null, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
                }
            }
        } else {
            StringBuilder sb3 = new StringBuilder("Unsupported URI scheme (");
            sb3.append(uriNormalizeScheme.getScheme());
            sb3.append("). Only android.resource is supported.");
            throw new RawResourceDataSourceException(sb3.toString(), null, 1004);
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            StringBuilder sb4 = new StringBuilder("Resource is compressed: ");
            sb4.append(uriNormalizeScheme);
            throw new RawResourceDataSourceException(sb4.toString(), null, 2000);
        } catch (Resources.NotFoundException e2) {
            throw new RawResourceDataSourceException(null, e2, PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND);
        }
    }

    private static int IsEnabledMessage(String str) throws RawResourceDataSourceException {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new RawResourceDataSourceException("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int ColorUtilsCompanion(byte[] bArr, int i, int i2) throws RawResourceDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.FlutterError;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new RawResourceDataSourceException(null, e, 2000);
            }
        }
        int i3 = ((InputStream) Util.ColorUtilsCompanion(this.ColorUtils)).read(bArr, i, i2);
        if (i3 == -1) {
            if (this.FlutterError == -1) {
                return -1;
            }
            throw new RawResourceDataSourceException("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j2 = this.FlutterError;
        if (j2 != -1) {
            this.FlutterError = j2 - ((long) i3);
        }
        ColorUtilsCompanion(i3);
        return i3;
    }

    @Override // androidx.media3.datasource.DataSource
    public final Uri IsEnabledMessageCompanion() {
        DataSpec dataSpec = this.ColorUtilsCompanion;
        if (dataSpec != null) {
            return dataSpec.WakelockPlusApi;
        }
        return null;
    }

    @Override // androidx.media3.datasource.DataSource
    public final void ColorUtilsCompanion() throws RawResourceDataSourceException {
        this.ColorUtilsCompanion = null;
        try {
            try {
                InputStream inputStream = this.ColorUtils;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.ColorUtils = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.IsEnabledMessage;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSourceException(null, e, 2000);
                    }
                } finally {
                    this.IsEnabledMessage = null;
                    if (this.WakelockPlusApiCompanion) {
                        this.WakelockPlusApiCompanion = false;
                        B_();
                    }
                }
            } catch (Throwable th) {
                this.ColorUtils = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor2 = this.IsEnabledMessage;
                        if (assetFileDescriptor2 != null) {
                            assetFileDescriptor2.close();
                        }
                        this.IsEnabledMessage = null;
                        if (this.WakelockPlusApiCompanion) {
                            this.WakelockPlusApiCompanion = false;
                            B_();
                        }
                        throw th;
                    } finally {
                        this.IsEnabledMessage = null;
                        if (this.WakelockPlusApiCompanion) {
                            this.WakelockPlusApiCompanion = false;
                            B_();
                        }
                    }
                } catch (IOException e2) {
                    throw new RawResourceDataSourceException(null, e2, 2000);
                }
            }
        } catch (IOException e3) {
            throw new RawResourceDataSourceException(null, e3, 2000);
        }
    }
}
