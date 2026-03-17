package io.ktor.util;

import com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0;
import java.io.File;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\b\u0010\u0007\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00018G¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Ljava/io/File;", "Ljava/nio/file/Path;", "relativePath", "combineSafe", "(Ljava/io/File;Ljava/nio/file/Path;)Ljava/io/File;", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/io/File;", "dropLeadingTopDirs", "(Ljava/nio/file/Path;)Ljava/nio/file/Path;", "normalizeAndRelativize", "", "getExtension", "(Ljava/nio/file/Path;)Ljava/lang/String;", "extension"}, k = 2, mv = {1, 4, 1})
public final class NioPathKt {
    public static final String getExtension(Path path) {
        Intrinsics.checkNotNullParameter(path, "");
        return StringsKt.substringAfterLast$default(path.getFileName().toString(), ".", (String) null, 2, (Object) null);
    }

    @KtorExperimentalAPI
    public static final File combineSafe(Path path, Path path2) {
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(path2, "");
        Path pathNormalizeAndRelativize = normalizeAndRelativize(path2);
        if (pathNormalizeAndRelativize.startsWith("..")) {
            NioPathKt$$ExternalSyntheticApiModelOutline0.m1562m();
            String string = path2.toString();
            StringBuilder sb = new StringBuilder("Bad relative path ");
            sb.append(path2);
            throw NioPathKt$$ExternalSyntheticApiModelOutline0.m(string, sb.toString());
        }
        if (!(!pathNormalizeAndRelativize.isAbsolute())) {
            StringBuilder sb2 = new StringBuilder("Bad relative path ");
            sb2.append(path2);
            throw new IllegalStateException(sb2.toString().toString());
        }
        File file = path.resolve(pathNormalizeAndRelativize).toFile();
        Intrinsics.checkNotNullExpressionValue(file, "");
        return file;
    }

    public static final Path normalizeAndRelativize(Path path) {
        Path pathRelativize;
        Path pathNormalize;
        Path pathDropLeadingTopDirs;
        Intrinsics.checkNotNullParameter(path, "");
        Path root = path.getRoot();
        if (root != null && (pathRelativize = root.relativize(path)) != null && (pathNormalize = pathRelativize.normalize()) != null && (pathDropLeadingTopDirs = dropLeadingTopDirs(pathNormalize)) != null) {
            return pathDropLeadingTopDirs;
        }
        Path pathNormalize2 = path.normalize();
        Intrinsics.checkNotNullExpressionValue(pathNormalize2, "");
        return dropLeadingTopDirs(pathNormalize2);
    }

    private static final Path dropLeadingTopDirs(Path path) {
        Iterator it = path.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            Object next = it.next();
            if (i < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (!Intrinsics.areEqual(af$$ExternalSyntheticApiModelOutline0.m743m(next).toString(), "..")) {
                break;
            }
            i++;
        }
        if (i == 0) {
            return path;
        }
        Path pathSubpath = path.subpath(i, path.getNameCount());
        Intrinsics.checkNotNullExpressionValue(pathSubpath, "");
        return pathSubpath;
    }

    @KtorExperimentalAPI
    public static final File combineSafe(File file, Path path) {
        Intrinsics.checkNotNullParameter(file, "");
        Intrinsics.checkNotNullParameter(path, "");
        Path pathNormalizeAndRelativize = normalizeAndRelativize(path);
        if (pathNormalizeAndRelativize.startsWith("..")) {
            NioPathKt$$ExternalSyntheticApiModelOutline0.m1562m();
            String string = path.toString();
            StringBuilder sb = new StringBuilder("Bad relative path ");
            sb.append(path);
            throw NioPathKt$$ExternalSyntheticApiModelOutline0.m(string, sb.toString());
        }
        if (!(!pathNormalizeAndRelativize.isAbsolute())) {
            StringBuilder sb2 = new StringBuilder("Bad relative path ");
            sb2.append(path);
            throw new IllegalStateException(sb2.toString().toString());
        }
        return new File(file, pathNormalizeAndRelativize.toString());
    }
}
