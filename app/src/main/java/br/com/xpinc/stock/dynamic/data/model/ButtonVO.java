package br.com.xpinc.stock.dynamic.data.model;

import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019Jn\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u0013R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b\u000b\u0010\u0019\"\u0004\b,\u0010-"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComparable;", "", "title", "action", TtmlNode.ATTR_TTS_COLOR, "textColor", "image", "", "enabled", "style", "isLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "other", "contentEquals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/stock/dynamic/data/model/ButtonVO;", "equals", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "getColor", "getTextColor", "getImage", "Ljava/lang/Boolean;", "getEnabled", "getStyle", "setLoading", "(Ljava/lang/Boolean;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ButtonVO implements DynamicComparable {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String action;
    private final String color;
    private final Boolean enabled;
    private final String image;
    private Boolean isLoading;
    private final String style;
    private final String textColor;
    private final String title;

    @JsonCreator
    public ButtonVO(@JsonProperty("title") String str, @JsonProperty("action") String str2, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String str3, @JsonProperty("textColor") String str4, @JsonProperty("image") String str5, @JsonProperty("enabled") Boolean bool, @JsonProperty("style") String str6, @JsonProperty("isLoading") Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.action = str2;
        this.color = str3;
        this.textColor = str4;
        this.image = str5;
        this.enabled = bool;
        this.style = str6;
        this.isLoading = bool2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ButtonVO(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        String str10;
        Boolean bool3;
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = 2 % 2;
            str8 = null;
        } else {
            str8 = str3;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str9 = null;
        } else {
            str9 = str4;
        }
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessage + 115;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            str10 = null;
        } else {
            str10 = str5;
        }
        if ((i & 128) != 0) {
            int i9 = FlutterError + 97;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 % 2;
                bool3 = Boolean.FALSE;
            } else {
                Boolean bool4 = Boolean.FALSE;
                obj.hashCode();
                throw null;
            }
        } else {
            bool3 = bool2;
        }
        this(str, str7, str8, str9, str10, bool, str6, bool3);
    }

    @Override // br.com.xpinc.stock.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        if (!Intrinsics.areEqual(this, other)) {
            int i2 = FlutterError + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 9 / 0;
            }
            return false;
        }
        Intrinsics.checkNotNull(other, "");
        ButtonVO buttonVO = (ButtonVO) other;
        if (!(!Intrinsics.areEqual(buttonVO.enabled, this.enabled)) && Intrinsics.areEqual(buttonVO.isLoading, this.isLoading) && Intrinsics.areEqual(buttonVO.title, this.title) && Intrinsics.areEqual(buttonVO.action, this.action)) {
            int i4 = FlutterError + 77;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if (Intrinsics.areEqual(buttonVO.color, this.color) && Intrinsics.areEqual(buttonVO.image, this.image)) {
                int i6 = IsEnabledMessage + 33;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                if (Intrinsics.areEqual(buttonVO.style, this.style) && Intrinsics.areEqual(buttonVO.textColor, this.textColor)) {
                    int i8 = FlutterError + 51;
                    IsEnabledMessage = i8 % 128;
                    return i8 % 2 == 0;
                }
            }
        }
        return false;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        String str3 = this.color;
        String str4 = this.textColor;
        String str5 = this.image;
        Boolean bool = this.enabled;
        String str6 = this.style;
        Boolean bool2 = this.isLoading;
        StringBuilder sb = new StringBuilder("ButtonVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", color=");
        sb.append(str3);
        sb.append(", textColor=");
        sb.append(str4);
        sb.append(", image=");
        sb.append(str5);
        sb.append(", enabled=");
        sb.append(bool);
        sb.append(", style=");
        sb.append(str6);
        sb.append(", isLoading=");
        sb.append(bool2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setLoading(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.isLoading = bool;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean isLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.isLoading;
        if (i3 == 0) {
            int i4 = 41 / 0;
        }
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        String str = this.action;
        int iHashCode4 = 0;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        String str2 = this.color;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.textColor;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.image;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        Boolean bool = this.enabled;
        int iHashCode8 = bool == null ? 0 : bool.hashCode();
        String str5 = this.style;
        if (str5 == null) {
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str5.hashCode();
        }
        Boolean bool2 = this.isLoading;
        if (bool2 != null) {
            int i6 = IsEnabledMessage + 5;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode4 = bool2.hashCode();
        }
        return (((((((((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.textColor;
        }
        throw null;
    }

    public final String getStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.style;
        int i4 = i2 + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getImage() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.image;
            int i4 = 16 / 0;
        } else {
            str = this.image;
        }
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.enabled;
        int i4 = i2 + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final String getColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.color;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.dynamic.data.model.ButtonVO) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.dynamic.data.model.ButtonVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError + 95;
        r1 = r6 % 128;
        br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage = r1;
        r6 = r6 % 2;
        r1 = r1 + 93;
        br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
    
        if ((r1 % 2) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.color, r6.color) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage + 77;
        br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.textColor, r6.textColor) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage + 65;
        br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        if ((r6 % 2) != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.image, r6.image) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.enabled, r6.enabled) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0093, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.style, r6.style) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError + 79;
        br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a7, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.isLoading, r6.isLoading) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a9, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 22
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.dynamic.data.model.ButtonVO
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.dynamic.data.model.ButtonVO r6 = (br.com.xpinc.stock.dynamic.data.model.ButtonVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L3f
            int r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError
            int r6 = r6 + 95
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            int r1 = r1 + 93
            int r6 = r1 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r6
            int r1 = r1 % r0
            if (r1 == 0) goto L3d
            return r3
        L3d:
            r6 = 0
            throw r6
        L3f:
            java.lang.String r1 = r5.action
            java.lang.String r4 = r6.action
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L4a
            return r3
        L4a:
            java.lang.String r1 = r5.color
            java.lang.String r4 = r6.color
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L5e
            int r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage
            int r6 = r6 + 77
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L5e:
            java.lang.String r1 = r5.textColor
            java.lang.String r4 = r6.textColor
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L75
            int r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage
            int r6 = r6 + 65
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L74
            return r2
        L74:
            return r3
        L75:
            java.lang.String r1 = r5.image
            java.lang.String r4 = r6.image
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L80
            return r3
        L80:
            java.lang.Boolean r1 = r5.enabled
            java.lang.Boolean r4 = r6.enabled
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L8b
            return r3
        L8b:
            java.lang.String r1 = r5.style
            java.lang.String r4 = r6.style
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L9f
            int r6 = br.com.xpinc.stock.dynamic.data.model.ButtonVO.FlutterError
            int r6 = r6 + 79
            int r1 = r6 % 128
            br.com.xpinc.stock.dynamic.data.model.ButtonVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L9f:
            java.lang.Boolean r0 = r5.isLoading
            java.lang.Boolean r6 = r6.isLoading
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto Laa
            return r3
        Laa:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.dynamic.data.model.ButtonVO.equals(java.lang.Object):boolean");
    }

    public final ButtonVO copy(@JsonProperty("title") String title, @JsonProperty("action") String action, @JsonProperty(TtmlNode.ATTR_TTS_COLOR) String color, @JsonProperty("textColor") String textColor, @JsonProperty("image") String image, @JsonProperty("enabled") Boolean enabled, @JsonProperty("style") String style, @JsonProperty("isLoading") Boolean isLoading) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        ButtonVO buttonVO = new ButtonVO(title, action, color, textColor, image, enabled, style, isLoading);
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return buttonVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isLoading;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.style;
        int i4 = i2 + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.enabled;
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.image;
            int i4 = 57 / 0;
        } else {
            str = this.image;
        }
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.textColor;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.color;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ ButtonVO copy$default(ButtonVO buttonVO, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, Boolean bool2, int i, Object obj) {
        String str7;
        String str8;
        Boolean bool3;
        int i2 = 2 % 2;
        String str9 = (i & 1) != 0 ? buttonVO.title : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str7 = buttonVO.action;
        } else {
            str7 = str2;
        }
        String str10 = (i & 4) != 0 ? buttonVO.color : str3;
        String str11 = (i & 8) != 0 ? buttonVO.textColor : str4;
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessage + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str8 = buttonVO.image;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 69;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            bool3 = buttonVO.enabled;
        } else {
            bool3 = bool;
        }
        ButtonVO buttonVOCopy = buttonVO.copy(str9, str7, str10, str11, str8, bool3, (i & 64) != 0 ? buttonVO.style : str6, (i & 128) != 0 ? buttonVO.isLoading : bool2);
        int i9 = FlutterError + 55;
        IsEnabledMessage = i9 % 128;
        if (i9 % 2 == 0) {
            return buttonVOCopy;
        }
        throw null;
    }
}
