package com.appsamurai.storyly.config.styling.group;

import android.graphics.Typeface;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupCustomIconSize;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bf\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0085\u0001Bû\u0001\b\u0000\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b#\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b(\u0010'J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b)\u0010'J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\nHÀ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\fHÀ\u0003¢\u0006\u0004\b-\u0010.J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002HÀ\u0003¢\u0006\u0004\b/\u0010$J\u0012\u00100\u001a\u0004\u0018\u00010\u0010HÀ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b2\u0010'J\u0012\u00103\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b3\u0010'J\u0012\u00104\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\u0015HÀ\u0003¢\u0006\u0004\b5\u00106J \u00107\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0017HÀ\u0003¢\u0006\u0004\b7\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b9\u0010'J\u0012\u0010:\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b:\u0010'J\u0012\u0010;\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0004\b;\u0010'J\u0012\u0010<\u001a\u0004\u0018\u00010\u0010HÀ\u0003¢\u0006\u0004\b<\u00101J\u0012\u0010=\u001a\u0004\u0018\u00010\u001dHÀ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u001fHÀ\u0003¢\u0006\u0004\b?\u0010@J¬\u0002\u0010A\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\nHÖ\u0001¢\u0006\u0004\bC\u0010,J\u0010\u0010D\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\bD\u0010EJ\u001a\u0010G\u001a\u00020\u00102\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bG\u0010HR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010I\u001a\u0004\bJ\u0010$\"\u0004\bK\u0010LR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010I\u001a\u0004\bM\u0010$\"\u0004\bN\u0010LR$\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010O\u001a\u0004\bP\u0010'\"\u0004\bQ\u0010RR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010O\u001a\u0004\bS\u0010'\"\u0004\bT\u0010RR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\b\u0010O\u001a\u0004\bU\u0010'\"\u0004\bV\u0010RR$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\t\u0010O\u001a\u0004\bW\u0010'\"\u0004\bX\u0010RR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010Y\u001a\u0004\bZ\u0010,\"\u0004\b[\u0010\\R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\r\u0010]\u001a\u0004\b^\u0010.\"\u0004\b_\u0010`R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010I\u001a\u0004\ba\u0010$\"\u0004\bb\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010c\u001a\u0004\bd\u00101\"\u0004\be\u0010fR$\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010O\u001a\u0004\bg\u0010'\"\u0004\bh\u0010RR$\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010O\u001a\u0004\bi\u0010'\"\u0004\bj\u0010RR$\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010O\u001a\u0004\bk\u0010'\"\u0004\bl\u0010RR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010m\u001a\u0004\bn\u00106\"\u0004\bo\u0010pR2\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00178\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010q\u001a\u0004\br\u00108\"\u0004\bs\u0010tR$\u0010\u0019\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010O\u001a\u0004\bu\u0010'\"\u0004\bv\u0010RR$\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010O\u001a\u0004\bw\u0010'\"\u0004\bx\u0010RR$\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010O\u001a\u0004\by\u0010'\"\u0004\bz\u0010RR$\u0010\u001c\u001a\u0004\u0018\u00010\u00108\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010c\u001a\u0004\b{\u00101\"\u0004\b|\u0010fR%\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0001@\u0001X\u0081\u000e¢\u0006\u0013\n\u0004\b\u001e\u0010}\u001a\u0004\b~\u0010>\"\u0005\b\u007f\u0010\u0080\u0001R(\u0010 \u001a\u0004\u0018\u00010\u001f8\u0001@\u0001X\u0081\u000e¢\u0006\u0016\n\u0005\b \u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010@\"\u0006\b\u0083\u0001\u0010\u0084\u0001"}, d2 = {"Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "", "", "", "iconBorderColorSeen", "iconBorderColorNotSeen", "iconBackgroundColor", "iconHeight", "iconWidth", "iconCornerRadius", "", "iconThematicImageLabel", "Lcom/appsamurai/storyly/StoryGroupAnimation;", "iconBorderAnimation", "Lcom/appsamurai/storyly/StoryGroupCustomIconSize;", "customIconSizeList", "", "pinIconVisible", "pinIconColor", "titleSeenColor", "titleNotSeenColor", "Landroid/graphics/Typeface;", "titleTypeface", "Lkotlin/Pair;", "titleTextSize", "titleLineCount", "titleMinLineCount", "titleMaxLineCount", "isTitleVisible", "Lcom/appsamurai/storyly/StoryGroupSize;", ContentDisposition.Parameters.Size, "Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;", "groupViewFactory", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/appsamurai/storyly/StoryGroupAnimation;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Typeface;Lkotlin/Pair;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/appsamurai/storyly/StoryGroupSize;Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;)V", "component1$storyly_release", "()Ljava/util/List;", "component2$storyly_release", "component3$storyly_release", "()Ljava/lang/Integer;", "component4$storyly_release", "component5$storyly_release", "component6$storyly_release", "component7$storyly_release", "()Ljava/lang/String;", "component8$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupAnimation;", "component9$storyly_release", "component10$storyly_release", "()Ljava/lang/Boolean;", "component11$storyly_release", "component12$storyly_release", "component13$storyly_release", "component14$storyly_release", "()Landroid/graphics/Typeface;", "component15$storyly_release", "()Lkotlin/Pair;", "component16$storyly_release", "component17$storyly_release", "component18$storyly_release", "component19$storyly_release", "component20$storyly_release", "()Lcom/appsamurai/storyly/StoryGroupSize;", "component21$storyly_release", "()Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lcom/appsamurai/storyly/StoryGroupAnimation;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Typeface;Lkotlin/Pair;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/appsamurai/storyly/StoryGroupSize;Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getIconBorderColorSeen$storyly_release", "setIconBorderColorSeen$storyly_release", "(Ljava/util/List;)V", "getIconBorderColorNotSeen$storyly_release", "setIconBorderColorNotSeen$storyly_release", "Ljava/lang/Integer;", "getIconBackgroundColor$storyly_release", "setIconBackgroundColor$storyly_release", "(Ljava/lang/Integer;)V", "getIconHeight$storyly_release", "setIconHeight$storyly_release", "getIconWidth$storyly_release", "setIconWidth$storyly_release", "getIconCornerRadius$storyly_release", "setIconCornerRadius$storyly_release", "Ljava/lang/String;", "getIconThematicImageLabel$storyly_release", "setIconThematicImageLabel$storyly_release", "(Ljava/lang/String;)V", "Lcom/appsamurai/storyly/StoryGroupAnimation;", "getIconBorderAnimation$storyly_release", "setIconBorderAnimation$storyly_release", "(Lcom/appsamurai/storyly/StoryGroupAnimation;)V", "getCustomIconSizeList$storyly_release", "setCustomIconSizeList$storyly_release", "Ljava/lang/Boolean;", "getPinIconVisible$storyly_release", "setPinIconVisible$storyly_release", "(Ljava/lang/Boolean;)V", "getPinIconColor$storyly_release", "setPinIconColor$storyly_release", "getTitleSeenColor$storyly_release", "setTitleSeenColor$storyly_release", "getTitleNotSeenColor$storyly_release", "setTitleNotSeenColor$storyly_release", "Landroid/graphics/Typeface;", "getTitleTypeface$storyly_release", "setTitleTypeface$storyly_release", "(Landroid/graphics/Typeface;)V", "Lkotlin/Pair;", "getTitleTextSize$storyly_release", "setTitleTextSize$storyly_release", "(Lkotlin/Pair;)V", "getTitleLineCount$storyly_release", "setTitleLineCount$storyly_release", "getTitleMinLineCount$storyly_release", "setTitleMinLineCount$storyly_release", "getTitleMaxLineCount$storyly_release", "setTitleMaxLineCount$storyly_release", "isTitleVisible$storyly_release", "setTitleVisible$storyly_release", "Lcom/appsamurai/storyly/StoryGroupSize;", "getSize$storyly_release", "setSize$storyly_release", "(Lcom/appsamurai/storyly/StoryGroupSize;)V", "Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;", "getGroupViewFactory$storyly_release", "setGroupViewFactory$storyly_release", "(Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StorylyStoryGroupStyling {
    private List<StoryGroupCustomIconSize> customIconSizeList;
    private StoryGroupViewFactory groupViewFactory;
    private Integer iconBackgroundColor;
    private StoryGroupAnimation iconBorderAnimation;
    private List<Integer> iconBorderColorNotSeen;
    private List<Integer> iconBorderColorSeen;
    private Integer iconCornerRadius;
    private Integer iconHeight;
    private String iconThematicImageLabel;
    private Integer iconWidth;
    private Boolean isTitleVisible;
    private Integer pinIconColor;
    private Boolean pinIconVisible;
    private StoryGroupSize size;
    private Integer titleLineCount;
    private Integer titleMaxLineCount;
    private Integer titleMinLineCount;
    private Integer titleNotSeenColor;
    private Integer titleSeenColor;
    private Pair<Integer, Integer> titleTextSize;
    private Typeface titleTypeface;

    public StorylyStoryGroupStyling(List<Integer> list, List<Integer> list2, Integer num, Integer num2, Integer num3, Integer num4, String str, StoryGroupAnimation storyGroupAnimation, List<StoryGroupCustomIconSize> list3, Boolean bool, Integer num5, Integer num6, Integer num7, Typeface typeface, Pair<Integer, Integer> pair, Integer num8, Integer num9, Integer num10, Boolean bool2, StoryGroupSize storyGroupSize, StoryGroupViewFactory storyGroupViewFactory) {
        this.iconBorderColorSeen = list;
        this.iconBorderColorNotSeen = list2;
        this.iconBackgroundColor = num;
        this.iconHeight = num2;
        this.iconWidth = num3;
        this.iconCornerRadius = num4;
        this.iconThematicImageLabel = str;
        this.iconBorderAnimation = storyGroupAnimation;
        this.customIconSizeList = list3;
        this.pinIconVisible = bool;
        this.pinIconColor = num5;
        this.titleSeenColor = num6;
        this.titleNotSeenColor = num7;
        this.titleTypeface = typeface;
        this.titleTextSize = pair;
        this.titleLineCount = num8;
        this.titleMinLineCount = num9;
        this.titleMaxLineCount = num10;
        this.isTitleVisible = bool2;
        this.size = storyGroupSize;
        this.groupViewFactory = storyGroupViewFactory;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyStoryGroupStyling(iconBorderColorSeen=");
        sb.append(this.iconBorderColorSeen);
        sb.append(", iconBorderColorNotSeen=");
        sb.append(this.iconBorderColorNotSeen);
        sb.append(", iconBackgroundColor=");
        sb.append(this.iconBackgroundColor);
        sb.append(", iconHeight=");
        sb.append(this.iconHeight);
        sb.append(", iconWidth=");
        sb.append(this.iconWidth);
        sb.append(", iconCornerRadius=");
        sb.append(this.iconCornerRadius);
        sb.append(", iconThematicImageLabel=");
        sb.append((Object) this.iconThematicImageLabel);
        sb.append(", iconBorderAnimation=");
        sb.append(this.iconBorderAnimation);
        sb.append(", customIconSizeList=");
        sb.append(this.customIconSizeList);
        sb.append(", pinIconVisible=");
        sb.append(this.pinIconVisible);
        sb.append(", pinIconColor=");
        sb.append(this.pinIconColor);
        sb.append(", titleSeenColor=");
        sb.append(this.titleSeenColor);
        sb.append(", titleNotSeenColor=");
        sb.append(this.titleNotSeenColor);
        sb.append(", titleTypeface=");
        sb.append(this.titleTypeface);
        sb.append(", titleTextSize=");
        sb.append(this.titleTextSize);
        sb.append(", titleLineCount=");
        sb.append(this.titleLineCount);
        sb.append(", titleMinLineCount=");
        sb.append(this.titleMinLineCount);
        sb.append(", titleMaxLineCount=");
        sb.append(this.titleMaxLineCount);
        sb.append(", isTitleVisible=");
        sb.append(this.isTitleVisible);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", groupViewFactory=");
        sb.append(this.groupViewFactory);
        sb.append(')');
        return sb.toString();
    }

    public final void setTitleVisible$storyly_release(Boolean bool) {
        this.isTitleVisible = bool;
    }

    public final void setTitleTypeface$storyly_release(Typeface typeface) {
        this.titleTypeface = typeface;
    }

    public final void setTitleTextSize$storyly_release(Pair<Integer, Integer> pair) {
        this.titleTextSize = pair;
    }

    public final void setTitleSeenColor$storyly_release(Integer num) {
        this.titleSeenColor = num;
    }

    public final void setTitleNotSeenColor$storyly_release(Integer num) {
        this.titleNotSeenColor = num;
    }

    public final void setTitleMinLineCount$storyly_release(Integer num) {
        this.titleMinLineCount = num;
    }

    public final void setTitleMaxLineCount$storyly_release(Integer num) {
        this.titleMaxLineCount = num;
    }

    public final void setTitleLineCount$storyly_release(Integer num) {
        this.titleLineCount = num;
    }

    public final void setSize$storyly_release(StoryGroupSize storyGroupSize) {
        this.size = storyGroupSize;
    }

    public final void setPinIconVisible$storyly_release(Boolean bool) {
        this.pinIconVisible = bool;
    }

    public final void setPinIconColor$storyly_release(Integer num) {
        this.pinIconColor = num;
    }

    public final void setIconWidth$storyly_release(Integer num) {
        this.iconWidth = num;
    }

    public final void setIconThematicImageLabel$storyly_release(String str) {
        this.iconThematicImageLabel = str;
    }

    public final void setIconHeight$storyly_release(Integer num) {
        this.iconHeight = num;
    }

    public final void setIconCornerRadius$storyly_release(Integer num) {
        this.iconCornerRadius = num;
    }

    public final void setIconBorderColorSeen$storyly_release(List<Integer> list) {
        this.iconBorderColorSeen = list;
    }

    public final void setIconBorderColorNotSeen$storyly_release(List<Integer> list) {
        this.iconBorderColorNotSeen = list;
    }

    public final void setIconBorderAnimation$storyly_release(StoryGroupAnimation storyGroupAnimation) {
        this.iconBorderAnimation = storyGroupAnimation;
    }

    public final void setIconBackgroundColor$storyly_release(Integer num) {
        this.iconBackgroundColor = num;
    }

    public final void setGroupViewFactory$storyly_release(StoryGroupViewFactory storyGroupViewFactory) {
        this.groupViewFactory = storyGroupViewFactory;
    }

    public final void setCustomIconSizeList$storyly_release(List<StoryGroupCustomIconSize> list) {
        this.customIconSizeList = list;
    }

    public final Boolean isTitleVisible$storyly_release() {
        return this.isTitleVisible;
    }

    public final int hashCode() {
        List<Integer> list = this.iconBorderColorSeen;
        int iHashCode = list == null ? 0 : list.hashCode();
        List<Integer> list2 = this.iconBorderColorNotSeen;
        int iHashCode2 = list2 == null ? 0 : list2.hashCode();
        Integer num = this.iconBackgroundColor;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        Integer num2 = this.iconHeight;
        int iHashCode4 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.iconWidth;
        int iHashCode5 = num3 == null ? 0 : num3.hashCode();
        Integer num4 = this.iconCornerRadius;
        int iHashCode6 = num4 == null ? 0 : num4.hashCode();
        String str = this.iconThematicImageLabel;
        int iHashCode7 = str == null ? 0 : str.hashCode();
        StoryGroupAnimation storyGroupAnimation = this.iconBorderAnimation;
        int iHashCode8 = storyGroupAnimation == null ? 0 : storyGroupAnimation.hashCode();
        List<StoryGroupCustomIconSize> list3 = this.customIconSizeList;
        int iHashCode9 = list3 == null ? 0 : list3.hashCode();
        Boolean bool = this.pinIconVisible;
        int iHashCode10 = bool == null ? 0 : bool.hashCode();
        Integer num5 = this.pinIconColor;
        int iHashCode11 = num5 == null ? 0 : num5.hashCode();
        Integer num6 = this.titleSeenColor;
        int iHashCode12 = num6 == null ? 0 : num6.hashCode();
        Integer num7 = this.titleNotSeenColor;
        int iHashCode13 = num7 == null ? 0 : num7.hashCode();
        Typeface typeface = this.titleTypeface;
        int iHashCode14 = typeface == null ? 0 : typeface.hashCode();
        Pair<Integer, Integer> pair = this.titleTextSize;
        int iHashCode15 = pair == null ? 0 : pair.hashCode();
        Integer num8 = this.titleLineCount;
        int iHashCode16 = num8 == null ? 0 : num8.hashCode();
        Integer num9 = this.titleMinLineCount;
        int iHashCode17 = num9 == null ? 0 : num9.hashCode();
        Integer num10 = this.titleMaxLineCount;
        int iHashCode18 = num10 == null ? 0 : num10.hashCode();
        Boolean bool2 = this.isTitleVisible;
        int iHashCode19 = bool2 == null ? 0 : bool2.hashCode();
        StoryGroupSize storyGroupSize = this.size;
        int iHashCode20 = storyGroupSize == null ? 0 : storyGroupSize.hashCode();
        StoryGroupViewFactory storyGroupViewFactory = this.groupViewFactory;
        return (((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + iHashCode20) * 31) + (storyGroupViewFactory != null ? storyGroupViewFactory.hashCode() : 0);
    }

    public final Typeface getTitleTypeface$storyly_release() {
        return this.titleTypeface;
    }

    public final Pair<Integer, Integer> getTitleTextSize$storyly_release() {
        return this.titleTextSize;
    }

    public final Integer getTitleSeenColor$storyly_release() {
        return this.titleSeenColor;
    }

    public final Integer getTitleNotSeenColor$storyly_release() {
        return this.titleNotSeenColor;
    }

    public final Integer getTitleMinLineCount$storyly_release() {
        return this.titleMinLineCount;
    }

    public final Integer getTitleMaxLineCount$storyly_release() {
        return this.titleMaxLineCount;
    }

    public final Integer getTitleLineCount$storyly_release() {
        return this.titleLineCount;
    }

    public final StoryGroupSize getSize$storyly_release() {
        return this.size;
    }

    public final Boolean getPinIconVisible$storyly_release() {
        return this.pinIconVisible;
    }

    public final Integer getPinIconColor$storyly_release() {
        return this.pinIconColor;
    }

    public final Integer getIconWidth$storyly_release() {
        return this.iconWidth;
    }

    public final String getIconThematicImageLabel$storyly_release() {
        return this.iconThematicImageLabel;
    }

    public final Integer getIconHeight$storyly_release() {
        return this.iconHeight;
    }

    public final Integer getIconCornerRadius$storyly_release() {
        return this.iconCornerRadius;
    }

    public final List<Integer> getIconBorderColorSeen$storyly_release() {
        return this.iconBorderColorSeen;
    }

    public final List<Integer> getIconBorderColorNotSeen$storyly_release() {
        return this.iconBorderColorNotSeen;
    }

    public final StoryGroupAnimation getIconBorderAnimation$storyly_release() {
        return this.iconBorderAnimation;
    }

    public final Integer getIconBackgroundColor$storyly_release() {
        return this.iconBackgroundColor;
    }

    public final StoryGroupViewFactory getGroupViewFactory$storyly_release() {
        return this.groupViewFactory;
    }

    public final List<StoryGroupCustomIconSize> getCustomIconSizeList$storyly_release() {
        return this.customIconSizeList;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorylyStoryGroupStyling)) {
            return false;
        }
        StorylyStoryGroupStyling storylyStoryGroupStyling = (StorylyStoryGroupStyling) other;
        return Intrinsics.areEqual(this.iconBorderColorSeen, storylyStoryGroupStyling.iconBorderColorSeen) && Intrinsics.areEqual(this.iconBorderColorNotSeen, storylyStoryGroupStyling.iconBorderColorNotSeen) && Intrinsics.areEqual(this.iconBackgroundColor, storylyStoryGroupStyling.iconBackgroundColor) && Intrinsics.areEqual(this.iconHeight, storylyStoryGroupStyling.iconHeight) && Intrinsics.areEqual(this.iconWidth, storylyStoryGroupStyling.iconWidth) && Intrinsics.areEqual(this.iconCornerRadius, storylyStoryGroupStyling.iconCornerRadius) && Intrinsics.areEqual(this.iconThematicImageLabel, storylyStoryGroupStyling.iconThematicImageLabel) && this.iconBorderAnimation == storylyStoryGroupStyling.iconBorderAnimation && Intrinsics.areEqual(this.customIconSizeList, storylyStoryGroupStyling.customIconSizeList) && Intrinsics.areEqual(this.pinIconVisible, storylyStoryGroupStyling.pinIconVisible) && Intrinsics.areEqual(this.pinIconColor, storylyStoryGroupStyling.pinIconColor) && Intrinsics.areEqual(this.titleSeenColor, storylyStoryGroupStyling.titleSeenColor) && Intrinsics.areEqual(this.titleNotSeenColor, storylyStoryGroupStyling.titleNotSeenColor) && Intrinsics.areEqual(this.titleTypeface, storylyStoryGroupStyling.titleTypeface) && Intrinsics.areEqual(this.titleTextSize, storylyStoryGroupStyling.titleTextSize) && Intrinsics.areEqual(this.titleLineCount, storylyStoryGroupStyling.titleLineCount) && Intrinsics.areEqual(this.titleMinLineCount, storylyStoryGroupStyling.titleMinLineCount) && Intrinsics.areEqual(this.titleMaxLineCount, storylyStoryGroupStyling.titleMaxLineCount) && Intrinsics.areEqual(this.isTitleVisible, storylyStoryGroupStyling.isTitleVisible) && this.size == storylyStoryGroupStyling.size && Intrinsics.areEqual(this.groupViewFactory, storylyStoryGroupStyling.groupViewFactory);
    }

    public final StorylyStoryGroupStyling copy(List<Integer> iconBorderColorSeen, List<Integer> iconBorderColorNotSeen, Integer iconBackgroundColor, Integer iconHeight, Integer iconWidth, Integer iconCornerRadius, String iconThematicImageLabel, StoryGroupAnimation iconBorderAnimation, List<StoryGroupCustomIconSize> customIconSizeList, Boolean pinIconVisible, Integer pinIconColor, Integer titleSeenColor, Integer titleNotSeenColor, Typeface titleTypeface, Pair<Integer, Integer> titleTextSize, Integer titleLineCount, Integer titleMinLineCount, Integer titleMaxLineCount, Boolean isTitleVisible, StoryGroupSize size, StoryGroupViewFactory groupViewFactory) {
        return new StorylyStoryGroupStyling(iconBorderColorSeen, iconBorderColorNotSeen, iconBackgroundColor, iconHeight, iconWidth, iconCornerRadius, iconThematicImageLabel, iconBorderAnimation, customIconSizeList, pinIconVisible, pinIconColor, titleSeenColor, titleNotSeenColor, titleTypeface, titleTextSize, titleLineCount, titleMinLineCount, titleMaxLineCount, isTitleVisible, size, groupViewFactory);
    }

    public final List<StoryGroupCustomIconSize> component9$storyly_release() {
        return this.customIconSizeList;
    }

    /* JADX INFO: renamed from: component8$storyly_release, reason: from getter */
    public final StoryGroupAnimation getIconBorderAnimation() {
        return this.iconBorderAnimation;
    }

    /* JADX INFO: renamed from: component7$storyly_release, reason: from getter */
    public final String getIconThematicImageLabel() {
        return this.iconThematicImageLabel;
    }

    /* JADX INFO: renamed from: component6$storyly_release, reason: from getter */
    public final Integer getIconCornerRadius() {
        return this.iconCornerRadius;
    }

    /* JADX INFO: renamed from: component5$storyly_release, reason: from getter */
    public final Integer getIconWidth() {
        return this.iconWidth;
    }

    /* JADX INFO: renamed from: component4$storyly_release, reason: from getter */
    public final Integer getIconHeight() {
        return this.iconHeight;
    }

    /* JADX INFO: renamed from: component3$storyly_release, reason: from getter */
    public final Integer getIconBackgroundColor() {
        return this.iconBackgroundColor;
    }

    /* JADX INFO: renamed from: component21$storyly_release, reason: from getter */
    public final StoryGroupViewFactory getGroupViewFactory() {
        return this.groupViewFactory;
    }

    /* JADX INFO: renamed from: component20$storyly_release, reason: from getter */
    public final StoryGroupSize getSize() {
        return this.size;
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\fJ\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\fJ\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0004¢\u0006\u0004\b\"\u0010\bJ\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b#\u0010\fJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b$\u0010\fJ!\u0010'\u001a\u00020\u00002\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050%¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b-\u0010+J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b2\u0010\u0010J\u0015\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\r\u0010<\u001a\u00020;¢\u0006\u0004\b<\u0010=R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010BR\u0018\u0010D\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010?R\u0018\u0010J\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\u0018\u0010M\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010BR\u0018\u0010N\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010BR\u0018\u0010O\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR&\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010S\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010BR\u0018\u0010T\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u0018\u0010U\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010BR\u0018\u0010V\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010KR\u0018\u0010W\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010Y"}, d2 = {"Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "", "<init>", "()V", "", "", "colors", "setIconBorderColorSeen", "(Ljava/util/List;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "setIconBorderColorNotSeen", TtmlNode.ATTR_TTS_COLOR, "setIconBackgroundColor", "(I)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "", "isVisible", "setPinIconVisibility", "(Z)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "setPinIconColor", "height", "setIconHeight", "width", "setIconWidth", "radius", "setIconCornerRadius", "", "label", "setIconThematicImageLabel", "(Ljava/lang/String;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "Lcom/appsamurai/storyly/StoryGroupAnimation;", "animation", "setIconBorderAnimation", "(Lcom/appsamurai/storyly/StoryGroupAnimation;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "Lcom/appsamurai/storyly/StoryGroupCustomIconSize;", "customIconSizeList", "setCustomIconSizeList", "setTitleSeenColor", "setTitleNotSeenColor", "Lkotlin/Pair;", "typeSizePair", "setTitleTextSize", "(Lkotlin/Pair;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "count", "setTitleLineCount", "(Ljava/lang/Integer;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "setTitleMinLineCount", "setTitleMaxLineCount", "Landroid/graphics/Typeface;", "typeface", "setTitleTypeface", "(Landroid/graphics/Typeface;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "setTitleVisibility", "Lcom/appsamurai/storyly/StoryGroupSize;", ContentDisposition.Parameters.Size, "setSize", "(Lcom/appsamurai/storyly/StoryGroupSize;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;", "factory", "setCustomGroupViewFactory", "(Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;)Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling$Builder;", "Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/styling/group/StorylyStoryGroupStyling;", "iconBorderColorSeen", "Ljava/util/List;", "iconBorderColorNotSeen", "iconBackgroundColor", "Ljava/lang/Integer;", "iconHeight", "iconWidth", "iconCornerRadius", "iconThematicImageLabel", "Ljava/lang/String;", "iconBorderAnimation", "Lcom/appsamurai/storyly/StoryGroupAnimation;", "pinIconVisible", "Ljava/lang/Boolean;", "pinIconColor", "titleSeenColor", "titleNotSeenColor", "titleTypeface", "Landroid/graphics/Typeface;", "titleTextSize", "Lkotlin/Pair;", "titleLineCount", "titleMinLineCount", "titleMaxLineCount", "isTitleVisible", "customGroupViewFactory", "Lcom/appsamurai/storyly/config/styling/group/StoryGroupViewFactory;", "Lcom/appsamurai/storyly/StoryGroupSize;"}, k = 1, mv = {1, 5, 1})
    public static final class Builder {
        private StoryGroupViewFactory customGroupViewFactory;
        private List<StoryGroupCustomIconSize> customIconSizeList;
        private Integer iconBackgroundColor;
        private StoryGroupAnimation iconBorderAnimation;
        private List<Integer> iconBorderColorNotSeen;
        private List<Integer> iconBorderColorSeen;
        private Integer iconCornerRadius;
        private Integer iconHeight;
        private String iconThematicImageLabel;
        private Integer iconWidth;
        private Boolean isTitleVisible;
        private Integer pinIconColor;
        private Boolean pinIconVisible;
        private StoryGroupSize size;
        private Integer titleLineCount;
        private Integer titleMaxLineCount;
        private Integer titleMinLineCount;
        private Integer titleNotSeenColor;
        private Integer titleSeenColor;
        private Pair<Integer, Integer> titleTextSize;
        private Typeface titleTypeface;

        public final StorylyStoryGroupStyling build() {
            return new StorylyStoryGroupStyling(this.iconBorderColorSeen, this.iconBorderColorNotSeen, this.iconBackgroundColor, this.iconHeight, this.iconWidth, this.iconCornerRadius, this.iconThematicImageLabel, this.iconBorderAnimation, this.customIconSizeList, this.pinIconVisible, this.pinIconColor, this.titleSeenColor, this.titleNotSeenColor, this.titleTypeface, this.titleTextSize, this.titleLineCount, this.titleMinLineCount, this.titleMaxLineCount, this.isTitleVisible, this.size, this.customGroupViewFactory);
        }

        public final Builder setIconBackgroundColor(int color) {
            this.iconBackgroundColor = Integer.valueOf(color);
            return this;
        }

        public final Builder setIconCornerRadius(int radius) {
            this.iconCornerRadius = Integer.valueOf(radius);
            return this;
        }

        public final Builder setIconHeight(int height) {
            this.iconHeight = Integer.valueOf(height);
            return this;
        }

        public final Builder setIconWidth(int width) {
            this.iconWidth = Integer.valueOf(width);
            return this;
        }

        public final Builder setPinIconColor(int color) {
            this.pinIconColor = Integer.valueOf(color);
            return this;
        }

        public final Builder setPinIconVisibility(boolean isVisible) {
            this.pinIconVisible = Boolean.valueOf(isVisible);
            return this;
        }

        public final Builder setTitleNotSeenColor(int color) {
            this.titleNotSeenColor = Integer.valueOf(color);
            return this;
        }

        public final Builder setTitleSeenColor(int color) {
            this.titleSeenColor = Integer.valueOf(color);
            return this;
        }

        public final Builder setTitleVisibility(boolean isVisible) {
            this.isTitleVisible = Boolean.valueOf(isVisible);
            return this;
        }

        public final Builder setTitleTypeface(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "");
            this.titleTypeface = typeface;
            return this;
        }

        public final Builder setTitleTextSize(Pair<Integer, Integer> typeSizePair) {
            Intrinsics.checkNotNullParameter(typeSizePair, "");
            this.titleTextSize = typeSizePair;
            return this;
        }

        public final Builder setTitleMinLineCount(Integer count) {
            this.titleMinLineCount = count;
            return this;
        }

        public final Builder setTitleMaxLineCount(Integer count) {
            this.titleMaxLineCount = count;
            return this;
        }

        public final Builder setTitleLineCount(Integer count) {
            this.titleLineCount = count;
            return this;
        }

        public final Builder setSize(StoryGroupSize size) {
            Intrinsics.checkNotNullParameter(size, "");
            this.size = size;
            return this;
        }

        public final Builder setIconThematicImageLabel(String label) {
            this.iconThematicImageLabel = label;
            return this;
        }

        public final Builder setIconBorderColorSeen(List<Integer> colors) {
            Intrinsics.checkNotNullParameter(colors, "");
            this.iconBorderColorSeen = colors;
            return this;
        }

        public final Builder setIconBorderColorNotSeen(List<Integer> colors) {
            Intrinsics.checkNotNullParameter(colors, "");
            this.iconBorderColorNotSeen = colors;
            return this;
        }

        public final Builder setIconBorderAnimation(StoryGroupAnimation animation) {
            Intrinsics.checkNotNullParameter(animation, "");
            this.iconBorderAnimation = animation;
            return this;
        }

        public final Builder setCustomIconSizeList(List<StoryGroupCustomIconSize> customIconSizeList) {
            Intrinsics.checkNotNullParameter(customIconSizeList, "");
            this.customIconSizeList = customIconSizeList;
            return this;
        }

        public final Builder setCustomGroupViewFactory(StoryGroupViewFactory factory) {
            this.customGroupViewFactory = factory;
            return this;
        }
    }

    public final List<Integer> component2$storyly_release() {
        return this.iconBorderColorNotSeen;
    }

    /* JADX INFO: renamed from: component19$storyly_release, reason: from getter */
    public final Boolean getIsTitleVisible() {
        return this.isTitleVisible;
    }

    /* JADX INFO: renamed from: component18$storyly_release, reason: from getter */
    public final Integer getTitleMaxLineCount() {
        return this.titleMaxLineCount;
    }

    /* JADX INFO: renamed from: component17$storyly_release, reason: from getter */
    public final Integer getTitleMinLineCount() {
        return this.titleMinLineCount;
    }

    /* JADX INFO: renamed from: component16$storyly_release, reason: from getter */
    public final Integer getTitleLineCount() {
        return this.titleLineCount;
    }

    public final Pair<Integer, Integer> component15$storyly_release() {
        return this.titleTextSize;
    }

    /* JADX INFO: renamed from: component14$storyly_release, reason: from getter */
    public final Typeface getTitleTypeface() {
        return this.titleTypeface;
    }

    /* JADX INFO: renamed from: component13$storyly_release, reason: from getter */
    public final Integer getTitleNotSeenColor() {
        return this.titleNotSeenColor;
    }

    /* JADX INFO: renamed from: component12$storyly_release, reason: from getter */
    public final Integer getTitleSeenColor() {
        return this.titleSeenColor;
    }

    /* JADX INFO: renamed from: component11$storyly_release, reason: from getter */
    public final Integer getPinIconColor() {
        return this.pinIconColor;
    }

    /* JADX INFO: renamed from: component10$storyly_release, reason: from getter */
    public final Boolean getPinIconVisible() {
        return this.pinIconVisible;
    }

    public final List<Integer> component1$storyly_release() {
        return this.iconBorderColorSeen;
    }
}
