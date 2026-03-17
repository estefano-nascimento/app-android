package com.appsamurai.storyly.storyly_flutter.vertical_feed;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.storyly_flutter.StorylyDataKt;
import com.appsamurai.storyly.verticalfeed.VerticalFeedGroup;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItem;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemButtonComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemCommentComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemEmojiComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemImageQuizComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemPollComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemProductCardComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemProductCatalogComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemProductTagComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemPromoCodeComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemQuizComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemRatingComponent;
import com.appsamurai.storyly.verticalfeed.VerticalFeedItemSwipeComponent;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\f\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "storyComponent", "", "", "createStoryComponentMap", "(Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;)Ljava/util/Map;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;", "storyGroup", "createStoryGroupMap", "(Lcom/appsamurai/storyly/verticalfeed/VerticalFeedGroup;)Ljava/util/Map;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;", "story", "createStoryMap", "(Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItem;)Ljava/util/Map;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class VerticalFeedDataKt {
    public static final Map<String, ?> createStoryGroupMap(VerticalFeedGroup verticalFeedGroup) {
        Intrinsics.checkNotNullParameter(verticalFeedGroup, "");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("id", verticalFeedGroup.getUniqueId());
        pairArr[1] = TuplesKt.to("title", verticalFeedGroup.getTitle());
        pairArr[2] = TuplesKt.to(FirebaseAnalytics.Param.INDEX, Integer.valueOf(verticalFeedGroup.getIndex()));
        pairArr[3] = TuplesKt.to("seen", Boolean.valueOf(verticalFeedGroup.getSeen()));
        pairArr[4] = TuplesKt.to("iconUrl", verticalFeedGroup.getIconUrl());
        List<VerticalFeedItem> feedList = verticalFeedGroup.getFeedList();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(feedList, 10));
        Iterator<T> it = feedList.iterator();
        while (it.hasNext()) {
            arrayList.add(createStoryMap((VerticalFeedItem) it.next()));
        }
        pairArr[5] = TuplesKt.to("feedList", arrayList);
        pairArr[6] = TuplesKt.to("pinned", Boolean.valueOf(verticalFeedGroup.getPinned()));
        pairArr[7] = TuplesKt.to("type", Integer.valueOf(verticalFeedGroup.getType().ordinal()));
        pairArr[8] = TuplesKt.to("name", verticalFeedGroup.getName());
        pairArr[9] = TuplesKt.to("nudge", Boolean.valueOf(verticalFeedGroup.getNudge()));
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createStoryMap(VerticalFeedItem verticalFeedItem) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(verticalFeedItem, "");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("id", verticalFeedItem.getUniqueId());
        pairArr[1] = TuplesKt.to("title", verticalFeedItem.getTitle());
        pairArr[2] = TuplesKt.to("name", verticalFeedItem.getName());
        pairArr[3] = TuplesKt.to(FirebaseAnalytics.Param.INDEX, Integer.valueOf(verticalFeedItem.getIndex()));
        pairArr[4] = TuplesKt.to("seen", Boolean.valueOf(verticalFeedItem.getSeen()));
        pairArr[5] = TuplesKt.to("currentTime", verticalFeedItem.getCurrentTime());
        pairArr[6] = TuplesKt.to("previewUrl", verticalFeedItem.getPreviewUrl());
        pairArr[7] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, verticalFeedItem.getActionUrl());
        List<VerticalFeedItemComponent> verticalFeedItemComponentList = verticalFeedItem.getVerticalFeedItemComponentList();
        if (verticalFeedItemComponentList != null) {
            List<VerticalFeedItemComponent> list = verticalFeedItemComponentList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(createStoryComponentMap((VerticalFeedItemComponent) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        pairArr[8] = TuplesKt.to("verticalFeedItemComponentList", arrayList);
        List<STRProductItem> actionProducts = verticalFeedItem.getActionProducts();
        if (actionProducts == null) {
            actionProducts = CollectionsKt.emptyList();
        }
        List<STRProductItem> list2 = actionProducts;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it2.next()));
        }
        pairArr[9] = TuplesKt.to("actionProducts", arrayList3);
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createStoryComponentMap(VerticalFeedItemComponent verticalFeedItemComponent) {
        Intrinsics.checkNotNullParameter(verticalFeedItemComponent, "");
        if (verticalFeedItemComponent instanceof VerticalFeedItemButtonComponent) {
            Pair[] pairArr = new Pair[6];
            String strName = verticalFeedItemComponent.getType().name();
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            pairArr[0] = TuplesKt.to("type", lowerCase);
            pairArr[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemButtonComponent verticalFeedItemButtonComponent = (VerticalFeedItemButtonComponent) verticalFeedItemComponent;
            pairArr[3] = TuplesKt.to("text", verticalFeedItemButtonComponent.getText());
            pairArr[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, verticalFeedItemButtonComponent.getActionUrl());
            List<STRProductItem> products = verticalFeedItemButtonComponent.getProducts();
            if (products == null) {
                products = CollectionsKt.emptyList();
            }
            List<STRProductItem> list = products;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it.next()));
            }
            pairArr[5] = TuplesKt.to("products", arrayList);
            return MapsKt.mapOf(pairArr);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemSwipeComponent) {
            Pair[] pairArr2 = new Pair[6];
            String strName2 = verticalFeedItemComponent.getType().name();
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale2, "");
            String lowerCase2 = strName2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            pairArr2[0] = TuplesKt.to("type", lowerCase2);
            pairArr2[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr2[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemSwipeComponent verticalFeedItemSwipeComponent = (VerticalFeedItemSwipeComponent) verticalFeedItemComponent;
            pairArr2[3] = TuplesKt.to("text", verticalFeedItemSwipeComponent.getText());
            pairArr2[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, verticalFeedItemSwipeComponent.getActionUrl());
            List<STRProductItem> products2 = verticalFeedItemSwipeComponent.getProducts();
            if (products2 == null) {
                products2 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list2 = products2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it2.next()));
            }
            pairArr2[5] = TuplesKt.to("products", arrayList2);
            return MapsKt.mapOf(pairArr2);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemProductTagComponent) {
            Pair[] pairArr3 = new Pair[5];
            String strName3 = verticalFeedItemComponent.getType().name();
            Locale locale3 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale3, "");
            String lowerCase3 = strName3.toLowerCase(locale3);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
            pairArr3[0] = TuplesKt.to("type", lowerCase3);
            pairArr3[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr3[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemProductTagComponent verticalFeedItemProductTagComponent = (VerticalFeedItemProductTagComponent) verticalFeedItemComponent;
            pairArr3[3] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, verticalFeedItemProductTagComponent.getActionUrl());
            List<STRProductItem> products3 = verticalFeedItemProductTagComponent.getProducts();
            if (products3 == null) {
                products3 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list3 = products3;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it3.next()));
            }
            pairArr3[4] = TuplesKt.to("products", arrayList3);
            return MapsKt.mapOf(pairArr3);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemProductCardComponent) {
            Pair[] pairArr4 = new Pair[6];
            String strName4 = verticalFeedItemComponent.getType().name();
            Locale locale4 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale4, "");
            String lowerCase4 = strName4.toLowerCase(locale4);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "");
            pairArr4[0] = TuplesKt.to("type", lowerCase4);
            pairArr4[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr4[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemProductCardComponent verticalFeedItemProductCardComponent = (VerticalFeedItemProductCardComponent) verticalFeedItemComponent;
            pairArr4[3] = TuplesKt.to("text", verticalFeedItemProductCardComponent.getText());
            pairArr4[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, verticalFeedItemProductCardComponent.getActionUrl());
            List<STRProductItem> products4 = verticalFeedItemProductCardComponent.getProducts();
            if (products4 == null) {
                products4 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list4 = products4;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it4.next()));
            }
            pairArr4[5] = TuplesKt.to("products", arrayList4);
            return MapsKt.mapOf(pairArr4);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemProductCatalogComponent) {
            Pair[] pairArr5 = new Pair[5];
            String strName5 = verticalFeedItemComponent.getType().name();
            Locale locale5 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale5, "");
            String lowerCase5 = strName5.toLowerCase(locale5);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "");
            pairArr5[0] = TuplesKt.to("type", lowerCase5);
            pairArr5[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr5[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemProductCatalogComponent verticalFeedItemProductCatalogComponent = (VerticalFeedItemProductCatalogComponent) verticalFeedItemComponent;
            List<String> actionUrlList = verticalFeedItemProductCatalogComponent.getActionUrlList();
            if (actionUrlList == null) {
                actionUrlList = CollectionsKt.emptyList();
            }
            pairArr5[3] = TuplesKt.to("actionUrlList", actionUrlList);
            List<STRProductItem> products5 = verticalFeedItemProductCatalogComponent.getProducts();
            if (products5 == null) {
                products5 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list5 = products5;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList5.add(StorylyDataKt.createSTRProductItemMap((STRProductItem) it5.next()));
            }
            pairArr5[4] = TuplesKt.to("products", arrayList5);
            return MapsKt.mapOf(pairArr5);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemQuizComponent) {
            String strName6 = verticalFeedItemComponent.getType().name();
            Locale locale6 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale6, "");
            String lowerCase6 = strName6.toLowerCase(locale6);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "");
            VerticalFeedItemQuizComponent verticalFeedItemQuizComponent = (VerticalFeedItemQuizComponent) verticalFeedItemComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase6), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("title", verticalFeedItemQuizComponent.getTitle()), TuplesKt.to("options", verticalFeedItemQuizComponent.getOptions()), TuplesKt.to("rightAnswerIndex", verticalFeedItemQuizComponent.getRightAnswerIndex()), TuplesKt.to("selectedOptionIndex", Integer.valueOf(verticalFeedItemQuizComponent.getSelectedOptionIndex())));
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemImageQuizComponent) {
            Pair[] pairArr6 = new Pair[7];
            String strName7 = verticalFeedItemComponent.getType().name();
            Locale locale7 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale7, "");
            String lowerCase7 = strName7.toLowerCase(locale7);
            Intrinsics.checkNotNullExpressionValue(lowerCase7, "");
            pairArr6[0] = TuplesKt.to("type", lowerCase7);
            pairArr6[1] = TuplesKt.to("id", verticalFeedItemComponent.getId());
            pairArr6[2] = TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload());
            VerticalFeedItemImageQuizComponent verticalFeedItemImageQuizComponent = (VerticalFeedItemImageQuizComponent) verticalFeedItemComponent;
            String title = verticalFeedItemImageQuizComponent.getTitle();
            pairArr6[3] = TuplesKt.to("title", title != null ? title : "");
            List<String> options = verticalFeedItemImageQuizComponent.getOptions();
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            pairArr6[4] = TuplesKt.to("options", options);
            pairArr6[5] = TuplesKt.to("rightAnswerIndex", verticalFeedItemImageQuizComponent.getRightAnswerIndex());
            pairArr6[6] = TuplesKt.to("selectedOptionIndex", Integer.valueOf(verticalFeedItemImageQuizComponent.getSelectedOptionIndex()));
            return MapsKt.mapOf(pairArr6);
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemPollComponent) {
            String strName8 = verticalFeedItemComponent.getType().name();
            Locale locale8 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale8, "");
            String lowerCase8 = strName8.toLowerCase(locale8);
            Intrinsics.checkNotNullExpressionValue(lowerCase8, "");
            VerticalFeedItemPollComponent verticalFeedItemPollComponent = (VerticalFeedItemPollComponent) verticalFeedItemComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase8), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("title", verticalFeedItemPollComponent.getTitle()), TuplesKt.to("options", verticalFeedItemPollComponent.getOptions()), TuplesKt.to("selectedOptionIndex", Integer.valueOf(verticalFeedItemPollComponent.getSelectedOptionIndex())));
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemEmojiComponent) {
            String strName9 = verticalFeedItemComponent.getType().name();
            Locale locale9 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale9, "");
            String lowerCase9 = strName9.toLowerCase(locale9);
            Intrinsics.checkNotNullExpressionValue(lowerCase9, "");
            VerticalFeedItemEmojiComponent verticalFeedItemEmojiComponent = (VerticalFeedItemEmojiComponent) verticalFeedItemComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase9), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("emojiCodes", verticalFeedItemEmojiComponent.getEmojiCodes()), TuplesKt.to("selectedEmojiIndex", Integer.valueOf(verticalFeedItemEmojiComponent.getSelectedEmojiIndex())));
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemRatingComponent) {
            String strName10 = verticalFeedItemComponent.getType().name();
            Locale locale10 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale10, "");
            String lowerCase10 = strName10.toLowerCase(locale10);
            Intrinsics.checkNotNullExpressionValue(lowerCase10, "");
            VerticalFeedItemRatingComponent verticalFeedItemRatingComponent = (VerticalFeedItemRatingComponent) verticalFeedItemComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase10), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("emojiCode", verticalFeedItemRatingComponent.getEmojiCode()), TuplesKt.to("rating", Integer.valueOf(verticalFeedItemRatingComponent.getRating())));
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemPromoCodeComponent) {
            String strName11 = verticalFeedItemComponent.getType().name();
            Locale locale11 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale11, "");
            String lowerCase11 = strName11.toLowerCase(locale11);
            Intrinsics.checkNotNullExpressionValue(lowerCase11, "");
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase11), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("text", ((VerticalFeedItemPromoCodeComponent) verticalFeedItemComponent).getText()));
        }
        if (verticalFeedItemComponent instanceof VerticalFeedItemCommentComponent) {
            String strName12 = verticalFeedItemComponent.getType().name();
            Locale locale12 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale12, "");
            String lowerCase12 = strName12.toLowerCase(locale12);
            Intrinsics.checkNotNullExpressionValue(lowerCase12, "");
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase12), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()), TuplesKt.to("text", ((VerticalFeedItemCommentComponent) verticalFeedItemComponent).getText()));
        }
        String strName13 = verticalFeedItemComponent.getType().name();
        Locale locale13 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(locale13, "");
        String lowerCase13 = strName13.toLowerCase(locale13);
        Intrinsics.checkNotNullExpressionValue(lowerCase13, "");
        return MapsKt.mapOf(TuplesKt.to("type", lowerCase13), TuplesKt.to("id", verticalFeedItemComponent.getId()), TuplesKt.to("customPayload", verticalFeedItemComponent.getCustomPayload()));
    }
}
