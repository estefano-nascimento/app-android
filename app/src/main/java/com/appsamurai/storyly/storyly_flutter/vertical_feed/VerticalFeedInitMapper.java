package com.appsamurai.storyly.storyly_flutter.vertical_feed;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.StorylyLayoutDirection;
import com.appsamurai.storyly.config.StorylyProductConfig;
import com.appsamurai.storyly.config.StorylyShareConfig;
import com.appsamurai.storyly.config.styling.story.a;
import com.appsamurai.storyly.storyly_flutter.StorylyDataKt;
import com.appsamurai.storyly.storyly_flutter.UtilKt;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedGroupOrder;
import com.appsamurai.storyly.verticalfeed.StorylyVerticalFeedInit;
import com.appsamurai.storyly.verticalfeed.config.StorylyVerticalFeedConfig;
import com.appsamurai.storyly.verticalfeed.config.bar.StorylyVerticalFeedBarStyling;
import com.appsamurai.storyly.verticalfeed.config.customization.StorylyVerticalFeedCustomization;
import com.appsamurai.storyly.verticalfeed.config.group.StorylyVerticalFeedGroupStyling;
import com.google.common.base.Ascii;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000b\u001a\u0004\u0018\u00010\n2\"\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\u00020\u001b2\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u00020\u001b2\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ)\u0010 \u001a\u00020\u001b2\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001eJ1\u0010!\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J1\u0010#\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\"J)\u0010$\u001a\u00020\u001b2\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%"}, d2 = {"Lcom/appsamurai/storyly/storyly_flutter/vertical_feed/VerticalFeedInitMapper;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", PendingItemContent.TYPE_JSON, "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "getStorylyInit", "(Ljava/util/HashMap;)Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedInit;", "layoutDirection", "Lcom/appsamurai/storyly/StorylyLayoutDirection;", "getStorylyLayoutDirection", "(Ljava/lang/String;)Lcom/appsamurai/storyly/StorylyLayoutDirection;", "order", "Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "getVerticalFeedGroupOrder", "(Ljava/lang/String;)Lcom/appsamurai/storyly/verticalfeed/StorylyVerticalFeedGroupOrder;", "Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "stFrameworkSet", "(Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig;)V", "", "Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "configBuilder", "stProductConfig", "(Ljava/util/Map;Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "stShareConfig", "stStoryBarStyling", "stStoryStyling", "(Landroid/content/Context;Ljava/util/Map;Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;)Lcom/appsamurai/storyly/verticalfeed/config/StorylyVerticalFeedConfig$Builder;", "stStorylyGroupStyling", "stStorylyInit", "Landroid/content/Context;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VerticalFeedInitMapper {
    private static final byte[] $$a = {68, 82, 68, 45, 7, 10, 0, 1, -14, Ascii.SO};
    private static final int $$b = 127;
    private final Context context;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r0 = r8 + 7
            byte[] r1 = com.appsamurai.storyly.storyly_flutter.vertical_feed.VerticalFeedInitMapper.$$a
            int r6 = r6 * 2
            int r6 = r6 + 102
            byte[] r0 = new byte[r0]
            int r8 = r8 + 6
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r7
            r4 = r2
            goto L31
        L18:
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L1c:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r8) goto L29
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L29:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r3
            r3 = r6
            r6 = r4
            r4 = r5
        L31:
            int r7 = r7 + r6
            int r7 = r7 + (-1)
            int r6 = r3 + 1
            r3 = r4
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.vertical_feed.VerticalFeedInitMapper.a(byte, short, int, java.lang.Object[]):void");
    }

    public VerticalFeedInitMapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.context = context;
    }

    public final StorylyVerticalFeedInit getStorylyInit(HashMap<String, Object> json) {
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
        Object obj3 = json.get("verticalFeedGroupStyling");
        Map<String, ?> map2 = obj3 instanceof Map ? (Map) obj3 : null;
        if (map2 == null) {
            return null;
        }
        Object obj4 = json.get("verticalFeedBarStyling");
        Map<String, ?> map3 = obj4 instanceof Map ? (Map) obj4 : null;
        if (map3 == null) {
            return null;
        }
        Object obj5 = json.get("verticalFeedCustomization");
        Map<String, ?> map4 = obj5 instanceof Map ? (Map) obj5 : null;
        if (map4 == null) {
            return null;
        }
        Object obj6 = json.get("verticalFeedItemShareConfig");
        Map<String, ?> map5 = obj6 instanceof Map ? (Map) obj6 : null;
        if (map5 == null) {
            return null;
        }
        Object obj7 = json.get("verticalFeedItemProductConfig");
        Map<String, ?> map6 = obj7 instanceof Map ? (Map) obj7 : null;
        if (map6 == null) {
            return null;
        }
        StorylyVerticalFeedConfig storylyVerticalFeedConfigBuild = stProductConfig(map6, stShareConfig(map5, stStoryStyling(this.context, map4, stStoryBarStyling(map3, stStorylyGroupStyling(this.context, map2, stStorylyInit(map, new StorylyVerticalFeedConfig.Builder())))))).build();
        stFrameworkSet(storylyVerticalFeedConfigBuild);
        return new StorylyVerticalFeedInit(str, storylyVerticalFeedConfigBuild);
    }

    private final void stFrameworkSet(StorylyVerticalFeedConfig config) {
        byte b = $$a[6];
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        config.setFramework((String) objArr[0]);
    }

    private final StorylyVerticalFeedConfig.Builder stStorylyInit(Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
        Object obj = json.get("storylySegments");
        List list = obj instanceof List ? (List) obj : null;
        StorylyVerticalFeedConfig.Builder labels = configBuilder.setLabels(list != null ? CollectionsKt.toSet(list) : null);
        Object obj2 = json.get("customParameter");
        StorylyVerticalFeedConfig.Builder customParameter = labels.setCustomParameter(obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = json.get("storylyIsTestMode");
        Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        StorylyVerticalFeedConfig.Builder testMode = customParameter.setTestMode(bool != null ? bool.booleanValue() : false);
        Object obj4 = json.get("userProperty");
        Map<String, String> mapEmptyMap = obj4 instanceof Map ? (Map) obj4 : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        StorylyVerticalFeedConfig.Builder userData = testMode.setUserData(mapEmptyMap);
        Object obj5 = json.get("storylyLayoutDirection");
        StorylyVerticalFeedConfig.Builder layoutDirection = userData.setLayoutDirection(getStorylyLayoutDirection(obj5 instanceof String ? (String) obj5 : null));
        Object obj6 = json.get("storylyLocale");
        return layoutDirection.setLocale(obj6 instanceof String ? (String) obj6 : null);
    }

    private final StorylyVerticalFeedConfig.Builder stStorylyGroupStyling(Context context, Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
        StorylyVerticalFeedGroupStyling.Builder builder = new StorylyVerticalFeedGroupStyling.Builder();
        Object obj = json.get("iconBackgroundColor");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            builder = builder.setIconBackgroundColor(Color.parseColor(str));
        }
        Object obj2 = json.get("iconCornerRadius");
        Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num != null) {
            builder = builder.setIconCornerRadius(num.intValue());
        }
        Object obj3 = json.get("iconHeight");
        Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num2 != null) {
            builder = builder.setIconHeight(num2.intValue());
        }
        Object obj4 = json.get("textColor");
        String str2 = obj4 instanceof String ? (String) obj4 : null;
        if (str2 != null) {
            builder = builder.setTextColor(Color.parseColor(str2));
        }
        Object obj5 = json.get("titleFont");
        builder.setTypeface(UtilKt.getTypeface(context, obj5 instanceof String ? (String) obj5 : null));
        Object obj6 = json.get("titleTextSize");
        Integer num3 = obj6 instanceof Integer ? (Integer) obj6 : null;
        if (num3 != null) {
            builder = builder.setTitleTextSize(new Pair<>(0, Integer.valueOf(num3.intValue())));
        }
        Object obj7 = json.get("titleVisible");
        Boolean bool = obj7 instanceof Boolean ? (Boolean) obj7 : null;
        StorylyVerticalFeedGroupStyling.Builder titleVisibility = builder.setTitleVisibility(bool != null ? bool.booleanValue() : true);
        Object obj8 = json.get("groupOrder");
        StorylyVerticalFeedGroupOrder verticalFeedGroupOrder = getVerticalFeedGroupOrder(obj8 instanceof String ? (String) obj8 : null);
        if (verticalFeedGroupOrder != null) {
            titleVisibility = titleVisibility.setGroupOrder(verticalFeedGroupOrder);
        }
        Object obj9 = json.get("typeIndicatorVisible");
        Boolean bool2 = obj9 instanceof Boolean ? (Boolean) obj9 : null;
        if (bool2 != null) {
            titleVisibility = titleVisibility.setTypeIndicatorVisibility(bool2.booleanValue());
        }
        Object obj10 = json.get("minLikeCountToShowIcon");
        Integer num4 = obj10 instanceof Integer ? (Integer) obj10 : null;
        if (num4 != null) {
            titleVisibility = titleVisibility.setMinLikeCountToShowIcon(num4.intValue());
        }
        Object obj11 = json.get("minImpressionCountToShowIcon");
        Integer num5 = obj11 instanceof Integer ? (Integer) obj11 : null;
        if (num5 != null) {
            titleVisibility = titleVisibility.setMinImpressionCountToShowIcon(num5.intValue());
        }
        Object obj12 = json.get("impressionIcon");
        Drawable drawable = UtilKt.getDrawable(context, obj12 instanceof String ? (String) obj12 : null);
        if (drawable != null) {
            titleVisibility = titleVisibility.setImpressionIcon(drawable);
        }
        Object obj13 = json.get("likeIcon");
        Drawable drawable2 = UtilKt.getDrawable(context, obj13 instanceof String ? (String) obj13 : null);
        if (drawable2 != null) {
            titleVisibility = titleVisibility.setLikeIcon(drawable2);
        }
        return configBuilder.setVerticalFeedGroupStyling(titleVisibility.build());
    }

    private final StorylyVerticalFeedConfig.Builder stStoryBarStyling(Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
        StorylyVerticalFeedBarStyling.Builder builder = new StorylyVerticalFeedBarStyling.Builder();
        Object obj = json.get("sections");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            builder = builder.setSection(num.intValue());
        }
        Object obj2 = json.get("horizontalEdgePadding");
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num2 != null) {
            builder = builder.setHorizontalEdgePadding(num2.intValue());
        }
        Object obj3 = json.get("verticalEdgePadding");
        Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
        if (num3 != null) {
            builder = builder.setVerticalEdgePadding(num3.intValue());
        }
        Object obj4 = json.get("horizontalPaddingBetweenItems");
        Integer num4 = obj4 instanceof Integer ? (Integer) obj4 : null;
        if (num4 != null) {
            builder = builder.setHorizontalPaddingBetweenItems(num4.intValue());
        }
        Object obj5 = json.get("verticalPaddingBetweenItems");
        Integer num5 = obj5 instanceof Integer ? (Integer) obj5 : null;
        if (num5 != null) {
            builder = builder.setVerticalPaddingBetweenItems(num5.intValue());
        }
        return configBuilder.setVerticalFeedBarStyling(builder.build());
    }

    private final StorylyVerticalFeedConfig.Builder stStoryStyling(Context context, Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
        a.C0144a builder = new StorylyVerticalFeedCustomization.Builder();
        Object obj = json.get("titleFont");
        Typeface typefaceOrNull = UtilKt.getTypefaceOrNull(context, obj instanceof String ? (String) obj : null);
        if (typefaceOrNull != null) {
        }
        Object obj2 = json.get("interactiveFont");
        Typeface typefaceOrNull2 = UtilKt.getTypefaceOrNull(context, obj2 instanceof String ? (String) obj2 : null);
        if (typefaceOrNull2 != null) {
        }
        Object obj3 = json.get("progressBarColor");
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
            }
            builder = builder.setProgressBarColor(arrayList);
            Intrinsics.checkNotNullExpressionValue(builder, "");
        }
        Object obj4 = json.get("isTitleVisible");
        Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
        if (bool != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setTitleVisibility(bool.booleanValue());
            Intrinsics.checkNotNullExpressionValue(builder, "");
        }
        Object obj5 = json.get("isLikeButtonVisible");
        Boolean bool2 = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        if (bool2 != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setLikeButtonVisibility(bool2.booleanValue());
        }
        Object obj6 = json.get("isCloseButtonVisible");
        Boolean bool3 = obj6 instanceof Boolean ? (Boolean) obj6 : null;
        if (bool3 != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setCloseButtonVisibility(bool3.booleanValue());
            Intrinsics.checkNotNullExpressionValue(builder, "");
        }
        Object obj7 = json.get("closeButtonIcon");
        Drawable drawable = UtilKt.getDrawable(context, obj7 instanceof String ? (String) obj7 : null);
        if (drawable != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setCloseButtonIcon(drawable);
            Intrinsics.checkNotNullExpressionValue(builder, "");
        }
        Object obj8 = json.get("likeButtonIcon");
        Drawable drawable2 = UtilKt.getDrawable(context, obj8 instanceof String ? (String) obj8 : null);
        if (drawable2 != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setLikeButtonIcon(drawable2);
        }
        Object obj9 = json.get("shareButtonIcon");
        Drawable drawable3 = UtilKt.getDrawable(context, obj9 instanceof String ? (String) obj9 : null);
        if (drawable3 != null) {
            builder = ((StorylyVerticalFeedCustomization.Builder) builder).setShareButtonIcon(drawable3);
            Intrinsics.checkNotNullExpressionValue(builder, "");
        }
        return configBuilder.setVerticalFeedStyling(((StorylyVerticalFeedCustomization.Builder) builder).build());
    }

    private final StorylyVerticalFeedConfig.Builder stShareConfig(Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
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

    private final StorylyVerticalFeedConfig.Builder stProductConfig(Map<String, ?> json, StorylyVerticalFeedConfig.Builder configBuilder) {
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

    private final StorylyVerticalFeedGroupOrder getVerticalFeedGroupOrder(String order) {
        if (Intrinsics.areEqual(order, "static")) {
            return StorylyVerticalFeedGroupOrder.Static;
        }
        if (Intrinsics.areEqual(order, "bySeenState")) {
            return StorylyVerticalFeedGroupOrder.BySeenState;
        }
        return null;
    }

    private final StorylyLayoutDirection getStorylyLayoutDirection(String layoutDirection) {
        return (Intrinsics.areEqual(layoutDirection, "ltr") || !Intrinsics.areEqual(layoutDirection, "rtl")) ? StorylyLayoutDirection.LTR : StorylyLayoutDirection.RTL;
    }
}
