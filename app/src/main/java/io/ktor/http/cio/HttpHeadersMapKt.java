package io.ktor.http.cio;

import com.dynatrace.android.agent.Global;
import io.ktor.util.InternalAPI;
import io.ktor.utils.io.pool.DefaultPool;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u0012\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0016\u0010\r"}, d2 = {"Lio/ktor/http/cio/HttpHeadersMap;", "", "indent", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "out", "", "dumpTo", "(Lio/ktor/http/cio/HttpHeadersMap;Ljava/lang/String;Ljava/lang/Appendable;)V", "", "EMPTY_INT_ARRAY", "[I", "getEMPTY_INT_ARRAY$annotations", "()V", "", "EXPECTED_HEADERS_QTY", "I", "HEADER_ARRAY_POOL_SIZE", "HEADER_SIZE", "Lio/ktor/utils/io/pool/DefaultPool;", "IntArrayPool", "Lio/ktor/utils/io/pool/DefaultPool;", "getIntArrayPool$annotations"}, k = 2, mv = {1, 4, 1})
public final class HttpHeadersMapKt {
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final int EXPECTED_HEADERS_QTY = 64;
    private static final int HEADER_ARRAY_POOL_SIZE = 1000;
    private static final int HEADER_SIZE = 8;
    private static final DefaultPool<int[]> IntArrayPool;

    private static /* synthetic */ void getEMPTY_INT_ARRAY$annotations() {
    }

    private static /* synthetic */ void getIntArrayPool$annotations() {
    }

    @InternalAPI
    public static final void dumpTo(HttpHeadersMap httpHeadersMap, String str, Appendable appendable) throws IOException {
        Intrinsics.checkNotNullParameter(httpHeadersMap, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(appendable, "");
        int size = httpHeadersMap.getSize();
        for (int i = 0; i < size; i++) {
            appendable.append(str);
            appendable.append(httpHeadersMap.nameAt(i));
            appendable.append(" => ");
            appendable.append(httpHeadersMap.valueAt(i));
            appendable.append(Global.NEWLINE);
        }
    }

    static {
        final int i = 1000;
        IntArrayPool = new DefaultPool<int[]>(i) { // from class: io.ktor.http.cio.HttpHeadersMapKt$IntArrayPool$1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.ktor.utils.io.pool.DefaultPool
            public final int[] produceInstance() {
                return new int[512];
            }
        };
    }
}
