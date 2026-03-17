package com.appsamurai.storyly.storyly_flutter;

import android.content.Context;
import android.graphics.Color;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.StorylyInit;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.config.StorylyShareConfig;
import com.appsamurai.storyly.config.styling.bar.StorylyBarStyling;
import com.appsamurai.storyly.config.styling.group.StorylyStoryGroupStyling;
import com.appsamurai.storyly.config.styling.story.StorylyStoryStyling;
import com.google.common.base.Ascii;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u0004\u0018\u00010\u00162\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0013j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001`\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J)\u0010%\u001a\u00020#2\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J)\u0010'\u001a\u00020#2\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010&J)\u0010(\u001a\u00020#2\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010&J1\u0010)\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010*J1\u0010+\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b+\u0010*J)\u0010,\u001a\u00020#2\u0010\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/StorylyInitMapper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "animation", "Lcom/appsamurai/storyly/StoryGroupAnimation;", "getStoryGroupAnimation", "(Ljava/lang/String;)Lcom/appsamurai/storyly/StoryGroupAnimation;", "orientation", "Lcom/appsamurai/storyly/StoryGroupListOrientation;", "getStoryGroupListOrientation", "(Ljava/lang/String;)Lcom/appsamurai/storyly/StoryGroupListOrientation;", ContentDisposition.Parameters.Size, "Lcom/appsamurai/storyly/StoryGroupSize;", "getStoryGroupSize", "(Ljava/lang/String;)Lcom/appsamurai/storyly/StoryGroupSize;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", PendingItemContent.TYPE_JSON, "Lcom/appsamurai/storyly/StorylyInit;", "getStorylyInit$storyly_flutter_release", "(Ljava/util/HashMap;)Lcom/appsamurai/storyly/StorylyInit;", "layoutDirection", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "getStorylyLayoutDirection", "(Ljava/lang/String;)Lcom/appsamurai/storyly/StorylyLayoutDirection;", "Lcom/appsamurai/storyly/config/StorylyConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "stFrameworkSet", "(Lcom/appsamurai/storyly/config/StorylyConfig;)V", "", "Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "configBuilder", "stProductConfig", "(Ljava/util/Map;Lcom/appsamurai/storyly/config/StorylyConfig$Builder;)Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "stShareConfig", "stStoryBarStyling", "stStoryStyling", "(Landroid/content/Context;Ljava/util/Map;Lcom/appsamurai/storyly/config/StorylyConfig$Builder;)Lcom/appsamurai/storyly/config/StorylyConfig$Builder;", "stStorylyGroupStyling", "stStorylyInit", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StorylyInitMapper {
    private static final byte[] $$a = {56, -5, -109, 120, 7, 10, 0, 1, -14, Ascii.SO};
    private static final int $$b = 109;
    private final Context context;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 4
            int r7 = r7 + 102
            byte[] r0 = com.appsamurai.storyly.storyly_flutter.StorylyInitMapper.$$a
            int r8 = r8 * 3
            int r1 = r8 + 7
            byte[] r1 = new byte[r1]
            int r8 = r8 + 6
            r2 = 0
            if (r0 != 0) goto L19
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2f
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L29:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L2f:
            int r3 = r3 + r6
            int r6 = r3 + (-1)
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.StorylyInitMapper.a(short, int, byte, java.lang.Object[]):void");
    }

    public StorylyInitMapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.context = context;
    }

    public final StorylyInit getStorylyInit$storyly_flutter_release(HashMap<String, Object> json) {
        Intrinsics.checkNotNullParameter(json, "");
        Object obj = json.get("storylyInit");
        Map<String, ?> map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return null;
        }
        Object obj2 = map.get("storylyId");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            return null;
        }
        Object obj3 = json.get("storyGroupStyling");
        Map<String, ?> map2 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map2 == null) {
            return null;
        }
        Object obj4 = json.get("storyBarStyling");
        Map<String, ?> map3 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map3 == null) {
            return null;
        }
        Object obj5 = json.get("storyStyling");
        Map<String, ?> map4 = obj5 instanceof Map ? (Map) obj5 : null;
        if (map4 == null) {
            return null;
        }
        Object obj6 = json.get("storyShareConfig");
        Map<String, ?> map5 = obj6 instanceof Map ? (Map) obj6 : null;
        if (map5 == null) {
            return null;
        }
        Object obj7 = json.get("storyProductConfig");
        Map<String, ?> map6 = obj7 instanceof Map ? (Map) obj7 : null;
        if (map6 == null) {
            return null;
        }
        StorylyConfig storylyConfigBuild = stProductConfig(map6, stShareConfig(map5, stStoryStyling(this.context, map4, stStoryBarStyling(map3, stStorylyGroupStyling(this.context, map2, stStorylyInit(map, new StorylyConfig.Builder())))))).build();
        stFrameworkSet(storylyConfigBuild);
        return new StorylyInit(str, storylyConfigBuild);
    }

    private final void stFrameworkSet(StorylyConfig config) {
        byte b = $$a[6];
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        config.setFramework((String) objArr[0]);
    }

    private final StorylyConfig.Builder stStorylyInit(Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        Object obj = json.get("storylySegments");
        List list = obj instanceof List ? (List) obj : null;
        StorylyConfig.Builder labels = configBuilder.setLabels(list != null ? CollectionsKt.toSet(list) : null);
        Object obj2 = json.get("customParameter");
        StorylyConfig.Builder customParameter = labels.setCustomParameter(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = json.get("storylyIsTestMode");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        StorylyConfig.Builder testMode = customParameter.setTestMode(bool != null ? bool.booleanValue() : false);
        Object obj4 = json.get("userProperty");
        Map<String, String> mapEmptyMap = obj4 instanceof Map ? (Map) obj4 : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        StorylyConfig.Builder userData = testMode.setUserData(mapEmptyMap);
        Object obj5 = json.get("storylyLayoutDirection");
        StorylyConfig.Builder layoutDirection = userData.setLayoutDirection(getStorylyLayoutDirection(obj5 instanceof String ? (String) obj5 : null));
        Object obj6 = json.get("storylyLocale");
        return layoutDirection.setLocale(obj6 instanceof String ? (String) obj6 : null);
    }

    private final StorylyConfig.Builder stStorylyGroupStyling(Context context, Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        StorylyStoryGroupStyling.Builder builder = new StorylyStoryGroupStyling.Builder();
        Object obj = json.get("iconBorderColorSeen");
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
            }
            builder = builder.setIconBorderColorSeen(arrayList);
        }
        Object obj2 = json.get("iconBorderColorNotSeen");
        List list3 = obj2 instanceof List ? (List) obj2 : null;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(Color.parseColor((String) it2.next())));
            }
            builder = builder.setIconBorderColorNotSeen(arrayList2);
        }
        Object obj3 = json.get("iconBackgroundColor");
        String str = obj3 instanceof String ? (String) obj3 : null;
        if (str != null) {
            builder = builder.setIconBackgroundColor(Color.parseColor(str));
        }
        Object obj4 = json.get("pinIconColor");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        if (str2 != null) {
            builder = builder.setPinIconColor(Color.parseColor(str2));
        }
        Object obj5 = json.get("iconHeight");
        Integer num = obj5 instanceof Integer ? (Integer) obj5 : null;
        if (num != null) {
            builder = builder.setIconHeight(num.intValue());
        }
        Object obj6 = json.get("iconWidth");
        Integer num2 = obj6 instanceof Integer ? (Integer) obj6 : null;
        if (num2 != null) {
            builder = builder.setIconWidth(num2.intValue());
        }
        Object obj7 = json.get("iconCornerRadius");
        Integer num3 = obj7 instanceof Integer ? (Integer) obj7 : null;
        if (num3 != null) {
            builder = builder.setIconCornerRadius(num3.intValue());
        }
        Object obj8 = json.get("iconBorderAnimation");
        StorylyStoryGroupStyling.Builder iconBorderAnimation = builder.setIconBorderAnimation(getStoryGroupAnimation(obj8 instanceof String ? (String) obj8 : null));
        Object obj9 = json.get("titleSeenColor");
        String str3 = obj9 instanceof String ? (String) obj9 : null;
        if (str3 != null) {
            iconBorderAnimation = iconBorderAnimation.setTitleSeenColor(Color.parseColor(str3));
        }
        Object obj10 = json.get("titleNotSeenColor");
        String str4 = obj10 instanceof String ? (String) obj10 : null;
        if (str4 != null) {
            iconBorderAnimation = iconBorderAnimation.setTitleNotSeenColor(Color.parseColor(str4));
        }
        Object obj11 = json.get("titleLineCount");
        StorylyStoryGroupStyling.Builder titleLineCount = iconBorderAnimation.setTitleLineCount(obj11 instanceof Integer ? (Integer) obj11 : null);
        Object obj12 = json.get("titleFont");
        titleLineCount.setTitleTypeface(UtilKt.getTypeface(context, obj12 instanceof String ? (String) obj12 : null));
        Object obj13 = json.get("titleTextSize");
        Integer num4 = obj13 instanceof Integer ? (Integer) obj13 : null;
        if (num4 != null) {
            titleLineCount = titleLineCount.setTitleTextSize(new Pair<>(0, Integer.valueOf(num4.intValue())));
        }
        Object obj14 = json.get("titleVisible");
        Boolean bool = obj14 instanceof Boolean ? (Boolean) obj14 : null;
        StorylyStoryGroupStyling.Builder titleVisibility = titleLineCount.setTitleVisibility(bool != null ? bool.booleanValue() : true);
        Object obj15 = json.get("groupSize");
        return configBuilder.setStoryGroupStyling(titleVisibility.setSize(getStoryGroupSize(obj15 instanceof String ? (String) obj15 : null)).build());
    }

    private final StorylyConfig.Builder stStoryBarStyling(Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        StorylyBarStyling.Builder builder = new StorylyBarStyling.Builder();
        Object obj = json.get("orientation");
        StorylyBarStyling.Builder orientation = builder.setOrientation(getStoryGroupListOrientation(obj instanceof String ? (String) obj : null));
        Object obj2 = json.get("sections");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        StorylyBarStyling.Builder section = orientation.setSection(num != null ? num.intValue() : 1);
        Object obj3 = json.get("horizontalEdgePadding");
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        StorylyBarStyling.Builder horizontalEdgePadding = section.setHorizontalEdgePadding(num2 != null ? num2.intValue() : UtilKt.dpToPixel(4));
        Object obj4 = json.get("verticalEdgePadding");
        Integer num3 = obj4 instanceof Integer ? (Integer) obj4 : null;
        StorylyBarStyling.Builder verticalEdgePadding = horizontalEdgePadding.setVerticalEdgePadding(num3 != null ? num3.intValue() : UtilKt.dpToPixel(4));
        Object obj5 = json.get("horizontalPaddingBetweenItems");
        Integer num4 = obj5 instanceof Integer ? (Integer) obj5 : null;
        StorylyBarStyling.Builder horizontalPaddingBetweenItems = verticalEdgePadding.setHorizontalPaddingBetweenItems(num4 != null ? num4.intValue() : UtilKt.dpToPixel(8));
        Object obj6 = json.get("verticalPaddingBetweenItems");
        Integer num5 = obj6 instanceof Integer ? (Integer) obj6 : null;
        return configBuilder.setBarStyling(horizontalPaddingBetweenItems.setVerticalPaddingBetweenItems(num5 != null ? num5.intValue() : UtilKt.dpToPixel(8)).build());
    }

    private final StorylyConfig.Builder stStoryStyling(Context context, Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        StorylyStoryStyling.Builder builder = new StorylyStoryStyling.Builder();
        Object obj = json.get("headerIconBorderColor");
        List list = obj instanceof List ? (List) obj : null;
        StorylyStoryStyling.Builder titleColor = builder;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
            }
            titleColor = builder.setHeaderIconBorderColor(arrayList);
        }
        Object obj2 = json.get("titleColor");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str != null) {
            titleColor = titleColor.setTitleColor(Color.parseColor(str));
        }
        Object obj3 = json.get("titleFont");
        titleColor.setTitleTypeface(UtilKt.getTypeface(context, obj3 instanceof String ? (String) obj3 : null));
        Object obj4 = json.get("interactiveFont");
        titleColor.setInteractiveTypeface(UtilKt.getTypeface(context, obj4 instanceof String ? (String) obj4 : null));
        Object obj5 = json.get("progressBarColor");
        List list3 = obj5 instanceof List ? (List) obj5 : null;
        StorylyStoryStyling.Builder builder2 = titleColor;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Integer.valueOf(Color.parseColor((String) it2.next())));
            }
            StorylyStoryStyling.Builder progressBarColor = titleColor.setProgressBarColor(arrayList2);
            Intrinsics.checkNotNullExpressionValue(progressBarColor, "");
            builder2 = progressBarColor;
        }
        StorylyStoryStyling.Builder builder3 = builder2;
        Object obj6 = json.get("isTitleVisible");
        Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
        StorylyStoryStyling.Builder titleVisibility = builder3.setTitleVisibility(bool != null ? bool.booleanValue() : true);
        Intrinsics.checkNotNullExpressionValue(titleVisibility, "");
        StorylyStoryStyling.Builder builder4 = titleVisibility;
        Object obj7 = json.get("isHeaderIconVisible");
        Boolean bool2 = obj7 instanceof Boolean ? (Boolean) obj7 : null;
        StorylyStoryStyling.Builder headerIconVisibility = builder4.setHeaderIconVisibility(bool2 != null ? bool2.booleanValue() : true);
        Object obj8 = json.get("isCloseButtonVisible");
        Boolean bool3 = obj8 instanceof Boolean ? (Boolean) obj8 : null;
        StorylyStoryStyling.Builder closeButtonVisibility = headerIconVisibility.setCloseButtonVisibility(bool3 != null ? bool3.booleanValue() : true);
        Intrinsics.checkNotNullExpressionValue(closeButtonVisibility, "");
        StorylyStoryStyling.Builder builder5 = closeButtonVisibility;
        Object obj9 = json.get("closeButtonIcon");
        StorylyStoryStyling.Builder closeButtonIcon = builder5.setCloseButtonIcon(UtilKt.getDrawable(context, obj9 instanceof String ? (String) obj9 : null));
        Intrinsics.checkNotNullExpressionValue(closeButtonIcon, "");
        StorylyStoryStyling.Builder builder6 = closeButtonIcon;
        Object obj10 = json.get("shareButtonIcon");
        StorylyStoryStyling.Builder shareButtonIcon = builder6.setShareButtonIcon(UtilKt.getDrawable(context, obj10 instanceof String ? (String) obj10 : null));
        Intrinsics.checkNotNullExpressionValue(shareButtonIcon, "");
        return configBuilder.setStoryStyling(shareButtonIcon.build());
    }

    private final StorylyConfig.Builder stShareConfig(Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        StorylyShareConfig.Builder builder = new StorylyShareConfig.Builder();
        Object obj = json.get("storylyShareUrl");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            builder = builder.setShareUrl(str);
        }
        Object obj2 = json.get("storylyFacebookAppID");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null) {
            builder = builder.setFacebookAppID(str2);
        }
        return configBuilder.setShareConfig(builder.build());
    }

    private final StorylyConfig.Builder stProductConfig(Map<String, ?> json, StorylyConfig.Builder configBuilder) {
        ArrayList arrayListEmptyList;
        StorylyProductConfig.Builder builder = new StorylyProductConfig.Builder();
        Object obj = json.get("isFallbackEnabled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            builder = builder.setFallbackAvailability(bool.booleanValue());
        }
        Object obj2 = json.get("isCartEnabled");
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool2 != null) {
            builder = builder.setCartAvailability(bool2.booleanValue());
        }
        Object obj3 = json.get("productFeed");
        HashMap map = obj3 instanceof HashMap ? (HashMap) obj3 : null;
        if (map != null) {
            HashMap map2 = map;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
            for (Map.Entry entry : map2.entrySet()) {
                Object key = entry.getKey();
                ArrayList arrayList = (ArrayList) entry.getValue();
                if (arrayList != null) {
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(StorylyDataKt.createSTRProductItem((HashMap) it.next()));
                    }
                    arrayListEmptyList = arrayList3;
                } else {
                    arrayListEmptyList = CollectionsKt.emptyList();
                }
                linkedHashMap.put(key, arrayListEmptyList);
            }
            builder = builder.setProductFeed(linkedHashMap);
        }
        return configBuilder.setProductConfig(builder.build());
    }

    private final StoryGroupSize getStoryGroupSize(String size) {
        return Intrinsics.areEqual(size, "small") ? StoryGroupSize.Small : Intrinsics.areEqual(size, "custom") ? StoryGroupSize.Custom : StoryGroupSize.Large;
    }

    private final StoryGroupAnimation getStoryGroupAnimation(String animation) {
        return (Intrinsics.areEqual(animation, "border-rotation") || !Intrinsics.areEqual(animation, "disabled")) ? StoryGroupAnimation.BorderRotation : StoryGroupAnimation.Disabled;
    }

    private final StoryGroupListOrientation getStoryGroupListOrientation(String orientation) {
        return (Intrinsics.areEqual(orientation, "horizontal") || !Intrinsics.areEqual(orientation, "vertical")) ? StoryGroupListOrientation.Horizontal : StoryGroupListOrientation.Vertical;
    }

    private final StorylyLayoutDirection getStorylyLayoutDirection(String layoutDirection) {
        return (Intrinsics.areEqual(layoutDirection, "ltr") || !Intrinsics.areEqual(layoutDirection, "rtl")) ? StorylyLayoutDirection.LTR : StorylyLayoutDirection.RTL;
    }
}
