package x;

import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Lambda implements Function1<File, Boolean> {
    public static final b FlutterError = new b();

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(File file) {
        File file2 = file;
        Intrinsics.checkNotNullParameter(file2, "");
        return Boolean.valueOf(file2.isFile());
    }

    public b() {
        super(1);
    }
}
