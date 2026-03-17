package com.appsamurai.storyly.exoplayer2.core.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface LoaderErrorThrower {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Dummy implements LoaderErrorThrower {
        @Override // com.appsamurai.storyly.exoplayer2.core.upstream.LoaderErrorThrower
        public final void maybeThrowError() {
        }

        @Override // com.appsamurai.storyly.exoplayer2.core.upstream.LoaderErrorThrower
        public final void maybeThrowError(int i) {
        }
    }

    void maybeThrowError() throws IOException;

    void maybeThrowError(int i) throws IOException;
}
