package io.jsonwebtoken.impl;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public abstract class AbstractTextCodec implements TextCodec {
    protected static final Charset IsEnabledMessageCompanion = Charset.forName("UTF-8");
    protected static final Charset ColorUtils = Charset.forName(C.ASCII_NAME);
}
