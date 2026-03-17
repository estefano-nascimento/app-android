package com.xpinc.soma.donutchart.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\"\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "", "", "start", TtmlNode.END, "", TtmlNode.ATTR_TTS_COLOR, "colorRef", "", "colorRes", "<init>", "(FFLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()F", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(FFLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/xpinc/soma/donutchart/model/SomaDonutSegment;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", CoreConstants.Wrapper.Type.FLUTTER, "getStart", "getEnd", "Ljava/lang/String;", "getColor", "getColorRef", "Ljava/lang/Integer;", "getColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaDonutSegment {
    private final String color;
    private final String colorRef;
    private final Integer colorRes;
    private final float end;
    private final float start;

    public SomaDonutSegment(float f, float f2, String str, String str2, Integer num) {
        this.start = f;
        this.end = f2;
        this.color = str;
        this.colorRef = str2;
        this.colorRes = num;
    }

    public /* synthetic */ SomaDonutSegment(float f, float f2, String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num);
    }

    public final String toString() {
        float f = this.start;
        float f2 = this.end;
        String str = this.color;
        String str2 = this.colorRef;
        Integer num = this.colorRes;
        StringBuilder sb = new StringBuilder("SomaDonutSegment(start=");
        sb.append(f);
        sb.append(", end=");
        sb.append(f2);
        sb.append(", color=");
        sb.append(str);
        sb.append(", colorRef=");
        sb.append(str2);
        sb.append(", colorRes=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.start);
        int iFloatToIntBits2 = Float.floatToIntBits(this.end);
        String str = this.color;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.colorRef;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Integer num = this.colorRes;
        return (((((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (num != null ? num.hashCode() : 0);
    }

    public final float getStart() {
        return this.start;
    }

    public final float getEnd() {
        return this.end;
    }

    public final Integer getColorRes() {
        return this.colorRes;
    }

    public final String getColorRef() {
        return this.colorRef;
    }

    public final String getColor() {
        return this.color;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaDonutSegment)) {
            return false;
        }
        SomaDonutSegment somaDonutSegment = (SomaDonutSegment) other;
        return Float.compare(this.start, somaDonutSegment.start) == 0 && Float.compare(this.end, somaDonutSegment.end) == 0 && Intrinsics.areEqual(this.color, somaDonutSegment.color) && Intrinsics.areEqual(this.colorRef, somaDonutSegment.colorRef) && Intrinsics.areEqual(this.colorRes, somaDonutSegment.colorRes);
    }

    public final SomaDonutSegment copy(float start, float end, String color, String colorRef, Integer colorRes) {
        return new SomaDonutSegment(start, end, color, colorRef, colorRes);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getColorRes() {
        return this.colorRes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColorRef() {
        return this.colorRef;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    public static /* synthetic */ SomaDonutSegment copy$default(SomaDonutSegment somaDonutSegment, float f, float f2, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            f = somaDonutSegment.start;
        }
        if ((i & 2) != 0) {
            f2 = somaDonutSegment.end;
        }
        float f3 = f2;
        if ((i & 4) != 0) {
            str = somaDonutSegment.color;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = somaDonutSegment.colorRef;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            num = somaDonutSegment.colorRes;
        }
        return somaDonutSegment.copy(f, f3, str3, str4, num);
    }
}
