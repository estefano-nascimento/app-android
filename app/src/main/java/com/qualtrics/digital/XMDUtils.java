package com.qualtrics.digital;

/* JADX INFO: loaded from: classes5.dex */
public class XMDUtils {
    private static XMDUtils g = null;
    static String h = "XMD_RETRY";
    String a;
    String b;
    String c;
    public BackOffRetrier contactFrequencyRetrier;
    private int d = 4;
    private int e = 3;
    private o f;
    public boolean isXMDContactAnonymous;
    public BackOffRetrier targetingRetrier;

    public XMDUtils() {
        o oVar = new o() { // from class: com.qualtrics.digital.XMDUtils$$ExternalSyntheticLambda0
            @Override // com.qualtrics.digital.o
            public final int a(int i) {
                return XMDUtils.a(i);
            }
        };
        this.f = oVar;
        this.isXMDContactAnonymous = false;
        this.targetingRetrier = new BackOffRetrier("TargetingRetrier", this.d, oVar);
        this.contactFrequencyRetrier = new BackOffRetrier("ContactFrequencyRetrier", this.e, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(int i) {
        return ((int) (Math.pow(2.0d, i - 1) * 2.0d)) * 1000;
    }

    public static XMDUtils getInstance() {
        if (g == null) {
            g = new XMDUtils();
        }
        return g;
    }

    public void setXMDImpressionTouchpointParams(String str, String str2, String str3) {
        this.c = str;
        this.a = str2;
        this.b = str3;
        this.isXMDContactAnonymous = str == null || str == "";
    }
}
