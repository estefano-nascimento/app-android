package com.bumptech.glide.disklrucache;

import android.os.Build;
import android.os.StrictMode;
import com.dynatrace.android.agent.Global;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class DiskLruCache implements Closeable {
    private final File ColorUtils;
    private final File FlutterError;
    private final File Messages_gKt;
    private Writer ToggleMessage;
    private final File WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private long WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private final LinkedHashMap<String, Entry> ToggleMessageCompanion = new LinkedHashMap<>(0, 0.75f, true);
    private long WakelockPlusApiCompanioncodec2 = 0;
    final ThreadPoolExecutor IsEnabledMessage = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DiskLruCacheThreadFactory(0));
    private final Callable<Void> ColorUtilsCompanion = new Callable<Void>() { // from class: com.bumptech.glide.disklrucache.DiskLruCache.1
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                if (DiskLruCache.this.ToggleMessage == null) {
                    return null;
                }
                DiskLruCache.this.FlutterError();
                if (DiskLruCache.this.ColorUtilsCompanion()) {
                    DiskLruCache.this.IsEnabledMessage();
                    DiskLruCache.Messages_gKt(DiskLruCache.this);
                }
                return null;
            }
        }
    };
    private final int IsEnabledMessageCompanion = 1;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    public static /* synthetic */ void IsEnabledMessage(DiskLruCache diskLruCache, Editor editor, boolean z) throws IOException {
        synchronized (diskLruCache) {
            Entry entry = editor.ColorUtils;
            if (entry.ColorUtils == editor) {
                if (z && !entry.ToggleMessage) {
                    for (int i = 0; i < diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda0; i++) {
                        if (editor.ColorUtilsCompanion[i]) {
                            if (!entry.IsEnabledMessage[i].exists()) {
                                IsEnabledMessage(DiskLruCache.this, editor, false);
                                return;
                            }
                        } else {
                            IsEnabledMessage(DiskLruCache.this, editor, false);
                            StringBuilder sb = new StringBuilder();
                            sb.append("Newly created entry didn't create value for index ");
                            sb.append(i);
                            throw new IllegalStateException(sb.toString());
                        }
                    }
                }
                for (int i2 = 0; i2 < diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda0; i2++) {
                    File file = entry.IsEnabledMessage[i2];
                    if (z) {
                        if (file.exists()) {
                            File file2 = entry.FlutterError[i2];
                            file.renameTo(file2);
                            long j = entry.WakelockPlusApiCompanion[i2];
                            long length = file2.length();
                            entry.WakelockPlusApiCompanion[i2] = length;
                            diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda1 = (diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda1 - j) + length;
                        }
                    } else if (file.exists() && !file.delete()) {
                        throw new IOException();
                    }
                }
                diskLruCache.WakelockPlusApiCodec++;
                entry.ColorUtils = null;
                if (!(entry.ToggleMessage | z)) {
                    diskLruCache.ToggleMessageCompanion.remove(entry.ColorUtilsCompanion);
                    diskLruCache.ToggleMessage.append((CharSequence) "REMOVE");
                    diskLruCache.ToggleMessage.append(' ');
                    diskLruCache.ToggleMessage.append((CharSequence) entry.ColorUtilsCompanion);
                    diskLruCache.ToggleMessage.append('\n');
                } else {
                    Entry.ColorUtils(entry);
                    diskLruCache.ToggleMessage.append((CharSequence) "CLEAN");
                    diskLruCache.ToggleMessage.append(' ');
                    diskLruCache.ToggleMessage.append((CharSequence) entry.ColorUtilsCompanion);
                    diskLruCache.ToggleMessage.append((CharSequence) entry.FlutterError());
                    diskLruCache.ToggleMessage.append('\n');
                    if (z) {
                        long j2 = diskLruCache.WakelockPlusApiCompanioncodec2;
                        diskLruCache.WakelockPlusApiCompanioncodec2 = 1 + j2;
                        entry.Messages_gKt = j2;
                    }
                }
                ColorUtilsCompanion(diskLruCache.ToggleMessage);
                if (diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda1 > diskLruCache.WakelockPlusApiCompanion || diskLruCache.ColorUtilsCompanion()) {
                    diskLruCache.IsEnabledMessage.submit(diskLruCache.ColorUtilsCompanion);
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    static /* synthetic */ int Messages_gKt(DiskLruCache diskLruCache) {
        diskLruCache.WakelockPlusApiCodec = 0;
        return 0;
    }

    private DiskLruCache(File file, int i, int i2, long j) {
        this.FlutterError = file;
        this.ColorUtils = new File(file, "journal");
        this.WakelockPlusApi = new File(file, "journal.tmp");
        this.Messages_gKt = new File(file, "journal.bkp");
        this.WakelockPlusApiCompanion = j;
    }

    public static DiskLruCache FlutterError(File file, long j) throws IOException {
        String strIsEnabledMessageCompanion;
        String strSubstring;
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else if (!file2.renameTo(file3)) {
                throw new IOException();
            }
        }
        DiskLruCache diskLruCache = new DiskLruCache(file, 1, 1, j);
        if (diskLruCache.ColorUtils.exists()) {
            try {
                StrictLineReader strictLineReader = new StrictLineReader(new FileInputStream(diskLruCache.ColorUtils), Util.FlutterError);
                try {
                    String strIsEnabledMessageCompanion2 = strictLineReader.IsEnabledMessageCompanion();
                    String strIsEnabledMessageCompanion3 = strictLineReader.IsEnabledMessageCompanion();
                    String strIsEnabledMessageCompanion4 = strictLineReader.IsEnabledMessageCompanion();
                    String strIsEnabledMessageCompanion5 = strictLineReader.IsEnabledMessageCompanion();
                    String strIsEnabledMessageCompanion6 = strictLineReader.IsEnabledMessageCompanion();
                    if (!"libcore.io.DiskLruCache".equals(strIsEnabledMessageCompanion2) || !"1".equals(strIsEnabledMessageCompanion3) || !Integer.toString(diskLruCache.IsEnabledMessageCompanion).equals(strIsEnabledMessageCompanion4) || !Integer.toString(diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda0).equals(strIsEnabledMessageCompanion5) || !"".equals(strIsEnabledMessageCompanion6)) {
                        StringBuilder sb = new StringBuilder("unexpected journal header: [");
                        sb.append(strIsEnabledMessageCompanion2);
                        sb.append(", ");
                        sb.append(strIsEnabledMessageCompanion3);
                        sb.append(", ");
                        sb.append(strIsEnabledMessageCompanion5);
                        sb.append(", ");
                        sb.append(strIsEnabledMessageCompanion6);
                        sb.append("]");
                        throw new IOException(sb.toString());
                    }
                    byte b = 0;
                    int i = 0;
                    while (true) {
                        try {
                            strIsEnabledMessageCompanion = strictLineReader.IsEnabledMessageCompanion();
                            int iIndexOf = strIsEnabledMessageCompanion.indexOf(32);
                            if (iIndexOf == -1) {
                                StringBuilder sb2 = new StringBuilder("unexpected journal line: ");
                                sb2.append(strIsEnabledMessageCompanion);
                                throw new IOException(sb2.toString());
                            }
                            int i2 = iIndexOf + 1;
                            int iIndexOf2 = strIsEnabledMessageCompanion.indexOf(32, i2);
                            if (iIndexOf2 == -1) {
                                strSubstring = strIsEnabledMessageCompanion.substring(i2);
                                if (iIndexOf == 6 && strIsEnabledMessageCompanion.startsWith("REMOVE")) {
                                    diskLruCache.ToggleMessageCompanion.remove(strSubstring);
                                }
                                i++;
                            } else {
                                strSubstring = strIsEnabledMessageCompanion.substring(i2, iIndexOf2);
                            }
                            Entry entry = diskLruCache.ToggleMessageCompanion.get(strSubstring);
                            if (entry == null) {
                                entry = new Entry(diskLruCache, strSubstring, b);
                                diskLruCache.ToggleMessageCompanion.put(strSubstring, entry);
                            }
                            if (iIndexOf2 != -1 && iIndexOf == 5 && strIsEnabledMessageCompanion.startsWith("CLEAN")) {
                                String[] strArrSplit = strIsEnabledMessageCompanion.substring(iIndexOf2 + 1).split(" ");
                                Entry.ColorUtils(entry);
                                entry.ColorUtils = null;
                                Entry.ColorUtilsCompanion(entry, strArrSplit);
                            } else if (iIndexOf2 == -1 && iIndexOf == 5 && strIsEnabledMessageCompanion.startsWith("DIRTY")) {
                                entry.ColorUtils = new Editor(diskLruCache, entry, b);
                            } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strIsEnabledMessageCompanion.startsWith("READ")) {
                                break;
                            }
                            i++;
                        } catch (EOFException unused) {
                            diskLruCache.WakelockPlusApiCodec = i - diskLruCache.ToggleMessageCompanion.size();
                            if (strictLineReader.FlutterError == -1) {
                                diskLruCache.IsEnabledMessage();
                            } else {
                                diskLruCache.ToggleMessage = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(diskLruCache.ColorUtils, true), Util.FlutterError));
                            }
                            Util.IsEnabledMessage(strictLineReader);
                            File file4 = diskLruCache.WakelockPlusApi;
                            if (file4.exists() && !file4.delete()) {
                                throw new IOException();
                            }
                            Iterator<Entry> it = diskLruCache.ToggleMessageCompanion.values().iterator();
                            while (it.hasNext()) {
                                Entry next = it.next();
                                if (next.ColorUtils == null) {
                                    for (int i3 = 0; i3 < diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda0; i3++) {
                                        diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda1 += next.WakelockPlusApiCompanion[i3];
                                    }
                                } else {
                                    next.ColorUtils = null;
                                    for (int i4 = 0; i4 < diskLruCache.WakelockPlusApiCompanionExternalSyntheticLambda0; i4++) {
                                        File file5 = next.FlutterError[i4];
                                        if (file5.exists() && !file5.delete()) {
                                            throw new IOException();
                                        }
                                        File file6 = next.IsEnabledMessage[i4];
                                        if (file6.exists() && !file6.delete()) {
                                            throw new IOException();
                                        }
                                    }
                                    it.remove();
                                }
                            }
                            return diskLruCache;
                        }
                    }
                    StringBuilder sb3 = new StringBuilder("unexpected journal line: ");
                    sb3.append(strIsEnabledMessageCompanion);
                    throw new IOException(sb3.toString());
                } catch (Throwable th) {
                    Util.IsEnabledMessage(strictLineReader);
                    throw th;
                }
            } catch (IOException e) {
                PrintStream printStream = System.out;
                StringBuilder sb4 = new StringBuilder("DiskLruCache ");
                sb4.append(file);
                sb4.append(" is corrupt: ");
                sb4.append(e.getMessage());
                sb4.append(", removing");
                printStream.println(sb4.toString());
                diskLruCache.close();
                Util.IsEnabledMessageCompanion(diskLruCache.FlutterError);
            }
        }
        file.mkdirs();
        DiskLruCache diskLruCache2 = new DiskLruCache(file, 1, 1, j);
        diskLruCache2.IsEnabledMessage();
        return diskLruCache2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessage() throws IOException {
        synchronized (this) {
            Writer writer = this.ToggleMessage;
            if (writer != null) {
                IsEnabledMessage(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.WakelockPlusApi), Util.FlutterError));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write(Global.NEWLINE);
                bufferedWriter.write("1");
                bufferedWriter.write(Global.NEWLINE);
                bufferedWriter.write(Integer.toString(this.IsEnabledMessageCompanion));
                bufferedWriter.write(Global.NEWLINE);
                bufferedWriter.write(Integer.toString(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
                bufferedWriter.write(Global.NEWLINE);
                bufferedWriter.write(Global.NEWLINE);
                for (Entry entry : this.ToggleMessageCompanion.values()) {
                    if (entry.ColorUtils != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("DIRTY ");
                        sb.append(entry.ColorUtilsCompanion);
                        sb.append('\n');
                        bufferedWriter.write(sb.toString());
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CLEAN ");
                        sb2.append(entry.ColorUtilsCompanion);
                        sb2.append(entry.FlutterError());
                        sb2.append('\n');
                        bufferedWriter.write(sb2.toString());
                    }
                }
                IsEnabledMessage(bufferedWriter);
                if (this.ColorUtils.exists()) {
                    File file = this.ColorUtils;
                    File file2 = this.Messages_gKt;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (this.WakelockPlusApi.renameTo(this.ColorUtils)) {
                    this.Messages_gKt.delete();
                    this.ToggleMessage = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.ColorUtils, true), Util.FlutterError));
                } else {
                    throw new IOException();
                }
            } catch (Throwable th) {
                IsEnabledMessage(bufferedWriter);
                throw th;
            }
        }
    }

    public final Value IsEnabledMessage(String str) throws IOException {
        synchronized (this) {
            if (this.ToggleMessage != null) {
                Entry entry = this.ToggleMessageCompanion.get(str);
                if (entry == null) {
                    return null;
                }
                if (!entry.ToggleMessage) {
                    return null;
                }
                for (File file : entry.FlutterError) {
                    if (!file.exists()) {
                        return null;
                    }
                }
                this.WakelockPlusApiCodec++;
                this.ToggleMessage.append((CharSequence) "READ");
                this.ToggleMessage.append(' ');
                this.ToggleMessage.append((CharSequence) str);
                this.ToggleMessage.append('\n');
                if (ColorUtilsCompanion()) {
                    this.IsEnabledMessage.submit(this.ColorUtilsCompanion);
                }
                return new Value(this, str, entry.Messages_gKt, entry.FlutterError, entry.WakelockPlusApiCompanion, (byte) 0);
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    public final Editor ColorUtilsCompanion(String str) throws IOException {
        synchronized (this) {
            if (this.ToggleMessage != null) {
                Entry entry = this.ToggleMessageCompanion.get(str);
                byte b = 0;
                if (entry == null) {
                    entry = new Entry(this, str, b);
                    this.ToggleMessageCompanion.put(str, entry);
                } else if (entry.ColorUtils != null) {
                    return null;
                }
                Editor editor = new Editor(this, entry, b);
                entry.ColorUtils = editor;
                this.ToggleMessage.append((CharSequence) "DIRTY");
                this.ToggleMessage.append(' ');
                this.ToggleMessage.append((CharSequence) str);
                this.ToggleMessage.append('\n');
                ColorUtilsCompanion(this.ToggleMessage);
                return editor;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ColorUtilsCompanion() {
        int i = this.WakelockPlusApiCodec;
        return i >= 2000 && i >= this.ToggleMessageCompanion.size();
    }

    private boolean IsEnabledMessageCompanion(String str) throws IOException {
        synchronized (this) {
            if (this.ToggleMessage != null) {
                Entry entry = this.ToggleMessageCompanion.get(str);
                if (entry != null && entry.ColorUtils == null) {
                    for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda0; i++) {
                        File file = entry.FlutterError[i];
                        if (file.exists() && !file.delete()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("failed to delete ");
                            sb.append(file);
                            throw new IOException(sb.toString());
                        }
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 -= entry.WakelockPlusApiCompanion[i];
                        entry.WakelockPlusApiCompanion[i] = 0;
                    }
                    this.WakelockPlusApiCodec++;
                    this.ToggleMessage.append((CharSequence) "REMOVE");
                    this.ToggleMessage.append(' ');
                    this.ToggleMessage.append((CharSequence) str);
                    this.ToggleMessage.append('\n');
                    this.ToggleMessageCompanion.remove(str);
                    if (ColorUtilsCompanion()) {
                        this.IsEnabledMessage.submit(this.ColorUtilsCompanion);
                    }
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this) {
            if (this.ToggleMessage == null) {
                return;
            }
            for (Entry entry : new ArrayList(this.ToggleMessageCompanion.values())) {
                if (entry.ColorUtils != null) {
                    Editor editor = entry.ColorUtils;
                    IsEnabledMessage(DiskLruCache.this, editor, false);
                }
            }
            FlutterError();
            IsEnabledMessage(this.ToggleMessage);
            this.ToggleMessage = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FlutterError() throws IOException {
        while (this.WakelockPlusApiCompanionExternalSyntheticLambda1 > this.WakelockPlusApiCompanion) {
            IsEnabledMessageCompanion(this.ToggleMessageCompanion.entrySet().iterator().next().getKey());
        }
    }

    private static void IsEnabledMessage(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    private static void ColorUtilsCompanion(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final class Value {
        private final long ColorUtils;
        private final String ColorUtilsCompanion;
        public final File[] IsEnabledMessage;
        private final long[] IsEnabledMessageCompanion;

        /* synthetic */ Value(DiskLruCache diskLruCache, String str, long j, File[] fileArr, long[] jArr, byte b) {
            this(str, j, fileArr, jArr);
        }

        private Value(String str, long j, File[] fileArr, long[] jArr) {
            this.ColorUtilsCompanion = str;
            this.ColorUtils = j;
            this.IsEnabledMessage = fileArr;
            this.IsEnabledMessageCompanion = jArr;
        }
    }

    public final class Editor {
        private final Entry ColorUtils;
        private final boolean[] ColorUtilsCompanion;
        public boolean IsEnabledMessage;

        /* synthetic */ Editor(DiskLruCache diskLruCache, Entry entry, byte b) {
            this(entry);
        }

        private Editor(Entry entry) {
            this.ColorUtils = entry;
            this.ColorUtilsCompanion = entry.ToggleMessage ? null : new boolean[DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0];
        }

        public final File IsEnabledMessageCompanion() throws IOException {
            File file;
            synchronized (DiskLruCache.this) {
                if (this.ColorUtils.ColorUtils != this) {
                    throw new IllegalStateException();
                }
                if (!this.ColorUtils.ToggleMessage) {
                    this.ColorUtilsCompanion[0] = true;
                }
                file = this.ColorUtils.IsEnabledMessage[0];
                if (!DiskLruCache.this.FlutterError.exists()) {
                    DiskLruCache.this.FlutterError.mkdirs();
                }
            }
            return file;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final class Entry {
        private Editor ColorUtils;
        private final String ColorUtilsCompanion;
        File[] FlutterError;
        File[] IsEnabledMessage;
        private long Messages_gKt;
        private boolean ToggleMessage;
        private final long[] WakelockPlusApiCompanion;

        /* synthetic */ Entry(DiskLruCache diskLruCache, String str, byte b) {
            this(str);
        }

        static /* synthetic */ boolean ColorUtils(Entry entry) {
            entry.ToggleMessage = true;
            return true;
        }

        private Entry(String str) {
            this.ColorUtilsCompanion = str;
            this.WakelockPlusApiCompanion = new long[DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0];
            this.FlutterError = new File[DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0];
            this.IsEnabledMessage = new File[DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0; i++) {
                sb.append(i);
                this.FlutterError[i] = new File(DiskLruCache.this.FlutterError, sb.toString());
                sb.append(".tmp");
                this.IsEnabledMessage[i] = new File(DiskLruCache.this.FlutterError, sb.toString());
                sb.setLength(length);
            }
        }

        public final String FlutterError() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.WakelockPlusApiCompanion) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        static /* synthetic */ void ColorUtilsCompanion(Entry entry, String[] strArr) throws IOException {
            if (strArr.length == DiskLruCache.this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                for (int i = 0; i < strArr.length; i++) {
                    try {
                        entry.WakelockPlusApiCompanion[i] = Long.parseLong(strArr[i]);
                    } catch (NumberFormatException unused) {
                        StringBuilder sb = new StringBuilder("unexpected journal line: ");
                        sb.append(Arrays.toString(strArr));
                        throw new IOException(sb.toString());
                    }
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder("unexpected journal line: ");
            sb2.append(Arrays.toString(strArr));
            throw new IOException(sb2.toString());
        }
    }

    static final class DiskLruCacheThreadFactory implements ThreadFactory {
        private DiskLruCacheThreadFactory() {
        }

        /* synthetic */ DiskLruCacheThreadFactory(byte b) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread;
            synchronized (this) {
                thread = new Thread(runnable, "glide-disk-lru-cache-thread");
                thread.setPriority(1);
            }
            return thread;
        }
    }
}
