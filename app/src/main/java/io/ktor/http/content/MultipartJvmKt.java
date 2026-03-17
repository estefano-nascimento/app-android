package io.ktor.http.content;

import io.ktor.http.content.PartData;
import io.ktor.util.InputJvmKt;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008G¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/http/content/PartData$FileItem;", "Lkotlin/Function0;", "Ljava/io/InputStream;", "getStreamProvider", "(Lio/ktor/http/content/PartData$FileItem;)Lkotlin/jvm/functions/Function0;", "streamProvider"}, k = 2, mv = {1, 4, 1})
public final class MultipartJvmKt {
    public static final Function0<InputStream> getStreamProvider(final PartData.FileItem fileItem) {
        Intrinsics.checkNotNullParameter(fileItem, "");
        return new Function0<InputStream>() { // from class: io.ktor.http.content.MultipartJvmKt$streamProvider$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final InputStream invoke() {
                return InputJvmKt.asStream(fileItem.getProvider().invoke());
            }

            {
                super(0);
            }
        };
    }
}
