package com.adobe.marketing.mobile.messaging;

/* JADX INFO: loaded from: classes4.dex */
public enum ContentType {
    APPLICATION_JSON(0),
    TEXT_HTML(1),
    TEXT_XML(2),
    TEXT_PLAIN(3),
    UNKNOWN(4);

    private final int value;

    ContentType(int i) {
        this.value = i;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentType$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType;

        static {
            int[] iArr = new int[ContentType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType = iArr;
            try {
                iArr[ContentType.APPLICATION_JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_XML.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ContentType.TEXT_PLAIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        int i = AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$ContentType[ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "text/plain" : "text/xml" : "text/html" : "application/json";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.adobe.marketing.mobile.messaging.ContentType fromString(java.lang.String r4) {
        /*
            if (r4 != 0) goto L5
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.UNKNOWN
            return r4
        L5:
            r4.hashCode()
            int r0 = r4.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1082243251: goto L31;
                case -1004727243: goto L27;
                case -43840953: goto L1d;
                case 817335912: goto L13;
                default: goto L12;
            }
        L12:
            goto L3b
        L13:
            java.lang.String r0 = "text/plain"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L3b
            r4 = r1
            goto L3c
        L1d:
            java.lang.String r0 = "application/json"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L3b
            r4 = r2
            goto L3c
        L27:
            java.lang.String r0 = "text/xml"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L3b
            r4 = r3
            goto L3c
        L31:
            java.lang.String r0 = "text/html"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L3b
            r4 = 0
            goto L3c
        L3b:
            r4 = -1
        L3c:
            if (r4 == 0) goto L50
            if (r4 == r3) goto L4d
            if (r4 == r2) goto L4a
            if (r4 == r1) goto L47
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.UNKNOWN
            goto L52
        L47:
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.TEXT_PLAIN
            goto L52
        L4a:
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.APPLICATION_JSON
            goto L52
        L4d:
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.TEXT_XML
            goto L52
        L50:
            com.adobe.marketing.mobile.messaging.ContentType r4 = com.adobe.marketing.mobile.messaging.ContentType.TEXT_HTML
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.ContentType.fromString(java.lang.String):com.adobe.marketing.mobile.messaging.ContentType");
    }

    public final int getValue() {
        return this.value;
    }
}
