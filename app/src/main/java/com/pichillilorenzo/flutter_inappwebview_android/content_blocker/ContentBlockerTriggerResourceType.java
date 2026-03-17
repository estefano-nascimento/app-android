package com.pichillilorenzo.flutter_inappwebview_android.content_blocker;

import io.ktor.http.LinkHeader;

/* JADX INFO: loaded from: classes5.dex */
public enum ContentBlockerTriggerResourceType {
    DOCUMENT("document"),
    IMAGE("image"),
    STYLE_SHEET("style-sheet"),
    SCRIPT("script"),
    FONT("font"),
    SVG_DOCUMENT("svg-document"),
    MEDIA(LinkHeader.Parameters.Media),
    POPUP("popup"),
    RAW("raw");

    private final String value;

    @Override // java.lang.Enum
    public final String toString() {
        return this.value;
    }

    public final boolean equalsValue(String str) {
        return this.value.equals(str);
    }

    public static ContentBlockerTriggerResourceType fromValue(String str) {
        for (ContentBlockerTriggerResourceType contentBlockerTriggerResourceType : values()) {
            if (str.equals(contentBlockerTriggerResourceType.value)) {
                return contentBlockerTriggerResourceType;
            }
        }
        StringBuilder sb = new StringBuilder("No enum constant: ");
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    ContentBlockerTriggerResourceType(String str) {
        this.value = str;
    }
}
