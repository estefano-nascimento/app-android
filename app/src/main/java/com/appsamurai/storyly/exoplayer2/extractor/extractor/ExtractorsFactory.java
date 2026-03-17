package com.appsamurai.storyly.exoplayer2.extractor.extractor;

import android.net.Uri;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface ExtractorsFactory {
    public static final ExtractorsFactory EMPTY = new ExtractorsFactory() { // from class: com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory$$ExternalSyntheticLambda0
        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] createExtractors(Uri uri, Map map) {
            return createExtractors();
        }

        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return ExtractorsFactory.CC.lambda$static$0();
        }
    };

    Extractor[] createExtractors();

    Extractor[] createExtractors(Uri uri, Map<String, List<String>> map);

    /* JADX INFO: renamed from: com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorsFactory$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Extractor[] lambda$static$0() {
            return new Extractor[0];
        }

        static {
            ExtractorsFactory extractorsFactory = ExtractorsFactory.EMPTY;
        }
    }
}
