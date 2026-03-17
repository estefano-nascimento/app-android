package br.com.xpinc.stock.home.automatedwallet.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;", "", "", "text", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/home/automatedwallet/data/model/AutomatedWalletHeaderLink;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AutomatedWalletHeaderLink {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String text;
    private final String url;

    public AutomatedWalletHeaderLink(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.text = str;
        this.url = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        StringBuilder sb = new StringBuilder("AutomatedWalletHeaderLink(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.text.hashCode();
        return i3 == 0 ? (iHashCode * 82) << this.url.hashCode() : (iHashCode * 31) + this.url.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomatedWalletHeaderLink)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.text, ((AutomatedWalletHeaderLink) other).text)) {
            int i2 = ColorUtilsCompanion + 5;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(!Intrinsics.areEqual(this.url, r6.url))) {
            return true;
        }
        int i3 = ColorUtils + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 73 / 0;
        }
        return false;
    }

    public final AutomatedWalletHeaderLink copy(String text, String url) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(url, "");
        AutomatedWalletHeaderLink automatedWalletHeaderLink = new AutomatedWalletHeaderLink(text, url);
        int i2 = ColorUtils + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return automatedWalletHeaderLink;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i2 + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        return str;
    }

    public static /* synthetic */ AutomatedWalletHeaderLink copy$default(AutomatedWalletHeaderLink automatedWalletHeaderLink, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 57;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = automatedWalletHeaderLink.text;
        }
        if ((i & 2) != 0) {
            str2 = automatedWalletHeaderLink.url;
        }
        return automatedWalletHeaderLink.copy(str, str2);
    }
}
