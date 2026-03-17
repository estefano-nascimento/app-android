package org.bouncycastle.asn1.x500.style;

/* JADX INFO: loaded from: classes11.dex */
public class X500NameTokenizer {
    private StringBuffer buf;
    private int index;
    private char separator;
    private String value;

    public String nextToken() {
        if (this.index == this.value.length()) {
            return null;
        }
        int i = this.index + 1;
        this.buf.setLength(0);
        boolean z = false;
        boolean z2 = false;
        while (i != this.value.length()) {
            char cCharAt = this.value.charAt(i);
            if (cCharAt != '\"') {
                if (!z2 && !z) {
                    if (cCharAt != '\\') {
                        if (cCharAt == this.separator) {
                            break;
                        }
                        this.buf.append(cCharAt);
                    } else {
                        this.buf.append(cCharAt);
                        z2 = true;
                    }
                }
                i++;
            } else if (!z2) {
                z = !z;
            }
            this.buf.append(cCharAt);
            z2 = false;
            i++;
        }
        this.index = i;
        return this.buf.toString();
    }

    public boolean hasMoreTokens() {
        return this.index != this.value.length();
    }

    public X500NameTokenizer(String str, char c) {
        this.buf = new StringBuffer();
        this.value = str;
        this.index = -1;
        this.separator = c;
    }

    public X500NameTokenizer(String str) {
        this(str, ',');
    }
}
