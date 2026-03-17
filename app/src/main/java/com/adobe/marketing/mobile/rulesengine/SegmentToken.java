package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: classes4.dex */
public class SegmentToken implements Segment {
    private final MustacheToken mustacheToken;

    public SegmentToken(String str) {
        this.mustacheToken = new MustacheToken(str);
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Segment
    public String getContent(TokenFinder tokenFinder, Transforming transforming) {
        Object objResolve = this.mustacheToken.resolve(tokenFinder, transforming);
        return objResolve != null ? objResolve.toString() : "";
    }

    public MustacheToken getMustacheToken() {
        return this.mustacheToken;
    }
}
