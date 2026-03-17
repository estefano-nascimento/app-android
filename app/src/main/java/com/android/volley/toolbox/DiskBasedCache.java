package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.volley.Cache;
import com.android.volley.Header;
import com.android.volley.VolleyLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DiskBasedCache implements Cache {
    private final int ColorUtilsCompanion;
    private long FlutterError;
    private final Map<String, CacheHeader> IsEnabledMessage;
    private final FileSupplier IsEnabledMessageCompanion;

    public interface FileSupplier {
        File IsEnabledMessageCompanion();
    }

    private DiskBasedCache(FileSupplier fileSupplier, byte b) {
        this.IsEnabledMessage = new LinkedHashMap(16, 0.75f, true);
        this.FlutterError = 0L;
        this.IsEnabledMessageCompanion = fileSupplier;
        this.ColorUtilsCompanion = 5242880;
    }

    public DiskBasedCache(FileSupplier fileSupplier) {
        this(fileSupplier, (byte) 0);
    }

    @Override // com.android.volley.Cache
    public void clear() {
        synchronized (this) {
            File[] fileArrListFiles = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            this.IsEnabledMessage.clear();
            this.FlutterError = 0L;
            VolleyLog.d("Cache cleared.", new Object[0]);
        }
    }

    @Override // com.android.volley.Cache
    public Cache.Entry get(String str) {
        synchronized (this) {
            CacheHeader cacheHeader = this.IsEnabledMessage.get(str);
            if (cacheHeader == null) {
                return null;
            }
            File file = new File(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), IsEnabledMessage(str));
            try {
                CountingInputStream countingInputStream = new CountingInputStream(new BufferedInputStream(new FileInputStream(file)), file.length());
                try {
                    CacheHeader cacheHeaderColorUtils = CacheHeader.ColorUtils(countingInputStream);
                    if (!TextUtils.equals(str, cacheHeaderColorUtils.FlutterError)) {
                        VolleyLog.d("%s: key=%s, found=%s", file.getAbsolutePath(), str, cacheHeaderColorUtils.FlutterError);
                        IsEnabledMessageCompanion(str);
                        return null;
                    }
                    byte[] bArrIsEnabledMessage = IsEnabledMessage(countingInputStream, countingInputStream.ColorUtils - countingInputStream.IsEnabledMessage);
                    Cache.Entry entry = new Cache.Entry();
                    entry.data = bArrIsEnabledMessage;
                    entry.etag = cacheHeader.IsEnabledMessage;
                    entry.serverDate = cacheHeader.ColorUtils;
                    entry.lastModified = cacheHeader.ColorUtilsCompanion;
                    entry.ttl = cacheHeader.ToggleMessageCompanion;
                    entry.softTtl = cacheHeader.Messages_gKt;
                    entry.responseHeaders = HttpHeaderParser.FlutterError(cacheHeader.IsEnabledMessageCompanion);
                    entry.allResponseHeaders = Collections.unmodifiableList(cacheHeader.IsEnabledMessageCompanion);
                    return entry;
                } finally {
                    countingInputStream.close();
                }
            } catch (IOException e) {
                VolleyLog.d("%s: %s", file.getAbsolutePath(), e.toString());
                remove(str);
                return null;
            }
        }
    }

    @Override // com.android.volley.Cache
    public void initialize() {
        long length;
        CountingInputStream countingInputStream;
        synchronized (this) {
            File fileIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            if (!fileIsEnabledMessageCompanion.exists()) {
                if (!fileIsEnabledMessageCompanion.mkdirs()) {
                    VolleyLog.e("Unable to create cache dir %s", fileIsEnabledMessageCompanion.getAbsolutePath());
                }
                return;
            }
            File[] fileArrListFiles = fileIsEnabledMessageCompanion.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                try {
                    length = file.length();
                    countingInputStream = new CountingInputStream(new BufferedInputStream(new FileInputStream(file)), length);
                } catch (IOException unused) {
                    file.delete();
                }
                try {
                    CacheHeader cacheHeaderColorUtils = CacheHeader.ColorUtils(countingInputStream);
                    cacheHeaderColorUtils.ToggleMessage = length;
                    ColorUtilsCompanion(cacheHeaderColorUtils.FlutterError, cacheHeaderColorUtils);
                    countingInputStream.close();
                } catch (Throwable th) {
                    countingInputStream.close();
                    throw th;
                }
            }
        }
    }

    @Override // com.android.volley.Cache
    public void invalidate(String str, boolean z) {
        synchronized (this) {
            Cache.Entry entry = get(str);
            if (entry != null) {
                entry.softTtl = 0L;
                if (z) {
                    entry.ttl = 0L;
                }
                put(str, entry);
            }
        }
    }

    @Override // com.android.volley.Cache
    public void put(String str, Cache.Entry entry) {
        BufferedOutputStream bufferedOutputStream;
        CacheHeader cacheHeader;
        synchronized (this) {
            if (this.FlutterError + ((long) entry.data.length) <= this.ColorUtilsCompanion || entry.data.length <= this.ColorUtilsCompanion * 0.9f) {
                File file = new File(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), IsEnabledMessage(str));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    cacheHeader = new CacheHeader(str, entry);
                } catch (IOException unused) {
                    if (!file.delete()) {
                        VolleyLog.d("Could not clean up file %s", file.getAbsolutePath());
                    }
                    if (!this.IsEnabledMessageCompanion.IsEnabledMessageCompanion().exists()) {
                        VolleyLog.d("Re-initializing cache after external clearing.", new Object[0]);
                        this.IsEnabledMessage.clear();
                        this.FlutterError = 0L;
                        initialize();
                    }
                }
                if (!cacheHeader.FlutterError(bufferedOutputStream)) {
                    bufferedOutputStream.close();
                    VolleyLog.d("Failed to write header for %s", file.getAbsolutePath());
                    throw new IOException();
                }
                bufferedOutputStream.write(entry.data);
                bufferedOutputStream.close();
                cacheHeader.ToggleMessage = file.length();
                ColorUtilsCompanion(str, cacheHeader);
                if (this.FlutterError >= this.ColorUtilsCompanion) {
                    if (VolleyLog.DEBUG) {
                        VolleyLog.v("Pruning old cache entries.", new Object[0]);
                    }
                    long j = this.FlutterError;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Iterator<Map.Entry<String, CacheHeader>> it = this.IsEnabledMessage.entrySet().iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        CacheHeader value = it.next().getValue();
                        if (new File(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), IsEnabledMessage(value.FlutterError)).delete()) {
                            this.FlutterError -= value.ToggleMessage;
                        } else {
                            VolleyLog.d("Could not delete cache entry for key=%s, filename=%s", value.FlutterError, IsEnabledMessage(value.FlutterError));
                        }
                        it.remove();
                        i++;
                        if (this.FlutterError < this.ColorUtilsCompanion * 0.9f) {
                            break;
                        }
                    }
                    if (VolleyLog.DEBUG) {
                        VolleyLog.v("pruned %d files, %d bytes, %d ms", Integer.valueOf(i), Long.valueOf(this.FlutterError - j), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                }
            }
        }
    }

    private static String IsEnabledMessage(String str) {
        int length = str.length() / 2;
        int iHashCode = str.substring(0, length).hashCode();
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(iHashCode));
        sb.append(String.valueOf(str.substring(length).hashCode()));
        return sb.toString();
    }

    private void ColorUtilsCompanion(String str, CacheHeader cacheHeader) {
        if (!this.IsEnabledMessage.containsKey(str)) {
            this.FlutterError += cacheHeader.ToggleMessage;
        } else {
            this.FlutterError += cacheHeader.ToggleMessage - this.IsEnabledMessage.get(str).ToggleMessage;
        }
        this.IsEnabledMessage.put(str, cacheHeader);
    }

    private void IsEnabledMessageCompanion(String str) {
        CacheHeader cacheHeaderRemove = this.IsEnabledMessage.remove(str);
        if (cacheHeaderRemove != null) {
            this.FlutterError -= cacheHeaderRemove.ToggleMessage;
        }
    }

    static class CacheHeader {
        final long ColorUtils;
        final long ColorUtilsCompanion;
        final String FlutterError;
        final String IsEnabledMessage;
        final List<Header> IsEnabledMessageCompanion;
        final long Messages_gKt;
        long ToggleMessage;
        final long ToggleMessageCompanion;

        private CacheHeader(String str, String str2, long j, long j2, long j3, long j4, List<Header> list) {
            this.FlutterError = str;
            this.IsEnabledMessage = "".equals(str2) ? null : str2;
            this.ColorUtils = j;
            this.ColorUtilsCompanion = j2;
            this.ToggleMessageCompanion = j3;
            this.Messages_gKt = j4;
            this.IsEnabledMessageCompanion = list;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        CacheHeader(String str, Cache.Entry entry) {
            List<Header> listIsEnabledMessageCompanion;
            String str2 = entry.etag;
            long j = entry.serverDate;
            long j2 = entry.lastModified;
            long j3 = entry.ttl;
            long j4 = entry.softTtl;
            if (entry.allResponseHeaders != null) {
                listIsEnabledMessageCompanion = entry.allResponseHeaders;
            } else {
                listIsEnabledMessageCompanion = HttpHeaderParser.IsEnabledMessageCompanion(entry.responseHeaders);
            }
            this(str, str2, j, j2, j3, j4, listIsEnabledMessageCompanion);
        }

        static CacheHeader ColorUtils(CountingInputStream countingInputStream) throws IOException {
            if (DiskBasedCache.ColorUtils((InputStream) countingInputStream) != 538247942) {
                throw new IOException();
            }
            return new CacheHeader(DiskBasedCache.FlutterError(countingInputStream), DiskBasedCache.FlutterError(countingInputStream), DiskBasedCache.IsEnabledMessageCompanion(countingInputStream), DiskBasedCache.IsEnabledMessageCompanion(countingInputStream), DiskBasedCache.IsEnabledMessageCompanion(countingInputStream), DiskBasedCache.IsEnabledMessageCompanion(countingInputStream), DiskBasedCache.ColorUtils(countingInputStream));
        }

        final boolean FlutterError(OutputStream outputStream) {
            try {
                DiskBasedCache.FlutterError(outputStream, 538247942);
                DiskBasedCache.IsEnabledMessage(outputStream, this.FlutterError);
                String str = this.IsEnabledMessage;
                if (str == null) {
                    str = "";
                }
                DiskBasedCache.IsEnabledMessage(outputStream, str);
                DiskBasedCache.FlutterError(outputStream, this.ColorUtils);
                DiskBasedCache.FlutterError(outputStream, this.ColorUtilsCompanion);
                DiskBasedCache.FlutterError(outputStream, this.ToggleMessageCompanion);
                DiskBasedCache.FlutterError(outputStream, this.Messages_gKt);
                DiskBasedCache.FlutterError(this.IsEnabledMessageCompanion, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                VolleyLog.d("%s", e.toString());
                return false;
            }
        }
    }

    static class CountingInputStream extends FilterInputStream {
        final long ColorUtils;
        long IsEnabledMessage;

        CountingInputStream(InputStream inputStream, long j) {
            super(inputStream);
            this.ColorUtils = j;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = super.read();
            if (i != -1) {
                this.IsEnabledMessage++;
            }
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = super.read(bArr, i, i2);
            if (i3 != -1) {
                this.IsEnabledMessage += (long) i3;
            }
            return i3;
        }
    }

    static void FlutterError(OutputStream outputStream, int i) throws IOException {
        outputStream.write(i & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static void FlutterError(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) j);
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static void IsEnabledMessage(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        FlutterError(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String FlutterError(CountingInputStream countingInputStream) throws IOException {
        return new String(IsEnabledMessage(countingInputStream, IsEnabledMessageCompanion(countingInputStream)), "UTF-8");
    }

    static void FlutterError(List<Header> list, OutputStream outputStream) throws IOException {
        if (list != null) {
            FlutterError(outputStream, list.size());
            for (Header header : list) {
                byte[] bytes = header.getName().getBytes("UTF-8");
                FlutterError(outputStream, bytes.length);
                outputStream.write(bytes, 0, bytes.length);
                byte[] bytes2 = header.getValue().getBytes("UTF-8");
                FlutterError(outputStream, bytes2.length);
                outputStream.write(bytes2, 0, bytes2.length);
            }
            return;
        }
        FlutterError(outputStream, 0);
    }

    static List<Header> ColorUtils(CountingInputStream countingInputStream) throws IOException {
        int iColorUtils = ColorUtils((InputStream) countingInputStream);
        if (iColorUtils < 0) {
            StringBuilder sb = new StringBuilder("readHeaderList size=");
            sb.append(iColorUtils);
            throw new IOException(sb.toString());
        }
        List<Header> listEmptyList = iColorUtils == 0 ? Collections.emptyList() : new ArrayList<>();
        for (int i = 0; i < iColorUtils; i++) {
            listEmptyList.add(new Header(new String(IsEnabledMessage(countingInputStream, IsEnabledMessageCompanion(countingInputStream)), "UTF-8").intern(), new String(IsEnabledMessage(countingInputStream, IsEnabledMessageCompanion(countingInputStream)), "UTF-8").intern()));
        }
        return listEmptyList;
    }

    static int ColorUtils(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i == -1) {
            throw new EOFException();
        }
        int i2 = inputStream.read();
        if (i2 == -1) {
            throw new EOFException();
        }
        int i3 = inputStream.read();
        if (i3 == -1) {
            throw new EOFException();
        }
        int i4 = inputStream.read();
        if (i4 != -1) {
            return (i4 << 24) | i | (i2 << 8) | (i3 << 16);
        }
        throw new EOFException();
    }

    static long IsEnabledMessageCompanion(InputStream inputStream) throws IOException {
        int i = inputStream.read();
        if (i == -1) {
            throw new EOFException();
        }
        long j = i;
        int i2 = inputStream.read();
        if (i2 == -1) {
            throw new EOFException();
        }
        long j2 = i2;
        int i3 = inputStream.read();
        if (i3 == -1) {
            throw new EOFException();
        }
        long j3 = i3;
        int i4 = inputStream.read();
        if (i4 == -1) {
            throw new EOFException();
        }
        long j4 = i4;
        int i5 = inputStream.read();
        if (i5 == -1) {
            throw new EOFException();
        }
        long j5 = i5;
        int i6 = inputStream.read();
        if (i6 == -1) {
            throw new EOFException();
        }
        long j6 = i6;
        int i7 = inputStream.read();
        if (i7 == -1) {
            throw new EOFException();
        }
        long j7 = (j & 255) | ((j2 & 255) << 8) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((j6 & 255) << 40) | ((((long) i7) & 255) << 48);
        int i8 = inputStream.read();
        if (i8 != -1) {
            return ((((long) i8) & 255) << 56) | j7;
        }
        throw new EOFException();
    }

    private static byte[] IsEnabledMessage(CountingInputStream countingInputStream, long j) throws IOException {
        long j2 = countingInputStream.ColorUtils - countingInputStream.IsEnabledMessage;
        if (j >= 0 && j <= j2) {
            int i = (int) j;
            if (i == j) {
                byte[] bArr = new byte[i];
                new DataInputStream(countingInputStream).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb = new StringBuilder("streamToBytes length=");
        sb.append(j);
        sb.append(", maxLength=");
        sb.append(j2);
        throw new IOException(sb.toString());
    }

    @Override // com.android.volley.Cache
    public void remove(String str) {
        synchronized (this) {
            boolean zDelete = new File(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(), IsEnabledMessage(str)).delete();
            IsEnabledMessageCompanion(str);
            if (!zDelete) {
                VolleyLog.d("Could not delete cache entry for key=%s, filename=%s", str, IsEnabledMessage(str));
            }
        }
    }

    /* JADX INFO: renamed from: com.android.volley.toolbox.DiskBasedCache$1, reason: invalid class name */
    class AnonymousClass1 implements FileSupplier {
        final /* synthetic */ File IsEnabledMessage;

        @Override // com.android.volley.toolbox.DiskBasedCache.FileSupplier
        public final File IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }
}
