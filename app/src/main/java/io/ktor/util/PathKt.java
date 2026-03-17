package io.ktor.util;

import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0003\u0010\n\u001a\u0013\u0010\b\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u000b\u001a\u0013\u0010\u0012\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u000b"}, d2 = {"Ljava/io/File;", "dir", "relativePath", "combineSafe", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "", "path", "", "dropLeadingTopDirs", "(Ljava/lang/String;)I", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "(Ljava/io/File;)Ljava/io/File;", "", "", "isPathSeparator", "(C)Z", "isPathSeparatorOrDot", "normalizeAndRelativize", "notRooted"}, k = 2, mv = {1, 4, 1})
public final class PathKt {
    private static final boolean isPathSeparator(char c) {
        return c == '\\' || c == '/';
    }

    @KtorExperimentalAPI
    public static final File combineSafe(File file, String str) {
        Intrinsics.checkNotNullParameter(file, "");
        Intrinsics.checkNotNullParameter(str, "");
        return combineSafe(file, new File(str));
    }

    public static final File normalizeAndRelativize(File file) {
        Intrinsics.checkNotNullParameter(file, "");
        return dropLeadingTopDirs(notRooted(FilesKt.normalize(file)));
    }

    private static final File combineSafe(File file, File file2) {
        File fileNormalizeAndRelativize = normalizeAndRelativize(file2);
        if (FilesKt.startsWith(fileNormalizeAndRelativize, "..")) {
            StringBuilder sb = new StringBuilder("Bad relative path ");
            sb.append(file2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (!(!fileNormalizeAndRelativize.isAbsolute())) {
            StringBuilder sb2 = new StringBuilder("Bad relative path ");
            sb2.append(file2);
            throw new IllegalStateException(sb2.toString().toString());
        }
        return new File(file, fileNormalizeAndRelativize.getPath());
    }

    private static final File notRooted(File file) {
        if (!FilesKt.isRooted(file)) {
            return file;
        }
        File file2 = file;
        while (true) {
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                break;
            }
            file2 = parentFile;
        }
        String path = file.getPath();
        String str = "";
        Intrinsics.checkNotNullExpressionValue(path, "");
        String strDrop = StringsKt.drop(path, file2.getName().length());
        int length = strDrop.length();
        int i = 0;
        while (true) {
            if (i < length) {
                char cCharAt = strDrop.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    String strSubstring = strDrop.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                    str = strSubstring;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        return new File(str);
    }

    public static final int dropLeadingTopDirs(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        int length = str.length() - 1;
        int i = 0;
        while (i <= length) {
            char cCharAt = str.charAt(i);
            if (isPathSeparator(cCharAt)) {
                i++;
            } else {
                if (cCharAt != '.') {
                    return i;
                }
                if (i == length) {
                    return i + 1;
                }
                char cCharAt2 = str.charAt(i + 1);
                if (isPathSeparator(cCharAt2)) {
                    i += 2;
                } else {
                    if (cCharAt2 != '.') {
                        return i;
                    }
                    int i2 = i + 2;
                    if (i2 == str.length()) {
                        i = i2;
                    } else {
                        if (!isPathSeparator(str.charAt(i2))) {
                            return i;
                        }
                        i += 3;
                    }
                }
            }
        }
        return i;
    }

    private static final boolean isPathSeparatorOrDot(char c) {
        return c == '.' || isPathSeparator(c);
    }

    private static final File dropLeadingTopDirs(File file) {
        String path = file.getPath();
        if (path == null) {
            path = "";
        }
        int iDropLeadingTopDirs = dropLeadingTopDirs(path);
        if (iDropLeadingTopDirs == 0) {
            return file;
        }
        if (iDropLeadingTopDirs >= file.getPath().length()) {
            return new File(".");
        }
        String path2 = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path2, "");
        if (path2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = path2.substring(iDropLeadingTopDirs);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return new File(strSubstring);
    }
}
