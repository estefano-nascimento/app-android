package com.appsamurai.storyly.storyly_flutter;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.Story;
import com.appsamurai.storyly.StoryButtonComponent;
import com.appsamurai.storyly.StoryCommentComponent;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.StoryEmojiComponent;
import com.appsamurai.storyly.StoryGroup;
import com.appsamurai.storyly.StoryImageQuizComponent;
import com.appsamurai.storyly.StoryPollComponent;
import com.appsamurai.storyly.StoryProductCardComponent;
import com.appsamurai.storyly.StoryProductCatalogComponent;
import com.appsamurai.storyly.StoryProductTagComponent;
import com.appsamurai.storyly.StoryPromoCodeComponent;
import com.appsamurai.storyly.StoryQuizComponent;
import com.appsamurai.storyly.StoryRatingComponent;
import com.appsamurai.storyly.StorySwipeComponent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import com.appsamurai.storyly.data.managers.product.STRProductInformation;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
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
@Metadata(d1 = {"\u0000T\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\b2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u0003\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00192\u001c\u0010\u001a\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u001e\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010#\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$\u001a!\u0010'\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b'\u0010(\u001a!\u0010+\u001a\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,"}, d2 = {"", "", "", "cart", "Lcom/appsamurai/storyly/data/managers/product/STRCart;", "createSTRCart", "(Ljava/util/Map;)Lcom/appsamurai/storyly/data/managers/product/STRCart;", "cartItem", "Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "createSTRCartItem", "(Ljava/util/Map;)Lcom/appsamurai/storyly/data/managers/product/STRCartItem;", "createSTRCartItemMap", "(Lcom/appsamurai/storyly/data/managers/product/STRCartItem;)Ljava/util/Map;", "createSTRCartMap", "(Lcom/appsamurai/storyly/data/managers/product/STRCart;)Ljava/util/Map;", "Lcom/appsamurai/storyly/data/managers/product/STRProductInformation;", "productInfo", "createSTRProductInformationMap", "(Lcom/appsamurai/storyly/data/managers/product/STRProductInformation;)Ljava/util/Map;", "product", "Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "createSTRProductItem", "(Ljava/util/Map;)Lcom/appsamurai/storyly/data/managers/product/STRProductItem;", "createSTRProductItemMap", "(Lcom/appsamurai/storyly/data/managers/product/STRProductItem;)Ljava/util/Map;", "", "variants", "Lcom/appsamurai/storyly/data/managers/product/STRProductVariant;", "createSTRProductVariant", "(Ljava/util/List;)Ljava/util/List;", "variant", "createSTRProductVariantMap", "(Lcom/appsamurai/storyly/data/managers/product/STRProductVariant;)Ljava/util/Map;", "Lcom/appsamurai/storyly/StoryComponent;", "storyComponent", "createStoryComponentMap", "(Lcom/appsamurai/storyly/StoryComponent;)Ljava/util/Map;", "Lcom/appsamurai/storyly/StoryGroup;", "storyGroup", "createStoryGroupMap", "(Lcom/appsamurai/storyly/StoryGroup;)Ljava/util/Map;", "Lcom/appsamurai/storyly/Story;", "story", "createStoryMap", "(Lcom/appsamurai/storyly/Story;)Ljava/util/Map;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StorylyDataKt {
    public static final Map<String, ?> createStoryGroupMap(StoryGroup storyGroup) {
        Intrinsics.checkNotNullParameter(storyGroup, "");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("id", storyGroup.getUniqueId());
        pairArr[1] = TuplesKt.to("title", storyGroup.getTitle());
        pairArr[2] = TuplesKt.to(FirebaseAnalytics.Param.INDEX, Integer.valueOf(storyGroup.getIndex()));
        pairArr[3] = TuplesKt.to("seen", Boolean.valueOf(storyGroup.getSeen()));
        pairArr[4] = TuplesKt.to("iconUrl", storyGroup.getIconUrl());
        List<Story> stories = storyGroup.getStories();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stories, 10));
        Iterator<T> it = stories.iterator();
        while (it.hasNext()) {
            arrayList.add(createStoryMap((Story) it.next()));
        }
        pairArr[5] = TuplesKt.to("stories", arrayList);
        pairArr[6] = TuplesKt.to("pinned", Boolean.valueOf(storyGroup.getPinned()));
        pairArr[7] = TuplesKt.to("type", Integer.valueOf(storyGroup.getType().ordinal()));
        pairArr[8] = TuplesKt.to("name", storyGroup.getName());
        pairArr[9] = TuplesKt.to("nudge", Boolean.valueOf(storyGroup.getNudge()));
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createStoryMap(Story story) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(story, "");
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("id", story.getUniqueId());
        pairArr[1] = TuplesKt.to("title", story.getTitle());
        pairArr[2] = TuplesKt.to("name", story.getName());
        pairArr[3] = TuplesKt.to(FirebaseAnalytics.Param.INDEX, Integer.valueOf(story.getIndex()));
        pairArr[4] = TuplesKt.to("seen", Boolean.valueOf(story.getSeen()));
        pairArr[5] = TuplesKt.to("currentTime", story.getCurrentTime());
        pairArr[6] = TuplesKt.to("previewUrl", story.getPreviewUrl());
        pairArr[7] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, story.getActionUrl());
        List<StoryComponent> storyComponentList = story.getStoryComponentList();
        if (storyComponentList != null) {
            List<StoryComponent> list = storyComponentList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(createStoryComponentMap((StoryComponent) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        pairArr[8] = TuplesKt.to("storyComponentList", arrayList);
        List<STRProductItem> actionProducts = story.getActionProducts();
        if (actionProducts == null) {
            actionProducts = CollectionsKt.emptyList();
        }
        List<STRProductItem> list2 = actionProducts;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(createSTRProductItemMap((STRProductItem) it2.next()));
        }
        pairArr[9] = TuplesKt.to("actionProducts", arrayList3);
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createStoryComponentMap(StoryComponent storyComponent) {
        Intrinsics.checkNotNullParameter(storyComponent, "");
        if (storyComponent instanceof StoryButtonComponent) {
            Pair[] pairArr = new Pair[6];
            String strName = storyComponent.getType().name();
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale, "");
            String lowerCase = strName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "");
            pairArr[0] = TuplesKt.to("type", lowerCase);
            pairArr[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StoryButtonComponent storyButtonComponent = (StoryButtonComponent) storyComponent;
            pairArr[3] = TuplesKt.to("text", storyButtonComponent.getText());
            pairArr[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, storyButtonComponent.getActionUrl());
            List<STRProductItem> products = storyButtonComponent.getProducts();
            if (products == null) {
                products = CollectionsKt.emptyList();
            }
            List<STRProductItem> list = products;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(createSTRProductItemMap((STRProductItem) it.next()));
            }
            pairArr[5] = TuplesKt.to("products", arrayList);
            return MapsKt.mapOf(pairArr);
        }
        if (storyComponent instanceof StorySwipeComponent) {
            Pair[] pairArr2 = new Pair[6];
            String strName2 = storyComponent.getType().name();
            Locale locale2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale2, "");
            String lowerCase2 = strName2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "");
            pairArr2[0] = TuplesKt.to("type", lowerCase2);
            pairArr2[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr2[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StorySwipeComponent storySwipeComponent = (StorySwipeComponent) storyComponent;
            pairArr2[3] = TuplesKt.to("text", storySwipeComponent.getText());
            pairArr2[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, storySwipeComponent.getActionUrl());
            List<STRProductItem> products2 = storySwipeComponent.getProducts();
            if (products2 == null) {
                products2 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list2 = products2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(createSTRProductItemMap((STRProductItem) it2.next()));
            }
            pairArr2[5] = TuplesKt.to("products", arrayList2);
            return MapsKt.mapOf(pairArr2);
        }
        if (storyComponent instanceof StoryProductTagComponent) {
            Pair[] pairArr3 = new Pair[5];
            String strName3 = storyComponent.getType().name();
            Locale locale3 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale3, "");
            String lowerCase3 = strName3.toLowerCase(locale3);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "");
            pairArr3[0] = TuplesKt.to("type", lowerCase3);
            pairArr3[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr3[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StoryProductTagComponent storyProductTagComponent = (StoryProductTagComponent) storyComponent;
            pairArr3[3] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, storyProductTagComponent.getActionUrl());
            List<STRProductItem> products3 = storyProductTagComponent.getProducts();
            if (products3 == null) {
                products3 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list3 = products3;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(createSTRProductItemMap((STRProductItem) it3.next()));
            }
            pairArr3[4] = TuplesKt.to("products", arrayList3);
            return MapsKt.mapOf(pairArr3);
        }
        if (storyComponent instanceof StoryProductCardComponent) {
            Pair[] pairArr4 = new Pair[6];
            String strName4 = storyComponent.getType().name();
            Locale locale4 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale4, "");
            String lowerCase4 = strName4.toLowerCase(locale4);
            Intrinsics.checkNotNullExpressionValue(lowerCase4, "");
            pairArr4[0] = TuplesKt.to("type", lowerCase4);
            pairArr4[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr4[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StoryProductCardComponent storyProductCardComponent = (StoryProductCardComponent) storyComponent;
            pairArr4[3] = TuplesKt.to("text", storyProductCardComponent.getText());
            pairArr4[4] = TuplesKt.to(MessagingConstants.ContentCard.UIKeys.ACTION_URL, storyProductCardComponent.getActionUrl());
            List<STRProductItem> products4 = storyProductCardComponent.getProducts();
            if (products4 == null) {
                products4 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list4 = products4;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList4.add(createSTRProductItemMap((STRProductItem) it4.next()));
            }
            pairArr4[5] = TuplesKt.to("products", arrayList4);
            return MapsKt.mapOf(pairArr4);
        }
        if (storyComponent instanceof StoryProductCatalogComponent) {
            Pair[] pairArr5 = new Pair[5];
            String strName5 = storyComponent.getType().name();
            Locale locale5 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale5, "");
            String lowerCase5 = strName5.toLowerCase(locale5);
            Intrinsics.checkNotNullExpressionValue(lowerCase5, "");
            pairArr5[0] = TuplesKt.to("type", lowerCase5);
            pairArr5[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr5[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StoryProductCatalogComponent storyProductCatalogComponent = (StoryProductCatalogComponent) storyComponent;
            List<String> actionUrlList = storyProductCatalogComponent.getActionUrlList();
            if (actionUrlList == null) {
                actionUrlList = CollectionsKt.emptyList();
            }
            pairArr5[3] = TuplesKt.to("actionUrlList", actionUrlList);
            List<STRProductItem> products5 = storyProductCatalogComponent.getProducts();
            if (products5 == null) {
                products5 = CollectionsKt.emptyList();
            }
            List<STRProductItem> list5 = products5;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList5.add(createSTRProductItemMap((STRProductItem) it5.next()));
            }
            pairArr5[4] = TuplesKt.to("products", arrayList5);
            return MapsKt.mapOf(pairArr5);
        }
        if (storyComponent instanceof StoryQuizComponent) {
            String strName6 = storyComponent.getType().name();
            Locale locale6 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale6, "");
            String lowerCase6 = strName6.toLowerCase(locale6);
            Intrinsics.checkNotNullExpressionValue(lowerCase6, "");
            StoryQuizComponent storyQuizComponent = (StoryQuizComponent) storyComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase6), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("title", storyQuizComponent.getTitle()), TuplesKt.to("options", storyQuizComponent.getOptions()), TuplesKt.to("rightAnswerIndex", storyQuizComponent.getRightAnswerIndex()), TuplesKt.to("selectedOptionIndex", Integer.valueOf(storyQuizComponent.getSelectedOptionIndex())));
        }
        if (storyComponent instanceof StoryImageQuizComponent) {
            Pair[] pairArr6 = new Pair[7];
            String strName7 = storyComponent.getType().name();
            Locale locale7 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale7, "");
            String lowerCase7 = strName7.toLowerCase(locale7);
            Intrinsics.checkNotNullExpressionValue(lowerCase7, "");
            pairArr6[0] = TuplesKt.to("type", lowerCase7);
            pairArr6[1] = TuplesKt.to("id", storyComponent.getId());
            pairArr6[2] = TuplesKt.to("customPayload", storyComponent.getCustomPayload());
            StoryImageQuizComponent storyImageQuizComponent = (StoryImageQuizComponent) storyComponent;
            String title = storyImageQuizComponent.getTitle();
            pairArr6[3] = TuplesKt.to("title", title != null ? title : "");
            List<String> options = storyImageQuizComponent.getOptions();
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            pairArr6[4] = TuplesKt.to("options", options);
            pairArr6[5] = TuplesKt.to("rightAnswerIndex", storyImageQuizComponent.getRightAnswerIndex());
            pairArr6[6] = TuplesKt.to("selectedOptionIndex", Integer.valueOf(storyImageQuizComponent.getSelectedOptionIndex()));
            return MapsKt.mapOf(pairArr6);
        }
        if (storyComponent instanceof StoryPollComponent) {
            String strName8 = storyComponent.getType().name();
            Locale locale8 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale8, "");
            String lowerCase8 = strName8.toLowerCase(locale8);
            Intrinsics.checkNotNullExpressionValue(lowerCase8, "");
            StoryPollComponent storyPollComponent = (StoryPollComponent) storyComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase8), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("title", storyPollComponent.getTitle()), TuplesKt.to("options", storyPollComponent.getOptions()), TuplesKt.to("selectedOptionIndex", Integer.valueOf(storyPollComponent.getSelectedOptionIndex())));
        }
        if (storyComponent instanceof StoryEmojiComponent) {
            String strName9 = storyComponent.getType().name();
            Locale locale9 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale9, "");
            String lowerCase9 = strName9.toLowerCase(locale9);
            Intrinsics.checkNotNullExpressionValue(lowerCase9, "");
            StoryEmojiComponent storyEmojiComponent = (StoryEmojiComponent) storyComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase9), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("emojiCodes", storyEmojiComponent.getEmojiCodes()), TuplesKt.to("selectedEmojiIndex", Integer.valueOf(storyEmojiComponent.getSelectedEmojiIndex())));
        }
        if (storyComponent instanceof StoryRatingComponent) {
            String strName10 = storyComponent.getType().name();
            Locale locale10 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale10, "");
            String lowerCase10 = strName10.toLowerCase(locale10);
            Intrinsics.checkNotNullExpressionValue(lowerCase10, "");
            StoryRatingComponent storyRatingComponent = (StoryRatingComponent) storyComponent;
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase10), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("emojiCode", storyRatingComponent.getEmojiCode()), TuplesKt.to("rating", Integer.valueOf(storyRatingComponent.getRating())));
        }
        if (storyComponent instanceof StoryPromoCodeComponent) {
            String strName11 = storyComponent.getType().name();
            Locale locale11 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale11, "");
            String lowerCase11 = strName11.toLowerCase(locale11);
            Intrinsics.checkNotNullExpressionValue(lowerCase11, "");
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase11), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("text", ((StoryPromoCodeComponent) storyComponent).getText()));
        }
        if (storyComponent instanceof StoryCommentComponent) {
            String strName12 = storyComponent.getType().name();
            Locale locale12 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(locale12, "");
            String lowerCase12 = strName12.toLowerCase(locale12);
            Intrinsics.checkNotNullExpressionValue(lowerCase12, "");
            return MapsKt.mapOf(TuplesKt.to("type", lowerCase12), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()), TuplesKt.to("text", ((StoryCommentComponent) storyComponent).getText()));
        }
        String strName13 = storyComponent.getType().name();
        Locale locale13 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(locale13, "");
        String lowerCase13 = strName13.toLowerCase(locale13);
        Intrinsics.checkNotNullExpressionValue(lowerCase13, "");
        return MapsKt.mapOf(TuplesKt.to("type", lowerCase13), TuplesKt.to("id", storyComponent.getId()), TuplesKt.to("customPayload", storyComponent.getCustomPayload()));
    }

    public static final Map<String, ?> createSTRProductItemMap(STRProductItem sTRProductItem) {
        if (sTRProductItem == null) {
            return MapsKt.emptyMap();
        }
        Pair[] pairArr = new Pair[12];
        pairArr[0] = TuplesKt.to("productId", sTRProductItem.getProductId());
        pairArr[1] = TuplesKt.to("productGroupId", sTRProductItem.getProductGroupId());
        pairArr[2] = TuplesKt.to("title", sTRProductItem.getTitle());
        pairArr[3] = TuplesKt.to("url", sTRProductItem.getUrl());
        pairArr[4] = TuplesKt.to("desc", sTRProductItem.getDesc());
        pairArr[5] = TuplesKt.to(FirebaseAnalytics.Param.PRICE, Double.valueOf(sTRProductItem.getPrice()));
        pairArr[6] = TuplesKt.to("salesPrice", sTRProductItem.getSalesPrice() != null ? Double.valueOf(r1.floatValue()) : null);
        pairArr[7] = TuplesKt.to(FirebaseAnalytics.Param.CURRENCY, sTRProductItem.getCurrency());
        pairArr[8] = TuplesKt.to("imageUrls", sTRProductItem.getImageUrls());
        pairArr[9] = TuplesKt.to("ctaText", sTRProductItem.getCtaText());
        List<STRProductVariant> variants = sTRProductItem.getVariants();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(variants, 10));
        Iterator<T> it = variants.iterator();
        while (it.hasNext()) {
            arrayList.add(createSTRProductVariantMap((STRProductVariant) it.next()));
        }
        pairArr[10] = TuplesKt.to("variants", arrayList);
        pairArr[11] = TuplesKt.to("wishlist", sTRProductItem.getWishlist());
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createSTRProductVariantMap(STRProductVariant sTRProductVariant) {
        Intrinsics.checkNotNullParameter(sTRProductVariant, "");
        return MapsKt.mapOf(TuplesKt.to("name", sTRProductVariant.getName()), TuplesKt.to("value", sTRProductVariant.getValue()), TuplesKt.to(Constants.KEY, sTRProductVariant.getKey()));
    }

    public static final STRProductItem createSTRProductItem(Map<String, ? extends Object> map) {
        Object obj = map != null ? map.get("productId") : null;
        String str = obj instanceof String ? (String) obj : null;
        String str2 = str == null ? "" : str;
        Object obj2 = map != null ? map.get("productGroupId") : null;
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        String str4 = str3 == null ? "" : str3;
        Object obj3 = map != null ? map.get("title") : null;
        String str5 = obj3 instanceof String ? (String) obj3 : null;
        String str6 = str5 == null ? "" : str5;
        Object obj4 = map != null ? map.get("url") : null;
        String str7 = obj4 instanceof String ? (String) obj4 : null;
        String str8 = str7 == null ? "" : str7;
        Object obj5 = map != null ? map.get("desc") : null;
        String str9 = obj5 instanceof String ? (String) obj5 : null;
        String str10 = str9 == null ? "" : str9;
        Object obj6 = map != null ? map.get(FirebaseAnalytics.Param.PRICE) : null;
        Double d = obj6 instanceof Double ? (Double) obj6 : null;
        float fDoubleValue = d != null ? (float) d.doubleValue() : 0.0f;
        Object obj7 = map != null ? map.get("salesPrice") : null;
        Double d2 = obj7 instanceof Double ? (Double) obj7 : null;
        Float fValueOf = d2 != null ? Float.valueOf((float) d2.doubleValue()) : null;
        Object obj8 = map != null ? map.get(FirebaseAnalytics.Param.CURRENCY) : null;
        String str11 = obj8 instanceof String ? (String) obj8 : null;
        String str12 = str11 == null ? "" : str11;
        Object obj9 = map != null ? map.get("imageUrls") : null;
        List list = obj9 instanceof List ? (List) obj9 : null;
        Object obj10 = map != null ? map.get("variants") : null;
        List<STRProductVariant> listCreateSTRProductVariant = createSTRProductVariant(obj10 instanceof List ? (List) obj10 : null);
        Object obj11 = map != null ? map.get("ctaText") : null;
        String str13 = obj11 instanceof String ? (String) obj11 : null;
        Object obj12 = map != null ? map.get("wishlist") : null;
        Boolean bool = obj12 instanceof Boolean ? (Boolean) obj12 : null;
        return new STRProductItem(str2, str4, str6, str8, str10, fDoubleValue, fValueOf, str12, list, listCreateSTRProductVariant, str13, Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }

    private static final List<STRProductVariant> createSTRProductVariant(List<? extends Map<String, ? extends Object>> list) {
        if (list != null) {
            List<? extends Map<String, ? extends Object>> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                Object obj = map.get("name");
                String str = obj instanceof String ? (String) obj : null;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                Object obj2 = map.get("value");
                String str3 = obj2 instanceof String ? (String) obj2 : null;
                if (str3 == null) {
                    str3 = "";
                }
                Object obj3 = map.get(Constants.KEY);
                String str4 = obj3 instanceof String ? (String) obj3 : null;
                if (str4 != null) {
                    str2 = str4;
                }
                arrayList.add(new STRProductVariant(str, str3, str2));
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    public static final Map<String, ?> createSTRCartMap(STRCart sTRCart) {
        if (sTRCart == null) {
            return null;
        }
        Pair[] pairArr = new Pair[4];
        List<STRCartItem> items = sTRCart.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(createSTRCartItemMap((STRCartItem) it.next()));
        }
        pairArr[0] = TuplesKt.to(FirebaseAnalytics.Param.ITEMS, arrayList);
        pairArr[1] = TuplesKt.to("oldTotalPrice", sTRCart.getOldTotalPrice());
        pairArr[2] = TuplesKt.to("totalPrice", Float.valueOf(sTRCart.getTotalPrice()));
        pairArr[3] = TuplesKt.to(FirebaseAnalytics.Param.CURRENCY, sTRCart.getCurrency());
        return MapsKt.mapOf(pairArr);
    }

    public static final Map<String, ?> createSTRCartItemMap(STRCartItem sTRCartItem) {
        if (sTRCartItem == null) {
            return MapsKt.emptyMap();
        }
        return MapsKt.mapOf(TuplesKt.to("item", createSTRProductItemMap(sTRCartItem.getItem())), TuplesKt.to(FirebaseAnalytics.Param.QUANTITY, Integer.valueOf(sTRCartItem.getQuantity())), TuplesKt.to("oldTotalPrice", sTRCartItem.getOldTotalPrice()), TuplesKt.to("totalPrice", sTRCartItem.getTotalPrice()));
    }

    public static final Map<String, ?> createSTRProductInformationMap(STRProductInformation sTRProductInformation) {
        Intrinsics.checkNotNullParameter(sTRProductInformation, "");
        return MapsKt.mapOf(TuplesKt.to("productId", sTRProductInformation.getProductId()), TuplesKt.to("productGroupId", sTRProductInformation.getProductGroupId()));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.appsamurai.storyly.data.managers.product.STRCart createSTRCart(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.StorylyDataKt.createSTRCart(java.util.Map):com.appsamurai.storyly.data.managers.product.STRCart");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.appsamurai.storyly.data.managers.product.STRCartItem createSTRCartItem(java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
        /*
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "item"
            java.lang.Object r0 = r7.get(r0)
            boolean r1 = r0 instanceof java.util.Map
            r2 = 0
            if (r1 == 0) goto L13
            java.util.Map r0 = (java.util.Map) r0
            goto L14
        L13:
            r0 = r2
        L14:
            com.appsamurai.storyly.data.managers.product.STRProductItem r0 = createSTRProductItem(r0)
            java.lang.String r1 = "oldTotalPrice"
            java.lang.Object r3 = r7.get(r1)
            boolean r4 = r3 instanceof java.lang.Integer
            r5 = 0
            if (r4 == 0) goto L3b
            java.lang.Object r1 = r7.get(r1)
            boolean r3 = r1 instanceof java.lang.Integer
            if (r3 == 0) goto L2e
            java.lang.Integer r1 = (java.lang.Integer) r1
            goto L2f
        L2e:
            r1 = r2
        L2f:
            if (r1 == 0) goto L57
            int r1 = r1.intValue()
            float r1 = (float) r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L5d
        L3b:
            boolean r3 = r3 instanceof java.lang.Double
            if (r3 == 0) goto L59
            java.lang.Object r1 = r7.get(r1)
            boolean r3 = r1 instanceof java.lang.Double
            if (r3 == 0) goto L4a
            java.lang.Double r1 = (java.lang.Double) r1
            goto L4b
        L4a:
            r1 = r2
        L4b:
            if (r1 == 0) goto L57
            double r3 = r1.doubleValue()
            float r1 = (float) r3
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            goto L5d
        L57:
            r1 = r2
            goto L5d
        L59:
            java.lang.Float r1 = java.lang.Float.valueOf(r5)
        L5d:
            java.lang.String r3 = "totalPrice"
            java.lang.Object r4 = r7.get(r3)
            boolean r6 = r4 instanceof java.lang.Integer
            if (r6 == 0) goto L7f
            java.lang.Object r3 = r7.get(r3)
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L72
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L73
        L72:
            r3 = r2
        L73:
            if (r3 == 0) goto L9b
            int r3 = r3.intValue()
            float r3 = (float) r3
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            goto La1
        L7f:
            boolean r4 = r4 instanceof java.lang.Double
            if (r4 == 0) goto L9d
            java.lang.Object r3 = r7.get(r3)
            boolean r4 = r3 instanceof java.lang.Double
            if (r4 == 0) goto L8e
            java.lang.Double r3 = (java.lang.Double) r3
            goto L8f
        L8e:
            r3 = r2
        L8f:
            if (r3 == 0) goto L9b
            double r3 = r3.doubleValue()
            float r3 = (float) r3
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            goto La1
        L9b:
            r3 = r2
            goto La1
        L9d:
            java.lang.Float r3 = java.lang.Float.valueOf(r5)
        La1:
            java.lang.String r4 = "quantity"
            java.lang.Object r7 = r7.get(r4)
            boolean r4 = r7 instanceof java.lang.Integer
            if (r4 == 0) goto Lae
            r2 = r7
            java.lang.Integer r2 = (java.lang.Integer) r2
        Lae:
            if (r2 != 0) goto Lb6
            r4 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r4)
        Lb6:
            r7 = r2
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r2.intValue()
            com.appsamurai.storyly.data.managers.product.STRCartItem r2 = new com.appsamurai.storyly.data.managers.product.STRCartItem
            r2.<init>(r0, r7, r3, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storyly_flutter.StorylyDataKt.createSTRCartItem(java.util.Map):com.appsamurai.storyly.data.managers.product.STRCartItem");
    }
}
