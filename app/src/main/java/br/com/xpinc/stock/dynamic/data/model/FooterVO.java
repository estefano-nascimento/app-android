package br.com.xpinc.stock.dynamic.data.model;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0001\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJX\u0010\u0015\u001a\u00020\u00002\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b$\u0010\u0012R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b%\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;", "", "", "Lbr/com/xpinc/stock/dynamic/data/model/FooterItemVO;", FirebaseAnalytics.Param.ITEMS, "Lbr/com/xpinc/stock/dynamic/data/model/IconVO;", "icons", "", "text", "action", "Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", MessagingConstants.ContentCard.UIKeys.BUTTONS, "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/dynamic/data/model/FooterVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getItems", "getIcons", "Ljava/lang/String;", "getText", "getAction", "getButtons"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterVO {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String action;
    private final List<ButtonVO> buttons;
    private final List<IconVO> icons;
    private final List<FooterItemVO> items;
    private final String text;

    @JsonCreator
    public FooterVO(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<FooterItemVO> list, @JsonProperty("icons") List<IconVO> list2, @JsonProperty("text") String str, @JsonProperty("action") String str2, @JsonProperty(MessagingConstants.ContentCard.UIKeys.BUTTONS) List<ButtonVO> list3) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.items = list;
        this.icons = list2;
        this.text = str;
        this.action = str2;
        this.buttons = list3;
    }

    public final String toString() {
        int i = 2 % 2;
        List<FooterItemVO> list = this.items;
        List<IconVO> list2 = this.icons;
        String str = this.text;
        String str2 = this.action;
        List<ButtonVO> list3 = this.buttons;
        StringBuilder sb = new StringBuilder("FooterVO(items=");
        sb.append(list);
        sb.append(", icons=");
        sb.append(list2);
        sb.append(", text=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", buttons=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003c A[PHI: r1 r3 r4
      0x003c: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047 A[PHI: r1 r3 r4 r5
      0x0047: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r5v6 java.lang.String) = (r5v0 java.lang.String), (r5v8 java.lang.String) binds: [B:28:0x003a, B:25:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError
            int r1 = r1 + 107
            int r2 = r1 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L26
            java.util.List<br.com.xpinc.stock.dynamic.data.model.FooterItemVO> r1 = r8.items
            int r1 = r1.hashCode()
            java.util.List<br.com.xpinc.stock.dynamic.data.model.IconVO> r3 = r8.icons
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.text
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.action
            if (r5 != 0) goto L47
            goto L3c
        L26:
            java.util.List<br.com.xpinc.stock.dynamic.data.model.FooterItemVO> r1 = r8.items
            int r1 = r1.hashCode()
            java.util.List<br.com.xpinc.stock.dynamic.data.model.IconVO> r3 = r8.icons
            int r3 = r3.hashCode()
            java.lang.String r4 = r8.text
            int r4 = r4.hashCode()
            java.lang.String r5 = r8.action
            if (r5 != 0) goto L47
        L3c:
            int r5 = br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion
            int r5 = r5 + 75
            int r6 = r5 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError = r6
            int r5 = r5 % r0
            r5 = r2
            goto L4b
        L47:
            int r5 = r5.hashCode()
        L4b:
            java.util.List<br.com.xpinc.stock.dynamic.data.model.ButtonVO> r6 = r8.buttons
            if (r6 == 0) goto L67
            int r2 = br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError
            int r2 = r2 + 9
            int r7 = r2 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion = r7
            int r2 = r2 % r0
            if (r2 == 0) goto L5f
            int r2 = r6.hashCode()
            goto L67
        L5f:
            r6.hashCode()
            r0 = 0
            r0.hashCode()
            throw r0
        L67:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.data.model.FooterVO.hashCode():int");
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public final List<FooterItemVO> getItems() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<FooterItemVO> list = this.items;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<IconVO> getIcons() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<IconVO> list = this.icons;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return list;
    }

    public final List<ButtonVO> getButtons() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<ButtonVO> list = this.buttons;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0013, code lost:
    
        if (r5 == r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0016, code lost:
    
        if (r5 == r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0018, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x001c, code lost:
    
        if ((!(r6 instanceof br.com.xpinc.stock.dynamic.data.model.FooterVO)) == true) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.dynamic.data.model.FooterVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.items, r6.items) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.icons, r6.icons) != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.text, r6.text) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0049, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x004b, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError + 83;
        br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x005d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.buttons, r6.buttons) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005f, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion + 47;
        br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0068, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0069, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006a, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 49
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.dynamic.data.model.FooterVO
            r1 = r1 ^ r2
            if (r1 == r2) goto L6a
            br.com.xpinc.stock.dynamic.data.model.FooterVO r6 = (br.com.xpinc.stock.dynamic.data.model.FooterVO) r6
            java.util.List<br.com.xpinc.stock.dynamic.data.model.FooterItemVO> r1 = r5.items
            java.util.List<br.com.xpinc.stock.dynamic.data.model.FooterItemVO> r4 = r6.items
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            java.util.List<br.com.xpinc.stock.dynamic.data.model.IconVO> r1 = r5.icons
            java.util.List<br.com.xpinc.stock.dynamic.data.model.IconVO> r4 = r6.icons
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L36
            return r3
        L36:
            java.lang.String r1 = r5.text
            java.lang.String r4 = r6.text
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L41
            return r3
        L41:
            java.lang.String r1 = r5.action
            java.lang.String r4 = r6.action
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L55
            int r6 = br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError
            int r6 = r6 + 83
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        L55:
            java.util.List<br.com.xpinc.stock.dynamic.data.model.ButtonVO> r1 = r5.buttons
            java.util.List<br.com.xpinc.stock.dynamic.data.model.ButtonVO> r6 = r6.buttons
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L69
            int r6 = br.com.xpinc.stock.dynamic.data.model.FooterVO.ColorUtilsCompanion
            int r6 = r6 + 47
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.FooterVO.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L69:
            return r2
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.data.model.FooterVO.equals(java.lang.Object):boolean");
    }

    public final FooterVO copy(@JsonProperty(FirebaseAnalytics.Param.ITEMS) List<FooterItemVO> list, @JsonProperty("icons") List<IconVO> icons, @JsonProperty("text") String text, @JsonProperty("action") String action, @JsonProperty(MessagingConstants.ContentCard.UIKeys.BUTTONS) List<ButtonVO> list2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(icons, "");
        Intrinsics.checkNotNullParameter(text, "");
        FooterVO footerVO = new FooterVO(list, icons, text, action, list2);
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerVO;
    }

    public final List<ButtonVO> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<ButtonVO> list = this.buttons;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<IconVO> component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<IconVO> list = this.icons;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<FooterItemVO> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<FooterItemVO> list = this.items;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FooterVO copy$default(FooterVO footerVO, List list, List list2, String str, String str2, List list3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                list = footerVO.items;
                int i4 = 88 / 0;
            } else {
                list = footerVO.items;
            }
        }
        List list4 = list;
        if ((i & 2) != 0) {
            list2 = footerVO.icons;
        }
        List list5 = list2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = footerVO.text;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = footerVO.action;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            int i7 = FlutterError + 7;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            list3 = footerVO.buttons;
        }
        return footerVO.copy(list4, list5, str3, str4, list3);
    }
}
