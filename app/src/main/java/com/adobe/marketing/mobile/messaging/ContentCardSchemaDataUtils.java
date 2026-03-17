package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.ImageOnlyUI;
import com.adobe.marketing.mobile.aepcomposeui.LargeImageUI;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.state.ImageOnlyCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.LargeImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplateType;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.ImageOnlyTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010\"\u001a\u0004\u0018\u00010!2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J-\u0010$\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010'2\u0006\u0010&\u001a\u00020\u0006H\u0000¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020*H\u0000¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b/\u00100R\u0014\u00101\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u00102"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaDataUtils;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "proposition", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "buildTemplate$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/messaging/Proposition;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "", "", "contentMap", "cardId", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "createAepButtonsList$messaging_phoneRelease", "(Ljava/util/Map;Ljava/lang/String;)Ljava/util/List;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "createAepDismissButton$messaging_phoneRelease", "(Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "createAepImage$messaging_phoneRelease", "(Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "textKey", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "createAepText$messaging_phoneRelease", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/ImageOnlyTemplate;", "createImageOnlyTemplate", "(Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/ImageOnlyTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "createLargeImageTemplate", "(Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;", "createSmallImageTemplate", "(Ljava/util/Map;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;", "getActionUrl$messaging_phoneRelease", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "uiTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "getAepUI$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;)Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "contentCardSchemaData", "getTemplate$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "", "isContentCard$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/messaging/Proposition;)Z", "SELF_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardSchemaDataUtils {
    public static final ContentCardSchemaDataUtils INSTANCE = new ContentCardSchemaDataUtils();
    public static final String SELF_TAG = "ContentCardSchemaDataUtils";

    private ContentCardSchemaDataUtils() {
    }

    public final AepUI<?, ?> getAepUI$messaging_phoneRelease(AepUITemplate uiTemplate) {
        Intrinsics.checkNotNullParameter(uiTemplate, "");
        if (uiTemplate instanceof SmallImageTemplate) {
            return new SmallImageUI((SmallImageTemplate) uiTemplate, new SmallImageCardUIState(false, false, 3, null));
        }
        if (uiTemplate instanceof LargeImageTemplate) {
            return new LargeImageUI((LargeImageTemplate) uiTemplate, new LargeImageCardUIState(false, false, 3, null));
        }
        if (uiTemplate instanceof ImageOnlyTemplate) {
            return new ImageOnlyUI((ImageOnlyTemplate) uiTemplate, new ImageOnlyCardUIState(false, false, 3, null));
        }
        StringBuilder sb = new StringBuilder("Unsupported template type: ");
        sb.append(uiTemplate.getClass().getSimpleName());
        Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
        return null;
    }

    public final AepUITemplate buildTemplate$messaging_phoneRelease(Proposition proposition) {
        ContentCardSchemaData contentCardSchemaData;
        Intrinsics.checkNotNullParameter(proposition, "");
        if (isContentCard$messaging_phoneRelease(proposition) && proposition.getItems().size() > 0 && (contentCardSchemaData = proposition.getItems().get(0).getContentCardSchemaData()) != null) {
            return INSTANCE.getTemplate$messaging_phoneRelease(contentCardSchemaData);
        }
        return null;
    }

    public final AepUITemplate getTemplate$messaging_phoneRelease(ContentCardSchemaData contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "");
        try {
            Object content = contentCardSchemaData.getContent();
            Map<String, ? extends Object> map = content instanceof Map ? (Map) content : null;
            if (map == null) {
                throw new IllegalArgumentException("Content map is null");
            }
            String uniqueId = contentCardSchemaData.parent.getProposition().getUniqueId();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "");
            Map<String, Object> meta = contentCardSchemaData.getMeta();
            Object obj = meta != null ? meta.get(MessagingConstants.ContentCard.UIKeys.ADOBE) : null;
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map2 != null ? map2.get(MessagingConstants.ContentCard.UIKeys.TEMPLATE) : null;
            if (Intrinsics.areEqual(obj2, AepUITemplateType.SMALL_IMAGE.getTypeName())) {
                return INSTANCE.createSmallImageTemplate(map, uniqueId);
            }
            if (Intrinsics.areEqual(obj2, AepUITemplateType.LARGE_IMAGE.getTypeName())) {
                return INSTANCE.createLargeImageTemplate(map, uniqueId);
            }
            if (Intrinsics.areEqual(obj2, AepUITemplateType.IMAGE_ONLY.getTypeName())) {
                return INSTANCE.createImageOnlyTemplate(map, uniqueId);
            }
            StringBuilder sb = new StringBuilder("Unsupported template type: ");
            sb.append(obj2);
            sb.append(". Skipping the content card.");
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder("Failed to parse content card schema data: ");
            sb2.append(e.getMessage());
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb2.toString(), new Object[0]);
            return null;
        }
    }

    private final SmallImageTemplate createSmallImageTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(contentMap, "title", cardId);
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            StringBuilder sb = new StringBuilder("Title is missing for SmallImage content card with id: ");
            sb.append(cardId);
            sb.append(". Skipping the content card.");
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        return new SmallImageTemplate(cardId, aepTextCreateAepText$messaging_phoneRelease, createAepText$messaging_phoneRelease(contentMap, "body", cardId), createAepImage$messaging_phoneRelease(contentMap, cardId), getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepButtonsList$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
    }

    private final LargeImageTemplate createLargeImageTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(contentMap, "title", cardId);
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            StringBuilder sb = new StringBuilder("Title is missing for LargeImage content card with id: ");
            sb.append(cardId);
            sb.append(". Skipping the content card.");
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        return new LargeImageTemplate(cardId, aepTextCreateAepText$messaging_phoneRelease, createAepText$messaging_phoneRelease(contentMap, "body", cardId), createAepImage$messaging_phoneRelease(contentMap, cardId), getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepButtonsList$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
    }

    private final ImageOnlyTemplate createImageOnlyTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        String url;
        AepImage aepImageCreateAepImage$messaging_phoneRelease = createAepImage$messaging_phoneRelease(contentMap, cardId);
        if (aepImageCreateAepImage$messaging_phoneRelease == null || (url = aepImageCreateAepImage$messaging_phoneRelease.getUrl()) == null || StringsKt.isBlank(url)) {
            StringBuilder sb = new StringBuilder("Image is missing for ImageOnly content card with id: ");
            sb.append(cardId);
            sb.append(". Skipping the content card.");
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        return new ImageOnlyTemplate(cardId, aepImageCreateAepImage$messaging_phoneRelease, getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
    }

    public final boolean isContentCard$messaging_phoneRelease(Proposition proposition) {
        Intrinsics.checkNotNullParameter(proposition, "");
        Intrinsics.checkNotNullExpressionValue(proposition.getItems(), "");
        if (!r1.isEmpty()) {
            PropositionItem propositionItem = proposition.getItems().get(0);
            if ((propositionItem != null ? propositionItem.getSchema() : null) == SchemaType.CONTENT_CARD) {
                return true;
            }
        }
        return false;
    }

    public final AepText createAepText$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String textKey, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "");
        Intrinsics.checkNotNullParameter(textKey, "");
        Intrinsics.checkNotNullParameter(cardId, "");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, textKey, null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty() || mapOptTypedMap.get("content") == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(textKey);
            sb.append(" is null in content card with id ");
            sb.append(cardId);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(mapOptTypedMap, "content", null);
        Intrinsics.checkNotNullExpressionValue(strOptString, "");
        return new AepText(strOptString);
    }

    public final AepImage createAepImage$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "");
        Intrinsics.checkNotNullParameter(cardId, "");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, "image", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            StringBuilder sb = new StringBuilder("Image is null in content card with id ");
            sb.append(cardId);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        return new AepImage(DataReader.optString(mapOptTypedMap, "url", null), DataReader.optString(mapOptTypedMap, MessagingConstants.ContentCard.UIKeys.DARK_URL, null));
    }

    public final List<AepButton> createAepButtonsList$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "");
        Intrinsics.checkNotNullParameter(cardId, "");
        List<Map<String, ? extends Object>> listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.BUTTONS, CollectionsKt.emptyList());
        if (listOptTypedListOfMap.isEmpty()) {
            StringBuilder sb = new StringBuilder("Buttons are empty in content card with id ");
            sb.append(cardId);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, ? extends Object> map : listOptTypedListOfMap) {
            String strOptString = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.INTERACT_ID, null);
            String strOptString2 = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.ACTION_URL, null);
            Intrinsics.checkNotNullExpressionValue(map, "");
            AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(map, "text", cardId);
            if (strOptString == null || strOptString2 == null || aepTextCreateAepText$messaging_phoneRelease == null) {
                StringBuilder sb2 = new StringBuilder("Button id, actionUrl or text is null for button in content card with id ");
                sb2.append(cardId);
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb2.toString(), new Object[0]);
            } else {
                arrayList.add(new AepButton(strOptString, strOptString2, aepTextCreateAepText$messaging_phoneRelease));
            }
        }
        return arrayList;
    }

    public final AepIcon createAepDismissButton$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "");
        Intrinsics.checkNotNullParameter(cardId, "");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            StringBuilder sb = new StringBuilder("Dismiss button is null in content card with id ");
            sb.append(cardId);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(mapOptTypedMap, "style", "none");
        if (Intrinsics.areEqual(strOptString, MessagingConstants.ContentCard.UIKeys.SIMPLE)) {
            return new AepIcon(R.drawable.close_filled);
        }
        if (Intrinsics.areEqual(strOptString, "circle")) {
            return new AepIcon(R.drawable.cancel_filled);
        }
        return null;
    }

    public final String getActionUrl$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "");
        Intrinsics.checkNotNullParameter(cardId, "");
        String strOptString = DataReader.optString(contentMap, MessagingConstants.ContentCard.UIKeys.ACTION_URL, null);
        String str = strOptString;
        if (str == null || StringsKt.isBlank(str)) {
            StringBuilder sb = new StringBuilder("Action URL is null or empty in content card with id ");
            sb.append(cardId);
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, sb.toString(), new Object[0]);
        }
        return strOptString;
    }
}
