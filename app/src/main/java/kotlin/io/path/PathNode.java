package kotlin.io.path;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lkotlin/io/path/PathNode;", "", "Ljava/nio/file/Path;", "path", Constants.KEY, "parent", "<init>", "(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/PathNode;)V", "", "contentIterator", "Ljava/util/Iterator;", "getContentIterator", "()Ljava/util/Iterator;", "setContentIterator", "(Ljava/util/Iterator;)V", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "Lkotlin/io/path/PathNode;", "getParent", "()Lkotlin/io/path/PathNode;", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class PathNode {
    private Iterator<PathNode> contentIterator;
    private final Object key;
    private final PathNode parent;
    private final Path path;

    public PathNode(Path path, Object obj, PathNode pathNode) {
        Intrinsics.checkNotNullParameter(path, "");
        this.path = path;
        this.key = obj;
        this.parent = pathNode;
    }

    public final void setContentIterator(Iterator<PathNode> it) {
        this.contentIterator = it;
    }

    public final Path getPath() {
        return this.path;
    }

    public final PathNode getParent() {
        return this.parent;
    }

    public final Object getKey() {
        return this.key;
    }

    public final Iterator<PathNode> getContentIterator() {
        return this.contentIterator;
    }
}
