package com.appsamurai.storyly.verticalfeed.config.group;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.appsamurai.storyly.config.styling.a;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.o;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedGroupOrder;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bM\b\u0086\b\u0018\u00002\u00020\u0001:\u0001[B{\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÀ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÀ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\fHÀ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000eHÀ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u000eHÀ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b'\u0010\u001bJ\u0010\u0010(\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b(\u0010\u001bJ\u0010\u0010)\u001a\u00020\u0002HÀ\u0003¢\u0006\u0004\b)\u0010\u001bJ\u0010\u0010*\u001a\u00020\nHÀ\u0003¢\u0006\u0004\b*\u0010!J\u009c\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b-\u0010\u001dJ\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010\u001bJ\u001a\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\"\u0010\u0003\u001a\u00020\u00028\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u00105R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0004\u00106R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0005\u00106R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010:R\"\u0010\t\u001a\u00020\b8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\t\u0010;\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010>R\"\u0010\u000b\u001a\u00020\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010?\u001a\u0004\b@\u0010!\"\u0004\bA\u0010BR\"\u0010\r\u001a\u00020\f8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\r\u0010C\u001a\u0004\bD\u0010#\"\u0004\bE\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u0010%\"\u0004\bI\u0010JR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\bK\u0010%\"\u0004\bL\u0010JR\"\u0010\u0011\u001a\u00020\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0011\u00102\u001a\u0004\bM\u0010\u001b\"\u0004\bN\u00105R\"\u0010\u0012\u001a\u00020\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0012\u00102\u001a\u0004\bO\u0010\u001b\"\u0004\bP\u00105R\"\u0010\u0013\u001a\u00020\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\bQ\u0010\u001b\"\u0004\bR\u00105R\"\u0010\u0014\u001a\u00020\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010?\u001a\u0004\bS\u0010!\"\u0004\bT\u0010BR\u0014\u0010V\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u001bR\u0014\u0010X\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u001bR\u0014\u0010Z\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u001b"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "", "", "iconBackgroundColor", "_iconHeight", "_iconCornerRadius", "", "iconThematicImageLabel", "Landroid/graphics/Typeface;", "typeface", "", "isTitleVisible", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "groupOrder", "Landroid/graphics/drawable/Drawable;", "impressionIcon", "likeIcon", "textColor", "minImpressionCountToShowIcon", "minLikeCountToShowIcon", "typeIndicatorVisibility", "<init>", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Landroid/graphics/Typeface;ZLcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIZ)V", "component2", "()Ljava/lang/Integer;", "component3", "component1$storyly_release", "()I", "component4$storyly_release", "()Ljava/lang/String;", "component5$storyly_release", "()Landroid/graphics/Typeface;", "component6$storyly_release", "()Z", "component7$storyly_release", "()Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "component8$storyly_release", "()Landroid/graphics/drawable/Drawable;", "component9$storyly_release", "component10$storyly_release", "component11$storyly_release", "component12$storyly_release", "component13$storyly_release", "copy", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Landroid/graphics/Typeface;ZLcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;IIIZ)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getIconBackgroundColor$storyly_release", "setIconBackgroundColor$storyly_release", "(I)V", "Ljava/lang/Integer;", "Ljava/lang/String;", "getIconThematicImageLabel$storyly_release", "setIconThematicImageLabel$storyly_release", "(Ljava/lang/String;)V", "Landroid/graphics/Typeface;", "getTypeface$storyly_release", "setTypeface$storyly_release", "(Landroid/graphics/Typeface;)V", "Z", "isTitleVisible$storyly_release", "setTitleVisible$storyly_release", "(Z)V", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "getGroupOrder$storyly_release", "setGroupOrder$storyly_release", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;)V", "Landroid/graphics/drawable/Drawable;", "getImpressionIcon$storyly_release", "setImpressionIcon$storyly_release", "(Landroid/graphics/drawable/Drawable;)V", "getLikeIcon$storyly_release", "setLikeIcon$storyly_release", "getTextColor$storyly_release", "setTextColor$storyly_release", "getMinImpressionCountToShowIcon$storyly_release", "setMinImpressionCountToShowIcon$storyly_release", "getMinLikeCountToShowIcon$storyly_release", "setMinLikeCountToShowIcon$storyly_release", "getTypeIndicatorVisibility$storyly_release", "setTypeIndicatorVisibility$storyly_release", "getIconHeight$storyly_release", "iconHeight", "getIconWidth$storyly_release", "iconWidth", "getIconCornerRadius$storyly_release", "iconCornerRadius", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyVerticalFeedGroupStyling {
    private Integer _iconCornerRadius;
    private Integer _iconHeight;
    private StorylyVerticalFeedGroupOrder groupOrder;
    private int iconBackgroundColor;
    private String iconThematicImageLabel;
    private Drawable impressionIcon;
    private boolean isTitleVisible;
    private Drawable likeIcon;
    private int minImpressionCountToShowIcon;
    private int minLikeCountToShowIcon;
    private int textColor;
    private boolean typeIndicatorVisibility;
    private Typeface typeface;

    public StorylyVerticalFeedGroupStyling(int i, Integer num, Integer num2, String str, Typeface typeface, boolean z, StorylyVerticalFeedGroupOrder storylyVerticalFeedGroupOrder, Drawable drawable, Drawable drawable2, int i2, int i3, int i4, boolean z2) {
        Intrinsics.checkNotNullParameter(typeface, "");
        Intrinsics.checkNotNullParameter(storylyVerticalFeedGroupOrder, "");
        this.iconBackgroundColor = i;
        this._iconHeight = num;
        this._iconCornerRadius = num2;
        this.iconThematicImageLabel = str;
        this.typeface = typeface;
        this.isTitleVisible = z;
        this.groupOrder = storylyVerticalFeedGroupOrder;
        this.impressionIcon = drawable;
        this.likeIcon = drawable2;
        this.textColor = i2;
        this.minImpressionCountToShowIcon = i3;
        this.minLikeCountToShowIcon = i4;
        this.typeIndicatorVisibility = z2;
    }

    public final int getIconCornerRadius$storyly_release() {
        Integer num = this._iconCornerRadius;
        if (num == null) {
            return 4;
        }
        return num.intValue();
    }

    public final int getIconHeight$storyly_release() {
        Integer num = this._iconHeight;
        return num == null ? PsExtractor.VIDEO_STREAM_MASK : num.intValue();
    }

    public final int getIconWidth$storyly_release() {
        return (int) (getIconHeight$storyly_release() * 0.666f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyVerticalFeedGroupStyling(iconBackgroundColor=");
        sb.append(this.iconBackgroundColor);
        sb.append(", _iconHeight=");
        sb.append(this._iconHeight);
        sb.append(", _iconCornerRadius=");
        sb.append(this._iconCornerRadius);
        sb.append(", iconThematicImageLabel=");
        sb.append((Object) this.iconThematicImageLabel);
        sb.append(", typeface=");
        sb.append(this.typeface);
        sb.append(", isTitleVisible=");
        sb.append(this.isTitleVisible);
        sb.append(", groupOrder=");
        sb.append(this.groupOrder);
        sb.append(", impressionIcon=");
        sb.append(this.impressionIcon);
        sb.append(", likeIcon=");
        sb.append(this.likeIcon);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", minImpressionCountToShowIcon=");
        sb.append(this.minImpressionCountToShowIcon);
        sb.append(", minLikeCountToShowIcon=");
        sb.append(this.minLikeCountToShowIcon);
        sb.append(", typeIndicatorVisibility=");
        sb.append(this.typeIndicatorVisibility);
        sb.append(')');
        return sb.toString();
    }

    public final void setTypeface$storyly_release(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "");
        this.typeface = typeface;
    }

    public final void setTypeIndicatorVisibility$storyly_release(boolean z) {
        this.typeIndicatorVisibility = z;
    }

    public final void setTitleVisible$storyly_release(boolean z) {
        this.isTitleVisible = z;
    }

    public final void setTextColor$storyly_release(int i) {
        this.textColor = i;
    }

    public final void setMinLikeCountToShowIcon$storyly_release(int i) {
        this.minLikeCountToShowIcon = i;
    }

    public final void setMinImpressionCountToShowIcon$storyly_release(int i) {
        this.minImpressionCountToShowIcon = i;
    }

    public final void setLikeIcon$storyly_release(Drawable drawable) {
        this.likeIcon = drawable;
    }

    public final void setImpressionIcon$storyly_release(Drawable drawable) {
        this.impressionIcon = drawable;
    }

    public final void setIconThematicImageLabel$storyly_release(String str) {
        this.iconThematicImageLabel = str;
    }

    public final void setIconBackgroundColor$storyly_release(int i) {
        this.iconBackgroundColor = i;
    }

    public final void setGroupOrder$storyly_release(StorylyVerticalFeedGroupOrder storylyVerticalFeedGroupOrder) {
        Intrinsics.checkNotNullParameter(storylyVerticalFeedGroupOrder, "");
        this.groupOrder = storylyVerticalFeedGroupOrder;
    }

    public final boolean isTitleVisible$storyly_release() {
        return this.isTitleVisible;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public final int hashCode() {
        int i = this.iconBackgroundColor;
        Integer num = this._iconHeight;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this._iconCornerRadius;
        int iHashCode2 = num2 == null ? 0 : num2.hashCode();
        String str = this.iconThematicImageLabel;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int iHashCode4 = this.typeface.hashCode();
        boolean z = this.isTitleVisible;
        ?? r6 = z;
        if (z) {
            r6 = 1;
        }
        int iHashCode5 = this.groupOrder.hashCode();
        Drawable drawable = this.impressionIcon;
        int iHashCode6 = drawable == null ? 0 : drawable.hashCode();
        Drawable drawable2 = this.likeIcon;
        int iHashCode7 = drawable2 != null ? drawable2.hashCode() : 0;
        int i2 = this.textColor;
        int i3 = this.minImpressionCountToShowIcon;
        int i4 = this.minLikeCountToShowIcon;
        boolean z2 = this.typeIndicatorVisibility;
        return (((((((((((((((((((((((i * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + r6) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + (z2 ? 1 : z2);
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b$\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0007J\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0007J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0007J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b)\u0010\u001bJ\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010 8\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010:\u001a\u0004\u0018\u00010 8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\"\u0010=\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b=\u0010.\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010B\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bB\u0010.\u001a\u0004\bC\u0010?\"\u0004\bD\u0010AR\"\u0010E\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bE\u0010.\u001a\u0004\bF\u0010?\"\u0004\bG\u0010AR\"\u0010H\u001a\u00020\u00188\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010NR$\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010Q\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bQ\u0010IR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010R"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "", "<init>", "()V", "", TtmlNode.ATTR_TTS_COLOR, "setIconBackgroundColor", "(I)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "height", "setIconHeight", "radius", "setIconCornerRadius", "", "label", "setIconThematicImageLabel", "(Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "Lkotlin/Pair;", "typeSizePair", "setTitleTextSize", "(Lkotlin/Pair;)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "Landroid/graphics/Typeface;", "typeface", "setTypeface", "(Landroid/graphics/Typeface;)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "", "isVisible", "setTitleVisibility", "(Z)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "groupOrder", "setGroupOrder", "(Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "Landroid/graphics/drawable/Drawable;", "drawable", "setImpressionIcon", "(Landroid/graphics/drawable/Drawable;)Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling$Builder;", "setLikeIcon", "setTextColor", "count", "setMinImpressionCountToShowIcon", "setMinLikeCountToShowIcon", "setTypeIndicatorVisibility", "Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/verticalfeed/config/group/StorylyVerticalFeedGroupStyling;", "iconBackgroundColor", "I", "iconHeight", "Ljava/lang/Integer;", "iconCornerRadius", "iconThematicImageLabel", "Ljava/lang/String;", "impressionIcon", "Landroid/graphics/drawable/Drawable;", "getImpressionIcon$storyly_release", "()Landroid/graphics/drawable/Drawable;", "setImpressionIcon$storyly_release", "(Landroid/graphics/drawable/Drawable;)V", "likeIcon", "getLikeIcon$storyly_release", "setLikeIcon$storyly_release", "textColor", "getTextColor$storyly_release", "()I", "setTextColor$storyly_release", "(I)V", "minImpressionCountToShowIcon", "getMinImpressionCountToShowIcon$storyly_release", "setMinImpressionCountToShowIcon$storyly_release", "minLikeCountToShowIcon", "getMinLikeCountToShowIcon$storyly_release", "setMinLikeCountToShowIcon$storyly_release", "typeIndicatorVisibility", "Z", "getTypeIndicatorVisibility$storyly_release", "()Z", "setTypeIndicatorVisibility$storyly_release", "(Z)V", "Landroid/graphics/Typeface;", "titleTextSize", "Lkotlin/Pair;", "isTitleVisible", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private StorylyVerticalFeedGroupOrder groupOrder;
        private Integer iconHeight;
        private String iconThematicImageLabel;
        private Drawable impressionIcon;
        private boolean isTitleVisible;
        private Drawable likeIcon;
        private Pair<Integer, Integer> titleTextSize;
        private Typeface typeface;
        private int iconBackgroundColor = a.COLOR_F1F1F1.a();
        private int iconCornerRadius = o.a((Number) 4);
        private int textColor = -1;
        private int minImpressionCountToShowIcon = 100;
        private int minLikeCountToShowIcon = 10;
        private boolean typeIndicatorVisibility = true;

        public Builder() {
            Typeface typeface = Typeface.DEFAULT;
            Intrinsics.checkNotNullExpressionValue(typeface, "");
            this.typeface = typeface;
            this.titleTextSize = new Pair<>(0, null);
            this.isTitleVisible = true;
            this.groupOrder = StorylyVerticalFeedGroupOrder.Static;
        }

        public final StorylyVerticalFeedGroupStyling build() {
            int i = this.iconBackgroundColor;
            Integer num = this.iconHeight;
            int i2 = this.iconCornerRadius;
            return new StorylyVerticalFeedGroupStyling(i, num, Integer.valueOf(i2), this.iconThematicImageLabel, this.typeface, this.isTitleVisible, this.groupOrder, this.impressionIcon, this.likeIcon, this.textColor, this.minImpressionCountToShowIcon, this.minLikeCountToShowIcon, this.typeIndicatorVisibility);
        }

        public final Builder setIconHeight(int height) {
            this.iconHeight = Integer.valueOf(height);
            return this;
        }

        public final Builder setTypeface(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "");
            this.typeface = typeface;
            return this;
        }

        public final void setTypeIndicatorVisibility$storyly_release(boolean z) {
            this.typeIndicatorVisibility = z;
        }

        public final Builder setTypeIndicatorVisibility(boolean isVisible) {
            this.typeIndicatorVisibility = isVisible;
            return this;
        }

        public final Builder setTitleVisibility(boolean isVisible) {
            this.isTitleVisible = isVisible;
            return this;
        }

        public final Builder setTitleTextSize(Pair<Integer, Integer> typeSizePair) {
            Intrinsics.checkNotNullParameter(typeSizePair, "");
            this.titleTextSize = typeSizePair;
            return this;
        }

        public final void setTextColor$storyly_release(int i) {
            this.textColor = i;
        }

        public final Builder setTextColor(int color) {
            this.textColor = color;
            return this;
        }

        public final void setMinLikeCountToShowIcon$storyly_release(int i) {
            this.minLikeCountToShowIcon = i;
        }

        public final Builder setMinLikeCountToShowIcon(int count) {
            this.minLikeCountToShowIcon = count;
            return this;
        }

        public final void setMinImpressionCountToShowIcon$storyly_release(int i) {
            this.minImpressionCountToShowIcon = i;
        }

        public final Builder setMinImpressionCountToShowIcon(int count) {
            this.minImpressionCountToShowIcon = count;
            return this;
        }

        public final void setLikeIcon$storyly_release(Drawable drawable) {
            this.likeIcon = drawable;
        }

        public final Builder setLikeIcon(Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "");
            this.likeIcon = drawable;
            return this;
        }

        public final void setImpressionIcon$storyly_release(Drawable drawable) {
            this.impressionIcon = drawable;
        }

        public final Builder setImpressionIcon(Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "");
            this.impressionIcon = drawable;
            return this;
        }

        public final Builder setIconThematicImageLabel(String label) {
            this.iconThematicImageLabel = label;
            return this;
        }

        public final Builder setIconCornerRadius(int radius) {
            this.iconCornerRadius = radius;
            return this;
        }

        public final Builder setIconBackgroundColor(int color) {
            this.iconBackgroundColor = color;
            return this;
        }

        public final Builder setGroupOrder(StorylyVerticalFeedGroupOrder groupOrder) {
            Intrinsics.checkNotNullParameter(groupOrder, "");
            this.groupOrder = groupOrder;
            return this;
        }

        /* JADX INFO: renamed from: getTypeIndicatorVisibility$storyly_release, reason: from getter */
        public final boolean getTypeIndicatorVisibility() {
            return this.typeIndicatorVisibility;
        }

        /* JADX INFO: renamed from: getTextColor$storyly_release, reason: from getter */
        public final int getTextColor() {
            return this.textColor;
        }

        /* JADX INFO: renamed from: getMinLikeCountToShowIcon$storyly_release, reason: from getter */
        public final int getMinLikeCountToShowIcon() {
            return this.minLikeCountToShowIcon;
        }

        /* JADX INFO: renamed from: getMinImpressionCountToShowIcon$storyly_release, reason: from getter */
        public final int getMinImpressionCountToShowIcon() {
            return this.minImpressionCountToShowIcon;
        }

        /* JADX INFO: renamed from: getLikeIcon$storyly_release, reason: from getter */
        public final Drawable getLikeIcon() {
            return this.likeIcon;
        }

        /* JADX INFO: renamed from: getImpressionIcon$storyly_release, reason: from getter */
        public final Drawable getImpressionIcon() {
            return this.impressionIcon;
        }
    }

    public final Typeface getTypeface$storyly_release() {
        return this.typeface;
    }

    public final boolean getTypeIndicatorVisibility$storyly_release() {
        return this.typeIndicatorVisibility;
    }

    public final int getTextColor$storyly_release() {
        return this.textColor;
    }

    public final int getMinLikeCountToShowIcon$storyly_release() {
        return this.minLikeCountToShowIcon;
    }

    public final int getMinImpressionCountToShowIcon$storyly_release() {
        return this.minImpressionCountToShowIcon;
    }

    public final Drawable getLikeIcon$storyly_release() {
        return this.likeIcon;
    }

    public final Drawable getImpressionIcon$storyly_release() {
        return this.impressionIcon;
    }

    public final String getIconThematicImageLabel$storyly_release() {
        return this.iconThematicImageLabel;
    }

    public final int getIconBackgroundColor$storyly_release() {
        return this.iconBackgroundColor;
    }

    public final StorylyVerticalFeedGroupOrder getGroupOrder$storyly_release() {
        return this.groupOrder;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyVerticalFeedGroupStyling)) {
            return false;
        }
        StorylyVerticalFeedGroupStyling storylyVerticalFeedGroupStyling = (StorylyVerticalFeedGroupStyling) other;
        return this.iconBackgroundColor == storylyVerticalFeedGroupStyling.iconBackgroundColor && Intrinsics.areEqual(this._iconHeight, storylyVerticalFeedGroupStyling._iconHeight) && Intrinsics.areEqual(this._iconCornerRadius, storylyVerticalFeedGroupStyling._iconCornerRadius) && Intrinsics.areEqual(this.iconThematicImageLabel, storylyVerticalFeedGroupStyling.iconThematicImageLabel) && Intrinsics.areEqual(this.typeface, storylyVerticalFeedGroupStyling.typeface) && this.isTitleVisible == storylyVerticalFeedGroupStyling.isTitleVisible && this.groupOrder == storylyVerticalFeedGroupStyling.groupOrder && Intrinsics.areEqual(this.impressionIcon, storylyVerticalFeedGroupStyling.impressionIcon) && Intrinsics.areEqual(this.likeIcon, storylyVerticalFeedGroupStyling.likeIcon) && this.textColor == storylyVerticalFeedGroupStyling.textColor && this.minImpressionCountToShowIcon == storylyVerticalFeedGroupStyling.minImpressionCountToShowIcon && this.minLikeCountToShowIcon == storylyVerticalFeedGroupStyling.minLikeCountToShowIcon && this.typeIndicatorVisibility == storylyVerticalFeedGroupStyling.typeIndicatorVisibility;
    }

    public final StorylyVerticalFeedGroupStyling copy(int iconBackgroundColor, Integer _iconHeight, Integer _iconCornerRadius, String iconThematicImageLabel, Typeface typeface, boolean isTitleVisible, StorylyVerticalFeedGroupOrder groupOrder, Drawable impressionIcon, Drawable likeIcon, int textColor, int minImpressionCountToShowIcon, int minLikeCountToShowIcon, boolean typeIndicatorVisibility) {
        Intrinsics.checkNotNullParameter(typeface, "");
        Intrinsics.checkNotNullParameter(groupOrder, "");
        return new StorylyVerticalFeedGroupStyling(iconBackgroundColor, _iconHeight, _iconCornerRadius, iconThematicImageLabel, typeface, isTitleVisible, groupOrder, impressionIcon, likeIcon, textColor, minImpressionCountToShowIcon, minLikeCountToShowIcon, typeIndicatorVisibility);
    }

    /* JADX INFO: renamed from: component9$storyly_release, reason: from getter */
    public final Drawable getLikeIcon() {
        return this.likeIcon;
    }

    /* JADX INFO: renamed from: component8$storyly_release, reason: from getter */
    public final Drawable getImpressionIcon() {
        return this.impressionIcon;
    }

    /* JADX INFO: renamed from: component7$storyly_release, reason: from getter */
    public final StorylyVerticalFeedGroupOrder getGroupOrder() {
        return this.groupOrder;
    }

    /* JADX INFO: renamed from: component6$storyly_release, reason: from getter */
    public final boolean getIsTitleVisible() {
        return this.isTitleVisible;
    }

    /* JADX INFO: renamed from: component5$storyly_release, reason: from getter */
    public final Typeface getTypeface() {
        return this.typeface;
    }

    /* JADX INFO: renamed from: component4$storyly_release, reason: from getter */
    public final String getIconThematicImageLabel() {
        return this.iconThematicImageLabel;
    }

    /* JADX INFO: renamed from: component13$storyly_release, reason: from getter */
    public final boolean getTypeIndicatorVisibility() {
        return this.typeIndicatorVisibility;
    }

    /* JADX INFO: renamed from: component12$storyly_release, reason: from getter */
    public final int getMinLikeCountToShowIcon() {
        return this.minLikeCountToShowIcon;
    }

    /* JADX INFO: renamed from: component11$storyly_release, reason: from getter */
    public final int getMinImpressionCountToShowIcon() {
        return this.minImpressionCountToShowIcon;
    }

    /* JADX INFO: renamed from: component10$storyly_release, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component1$storyly_release, reason: from getter */
    public final int getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final Integer get_iconCornerRadius() {
        return this._iconCornerRadius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Integer get_iconHeight() {
        return this._iconHeight;
    }
}
