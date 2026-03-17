package com.adobe.marketing.mobile.internal.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.dynatrace.android.agent.Global;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\tJ\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010("}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/FileUtils;", "", "<init>", "()V", "Ljava/io/File;", "src", "dest", "", "copyFile", "(Ljava/io/File;Ljava/io/File;)V", "fileToDelete", "", "recursive", "deleteFile", "(Ljava/io/File;Z)Z", "zipFile", "", "outputDirectoryPath", "extractFromZip", "(Ljava/io/File;Ljava/lang/String;)Z", Constants.FILE, "isReadable", "(Ljava/io/File;)Z", "directory", "isWritableDirectory", "moveFile", "readAsString", "(Ljava/io/File;)Ljava/lang/String;", "Ljava/io/InputStream;", "inputStream", "append", "readInputStreamIntoFile", "(Ljava/io/File;Ljava/io/InputStream;Z)Z", "filePath", "removeRelativePath", "(Ljava/lang/String;)Ljava/lang/String;", "", "MAX_BUFFER_SIZE", "I", "TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FileUtils {
    public static final FileUtils INSTANCE = new FileUtils();
    private static final int MAX_BUFFER_SIZE = 4096;
    public static final String TAG = "FileUtils";

    private FileUtils() {
    }

    @JvmStatic
    public static final boolean isWritableDirectory(File directory) {
        return directory != null && directory.isDirectory() && directory.canWrite();
    }

    @JvmStatic
    public static final String readAsString(File file) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        if (!isReadable(file)) {
            StringBuilder sb = new StringBuilder("Failed to read file: (");
            sb.append(file);
            sb.append(')');
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb.toString(), new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8));
            try {
                bufferedReader2 = bufferedReader;
            } finally {
            }
        } catch (Exception e) {
            StringBuilder sb3 = new StringBuilder("Failed to read ");
            sb3.append(file);
            sb3.append(" contents. ");
            sb3.append(e);
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb3.toString(), new Object[0]);
            return null;
        }
        while (true) {
            String line = bufferedReader2.readLine();
            if (line != null) {
                sb2.append(line);
            } else {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                return sb2.toString();
            }
            StringBuilder sb32 = new StringBuilder("Failed to read ");
            sb32.append(file);
            sb32.append(" contents. ");
            sb32.append(e);
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb32.toString(), new Object[0]);
            return null;
        }
    }

    @JvmStatic
    public static final boolean isReadable(File file) {
        if (file != null) {
            try {
                if (file.exists() && file.canRead() && file.isFile()) {
                    return true;
                }
            } catch (SecurityException e) {
                StringBuilder sb = new StringBuilder("Failed to read file (");
                sb.append(e);
                sb.append(')');
                Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb.toString(), new Object[0]);
                return false;
            }
        }
        StringBuilder sb2 = new StringBuilder("File does not exist or doesn't have read permission ");
        sb2.append(file);
        Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb2.toString(), new Object[0]);
        return false;
    }

    @JvmStatic
    public static final boolean readInputStreamIntoFile(File file, InputStream inputStream, boolean append) {
        Intrinsics.checkNotNullParameter(inputStream, "");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, append);
            try {
                ByteStreamsKt.copyTo(inputStream, fileOutputStream, 4096);
                CloseableKt.closeFinally(fileOutputStream, null);
                return true;
            } finally {
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Unexpected exception while attempting to write to file: ");
            sb.append(file != null ? file.getPath() : null);
            sb.append(" (");
            sb.append(e);
            sb.append(')');
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb.toString(), new Object[0]);
            return false;
        }
    }

    @JvmStatic
    public static final boolean extractFromZip(File zipFile, String outputDirectoryPath) {
        Intrinsics.checkNotNullParameter(outputDirectoryPath, "");
        if (zipFile == null) {
            return false;
        }
        File file = new File(outputDirectoryPath);
        if (!file.exists() && !file.mkdir()) {
            StringBuilder sb = new StringBuilder("Could not create the output directory ");
            sb.append(outputDirectoryPath);
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb.toString(), new Object[0]);
            return false;
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(zipFile));
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                ZipEntry nextEntry = zipInputStream2.getNextEntry();
                String canonicalPath = file.getCanonicalPath();
                if (nextEntry == null) {
                    Log.debug(CoreConstants.LOG_TAG, "FileUtils", "Zip file was invalid", new Object[0]);
                    CloseableKt.closeFinally(zipInputStream, null);
                    return false;
                }
                boolean inputStreamIntoFile = true;
                boolean z = true;
                while (nextEntry != null && inputStreamIntoFile) {
                    String name = nextEntry.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(outputDirectoryPath);
                    sb2.append(File.separator);
                    sb2.append(name);
                    File file2 = new File(sb2.toString());
                    String canonicalPath2 = file2.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath2, "");
                    Intrinsics.checkNotNullExpressionValue(canonicalPath, "");
                    if (!StringsKt.startsWith$default(canonicalPath2, canonicalPath, false, 2, (Object) null)) {
                        Log.debug(CoreConstants.LOG_TAG, "FileUtils", "The zip file contained an invalid path. Verify that your zip file is formatted correctly and has not been tampered with.", new Object[0]);
                        CloseableKt.closeFinally(zipInputStream, null);
                        return false;
                    }
                    if (nextEntry.isDirectory()) {
                        inputStreamIntoFile = file2.exists() || file2.mkdirs();
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null && (parentFile.exists() || parentFile.mkdirs())) {
                            inputStreamIntoFile = readInputStreamIntoFile(file2, zipInputStream2, false);
                        } else {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Could not extract the file ");
                            sb3.append(file2.getAbsolutePath());
                            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb3.toString(), new Object[0]);
                            CloseableKt.closeFinally(zipInputStream, null);
                            return false;
                        }
                    }
                    z = z && inputStreamIntoFile;
                    zipInputStream2.closeEntry();
                    nextEntry = zipInputStream2.getNextEntry();
                }
                zipInputStream2.closeEntry();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(zipInputStream, null);
                return z;
            } finally {
            }
        } catch (Exception e) {
            StringBuilder sb4 = new StringBuilder("Extraction failed - ");
            sb4.append(e);
            Log.debug(CoreConstants.LOG_TAG, "FileUtils", sb4.toString(), new Object[0]);
            return false;
        }
    }

    @JvmStatic
    public static final String removeRelativePath(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "");
        String str = filePath;
        if (StringsKt.isBlank(str)) {
            return filePath;
        }
        return new Regex("/").replace(new Regex("[/\\\\](\\.{2,})").replace(new Regex("\\.[/\\\\]").replace(str, "\\."), Global.UNDERSCORE), "");
    }

    @JvmStatic
    public static final void copyFile(File src, File dest) throws Exception {
        Intrinsics.checkNotNullParameter(src, "");
        Intrinsics.checkNotNullParameter(dest, "");
        FilesKt.copyTo$default(src, dest, true, 0, 4, null);
    }

    @JvmStatic
    public static final void moveFile(File src, File dest) throws Exception {
        Intrinsics.checkNotNullParameter(src, "");
        Intrinsics.checkNotNullParameter(dest, "");
        if (dest.getParentFile() != null && !dest.getParentFile().exists()) {
            dest.getParentFile().mkdirs();
        }
        if (!dest.exists()) {
            dest.createNewFile();
        }
        copyFile(src, dest);
        deleteFile(src, false);
    }

    @JvmStatic
    public static final boolean deleteFile(File fileToDelete, boolean recursive) throws SecurityException {
        if (fileToDelete == null) {
            return false;
        }
        return recursive ? FilesKt.deleteRecursively(fileToDelete) : fileToDelete.delete();
    }
}
